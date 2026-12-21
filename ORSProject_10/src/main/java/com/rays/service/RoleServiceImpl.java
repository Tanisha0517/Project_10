package com.rays.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rays.common.BaseReportService;
import com.rays.common.BaseServiceImpl;
import com.rays.dao.RoleDAOInt;
import com.rays.dto.RoleDTO;

@Service
public class RoleServiceImpl extends BaseServiceImpl<RoleDTO, RoleDAOInt> implements RoleServiceInt {

	@Autowired
	private BaseReportService baseReportService;

	@Override
	public byte[] generateRoleReport(List<RoleDTO> list)
	        throws Exception {

	    return baseReportService.generateReport(
	            list, "/reports/role_report.jrxml");
	}	

}
