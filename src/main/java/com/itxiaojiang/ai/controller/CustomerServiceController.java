package com.itxiaojiang.ai.controller;

import com.itxiaojiang.ai.entity.po.Course;
import com.itxiaojiang.ai.entity.po.School;
import com.itxiaojiang.ai.reposity.ChatHistoryRepository;
import com.itxiaojiang.ai.service.ICourseService;
import com.itxiaojiang.ai.service.ISchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/ai")
public class CustomerServiceController {

    private final ChatClient serviceChatClient;
    private final ChatHistoryRepository chatHistoryRepository;
    private final ICourseService courseService;
    private final ISchoolService schoolService;

    @RequestMapping(value = "/service", produces = "text/html;charset=utf-8")
    public String service(String prompt, String chatId) {
        // 1.保存会话id
        chatHistoryRepository.save("service", chatId);

        // 2.根据用户输入主动查询相关数据
        StringBuilder contextData = new StringBuilder();

        // 检查用户输入是否包含课程查询意图
        if (containsCourseQueryIntent(prompt)) {
            // 提取学历信息
            Integer eduLevel = extractEduLevel(prompt);
            // 提取课程类型
            String courseType = extractCourseType(prompt);

            // 查询课程
            List<Course> courses = queryCourses(courseType, eduLevel);
            if (!courses.isEmpty()) {
                contextData.append("【系统数据：根据用户需求查询到的课程列表】\n");
                for (Course course : courses) {
                    contextData.append(String.format("- 课程名称：%s，类型：%s，时长：%d个月\n",
                            course.getName(), course.getType(), course.getDuration()));
                }
                contextData.append("\n请根据以上课程信息回复用户，用可爱的语气推荐合适的课程。\n");
            } else {
                contextData.append("【系统数据：未找到符合条件的课程】\n");
                contextData.append("请告诉用户暂时没有找到符合条件的课程，并询问是否需要调整条件。\n");
            }
        }

        // 检查用户输入是否包含校区查询意图
        if (containsSchoolQueryIntent(prompt)) {
            List<School> schools = schoolService.list();
            if (!schools.isEmpty()) {
                contextData.append("【系统数据：校区列表】\n");
                for (School school : schools) {
                    contextData.append(String.format("- 校区名称：%s，所在城市：%s\n",
                            school.getName(), school.getCity()));
                }
                contextData.append("\n请根据以上校区信息回复用户。\n");
            }
        }

        // 3.构建增强的提示词
        String enhancedPrompt = prompt;
        if (contextData.length() > 0) {
            enhancedPrompt = contextData + "\n用户问题：" + prompt;
        }

        // 4.请求模型
        return serviceChatClient.prompt()
                .user(enhancedPrompt)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, chatId))
                .call()
                .content();
    }

    // 判断是否包含课程查询意图
    private boolean containsCourseQueryIntent(String prompt) {
        String lowerPrompt = prompt.toLowerCase();
        return lowerPrompt.contains("学") || lowerPrompt.contains("课程") || lowerPrompt.contains("编程")
                || lowerPrompt.contains("设计") || lowerPrompt.contains("自媒体") || lowerPrompt.contains("本科")
                || lowerPrompt.contains("学历") || lowerPrompt.contains("想");
    }

    // 判断是否包含校区查询意图
    private boolean containsSchoolQueryIntent(String prompt) {
        String lowerPrompt = prompt.toLowerCase();
        return lowerPrompt.contains("校区") || lowerPrompt.contains("地址") || lowerPrompt.contains("哪里")
                || lowerPrompt.contains("位置") || lowerPrompt.contains("学校");
    }

    // 提取学历等级
    private Integer extractEduLevel(String prompt) {
        String lowerPrompt = prompt.toLowerCase();
        if (lowerPrompt.contains("本科")) return 4;
        if (lowerPrompt.contains("大专") || lowerPrompt.contains("专科")) return 3;
        if (lowerPrompt.contains("高中")) return 2;
        if (lowerPrompt.contains("初中")) return 1;
        return null;
    }

    // 提取课程类型
    private String extractCourseType(String prompt) {
        String lowerPrompt = prompt.toLowerCase();
        if (lowerPrompt.contains("编程") || lowerPrompt.contains("java") || lowerPrompt.contains("python")) {
            return "编程";
        }
        if (lowerPrompt.contains("设计")) return "设计";
        if (lowerPrompt.contains("自媒体")) return "自媒体";
        return null;
    }

    // 查询课程
    private List<Course> queryCourses(String type, Integer edu) {
        var wrapper = courseService.query();
        if (type != null && !type.isEmpty()) {
            wrapper.eq("type", type);
        }
        if (edu != null) {
            wrapper.le("edu", edu);
        }
        return wrapper.list();
    }
}
