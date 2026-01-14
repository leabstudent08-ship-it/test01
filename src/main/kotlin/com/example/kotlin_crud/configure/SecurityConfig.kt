//package com.example.kotlin_crud.configure
//
//import org.springframework.context.annotation.Bean
//import org.springframework.context.annotation.Configuration
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity
//import org.springframework.security.config.annotation.web.builders.HttpSecurity
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
//import org.springframework.security.crypto.password.PasswordEncoder
//import org.springframework.security.web.SecurityFilterChain
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter
//
//@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity(prePostEnabled = true)
//class SecurityConfig(
//    private val jwtFilter: JwtFilter
//) {
//
//    @Bean
//    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
//        http
//            .csrf { it.disable() }
//            .authorizeHttpRequests {
//                it.requestMatchers("/auth/**").permitAll()
//                it.requestMatchers("/admin/**").hasRole("ADMIN")
//                it.requestMatchers("/manager/**").hasAnyRole("MANAGER", "ADMIN")
//                it.anyRequest().authenticated()
//            }
//            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter::class.java)
//
//        return http.build()
//    }
//
//    @Bean
//    fun passwordEncoder(): PasswordEncoder =
//        BCryptPasswordEncoder()
//}
