package com.Destination.DestinationService.Service;

import com.Destination.DestinationService.Document.DestinationDocument;
import com.Destination.DestinationService.Dto.DestinationSearchRequest;
import com.Destination.DestinationService.Dto.DestinationSearchResponse;
import com.Destination.DestinationService.mapper.DestinationMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DestinationSearchService {

    private ElasticsearchOperations elasticsearchOperations;

    private DestinationMapper mapper;

    public List<DestinationSearchResponse> searchDestination (DestinationSearchRequest request, Pageable pageable){
        Criteria queryCriteria = buildSearchCriteria(request);
        CriteriaQuery query = new CriteriaQuery(queryCriteria);
        query.setPageable(pageable != null ? pageable : PageRequest.of(0, 20));
        SearchHits<DestinationDocument> hits = elasticsearchOperations.search(query, DestinationDocument.class);
        List<DestinationSearchResponse> responses = hits.getSearchHits().stream()
                .map(hit->{
                    DestinationSearchResponse response = mapper.toResponse(hit.getContent());
                    response.setScore(hit.getScore());
                    return response;
                })
                .toList();

        return responses;

    }

    private Criteria buildSearchCriteria(DestinationSearchRequest request){
        Criteria criteria = new Criteria();
        if(StringUtils.hasText(request.getName())){
            criteria = criteria.and(new Criteria("name").fuzzy(request.getName()).boost(2.0f));
        }
        if(StringUtils.hasText(request.getCity())){
            criteria = criteria.and("city").is(request.getCity());
        }
        if(request.getTags()!=null && !request.getTags().isEmpty()){
            Criteria tagOrCriteria = new Criteria();
            for (String tag : request.getTags()) {
                if (StringUtils.hasText(tag)) {
                    tagOrCriteria = tagOrCriteria.or(Criteria.where("tags").is(tag));
                }
            }
            criteria = criteria.and(tagOrCriteria);
        }
        if (request.getMinBudegetPerday() != null) {
            criteria = criteria.and("minBudgetPerDay").greaterThanEqual(request.getMinBudegetPerday());
        }
        if (request.getMaxBudgetPerDay() != null) {
            criteria = criteria.and("maxBudgetPerDay").lessThanEqual(request.getMaxBudgetPerDay());
        }

        return criteria;
    }


}
