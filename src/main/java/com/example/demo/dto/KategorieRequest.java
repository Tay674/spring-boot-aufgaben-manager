package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record KategorieRequest(@NotBlank(message = "Der Kategoriename darf nicht leer sein") @Size(min = 2, max = 30, message = "Der Name muss zwischen 2 und 30 Zeichen lang sein") String name) {}