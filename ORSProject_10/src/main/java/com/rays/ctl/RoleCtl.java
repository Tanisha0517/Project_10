package com.rays.ctl;

import java.util.List;
import com.rays.common.BaseReportCtl;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.common.DropdownList;
import com.rays.common.ORSResponse;
import com.rays.dto.RoleDTO;
import com.rays.form.RoleForm;
import com.rays.service.RoleServiceInt;

@RestController
@RequestMapping(value = "/Role")
public class RoleCtl extends BaseCtl<RoleForm, RoleDTO, RoleServiceInt> {
	
	@GetMapping("preload")
	public ORSResponse preload() {
		ORSResponse res = new ORSResponse(true);
		RoleDTO dto = new RoleDTO();
		//dto.setStatus(RoleDTO.ACTIVE);
		List<DropdownList> list = baseService.search(dto, userContext);
		res.addResult("roleList", list);
		return res;
	}
	
	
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
	
	@GetMapping(value = "/report",
	        produces = MediaType.APPLICATION_PDF_VALUE)
	public ResponseEntity<byte[]> generateRoleReport() throws Exception {

	    List<RoleDTO> list = baseService.search(new RoleDTO(), userContext);

	    byte[] pdf = baseService.generateRoleReport(list);

	    return getPdfResponse(pdf, "RoleReport.pdf");
	}
}
