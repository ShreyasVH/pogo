package repositories;

import enums.ErrorCode;
import exceptions.DBInteractionException;
import models.Region;
import models.Type;
import java.util.List;

import com.google.inject.Inject;
import modules.DatabaseExecutionContext;

import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;
import play.db.jpa.JPAApi;

public class TypeRepository
{
	private final JPAApi jpaApi;

	@Inject
	public TypeRepository
	(
		JPAApi jpaApi
	)
	{
		this.jpaApi = jpaApi;
	}

	public List<Type> getAll()
	{
		return jpaApi.withTransaction(em -> {
			return em.createQuery("SELECT t FROM Type t ORDER BY t.id", Type.class)
					.getResultList();
		});
	}

	public List<Type> get(List<Long> ids)
	{
		return jpaApi.withTransaction(em -> {
			return em.createQuery("SELECT t FROM Type t WHERE t.id IN :ids", Type.class)
					.setParameter("ids", ids)
					.getResultList();
		});
	}
}