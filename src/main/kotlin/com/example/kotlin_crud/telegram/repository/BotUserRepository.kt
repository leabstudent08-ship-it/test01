package com.example.kotlin_crud.telegram.repository

import com.example.kotlin_crud.telegram.entity.BotUser
import org.springframework.data.jpa.repository.JpaRepository

interface BotUserRepository : JpaRepository<BotUser, Long>