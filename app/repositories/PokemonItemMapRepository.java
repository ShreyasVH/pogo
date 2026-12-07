package repositories;

import enums.ErrorCode;
import exceptions.DBInteractionException;
import models.PokemonItemMap;

import java.util.ArrayList;
import java.util.List;

import com.google.inject.Inject;
import modules.DatabaseExecutionContext;

import play.db.jpa.JPAApi;

public class PokemonItemMapRepository
{
	private final JPAApi jpaApi;

	@Inject
	public PokemonItemMapRepository
	(
		JPAApi jpaApi
	)
	{
		this.jpaApi = jpaApi;
	}

	public void save(List<PokemonItemMap> list)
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
	}

	public List<PokemonItemMap> get(Long pokemonId)
	{
//		List<PokemonItemMap> list = new ArrayList<>();
//
//		try
//		{
//			list = this.db.find(PokemonItemMap.class).where().eq("pokemonId", pokemonId).findList();
//		}
//		catch (Exception ex)
//		{
//			String message = ErrorCode.DB_INTERACTION_FAILED.getDescription() + ". Exception: " + ex;
//			throw new DBInteractionException(ErrorCode.DB_INTERACTION_FAILED.getCode(), message);
//		}
//
//		return list;
		return null;
	}
}