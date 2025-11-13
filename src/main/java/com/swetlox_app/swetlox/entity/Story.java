package com.swetlox_app.swetlox.entity;

import com.swetlox_app.swetlox.allenum.MediaType;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "story")
@Data
@Builder
public class Story {
    @Id
    private String id;
    private String userId;
    private String mediaURL;
    private MediaType mediaType;
    private double duration;
    @CreatedDate
    private LocalDateTime timeStamp;
}

