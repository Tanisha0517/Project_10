package com.rays.common;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.rays.dto.UserDTO;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
public class BaseCtl<F extends BaseForm, T extends BaseDTO, S extends BaseServiceInt<T>>  extends BaseReportCtl {

	@Autowired
	protected S baseService;

	@Value("${page.size}")
	private int pageSize = 0;

	protected UserContext userContext = null;

//	@ModelAttribute
//	public void setUserContext(HttpSession session) {
//		userContext = (UserContext) session.getAttribute("userContext");
//		if (userContext == null) {
//			UserDTO dto = new UserDTO();
//			dto.setLoginId("root@sunilos.com");
//			userContext = new UserContext(dto);
//		}
//	}
	
	@ModelAttribute
	public void setUserContext(HttpSession session) {

	    // First get context from JWT ThreadLocal
	    userContext = UserContextHolder.getContext();

	    // If JWT context is not available, check session
	    if (userContext == null) {
	        userContext = (UserContext) session.getAttribute("userContext");
	    }

	    // Fallback only if both are unavailable
	    if (userContext == null) {
	        UserDTO dto = new UserDTO();
	        dto.setLoginId("root@sunilos.com");
	        userContext = new UserContext(dto);
	    }
	}

	public ORSResponse validate(BindingResult bindingResult) {

		ORSResponse res = new ORSResponse(true);

		if (bindingResult.hasErrors()) {

			res.setSuccess(false);

			Map<String, String> errors = new HashMap<String, String>();

			List<FieldError> list = bindingResult.getFieldErrors();
			list.forEach(e -> {
				errors.put(e.getField(), e.getDefaultMessage());
			});
			res.addInputError(errors);
		}
		return res;
	}

	//http://localhost:8080/User/save = post (Add)
	//http://localhost:8080/User/save = post (Update)
	@PostMapping("/save")
	public ORSResponse save(@RequestBody @Valid F form, BindingResult bindingResult) {

		ORSResponse res = validate(bindingResult);

		if (res.isSuccess() == false) {
			return res;
		}

		try {
			T dto = (T) form.getDto();

			if (dto.getId() != null && dto.getId() > 0) {
				T existDto1 = (T) baseService.findByUniqueKey(dto.getUniqueKey(), dto.getUniqueValue(), userContext);
				if (existDto1 != null && dto.getId() != existDto1.getId()) {
					res.setSuccess(false);
					res.addMessage(dto.getLabel() + " already exist");
					return res;
				}
				baseService.update(dto, userContext);
				res.addData(dto);
				res.addMessage(dto.getTableName() + " updated successfully..!!");
			} else {
				if (dto.getUniqueKey() != null && !dto.getUniqueKey().equals("")) {
					T existDto = (T) baseService.findByUniqueKey(dto.getUniqueKey(), dto.getUniqueValue(), userContext);
					if (existDto != null) {
						res.setSuccess(false);
						res.addMessage(dto.getLabel() + " already exist");
						return res;
					}
				}
				baseService.add(dto, userContext);
				res.addMessage(dto.getTableName() + " added successfully..!!");
			}
		} catch (Exception e) {
			res.setSuccess(false);
			res.addMessage(e.getMessage());
			e.printStackTrace();
		}
		return res;
	}
	
	
    //http://localhost:8080/User/get/1 = get
	@GetMapping("get/{id}")
	public ORSResponse get(@PathVariable long id) {
		ORSResponse res = new ORSResponse(true);
		T dto = baseService.findById(id, userContext);
		if (dto != null) {
			res.addData(dto);
		} else {
			res.setSuccess(false);
			res.addMessage("Record not found");
		}
		return res;
	}

	//http://localhost:8080/User/deleteMany/10?pageNo=0
    //http://localhost:8080/User/deleteMany/1,2?pageNo=0
	@PostMapping("deleteMany/{ids}")
	public ORSResponse deleteMany(@PathVariable String[] ids, @RequestParam("pageNo") String pageNo,
			@RequestBody F form) {

		ORSResponse res = new ORSResponse(true);
		try {
			for (String id : ids) {
				baseService.delete(Long.parseLong(id), userContext);
			}
			
			T dto = (T) form.getDto();

			List<T> list = baseService.search(dto, Integer.parseInt(pageNo), pageSize, userContext);

			List<T> nextList = baseService.search(dto, Integer.parseInt(pageNo + 1), pageSize, userContext);

			if (list.size() == 0) {
				res.setSuccess(false);
				res.addMessage("Record not found..!!");
			} else {
				res.setSuccess(true);
				res.addMessage("Records Deleted Successfully");
				res.addData(list);
				res.addResult("nextListSize", nextList.size());
			}
		} catch (Exception e) {
			res.setSuccess(false);
			res.addMessage(e.getMessage());
		}
		return res;
	}
	
	
    //http://localhost:8080/User/search/0 = post
	@RequestMapping(value = "/search/{pageNo}", method = { RequestMethod.GET, RequestMethod.POST })
	public ORSResponse search(@RequestBody F form, @PathVariable int pageNo) {

		pageNo = (pageNo < 0) ? 0 : pageNo;

		T dto = (T) form.getDto();

		ORSResponse res = new ORSResponse(true);

		List<T> list = baseService.search(dto, pageNo, pageSize, userContext);

		List<T> nextList = baseService.search(dto, pageNo + 1, pageSize, userContext);

		if (list.size() == 0) {
			res.setSuccess(false);
			res.addMessage("Record not found..!!");
		} else {
			res.setSuccess(true);
			res.addData(list);
			res.addResult("nextListSize", nextList.size());
		}
		return res;
	}
	
	
	
}