package services;

import models.Pokemon;
import requests.UpdatePokemonRequest;
import requests.CreatePokemonRequest;
import requests.forms.FilterRequest;
import responses.FilterResponse;
import responses.PokemonSnippet;

import java.util.List;
import java.util.Map;

public interface PokemonService
{
	Pokemon create(CreatePokemonRequest request);

	Pokemon update(UpdatePokemonRequest request, Integer number);

	PokemonSnippet get(Long id);

	PokemonSnippet getByNumber(Integer number);

	List<Map<String, Object>> getAll();

	FilterResponse<Map> filter(FilterRequest request);

}