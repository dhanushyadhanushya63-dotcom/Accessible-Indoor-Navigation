package com.naviable.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Streams Tamil or English TTS audio for browsers without local ta-IN speech voices.
 */
@RestController
@RequestMapping("/api/tts")
public class TtsController {

    private final RestClient restClient = RestClient.create();

    @GetMapping(produces = "audio/mpeg")
    public ResponseEntity<byte[]> synthesizeSpeech(
            @RequestParam String text,
            @RequestParam(defaultValue = "ta") String lang) {
        String trimmed = text == null ? "" : text.trim();
        if (trimmed.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        String clipped = trimmed.length() > 200 ? trimmed.substring(0, 200) : trimmed;
        String safeLang = "en".equalsIgnoreCase(lang) ? "en" : "ta";

        String url = "https://translate.google.com/translate_tts?ie=UTF-8&tl="
                + safeLang + "&client=tw-ob&q="
                + URLEncoder.encode(clipped, StandardCharsets.UTF_8);

        byte[] audioBytes = restClient.get()
                .uri(URI.create(url))
                .header("User-Agent", "Mozilla/5.0")
                .retrieve()
                .body(byte[].class);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("audio/mpeg"));
        headers.setCacheControl(CacheControl.noCache());
        return new ResponseEntity<>(audioBytes, headers, HttpStatus.OK);
    }
}
