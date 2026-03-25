package com.itxiaojiang.ai.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itxiaojiang.ai.entity.po.Course;
import com.itxiaojiang.ai.mapper.CourseMapper;
import com.itxiaojiang.ai.service.ICourseService;
import org.springframework.stereotype.Service;

/**
 * 学科表 服务实现类
 */
@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course> implements ICourseService {
}
