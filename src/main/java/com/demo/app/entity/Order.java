package com.demo.app.entity;
import jakarta.persistence.*;
@Entity @Table(name="orders") public class Order { @Id @GeneratedValue private Long id; private Long userId; private String status; }