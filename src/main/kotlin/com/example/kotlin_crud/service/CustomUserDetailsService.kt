//package com.example.kotlin_crud.service
//
//import com.example.kotlin_crud.repository.UserRepository
//import org.springframework.security.core.userdetails.UserDetails
//import org.springframework.security.core.userdetails.UserDetailsService
//import org.springframework.security.core.userdetails.UsernameNotFoundException
//import org.springframework.stereotype.Service
//
//@Service
//class CustomUserDetailsService(
//    private val userRepo: UserRepository
//) : UserDetailsService {
//
//    override fun loadUserByUsername(username: String): UserDetails {
//        val user = userRepo.findByUsername(username)
//            ?: throw UsernameNotFoundException("User not found")
//
//        return org.springframework.security.core.userdetails.User
//            .withUsername(user.username)
//            .password(user.password)
//            .roles(user.role.name)   // creates authorities internally
//            .build()
//    }
//}
//
