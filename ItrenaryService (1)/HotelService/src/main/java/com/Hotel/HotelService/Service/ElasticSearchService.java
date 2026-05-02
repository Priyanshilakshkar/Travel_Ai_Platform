package com.Hotel.HotelService.Service;

import com.Hotel.HotelService.Entities.Hotel;
import com.Hotel.HotelService.Repository.HotelRepository;
import com.Hotel.HotelService.dto.HotelSearchRequest;
import com.Hotel.HotelService.dto.HotelSearchResponse;
import com.Hotel.HotelService.model.HoltelDocument;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ElasticSearchService {
    private ElasticsearchOperations elasticsearchOperations;
    private HotelRepository hotelRepository;

    public List<HotelSearchResponse> SearchHotel(HotelSearchRequest req){
        Criteria queryCriteria = new Criteria("city").is(req.getCity());
        if(req.getName()!=null){
            queryCriteria = queryCriteria.and("name").is(req.getName());
        }
        if(req.getRating()!=null){
            queryCriteria = queryCriteria.and("rating").greaterThanEqual(req.getRating());
        }
        if(req.getMinPrice()!=null ){
            queryCriteria = queryCriteria.and("minAveragePrice").greaterThanEqual(req.getMinPrice());
        }
        if(req.getMaxPrice()!=null){
            queryCriteria = queryCriteria.and("maxAveragePrice").lessThanEqual(req.getMaxPrice());
        }
        if(req.getAmmenities()!=null && req.getAmmenities().isEmpty()){
            for(String amenity : req.getAmmenities()){
                queryCriteria = queryCriteria.and("amenities").is(amenity);
            }
        }
        CriteriaQuery query = new CriteriaQuery(queryCriteria);
        SearchHits<HoltelDocument> hits = elasticsearchOperations.search(query , HoltelDocument.class);
        return hits.stream()
                .map(this::convertToHotel)
                .collect(Collectors.toList());
    }
    private HotelSearchResponse convertToHotel(SearchHit<HoltelDocument> hit){
        HotelSearchResponse response = new HotelSearchResponse();
        Hotel hotel = hotelRepository.findById(hit.getContent().getHotelId())
                .orElseThrow(()-> new RuntimeException("Hotel not found"));

        response.setName(hotel.getName());
        response.setAmenities(hotel.getAmenities());
        response.setDescription(hotel.getDescription());
        response.setContactEmail(hotel.getContactEmail());
        response.setPhoneNo(hotel.getPhoneNo());
        response.setStar_rating(hotel.getStar_rating());
        response.setLocation(hotel.getLocation());
        response.setRelevanceScore(hit.getScore());
        return response;
    }


}
