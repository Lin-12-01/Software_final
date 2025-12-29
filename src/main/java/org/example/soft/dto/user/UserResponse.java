package org.example.soft.dto.user;

import lombok.Getter;
import lombok.Setter;
import java.util.Set;

@Getter
@Setter
public class UserResponse {
    private Long id;
    private String email;
    private String fullName;
    private boolean blocked;
    private Set<String> roles;
}
