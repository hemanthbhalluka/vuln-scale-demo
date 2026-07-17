package com.demo.app.entity;
import jakarta.persistence.*;
@Entity @Table(name="invoices") public class Invoice { @Id @GeneratedValue private Long id; private double amount; }