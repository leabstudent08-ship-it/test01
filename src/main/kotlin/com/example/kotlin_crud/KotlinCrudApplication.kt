package com.example.kotlin_crud

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableScheduling

@SpringBootApplication
@EnableScheduling
class KotlinCrudApplication

fun main(args: Array<String>) {
	runApplication<KotlinCrudApplication>(*args)
}
