package repositories;

import enums.ErrorCode;
import exceptions.DBInteractionException;
import models.Form;
import models.Region;
import models.Type;

import java.util.*;

import com.google.inject.Inject;
import modules.DatabaseExecutionContext;

import java.util.concurrent.CompletionStage;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import play.db.jpa.JPAApi;
import requests.forms.FilterRequest;
import responses.FilterResponse;

public class FormRepository
{
	private final JPAApi jpaApi;

	@Inject
	public FormRepository
    (
            JPAApi jpaApi
    )
	{
		this.jpaApi = jpaApi;
	}

	public Form save(Form form)
	{
//		try
//		{
//			this.db.save(form);
//			return form;
//		}
//		catch(Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}

		return jpaApi.withTransaction(em -> {
			em.persist(form);
			return form;
		});
	}

	public Form update(Form form)
	{
		return jpaApi.withTransaction(em -> {
			em.merge(form);
			return form;
		});
	}

	public List<Form> getByPokemonId(Long pokemonId)
	{
//		List<Form> forms;
//
//		try
//		{
//			forms = this.db.find(Form.class).where().eq("pokemonId", pokemonId).orderBy("id ASC").findList();
//		}
//		catch(Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
//
//		return forms;
		return null;
	}

	public Form get(Long id)
	{
//		Form form;
//
//		try
//		{
//			form = this.db.find(Form.class).where().eq("id", id).findOne();
//		}
//		catch(Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
//
//		return form;
		return jpaApi.withTransaction(em -> {
			return em.createQuery("SELECT f FROM Form f WHERE f.id = :id", Form.class)
					.setParameter("id", id)
					.getSingleResultOrNull();
		});
	}

	public List<Form> get(List<Long> ids)
	{
//		List<Form> forms = new ArrayList<>();
//
//		try
//		{
//			forms = this.db.find(Form.class).where().in("id", ids).findList();
//		}
//		catch(Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
//
//		return forms;
		return null;
	}

	public Form getByNameAndNumber(String name, Integer number)
	{
//		Form form;
//
//		try
//		{
//			form = this.db.find(Form.class).where().eq("name", name).eq("pokemonNumber", number).findOne();
//		}
//		catch(Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
//
//		return form;
		return jpaApi.withTransaction(em -> {
			return em.createQuery("SELECT f FROM Form f WHERE f.name = :name AND f.pokemonNumber = :number", Form.class)
					.setParameter("name", name)
					.setParameter("number", number)
					.getSingleResultOrNull();
		});
	}
}