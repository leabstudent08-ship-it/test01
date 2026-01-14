//package com.example.kotlin_crud.model.entity
//
//import jakarta.persistence.Column
//import jakarta.persistence.Entity
//import jakarta.persistence.EnumType
//import jakarta.persistence.Enumerated
//import jakarta.persistence.GeneratedValue
//import jakarta.persistence.GenerationType
//import jakarta.persistence.Id
//import jakarta.persistence.Table
//
//@Entity
//@Table(name = "users")
//class UserEntity(
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    var id: Long? = null,
//
//    @Column(unique = true)
//    var username: String,
//
//    var password: String,
//
//    @Enumerated(EnumType.STRING)
//    var role: Role
//)
