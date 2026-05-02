package com.Destination.DestinationService.Controller;

import com.Destination.DestinationService.Dto.DestinationSearchRequest;
import com.Destination.DestinationService.Dto.DestinationSearchResponse;
import com.Destination.DestinationService.Dto.Destinationdto;
import com.Destination.DestinationService.Dto.GeminiRecommendation;
import com.Destination.DestinationService.Entities.Destination;
import com.Destination.DestinationService.Service.AiSuggestions;
import com.Destination.DestinationService.Service.DestinationSearchService;
import com.Destination.DestinationService.Service.DestinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/destination")
public class DestinationController {
     @Autowired
     private DestinationSearchService searchService;

     @Autowired
     private AiSuggestions aiSuggestions;

     @Autowired
     private DestinationService destinationService;

     @GetMapping("/search")
     public ResponseEntity<List<DestinationSearchResponse>> DestinationSearch(@RequestBody DestinationSearchRequest request ,
                                                                              @RequestParam(defaultValue = "0") int page,
                                                                              @RequestParam(defaultValue = "20") int size){
         Pageable pages = PageRequest.of(page , size);
         return ResponseEntity.ok(searchService.searchDestination(request , pages));
     }

     @GetMapping("/aisuggestion")
     public ResponseEntity<GeminiRecommendation> geminiRecommendation( @RequestParam Long userId){
         return ResponseEntity.ok(aiSuggestions.getAisuggestions(userId));
     }

     @GetMapping()
    public ResponseEntity<List<Destinationdto>> getAllDestination(){
         return ResponseEntity.ok(destinationService.getAllDestinations());
     }




}
