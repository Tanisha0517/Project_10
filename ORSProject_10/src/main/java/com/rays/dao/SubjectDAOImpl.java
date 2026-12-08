package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.common.UserContext;
import com.rays.dto.CourseDTO;
import com.rays.dto.SubjectDTO;

@Repository
public class SubjectDAOImpl extends BaseDAOImpl<SubjectDTO> implements SubjectDAOInt {

	@Autowired
    private CourseDAOInt courseDao;


    @Override
    protected void populate(SubjectDTO dto, UserContext userContext) {

        if (!isZeroNumber(dto.getCourseId())) {

            CourseDTO rdto = courseDao.findByPK(dto.getCourseId(), userContext);

            if (rdto != null) {
                dto.setCourseName(rdto.getName());
            }
        }
    }

    @Override
    public SubjectDTO findByPK(long pk, UserContext userContext) {

    	SubjectDTO dto = entityManager.find(SubjectDTO.class, pk);

        if (dto != null) {
            populate(dto, userContext);
        }

        return dto;
    }

	
    @Override
    public Class<SubjectDTO> getDTOClass() {
        return SubjectDTO.class;
    }

    @Override
    protected List<Predicate> getWhereClause(SubjectDTO dto, CriteriaBuilder builder,
            Root<SubjectDTO> qRoot) {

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

        if (!isEmptyString(dto.getName())) {
            whereCondition.add(builder.like(qRoot.get("name"), dto.getName() + "%"));
        }

        if (!isEmptyString(dto.getDescription())) {
            whereCondition.add(builder.like(qRoot.get("description"), dto.getDescription() + "%"));
        }

        return whereCondition;
    }

}