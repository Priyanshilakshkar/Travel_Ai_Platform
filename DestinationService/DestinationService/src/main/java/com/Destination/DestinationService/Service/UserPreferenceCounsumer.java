package com.Destination.DestinationService.Service;

import com.Destination.DestinationService.Entities.Userpreference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserPreferenceCounsumer {

    @Autowired
    private PreferenceService preferenceService;

    @KafkaListener(
            topics = "user_prefrences",
            groupId = "detination_group"
    )
    public void preferenceCounsumer(Userpreference userpreference){
        preferenceService.preferencedb(userpreference);
    }

}
