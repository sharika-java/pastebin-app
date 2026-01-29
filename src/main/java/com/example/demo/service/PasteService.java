package com.example.demo.service;

import com.example.demo.entity.Paste;
import com.example.demo.exception.PasteNotFoundException;
import com.example.demo.repository.PasteRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class PasteService {
    private final PasteRepository repository;

    public PasteService(PasteRepository repository) {
        this.repository = repository;
    }
    public Paste create(String content, Integer ttl, Integer maxViews) {
        Paste paste = new Paste();
        paste.setContent(content);
        paste.setViews(0);
        paste.setMaxViews(maxViews);

        if (ttl != null) {
            paste.setExpiresAt(Instant.now().plusSeconds(ttl));
        }

        return repository.save(paste);
    }

    public Paste get(String id, Instant now) {
        Paste paste = repository.findById(id)
                .orElseThrow(PasteNotFoundException::new);

        if (paste.getExpiresAt() != null && now.isAfter(paste.getExpiresAt())) {
            throw new PasteNotFoundException();
        }

        if (paste.getMaxViews() != null &&
                paste.getViews() >= paste.getMaxViews()) {
            throw new PasteNotFoundException();
        }

        paste.setViews(paste.getViews() + 1);
        repository.save(paste);

        return paste;
    }
}
