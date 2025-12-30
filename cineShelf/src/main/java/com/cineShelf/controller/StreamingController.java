package com.cineShelf.controller;

import com.cineShelf.controller.request.StreamingRequest;
import com.cineShelf.controller.response.StreamingResponse;
import com.cineShelf.entity.Streaming;
import com.cineShelf.mapper.StreamingMapper;
import com.cineShelf.service.StreamingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cineShelf/streaming")
@RequiredArgsConstructor
public class StreamingController {

    private final StreamingService streamingService;

    @GetMapping()
    public ResponseEntity<List<StreamingResponse>> getAllStreaming() {
        return ResponseEntity.ok(
                streamingService.findAll()
                        .stream()
                        .map(StreamingMapper::toStreamingResponse)
                        .toList()
        );
    }

    @PostMapping()
    public ResponseEntity<StreamingResponse> saveStreaming(@RequestBody StreamingRequest request) {
        Streaming newStreaming = StreamingMapper.toStreaming(request);
        Streaming savedStreaming = streamingService.saveStreaming(newStreaming);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        StreamingMapper.toStreamingResponse(savedStreaming)
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<StreamingResponse> getByStreamingId(@PathVariable("id") Long id) {
        return streamingService.getByStreamingId(id)
                .map(streaming -> ResponseEntity.ok()
                        .body(StreamingMapper.toStreamingResponse(streaming)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<StreamingResponse> deleteByStreamingId(@PathVariable("id") Long id) {
        streamingService.deleteByStreamingId(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
