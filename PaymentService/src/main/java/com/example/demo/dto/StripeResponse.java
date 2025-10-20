package com.example.demo.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor //Automatically constructor generate karta hai jisme sabhi fields arguments ke form mein hote hain.
@NoArgsConstructor  //Ek default (no-argument) constructor generate karta hai.
@Builder    //Class ke liye Builder Pattern implement karta hai — jisse object banana easy aur readable hota hai.
public class StripeResponse {
    private String status;
    private String message;
    private String sessionId;
    private String sessionUrl;
}
