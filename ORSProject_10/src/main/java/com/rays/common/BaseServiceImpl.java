package com.rays.common;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;


@Transactional
public class BaseServiceImpl<T extends BaseDTO, D extends BaseDAOInt<T>> implements BaseServiceInt<T> {

	@Autowired
	protected D baseDao;

	@Override
	public long add(T dto, UserContext userContext) {

		return baseDao.add(dto, userContext);
	}

	@Override
	public void update(T dto, UserContext userContext) {

		T oldDto = baseDao.findByPK(dto.getId(), userContext);

		if (oldDto != null) {
			dto.setCreatedBy(oldDto.getCreatedBy());
			dto.setCreatedDatetime(oldDto.getCreatedDatetime());
		}

		baseDao.update(dto, userContext);

	}

	@Override
	public long save(T dto, UserContext userContext) {
		return 0;
	}

	@Override
	public T delete(long id, UserContext userContext) {
		T dto = baseDao.findByPK(id, userContext);
		baseDao.delete(dto, userContext);
		return dto;
	}

	@Override
	public T findById(long id, UserContext userContext) {

	    return baseDao.findByPK(id, userContext);
	}

	@Override
	public T findByUniqueKey(String attribute, String val, UserContext userContext) {

	    return baseDao.findByUniqueKey(attribute, val, userContext);
	}

	@Override

	public List<T> search(T dto, int pageNo, int pageSize, UserContext userContext) {

		return baseDao.search(dto, pageNo, pageSize, userContext);
	}

	@Override
	public List<T> search(T dto, UserContext userContext) {

		return baseDao.search(dto, userContext);
	}
}
