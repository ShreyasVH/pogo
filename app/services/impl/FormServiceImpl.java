package services.impl;

import co.elastic.clients.elasticsearch._types.FieldValue;
import co.elastic.clients.elasticsearch._types.SortOptions;
import co.elastic.clients.elasticsearch._types.SortOrder;
import co.elastic.clients.elasticsearch._types.query_dsl.*;
import co.elastic.clients.elasticsearch.core.SearchRequest;
import com.google.inject.Inject;
import enums.ErrorCode;
import exceptions.BadRequestException;
import exceptions.ConflictException;
import exceptions.NotFoundException;
import models.*;
import org.springframework.util.StringUtils;
import repositories.*;
import requests.forms.CreateFormRequest;
import requests.forms.FilterRequest;
import requests.forms.UpdateRequest;
import responses.FilterResponse;
import responses.FormSnippet;
import services.ElasticService;
import services.FormService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FormServiceImpl implements FormService
{
    private final PokemonRepository pokemonRepository;
    private final FormRepository formRepository;
    private final FormTypeMapRepository formTypeMapRepository;
    private final RegionRepository regionRepository;
    private final TypeRepository typeRepository;

    private final ElasticService elasticService;


    @Inject
    public FormServiceImpl
    (
        PokemonRepository pokemonRepository,
        FormRepository formRepository,
        FormTypeMapRepository formTypeMapRepository,
        RegionRepository regionRepository,
        TypeRepository typeRepository,
        ElasticService elasticService
    )
    {
        this.pokemonRepository = pokemonRepository;
        this.formRepository = formRepository;
        this.formTypeMapRepository = formTypeMapRepository;
        this.regionRepository = regionRepository;
        this.typeRepository = typeRepository;

        this.elasticService = elasticService;
    }

    public FormSnippet formSnippet(Form form, List<Type> types)
    {
        if(null == types)
        {
            List<FormTypeMap> formTypeMaps = this.formTypeMapRepository.get(form.getId());
            types = this.typeRepository.get(formTypeMaps.stream().map(FormTypeMap::getTypeId).collect(Collectors.toList()));
        }

        FormSnippet formSnippet = new FormSnippet(form, types);

        Pokemon pokemon = this.pokemonRepository.getByNumber(form.getPokemonNumber());
        if(null == pokemon)
        {
            throw new NotFoundException("Pokemon");
        }
        formSnippet.setPokemonNumber(pokemon.getNumber());
        formSnippet.setPokemonName(pokemon.getName());
        formSnippet.setRegionId(pokemon.getRegionId());

        List<Region> allRegions = regionRepository.getAll();
        Map<Long, Region> regionMap = allRegions.stream().collect(Collectors.toMap(Region::getId, region -> region));
        formSnippet.setRegionName(regionMap.get(pokemon.getRegionId()).getName());

        return formSnippet;
    }

    @Override
    public FormSnippet add(CreateFormRequest request)
    {
        request.validate();

        Form existingForm = this.formRepository.getByNameAndNumber(request.getName(), request.getNumber());
        if(existingForm != null)
        {
            throw new ConflictException("Form");
        }

        try
        {
            Pokemon pokemon = this.pokemonRepository.getByNumber(request.getNumber());
            if(null == pokemon)
            {
                throw new NotFoundException("Pokemon");
            }

            Form form = new Form(request);
            form.setReleased(true);

            Form addedForm = this.formRepository.save(form);

            List<FormTypeMap> formTypeMaps = request.getTypes().stream().map(type -> {
                FormTypeMap formTypeMap = new FormTypeMap();
                formTypeMap.setFormId(addedForm.getId());
                formTypeMap.setTypeId(type);

                return formTypeMap;
            }).collect(Collectors.toList());

            this.formTypeMapRepository.save(formTypeMaps);

            this.elasticService.index("forms", addedForm.getId(), this.formSnippet(addedForm, null));

            return formSnippet(addedForm, null);
        }
        catch (Exception ex)
        {
            throw new BadRequestException(ErrorCode.INVALID_REQUEST.getCode(), ErrorCode.INVALID_REQUEST.getDescription());
        }
    }

    @Override
    public FormSnippet get(Long id)
    {
        return this.formSnippet(this.formRepository.get(id), null);
    }

    @Override
    public FormSnippet update(UpdateRequest request, Long id)
    {
        request.validate();

        Form existingForm = this.formRepository.get(id);
        if(null == existingForm)
        {
            throw new NotFoundException("Form");
        }

        boolean isUpdateRequired = false;
        if(null != request.getName() && !request.getName().equals(existingForm.getName()))
        {
            isUpdateRequired = true;
            existingForm.setName(request.getName());
        }

        if(null != request.getReleaseDate() && !request.getReleaseDate().equals(existingForm.getReleaseDate()))
        {
            isUpdateRequired = true;
            existingForm.setReleaseDate(request.getReleaseDate());
        }

        if(!StringUtils.isEmpty(request.getImageUrl()) && !request.getImageUrl().equals(existingForm.getImageUrl()))
        {
            isUpdateRequired = true;
            existingForm.setImageUrl(request.getImageUrl());
        }

        if (existingForm.isAlolan() != request.isAlolan()) {
            isUpdateRequired = true;
            existingForm.setAlolan(request.isAlolan());
        }

        if (existingForm.isGalarian() != request.isGalarian()) {
            isUpdateRequired = true;
            existingForm.setGalarian(request.isGalarian());
        }

        if (existingForm.isHisuian() != request.isHisuian()) {
            isUpdateRequired = true;
            existingForm.setHisuian(request.isHisuian());
        }

        if (existingForm.isFemale() != request.isFemale()) {
            isUpdateRequired = true;
            existingForm.setFemale(request.isFemale());
        }

        if (existingForm.isShiny() != request.isShiny()) {
            isUpdateRequired = true;
            existingForm.setShiny(request.isShiny());
        }

        if (existingForm.isCostumed() != request.isCostumed()) {
            isUpdateRequired = true;
            existingForm.setCostumed(request.isCostumed());
        }

        if(isUpdateRequired)
        {
            existingForm = this.formRepository.update(existingForm);
        }

        FormSnippet formSnippet = formSnippet(existingForm, null);

        if(isUpdateRequired)
        {
            this.elasticService.index("forms", id, formSnippet);
        }

        return formSnippet;
    }

    @Override
    public FilterResponse<FormSnippet> filter(FilterRequest request) {
        return this.elasticService.search(getElasticRequest(request), FormSnippet.class);
    }

    private SearchRequest getElasticRequest(FilterRequest filterRequest)
    {
//        SearchRequest request = new SearchRequest("forms");
//
//        SearchSourceBuilder builder = new SearchSourceBuilder();
//        builder.from(filterRequest.getOffset());
//        builder.size(filterRequest.getCount());
//
//        BoolQueryBuilder query = QueryBuilders.boolQuery();
//
//        for(Map.Entry<String, List<String>> entry: filterRequest.getFilters().entrySet())
//        {
//            String key = entry.getKey();
//            List<String> valueList = entry.getValue();
//            if (!valueList.isEmpty())
//            {
//                query.must(QueryBuilders.termsQuery(key, valueList));
//            }
//        }
//
//        for(Map.Entry<String, List<String>> entry: filterRequest.getAndFilters().entrySet())
//        {
//            String key = entry.getKey();
//            List<String> valueList = entry.getValue();
//            if (!valueList.isEmpty())
//            {
//                for(String value: valueList)
//                {
//                    query.must(QueryBuilders.termQuery(key, value));
//                }
//            }
//        }
//
//        for(Map.Entry<String, Boolean> entry: filterRequest.getBooleanFilters().entrySet())
//        {
//            String key = entry.getKey();
//            Boolean value = entry.getValue();
//            query.must(QueryBuilders.termQuery(key, value));
//        }
//
//        builder.query(query);
//
//        Map<String, SortOrder> sortMap = filterRequest.getSortMap();
//        for(Map.Entry<String, SortOrder> sortField: sortMap.entrySet())
//        {
//            String key = sortField.getKey();
//            SortOrder order = sortField.getValue();
//
//            String sortKey = (key + ".sort");
//            builder.sort(sortKey, order);
//        }
//
//        if(!sortMap.containsKey("pokemonNumber"))
//        {
//            builder.sort("pokemonNumber.sort", SortOrder.ASC);
//        }
//
//        request.source(builder);
//        return request;

        BoolQuery.Builder query = QueryBuilders.bool();

        for(Map.Entry<String, List<String>> entry: filterRequest.getFilters().entrySet())
        {
            String key = entry.getKey();
            List<String> valueList = entry.getValue();
            if (!valueList.isEmpty())
            {
                query.must(b -> b.terms(TermsQuery.of(t -> t
                        .field(key)
                        .terms(TermsQueryField.of(m -> m
                                        .value(
                                                valueList.stream().map(FieldValue::of).collect(Collectors.toList())
                                        )
                                )
                        )
                )));
            }
        }

        for(Map.Entry<String, List<String>> entry: filterRequest.getAndFilters().entrySet())
        {
            String key = entry.getKey();
            List<String> valueList = entry.getValue();
            if (!valueList.isEmpty())
            {
                query.must(b -> b.terms(TermsQuery.of(t -> t
                        .field(key)
                        .terms(TermsQueryField.of(m -> m
                                        .value(
                                                valueList.stream().map(FieldValue::of).collect(Collectors.toList())
                                        )
                                )
                        )
                )));
            }
        }

        for(Map.Entry<String, Boolean> entry: filterRequest.getBooleanFilters().entrySet())
        {
            String key = entry.getKey();
            Boolean value = entry.getValue();
            query.must(b -> b.term(TermQuery.of(t -> t.field(key).value(value))));
        }

        Map<String, SortOrder> sortMap = filterRequest.getSortMap();
        List<SortOptions> sortOptions = new ArrayList<>();
        for(Map.Entry<String, SortOrder> sortField: sortMap.entrySet())
        {
            String key = sortField.getKey();
            SortOrder order = sortField.getValue();

            String sortKey = (key + ".sort");
            sortOptions.add(SortOptions.of(s -> s.field(f -> f.field(sortKey).order(order))));
        }

        if(!sortMap.containsKey("pokemonNumber"))
        {
            sortOptions.add(SortOptions.of(s -> s.field(f -> f.field("pokemonNumber.sort").order(SortOrder.Asc))));
        }

        return SearchRequest.of(b -> b
                .index("forms")
                .query(query.build()._toQuery()
                )
                .from(filterRequest.getOffset())
                .size(filterRequest.getCount())
                .sort(sortOptions)
        );
    }
}
