package com.beyonnex.anagram.service;

import com.beyonnex.anagram.dto.AnagramCheckResponse;

import java.util.List;

public interface AnagramService {

    AnagramCheckResponse checkAndStore(String firstText, String secondText);

    List<String> findAnagramsFor(String text);
}
