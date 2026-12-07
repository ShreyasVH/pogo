package repositories;

import enums.ErrorCode;
import exceptions.DBInteractionException;
import models.PokemonCandyMap;

import com.google.inject.Inject;
import modules.DatabaseExecutionContext;

import play.db.jpa.JPAApi;

public class PokemonCandyMapRepository
{
	private final JPAApi jpaApi;

	@Inject
	public PokemonCandyMapRepository
	(
		JPAApi jpaApi
	)
	{
		this.jpaApi = jpaApi;
	}

	public void save(PokemonCandyMap candyMap)
	{
//		try
//		{
//			this.db.save(candyMap);
//		}
//		catch (Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
	}

	public PokemonCandyMap getByNumber(Integer number)
	{
//		PokemonCandyMap pokemonCandyMap = null;
//
//		try
//		{
//			pokemonCandyMap = this.db.find(PokemonCandyMap.class).where().eq("pokemonNumber", number).findOne();
//		}
//		catch (Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
//
//		return pokemonCandyMap;
		return null;
	}

}