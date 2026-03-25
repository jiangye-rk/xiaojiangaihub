package com.itxiaojiang.ai.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itxiaojiang.ai.entity.po.School;
import com.itxiaojiang.ai.mapper.SchoolMapper;
import com.itxiaojiang.ai.service.ISchoolService;
import org.springframework.stereotype.Service;
/*
 * 学校表 服务实现类
 */
@Service
public class SchoolServiceImpl extends ServiceImpl<SchoolMapper, School> implements ISchoolService {
}
