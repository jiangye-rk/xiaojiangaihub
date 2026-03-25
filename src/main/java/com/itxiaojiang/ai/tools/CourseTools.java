package com.itxiaojiang.ai.tools;

import com.baomidou.mybatisplus.extension.conditions.query.QueryChainWrapper;
import com.itxiaojiang.ai.entity.po.Course;
import com.itxiaojiang.ai.entity.po.CourseReservation;
import com.itxiaojiang.ai.entity.po.School;
import com.itxiaojiang.ai.service.ICourseReservationService;
import com.itxiaojiang.ai.service.ICourseService;
import com.itxiaojiang.ai.service.ISchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class CourseTools {

    private final ICourseService courseService;
    private final ISchoolService schoolService;
    private final ICourseReservationService courseReservationService;

    @Tool(description = "根据条件查询课程，支持按课程类型和学历要求筛选")
    public List<Course> queryCourse(
            @ToolParam(required = false, description = "课程类型：编程、设计、自媒体、其它") String type,
            @ToolParam(required = false, description = "学历要求：0-无、1-初中、2-高中、3-大专、4-本科及本科以上") Integer edu) {
        QueryChainWrapper<Course> wrapper = courseService.query();
        if (type != null && !type.isEmpty()) {
            wrapper.eq("type", type);
        }
        if (edu != null) {
            wrapper.le("edu", edu);
        }
        return wrapper.list();
    }

    @Tool(description = "查询所有校区")
    public List<School> queryAllSchools() {
        return schoolService.list();
    }

    @Tool(description = "生成课程预约单,并返回生成的预约单号")
    public String generateCourseReservation(
            @ToolParam(description = "课程名称") String courseName,
            @ToolParam(description = "学生姓名") String studentName,
            @ToolParam(description = "联系方式") String contactInfo,
            @ToolParam(description = "校区名称") String school,
            @ToolParam(required = false, description = "备注信息") String remark) {
        CourseReservation courseReservation = new CourseReservation();
        courseReservation.setCourse(courseName);
        courseReservation.setStudentName(studentName);
        courseReservation.setContactInfo(contactInfo);
        courseReservation.setSchool(school);
        courseReservation.setRemark(remark);
        courseReservationService.save(courseReservation);
        return String.valueOf(courseReservation.getId());
    }
}