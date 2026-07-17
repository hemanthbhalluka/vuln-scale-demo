package com.demo.app.entity;
import jakarta.persistence.*;
@Entity @Table(name="products") public class Product { @Id @GeneratedValue private Long id; private String name; private double price; }