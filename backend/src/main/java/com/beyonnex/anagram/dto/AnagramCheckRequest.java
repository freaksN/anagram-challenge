package com.beyonnex.anagram.dto;

import jakarta.validation.constraints.NotBlank;

public record AnagramCheckRequest(@NotBlank(message = "firstText must not be blank") String firstText,
                                  @NotBlank(message = "secondText must not be blank") String secondText) {
}