package com.trivuna.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String email;
    private String username;
    private String avatarUrl;
    private String name;
    private String surname1;
    private String surname2;
    private LocalDateTime createDate;
    private Integer score;
    private String roleName;
    private Long courseId;
    private String courseName;
}
