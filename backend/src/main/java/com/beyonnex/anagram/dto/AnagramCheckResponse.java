package com.beyonnex.anagram.dto;

public record AnagramCheckResponse(String firstText, String secondText, boolean anagram) {
}