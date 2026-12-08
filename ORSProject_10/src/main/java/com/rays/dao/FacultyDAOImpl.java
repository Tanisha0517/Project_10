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
import com.rays.dto.CollegeDTO;
import com.rays.dto.CourseDTO;
import com.rays.dto.FacultyDTO;
import com.rays.dto.SubjectDTO;

@Repository
public class FacultyDAOImpl extends BaseDAOImpl<FacultyDTO> implements FacultyDAOInt {

	 @Autowired
	    private CollegeDAOInt collegeDao;

	    @Autowired
	    private CourseDAOInt courseDao;

	    @Autowired
	    private SubjectDAOInt subjectDao;

	    @Override
	    protected void populate(FacultyDTO dto, UserContext userContext) {

	        if (!isZeroNumber(dto.getCollegeId())) {
	            CollegeDTO cdto = collegeDao.findByPK(dto.getCollegeId(), userContext);

	            if (cdto != null) {
	                dto.setCollegeName(cdto.getName());
	            }
	        }

	        if (!isZeroNumber(dto.getCourseId())) {
	            CourseDTO cdto = courseDao.findByPK(dto.getCourseId(), userContext);

	            if (cdto != null) {
	                dto.setCourseName(cdto.getName());
	            }
	        }

	        if (!isZeroNumber(dto.getSubjectId())) {
	            SubjectDTO sdto = subjectDao.findByPK(dto.getSubjectId(), userContext);

	            if (sdto != null) {
	                dto.setSubjectName(sdto.getName());
	            }
	        }
	    }

	    @Override
	    public FacultyDTO findByPK(long pk, UserContext userContext) {

	        FacultyDTO dto = entityManager.find(FacultyDTO.class, pk);

	        if (dto != null) {
	            populate(dto, userContext);
	        }

	        return dto;
	    }

	
	@Override
	public Class<FacultyDTO> getDTOClass() {
		return FacultyDTO.class;
	}

	@Override
	protected List<Predicate> getWhereClause(FacultyDTO dto, CriteriaBuilder builder, Root<FacultyDTO> qRoot) {

		List<Predicate> whereCondition = new ArrayList<Predicate>();

		if (!isZeroNumber(dto.getId())) {
			whereCondition.add(builder.equal(qRoot.get("id"), dto.getId()));
		}

		if (!isEmptyString(dto.getFirstName())) {
			whereCondition.add(builder.like(qRoot.get("firstName"), dto.getFirstName() + "%"));
		}

		if (!isEmptyString(dto.getLastName())) {
			whereCondition.add(builder.like(qRoot.get("lastName"), dto.getLastName() + "%"));
		}

		if (dto.getDob() != null) {
			whereCondition.add(builder.equal(qRoot.get("dob"), dto.getDob()));
		}

		if (!isEmptyString(dto.getGender())) {
			whereCondition.add(builder.like(qRoot.get("gender"), dto.getGender() + "%"));
		}

		if (!isEmptyString(dto.getPhoneNo())) {
			whereCondition.add(builder.like(qRoot.get("phoneNo"), dto.getPhoneNo() + "%"));
		}

		if (!isEmptyString(dto.getEmail())) {
			whereCondition.add(builder.like(qRoot.get("email"), dto.getEmail() + "%"));
		}

		if (!isEmptyString(dto.getQualification())) {
			whereCondition.add(builder.like(qRoot.get("qualification"), dto.getQualification() + "%"));
		}

		if (dto.getCollegeId() != 0) {
			whereCondition.add(builder.equal(qRoot.get("collegeId"), dto.getCollegeId()));
		}

		if (!isEmptyString(dto.getCollegeName())) {
			whereCondition.add(builder.like(qRoot.get("collegeName"), dto.getCollegeName() + "%"));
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

		return whereCondition;
	}

}
