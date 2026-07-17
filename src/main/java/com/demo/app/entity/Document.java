package com.demo.app.entity;
import jakarta.persistence.*;
@Entity @Table(name="docs") public class Document { @Id @GeneratedValue private Long id; private String filepath; }