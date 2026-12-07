package repositories;

import enums.ErrorCode;
import exceptions.DBInteractionException;

import models.Pokemon;

import com.google.inject.Inject;
import models.Region;
import modules.DatabaseExecutionContext;

import play.db.jpa.JPAApi;

import java.util.ArrayList;
import java.util.List;

public class PokemonRepository
{
	private final JPAApi jpaApi;

	@Inject
	public PokemonRepository
	(
		JPAApi jpaApi
	)
	{
		this.jpaApi = jpaApi;
	}

	public Pokemon save(Pokemon pokemon)
	{
		return jpaApi.withTransaction(em -> {
			em.persist(pokemon);
			return pokemon;
		});
	}

	public Pokemon get(Long id)
	{
//		Pokemon pokemon = null;
//
//		try
//		{
//			pokemon = this.db.find(Pokemon.class).where().eq("id", id).findOne();
//		}
//		catch(Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
//
//		return pokemon;
		return null;
	}

	public Pokemon getByNumber(Integer number)
	{
//		Pokemon pokemon = null;
//
//		try
//		{
//			pokemon = this.db.find(Pokemon.class).where().eq("number", number).findOne();
//		}
//		catch(Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
//
//		return pokemon;
		return jpaApi.withTransaction(em -> {
			return em.createQuery("SELECT p FROM Pokemon p WHERE p.number = :number", Pokemon.class)
					.setParameter("number", number)
					.getSingleResultOrNull();
		});
	}

	public Pokemon getByName(String name)
	{
//		Pokemon pokemon = null;
//
//		try
//		{
//			pokemon = this.db.find(Pokemon.class).where().eq("name", name).findOne();
//		}
//		catch(Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
//
//		return pokemon;
		return null;
	}

	public List<Pokemon> getAll()
	{
//		List<Pokemon> pokemons = new ArrayList<>();
//
//		try
//		{
//			pokemons = this.db.find(Pokemon.class).orderBy("number ASC").findList();
//		}
//		catch(Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
//
//		return pokemons;
		return jpaApi.withTransaction(em -> {
			return em.createQuery("SELECT p FROM Pokemon p ORDER BY p.number", Pokemon.class)
					.getResultList();
		});
	}
}