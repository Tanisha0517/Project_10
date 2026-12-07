package com.rays.ctl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.dto.RoleDTO;
import com.rays.form.RoleForm;
import com.rays.service.RoleServiceInt;

@RestController
@RequestMapping(value = "/Role")
public class RoleCtl extends BaseCtl<RoleForm, RoleDTO, RoleServiceInt> {

//	@Autowired
//	private RoleServiceInt service;
//
//	@PostMapping("/add")
//	public ORSResponse add(UserContext userContext, @RequestBody RoleForm form) {
//		ORSResponse res = new ORSResponse();
//		RoleDTO dto = (RoleDTO) form.getDto();
//		service.add(dto, userContext);
//		res.setSuccess(true);
//		res.addData(dto);
//		return res;
//		
//	}
//	
//	@PostMapping("/update")
//	public ORSResponse update(UserContext userContext, @RequestBody RoleForm form) {
//		ORSResponse res = new ORSResponse();
//		RoleDTO dto = (RoleDTO) form.getDto();
//		service.update(dto, userContext);
//		res.setSuccess(true);
//		res.addData(dto);
//		return res;
//		
//	}
}
