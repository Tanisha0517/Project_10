package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.StudentDTO;

@Repository
public class StudentDAOImpl extends BaseDAOImpl<StudentDTO> implements StudentDAOInt {

    @Override
    public Class<StudentDTO> getDTOClass() {
        return StudentDTO.class;
    }

    @Override
    protected List<Predicate> getWhereClause(StudentDTO dto, CriteriaBuilder builder,
            Root<StudentDTO> qRoot) {

        List<Predicate> whereCondition = new ArrayList<Predicate>();

        if (!isZeroNumber(dto.getId())) {
            whereCondition.add(builder.equal(qRoot.get("id"), dto.getId()));
        }

        if (!isEmptyString(dto.getEnrolNo())) {
            whereCondition.add(builder.like(qRoot.get("enrolNo"), dto.getEnrolNo() + "%"));
        }

        if (!isEmptyString(dto.getFirstName())) {
            whereCondition.add(builder.like(qRoot.get("firstName"), dto.getFirstName() + "%"));
        }

        if (!isEmptyString(dto.getLastName())) {
            whereCondition.add(builder.like(qRoot.get("lastName"), dto.getLastName() + "%"));
        }

        if (!isEmptyString(dto.getPhoneNo())) {
            whereCondition.add(builder.like(qRoot.get("phoneNo"), dto.getPhoneNo() + "%"));
        }

        if (!isEmptyString(dto.getEmail())) {
            whereCondition.add(builder.like(qRoot.get("email"), dto.getEmail() + "%"));
        }

        if (!isZeroNumber(dto.getCollegeId())) {
            whereCondition.add(builder.equal(qRoot.get("collegeId"), dto.getCollegeId()));
        }

        if (!isEmptyString(dto.getCollegeName())) {
            whereCondition.add(builder.like(qRoot.get("collegeName"), dto.getCollegeName() + "%"));
        }

        return whereCondition;
    }

}