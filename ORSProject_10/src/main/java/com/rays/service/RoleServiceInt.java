package com.rays.service;

import java.util.List;

import com.rays.common.BaseServiceInt;
import com.rays.dto.RoleDTO;

public interface RoleServiceInt extends BaseServiceInt<RoleDTO> {
	
	byte[] generateRoleReport(List<RoleDTO> list) throws Exception;

}
