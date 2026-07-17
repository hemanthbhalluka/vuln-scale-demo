package com.demo.app.entity;
import jakarta.persistence.*;
@Entity @Table(name="users") public class User { @Id @GeneratedValue private Long id; private String username; private String password; }