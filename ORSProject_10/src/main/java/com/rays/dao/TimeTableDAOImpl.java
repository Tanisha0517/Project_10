package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.TimeTableDTO;

@Repository
public class TimeTableDAOImpl extends BaseDAOImpl<TimeTableDTO> implements TimeTableDAOInt {

    @Override
    public Class<TimeTableDTO> getDTOClass() {
        return TimeTableDTO.class;
    }

    @Override
    protected List<Predicate> getWhereClause(TimeTableDTO dto, CriteriaBuilder builder,
            Root<TimeTableDTO> qRoot) {

        List<Predicate> whereCondition = new ArrayList<Predicate>();

        if (!isZeroNumber(dto.getId())) {
            whereCondition.add(builder.equal(qRoot.get("id"), dto.getId()));
        }

        if (dto.getCourseId() != 0) {
            whereCondition.add(builder.equal(qRoot.get("courseId"), dto.getCourseId()));
        }

        if (!isEmptyString(dto.getCourseName())) {
            whereCondition.add(builder.like(qRoot.get("courseName"), dto.getCourseName() + "%"));
        }

        if (dto.getSubjectId() != 0) {
            whereCondition.add(builder.equal(qRoot.get("subjectId"), dto.getSubjectId()));
        }

        if (!isEmptyString(dto.getSubjectName())) {
            whereCondition.add(builder.like(qRoot.get("subjectName"), dto.getSubjectName() + "%"));
        }

        if (!isEmptyString(dto.getExamTime())) {
            whereCondition.add(builder.like(qRoot.get("examTime"), dto.getExamTime() + "%"));
        }

        if (!isEmptyString(dto.getSemester())) {
            whereCondition.add(builder.like(qRoot.get("semester"), dto.getSemester() + "%"));
        }

        if (!isEmptyString(dto.getDescription())) {
            whereCondition.add(builder.like(qRoot.get("description"), dto.getDescription() + "%"));
        }

        if (dto.getExamDate() != null) {
            whereCondition.add(builder.equal(qRoot.get("examDate"), dto.getExamDate()));
        }

        return whereCondition;
    }

}