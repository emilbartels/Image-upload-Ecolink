package com.ecolink.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "images")
public class Image {

    @Id
    private String id;

    private ObjectId imageUrl;

    @NotBlank(message = "altText is required")
    @Field("alt_text")
    @JsonProperty("alt_text")
    private String altText;

    @NotBlank(message = "title is required")
    private String title;

    private String description;
    private String caption;

    @Valid
    private Resolutions resolutions;

    private Instant uploadedAt;

    @LastModifiedDate
    private Instant updatedAt;

    private String createdBy;

    @Builder.Default
    private boolean isPublished = false;

    @Valid
    private ImageMetadata metadata;

    @CreatedDate
    private Instant createdAt;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Resolutions {
        private ObjectId thumbnail;
        private ObjectId medium;
        private ObjectId large;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ImageMetadata {
        private Long fileSize;
        private String format;

        @Valid
        private Dimensions dimensions;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Dimensions {
        private Integer width;
        private Integer height;
    }
}
