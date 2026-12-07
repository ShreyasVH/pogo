package repositories;

import enums.ErrorCode;
import exceptions.DBInteractionException;

import models.FormTypeMap;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.google.inject.Inject;
import models.Region;
import modules.DatabaseExecutionContext;

import play.db.jpa.JPAApi;

public class FormTypeMapRepository
{
	private final JPAApi jpaApi;

	@Inject
	public FormTypeMapRepository
	(
		JPAApi jpaApi
	)
	{
		this.jpaApi = jpaApi;
	}

	public void save(List<FormTypeMap> list)
	{
//		if(!list.isEmpty())
//		{
//			try
//			{
//				this.db.saveAll(list);
//			}
//			catch (Exception ex)
//			{
//				String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//				throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//			}
//		}

		jpaApi.withTransaction(em -> {
			list.forEach(em::persist);
		});
	}

	public List<FormTypeMap> get(Long formId)
	{
//		List<FormTypeMap> list = new ArrayList<>();
//
//		try
//		{
//			list = this.db.find(FormTypeMap.class).where().eq("formId", formId).findList();
//		}
//		catch (Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
//
//		return list;
		return jpaApi.withTransaction(em -> {
			return em.createQuery("SELECT ftm FROM FormTypeMap ftm WHERE ftm.formId = :formId", FormTypeMap.class)
					.setParameter("formId", formId)
					.getResultList();
		});
	}
}