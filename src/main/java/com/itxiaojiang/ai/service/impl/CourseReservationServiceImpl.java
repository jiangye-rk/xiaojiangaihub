package com.itxiaojiang.ai.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itxiaojiang.ai.entity.po.CourseReservation;
import com.itxiaojiang.ai.mapper.CourseReservationMapper;
import com.itxiaojiang.ai.service.ICourseReservationService;
import org.springframework.stereotype.Service;

/*
 * 课程预约表 服务实现类
 */
@Service
public class CourseReservationServiceImpl extends ServiceImpl<CourseReservationMapper, CourseReservation> implements ICourseReservationService {
}
