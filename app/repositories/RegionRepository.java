package repositories;

import enums.ErrorCode;
import exceptions.DBInteractionException;
import jakarta.persistence.EntityManager;

import models.Region;
import java.util.List;

import com.google.inject.Inject;
import modules.DatabaseExecutionContext;

import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

import play.db.jpa.JPAApi;

public class RegionRepository
{
	private final JPAApi jpaApi;

	@Inject
	public RegionRepository
	(
		JPAApi jpaApi
	)
	{
		this.jpaApi = jpaApi;
	}

	public List<Region> getAll()
	{
		return jpaApi.withTransaction(em -> {
			return em.createQuery("SELECT r FROM Region r ORDER BY r.id", Region.class)
					.getResultList();
		});
	}

	public Region get(Long id)
	{
		return jpaApi.withTransaction(em -> {
			return em.createQuery("SELECT r FROM Region r WHERE r.id = :id", Region.class)
					.setParameter("id", id)
					.getSingleResultOrNull();
		});
	}
}