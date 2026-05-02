package com.Hotel.HotelService.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ConfirmBookingRequest {
    @NotNull
    private UUID bookingId;

    @NotBlank
    private String paymentMethod; // RAZORPAY, STRIPE

    @NotBlank
    private String paymentToken;
}
