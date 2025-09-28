package com._9.BTTuan09.input;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public record ProductInput(
        @JsonProperty("title") String title,
        @JsonProperty("quantity") Integer quantity,
        @JsonProperty("description") String description,
        @JsonProperty("price") Double price,
        @JsonProperty("categoryId") Long categoryId
) {
    @JsonCreator
    public ProductInput {}
}

