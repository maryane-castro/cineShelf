package com.cineShelf.mapper;

import com.cineShelf.controller.request.StreamingRequest;
import com.cineShelf.controller.response.StreamingResponse;
import com.cineShelf.entity.Streaming;

public class StreamingMapper {

    public static Streaming toStreaming(StreamingRequest streamingRequest) {
        return Streaming
                .builder()
                .name(streamingRequest.name())
                .build();
    }

    public static StreamingResponse toStreamingResponse(Streaming streaming) {
        return StreamingResponse
                .builder()
                .id(streaming.getId())
                .name(streaming.getName())
                .build();
    }
}
