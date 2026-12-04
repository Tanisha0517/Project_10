package com.rays.common;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BaseServiceImpl<T extends BaseDTO, D extends BaseDAOInt<T>> implements BaseServiceInt<T> {

	@Autowired
	private D dao;

	@Override
	public long add(T dto, UserContext userContext) {

		return dao.add(dto, userContext);
	}

	@Override
	public void update(T dto, UserContext userContext) {

		T oldDto = dao.findByPK(dto.getId(), userContext);

		if (oldDto != null) {
			dto.setCreatedBy(oldDto.getCreatedBy());
			dto.setCreatedDatetime(oldDto.getCreatedDatetime());
		}

		dao.update(dto, userContext);

	}

	@Override
	public long save(T dto, UserContext userContext) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public T delete(long id, UserContext userContext) {
		T dto = dao.findByPK(id, userContext);
		dao.delete(dto, userContext);
		return dto;
	}

	@Override
	public T findById(long id, UserContext userContext) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public T findByUniqueKey(String attribute, String val, UserContext userContext) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override

	public List<T> search(T dto, int pageNo, int pageSize, UserContext userContext) {

		return dao.search(dto, pageNo, pageSize, userContext);
	}

	@Override
	public List<T> search(T dto, UserContext userContext) {

		return dao.search(dto, userContext);
	}
}
