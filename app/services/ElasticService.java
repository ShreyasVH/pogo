package services;

import co.elastic.clients.elasticsearch.core.*;
import responses.ElasticResponse;
import responses.FilterResponse;

public interface ElasticService
{
    <T> FilterResponse<T> search(SearchRequest request, Class<T> documentClass);

    boolean index(String index, Long id, Object document);
}
