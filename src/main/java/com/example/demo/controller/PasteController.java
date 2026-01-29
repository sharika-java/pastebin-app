package com.example.demo.controller;

import com.example.demo.dto.CreatePasteRequest;
import com.example.demo.dto.CreatePasteResponse;
import com.example.demo.entity.Paste;
import com.example.demo.service.PasteService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/pastes")
public class PasteController {
    private final PasteService service;

    public PasteController(PasteService service) {
        this.service = service;
    }
    @PostMapping
    public CreatePasteResponse create(
            @Valid @RequestBody CreatePasteRequest req,
            HttpServletRequest request
    ) {
        Paste paste = service.create(
                req.getContent(),
                req.getTtl_seconds(),
                req.getMax_views()
        );

        String baseUrl = request.getRequestURL().toString()
                .replace("/api/pastes", "");

        return new CreatePasteResponse(
                paste.getId(),
                baseUrl + "/p/" + paste.getId()
        );
    }

    @GetMapping("/{id}")
    public Map<String, Object> get(
            @PathVariable String id,
            @RequestHeader(value = "x-test-now-ms", required = false) Long testNow
    ) {
        Instant now = (testNow != null)
                ? Instant.ofEpochMilli(testNow)
                : Instant.now();

        Paste paste = service.get(id, now);

        return Map.of(
                "content", paste.getContent(),
                "remaining_views", paste.getMaxViews() == null
                        ? null
                        : paste.getMaxViews() - paste.getViews(),
                "expires_at", paste.getExpiresAt()
        );
    }
}
