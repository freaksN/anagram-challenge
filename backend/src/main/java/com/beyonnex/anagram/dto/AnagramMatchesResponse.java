package com.beyonnex.anagram.dto;

import java.util.List;

public record AnagramMatchesResponse(String inputText, List<String> matches) {
}