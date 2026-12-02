package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record KategorieResponse(
		int id,
		@NotBlank(message = "Die Kategorie darf nicht leer sein")
		@Size(min = 3 , max = 50,message = "Die Kategorie muss zwischen 3 und 50 Zeichen lang sein")
		String name
		) {}