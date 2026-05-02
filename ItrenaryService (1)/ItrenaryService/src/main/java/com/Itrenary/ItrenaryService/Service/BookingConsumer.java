package com.Itrenary.ItrenaryService.Service;

import com.Itrenary.ItrenaryService.Entities.Trip;
import com.Itrenary.ItrenaryService.Repository.TripRepository;
import com.Itrenary.ItrenaryService.dto.Hotel;
import com.Itrenary.ItrenaryService.dto.Train;
import com.Itrenary.ItrenaryService.dto.Weather;
import org.apache.kafka.common.protocol.types.Field;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class BookingConsumer {
    @Autowired
    private TripForTrain tripForTrain;

    @Autowired
    private TripRepository tripRepository;

    @KafkaListener(
            topics="Train_booked",
            groupId = "itrenary_group"
    )
    public String TrainBookedConsumer(Train event){
         return tripForTrain.planTrainTrip(event);
    }

    @KafkaListener(
            topics = "Hotel_booked",
            groupId = "itrenary_group"
    )
    public String HotelBookedConsumer(Hotel event){
        return tripForTrain.planHotelTrip(event);
    }

    @KafkaListener(
            topics = "weather-alert-topi",
            groupId = "itrenary_group"
    )
    public void WeatherALertConsumer(Weather event){
        List<Trip> trips = tripRepository.findByDestinationAndDate(event.getCity(),  event.getDate());

        for(Trip trip : trips){
            LocalDate start = trip.getStarting_date();
            LocalDate end = event.getDate();

            long day = ChronoUnit.DAYS.between(start , end);
            tripForTrain.rerouteTrip(event.getCity() , 3 , event.getUserId(),day , event.getAlert());
        }
    }
}
