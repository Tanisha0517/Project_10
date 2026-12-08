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
import com.rays.dto.MarksheetDTO;
import com.rays.dto.StudentDTO;

@Repository
public class MarksheetDAOImpl extends BaseDAOImpl<MarksheetDTO> implements MarksheetDAOInt {

	 @Autowired
	    private StudentDAOInt studentDao;

	   

	    @Override
	    protected void populate(MarksheetDTO dto, UserContext userContext) {

	        if (!isZeroNumber(dto.getStudentId())) {

	            StudentDTO rdto = studentDao.findByPK(dto.getStudentId(), userContext);

	            if (rdto != null) {
	            	dto.setName(rdto.getValue());
	            }
	        }
	    }

	    @Override
	    public MarksheetDTO findByPK(long pk, UserContext userContext) {

	        MarksheetDTO dto = entityManager.find(MarksheetDTO.class, pk);

	        if (dto != null) {
	            populate(dto, userContext);
	        }

	        return dto;
	    }

	
    @Override
    public Class<MarksheetDTO> getDTOClass() {
        return MarksheetDTO.class;
    }

    @Override
    protected List<Predicate> getWhereClause(MarksheetDTO dto, CriteriaBuilder builder,
            Root<MarksheetDTO> qRoot) {

        List<Predicate> whereCondition = new ArrayList<Predicate>();

        if (!isZeroNumber(dto.getId())) {
            whereCondition.add(builder.equal(qRoot.get("id"), dto.getId()));
        }

        if (!isEmptyString(dto.getRollNo())) {
            whereCondition.add(builder.like(qRoot.get("rollNo"), dto.getRollNo() + "%"));
        }

        if (!isZeroNumber(dto.getStudentId())) {
            whereCondition.add(builder.equal(qRoot.get("studentId"), dto.getStudentId()));
        }

        if (!isEmptyString(dto.getName())) {
            whereCondition.add(builder.like(qRoot.get("name"), dto.getName() + "%"));
        }

        if (dto.getPhysics() != null) {
            whereCondition.add(builder.equal(qRoot.get("physics"), dto.getPhysics()));
        }

        if (dto.getChemistry() != null) {
            whereCondition.add(builder.equal(qRoot.get("chemistry"), dto.getChemistry()));
        }

        if (dto.getMaths() != null) {
            whereCondition.add(builder.equal(qRoot.get("maths"), dto.getMaths()));
        }

        return whereCondition;
    }

}