package authenticationSimple.domain.user.dtos;

import authenticationSimple.domain.user.UserRole;

public record RegisterDTO(String login, String password, UserRole role) {
}
