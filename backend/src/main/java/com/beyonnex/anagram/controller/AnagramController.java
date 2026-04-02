package com.beyonnex.anagram.controller;

import com.beyonnex.anagram.dto.AnagramCheckRequest;
import com.beyonnex.anagram.dto.AnagramCheckResponse;
import com.beyonnex.anagram.dto.AnagramMatchesResponse;
import com.beyonnex.anagram.dto.ErrorResponse;
import com.beyonnex.anagram.service.AnagramService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
@RequiredArgsConstructor
@RequestMapping("/api/anagrams")
@Tag(name = "Anagram API", description = "Endpoints for anagram validation and lookup")
public class AnagramController {

    private final AnagramService anagramService;

    @PostMapping("/check")
    @Operation(summary = "Feature #1: Check anagram",
            description = "Checks if two texts are anagrams and stores both texts in memory for the current app run.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anagram check completed"),
            @ApiResponse(responseCode = "400", description = "Invalid request data",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<AnagramCheckResponse> checkAnagram(@Valid @RequestBody AnagramCheckRequest request) {
        return ResponseEntity.ok(anagramService.checkAndStore(request.firstText(), request.secondText()));
    }

    @GetMapping("/matches")
    @Operation(summary = "Feature #2: Find stored anagram matches",
            description = "Returns all previously submitted texts that are anagrams of the input text.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anagram matches fetched successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<AnagramMatchesResponse> getAnagramMatches(@RequestParam @NotBlank String text) {
        return ResponseEntity.ok(new AnagramMatchesResponse(text, anagramService.findAnagramsFor(text)));
    }
}