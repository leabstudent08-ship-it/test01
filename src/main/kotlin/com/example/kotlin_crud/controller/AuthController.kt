//package com.example.kotlin_crud.controller
//
//import com.example.kotlin_crud.configure.JwtUtil
//import com.example.kotlin_crud.model.request.LoginRequest
//import com.example.kotlin_crud.model.response.LoginResponse
//import com.example.kotlin_crud.repository.UserRepository
//import org.springframework.security.crypto.password.PasswordEncoder
//import org.springframework.web.bind.annotation.PostMapping
//import org.springframework.web.bind.annotation.RequestBody
//import org.springframework.web.bind.annotation.RequestMapping
//import org.springframework.web.bind.annotation.RestController
//
//@RestController
//@RequestMapping("/auth")
//class AuthController(
//    private val userRepo: UserRepository,
//    private val passwordEncoder: PasswordEncoder,
//    private val jwtUtil: JwtUtil
//) {
//
//    @PostMapping("/login")
//    fun login(@RequestBody req: LoginRequest): LoginResponse {
//        val user = userRepo.findByUsername(req.username)
//            ?: throw RuntimeException("Invalid credentials")
//
//        if (!passwordEncoder.matches(req.password, user.password)) {
//            throw RuntimeException("Invalid credentials")
//        }
//
//        val token = jwtUtil.generateToken(user.username, user.role.name)
//        return LoginResponse(token)
//    }
//}
//
