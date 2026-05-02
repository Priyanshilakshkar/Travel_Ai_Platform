package com.Destination.DestinationService.Service;

import com.Destination.DestinationService.Dto.Destinationdto;
import com.Destination.DestinationService.Entities.Destination;
import com.Destination.DestinationService.Repository.DestinationRepsitory;
import com.Destination.DestinationService.mapper.DestinationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DestinationService {

    @Autowired
    private DestinationRepsitory destinationRepsitory;

    @Autowired
    private DestinationMapper mapper;

    public List<Destinationdto> getAllDestinations() {
        List<Destination> destinations = destinationRepsitory.findAll();
        List<Destinationdto> result = new ArrayList<>();
        for(Destination d : destinations){
            result.add(mapper.toResponse2(d));
        }

        return result;

    }

    private void addDestination(Destination d){
        destinationRepsitory.save(d);
    }

    public void updateDestination(Destination d){
        Destination destination = destinationRepsitory.findById(d.getId())
                .orElseThrow(()-> new RuntimeException("No destination found"));

        destination.setCity(d.getCity());
        destination.setDescription(d.getDescription());
        destination.setCountry(d.getCountry());
        destination.setName(d.getName());
        destination.setTags(d.getTags());
        destination.setMaxBudgetPerDay(d.getMaxBudgetPerDay());
        destination.setMinBudgetPerDay(d.getMinBudgetPerDay());

        destinationRepsitory.save(destination);
    }

    public void deleteDestination(Destination d){
        destinationRepsitory.deleteById(d.getId());
    }
}
