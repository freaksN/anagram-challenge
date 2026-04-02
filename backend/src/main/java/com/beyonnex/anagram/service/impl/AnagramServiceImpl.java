package com.beyonnex.anagram.service.impl;

import com.beyonnex.anagram.dto.AnagramCheckResponse;
import com.beyonnex.anagram.exception.InvalidTextException;
import com.beyonnex.anagram.service.AnagramService;
import io.micrometer.common.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
public class AnagramServiceImpl implements AnagramService {

    private final Set<String> submittedTexts = Collections.synchronizedSet(new LinkedHashSet<>());

    @Override
    public AnagramCheckResponse checkAndStore(String firstText, String secondText) {
        validateText(firstText, "firstText");
        validateText(secondText, "secondText");

        submittedTexts.add(firstText);
        submittedTexts.add(secondText);

        boolean anagram = areAnagrams(firstText, secondText);
        log.info("Feature #1 evaluated firstText='{}', secondText='{}', anagram={}", firstText, secondText, anagram);
        return new AnagramCheckResponse(firstText, secondText, anagram);
    }

    @Override
    public List<String> findAnagramsFor(String text) {
        validateText(text, "text");
        List<String> snapshot;

        synchronized (submittedTexts) {
            snapshot = new ArrayList<>(submittedTexts);
        }

        List<String> matches = snapshot.stream()
                .filter(candidate -> !candidate.equals(text))
                .filter(candidate -> areAnagrams(candidate, text))
                .collect(Collectors.toList());

        log.info("Feature #2 evaluated text='{}', matches={}", text, matches.size());
        return matches;
    }

    /**
     * Checks whether two input texts are anagrams.
     * Both values are normalized before comparison by converting to lowercase and removing all non-English letters (`a-z`).
     * @param firstText first input text to compare
     * @param secondText second input text to compare
     * @return {@code true} if normalized inputs contain the same letter frequencies; otherwise {@code false}
     */
    private boolean areAnagrams(String firstText, String secondText) {
        String normalizedFirstText = normalize(firstText);
        String normalizedSecondText = normalize(secondText);

        if (normalizedFirstText.length() != normalizedSecondText.length()) {
            return false;
        }

        int[] frequency = new int[26];

        for (int i = 0; i < normalizedFirstText.length(); i++) {
            frequency[normalizedFirstText.charAt(i) - 'a']++;
            frequency[normalizedSecondText.charAt(i) - 'a']--;
        }

        for (int count : frequency) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    /**
     * Normalizes input text for anagram comparison by converting it to lowercase and removing all characters except English letters (`a-z`).
     * @param input raw input text
     * @return normalized text, or an empty string when the input is blank
     */
    private static String normalize(String input) {
        return StringUtils.isBlank(input) ? "" : input.toLowerCase().replaceAll("[^a-z]", "");
    }

    /**
     * Validates that the provided text field is usable for anagram processing.
     * The value must be non-null, non-blank, and contain at least one English letter (`a-z`).
     *
     * @param text value to validate
     * @param fieldName field name used
     * @throws InvalidTextException if the value is null, blank, has no English letters or has leading/trailing whitespaces
     */
    private void validateText(String text, String fieldName) {
        if (StringUtils.isBlank(text)) {
            throw new InvalidTextException(fieldName + " must not be blank");
        }

        boolean hasRelevantCharacters = text.chars().anyMatch(character -> (character >= 'a' && character <= 'z') || (character >= 'A' && character <= 'Z'));

        if (!hasRelevantCharacters) {
            throw new InvalidTextException(fieldName + " must contain at least one English letter (a-z)");
        }

        if (!text.equals(text.trim())) {
            throw new InvalidTextException(text + " has a leading or trailing whitespace");
        }
    }
}