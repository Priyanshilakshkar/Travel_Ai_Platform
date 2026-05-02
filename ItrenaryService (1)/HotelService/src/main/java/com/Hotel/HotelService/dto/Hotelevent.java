package com.Hotel.HotelService.dto;

public class Hotelevent {
    private Long userId;
    private String destination;

    public Hotelevent(Long userId, String destination) {
        this.userId = userId;
        this.destination = destination;
    }
}
