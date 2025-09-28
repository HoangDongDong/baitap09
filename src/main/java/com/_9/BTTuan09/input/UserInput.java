package com._9.BTTuan09.input;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public record UserInput(
        @JsonProperty("fullname") String fullname,
        @JsonProperty("email") String email,
        @JsonProperty("password") String password,
        @JsonProperty("phone") String phone
) {
    @JsonCreator
    public UserInput { }
}

