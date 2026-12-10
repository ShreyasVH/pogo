package repositories;

import enums.ErrorCode;
import exceptions.DBInteractionException;

import models.Pokemon;

import com.google.inject.Inject;
import models.Region;
import modules.DatabaseExecutionContext;

import play.db.jpa.JPAApi;
import requests.forms.FilterRequest;
import responses.FilterResponse;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

	public List<Map<String, Object>> getAll()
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
			return em.createQuery("SELECT p.number, p.name, r.name, f.imageUrl, GROUP_CONCAT(t.name), p.candiesToEvolve FROM Pokemon p INNER JOIN Region r ON r.id = p.regionId INNER JOIN Form f on f.pokemonNumber = p.number AND f.name = 'Standard' INNER JOIN FormTypeMap ftm ON ftm.formId = f.id INNER JOIN Type t ON t.id = ftm.typeId GROUP BY p.number, p.name, r.name, p.candiesToEvolve ORDER BY p.number", Object[].class)
					.getResultList().stream().map(r -> Map.of(
							"number", r[0],
							"name", r[1],
							"region", r[2],
							"imageUrl", ((r[3] == null) ? "" : r[3]),
							"types", String.valueOf(r[4]).split(","),
							"candiesToEvolve", r[5]
					)).toList();
		});
	}

	public FilterResponse<Map> filter(FilterRequest filterRequest)
	{
		String query = "SELECT p.number, p.name, f.image_url FROM pokemons p INNER JOIN forms f ON f.pokemon_number = p.number AND f.name = 'Standard'";

		List<String> whereQueryParts = new ArrayList<>();
		if (filterRequest.getFilters().containsKey("regionId") && !filterRequest.getFilters().get("regionId").isEmpty()) {
			whereQueryParts.add("p.region_id IN (" + String.join(", ", filterRequest.getFilters().get("regionId")) + ")");
		}

		if (filterRequest.getFilters().containsKey("typeId") && !filterRequest.getFilters().get("typeId").isEmpty()) {
			query += " INNER JOIN form_type_map ftm ON ftm.form_id = f.id";
			whereQueryParts.add("ftm.type_id IN (" + String.join(", ", filterRequest.getFilters().get("typeId")) + ")");
		}

		if (!whereQueryParts.isEmpty()) {
			query += " where " + String.join(" and ", whereQueryParts);
		}

		query += " GROUP BY p.name, p.number";

		if (filterRequest.getFilters().containsKey("typeId") && !filterRequest.getFilters().get("typeId").isEmpty()) {
			query += " HAVING COUNT(DISTINCT ftm.type_id) = " + filterRequest.getFilters().get("typeId").size();
		}

		String countQuery = "SELECT count(*) FROM (" + query + ") as total";

		int limit = filterRequest.getCount();

		query += " ORDER BY p.number ASC";
		query += " LIMIT " + limit + " OFFSET " + filterRequest.getOffset();

		String finalQuery = query;
		List<Map> mons = jpaApi.withTransaction(em -> {
			List<Object[]> results = em.createNativeQuery(finalQuery).getResultList();

			return results.stream().map(row -> {
				Map mon = new HashMap();

				mon.put("number", row[0]);
				mon.put("name", row[1]);
				mon.put("imageUrl", row[2]);

				return mon;
			}).toList();
		});

		long totalCount = (Long) jpaApi.withTransaction(em -> {
			return em.createNativeQuery(countQuery, Long.class).getSingleResult();
		});

		FilterResponse<Map> elasticResponse = new FilterResponse<>();
		elasticResponse.setList(mons);
		elasticResponse.setTotalCount(totalCount);


		return elasticResponse;
	}
}