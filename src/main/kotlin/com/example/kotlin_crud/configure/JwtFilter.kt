//package com.example.kotlin_crud.configure
//
//import com.example.kotlin_crud.service.CustomUserDetailsService
//import jakarta.servlet.FilterChain
//import jakarta.servlet.http.HttpServletRequest
//import jakarta.servlet.http.HttpServletResponse
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
//import org.springframework.security.core.context.SecurityContextHolder
//import org.springframework.security.core.userdetails.UserDetails
//import org.springframework.stereotype.Component
//import org.springframework.web.filter.OncePerRequestFilter
//
//@Component
//class JwtFilter(
//    private val jwtUtil: JwtUtil,
//    private val userDetailsService: CustomUserDetailsService
//) : OncePerRequestFilter() {
//
//    override fun doFilterInternal(
//        request: HttpServletRequest,
//        response: HttpServletResponse,
//        filterChain: FilterChain
//    ) {
//
//        val authHeader = request.getHeader("Authorization")
//
//        if (authHeader != null && authHeader.startsWith("Bearer ")) {
//            val token = authHeader.substring(7)
//            val username = jwtUtil.extractUsername(token)
//
//            val userDetails: UserDetails =
//                userDetailsService.loadUserByUsername(username)
//
//            val authentication = UsernamePasswordAuthenticationToken(
//                userDetails,
//                null,
//                userDetails.authorities   // ✅ FIXED
//            )
//
//            SecurityContextHolder.getContext().authentication = authentication
//        }
//
//        filterChain.doFilter(request, response)
//    }
//}
//
