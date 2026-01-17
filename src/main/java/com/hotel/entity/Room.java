package com.hotel.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "rooms")
@Data
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String roomNumber;

    @Column(nullable = false)
    private String type; // Standard, Lux, Suite

    @Column(nullable = false)
    private BigDecimal price;

    private int capacity;

    @Column(length = 1000)
    private String description;

    private String imageUrl; // Ссылка на картинку
}