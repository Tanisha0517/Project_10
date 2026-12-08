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
import com.rays.dto.RoleDTO;
import com.rays.dto.UserDTO;

@Repository
public class UserDAOImpl extends BaseDAOImpl<UserDTO> implements UserDAOInt {

    @Autowired
    private RoleDAOInt roleDao;

    @Override
    public Class<UserDTO> getDTOClass() {
        return UserDTO.class;
    }

    @Override
    protected void populate(UserDTO dto, UserContext userContext) {

        if (!isZeroNumber(dto.getRoleId())) {

            RoleDTO rdto = roleDao.findByPK(dto.getRoleId(), userContext);

            if (rdto != null) {
                dto.setRoleName(rdto.getName());
            }
        }
    }

    @Override
    public UserDTO findByPK(long pk, UserContext userContext) {

        UserDTO dto = entityManager.find(UserDTO.class, pk);

        if (dto != null) {
            populate(dto, userContext);
        }

        return dto;
    }

    @Override
    protected List<Predicate> getWhereClause(UserDTO dto, CriteriaBuilder builder, Root<UserDTO> qRoot) {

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

        if (!isEmptyString(dto.getLoginId())) {
            whereCondition.add(builder.like(qRoot.get("loginId"), dto.getLoginId() + "%"));
        }

        if (!isZeroNumber(dto.getRoleId())) {
            whereCondition.add(builder.equal(qRoot.get("roleId"), dto.getRoleId()));
        }

        if (!isEmptyString(dto.getRoleName())) {
            whereCondition.add(builder.like(qRoot.get("roleName"), dto.getRoleName() + "%"));
        }

        if (dto.getDob() != null) {
            whereCondition.add(builder.equal(qRoot.get("dob"), dto.getDob()));
        }

        if (!isEmptyString(dto.getGender())) {
            whereCondition.add(builder.equal(qRoot.get("gender"), dto.getGender()));
        }

        if (!isEmptyString(dto.getPhone())) {
            whereCondition.add(builder.like(qRoot.get("phone"), dto.getPhone() + "%"));
        }

        if (!isEmptyString(dto.getAlternateMobile())) {
            whereCondition.add(builder.like(qRoot.get("alternateMobile"), dto.getAlternateMobile() + "%"));
        }

        if (!isEmptyString(dto.getStatus())) {
            whereCondition.add(builder.equal(qRoot.get("status"), dto.getStatus()));
        }

        return whereCondition;
    }
}