package org.example.soft.dto.user;

import lombok.Getter;
import lombok.Setter;
import java.util.Set;

@Getter
@Setter
public class UserCreateRequest {
    private String email;
    private String password;
    private String fullName;
    private Set<String> roles;
}
