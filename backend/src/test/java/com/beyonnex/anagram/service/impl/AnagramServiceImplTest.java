package com.beyonnex.anagram.service.impl;

import com.beyonnex.anagram.dto.AnagramCheckResponse;
import com.beyonnex.anagram.exception.InvalidTextException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AnagramServiceImplTest {

    private AnagramServiceImpl anagramServiceImpl;

    @BeforeEach
    void setUp() {
        anagramServiceImpl = new AnagramServiceImpl();
    }

    @Test
    void checkAndStoreShouldDetectAnagramsUsingWikiStyleTextNormalization() {
        AnagramCheckResponse response = anagramServiceImpl.checkAndStore("Dormitory", "Dirty room!!");

        assertThat(response.anagram()).isTrue();
    }

    @Test
    void findAnagramsForShouldReturnMatchesFromPreviouslySubmittedTexts() {
        anagramServiceImpl.checkAndStore("listen", "silent");
        anagramServiceImpl.checkAndStore("listen", "banana");
        anagramServiceImpl.checkAndStore("listen", "enlist");

        assertThat(anagramServiceImpl.findAnagramsFor("listen")).containsExactly("silent", "enlist");
        assertThat(anagramServiceImpl.findAnagramsFor("silent")).containsExactly("listen", "enlist");
        assertThat(anagramServiceImpl.findAnagramsFor("banana")).isEmpty();
    }

    @Test
    void findAnagramsForShouldReturnEmptyListWhenNoMatchesExist() {
        anagramServiceImpl.checkAndStore("note", "tone");
        anagramServiceImpl.checkAndStore("listen", "silent");

        List<String> matches = anagramServiceImpl.findAnagramsFor("stone");
        assertThat(matches).isEmpty();
    }

    @Test
    void shouldRejectBlankInput() {
        assertThatThrownBy(() -> anagramServiceImpl.checkAndStore("", "abc"))
                .isInstanceOf(InvalidTextException.class)
                .hasMessageContaining("firstText must not be blank");
    }

    @Test
    void shouldRejectTrailingOrLeadingWhitespaceInput() {
        assertThatThrownBy(() -> anagramServiceImpl.checkAndStore(" cba", "abc"))
                .isInstanceOf(InvalidTextException.class)
                .hasMessageContaining("has a leading or trailing whitespace");
    }
}