package com.tecsup.lms.user.infrastructure.web.mapper;


import com.tecsup.lms.user.domain.model.User;
import com.tecsup.lms.user.infrastructure.web.dto.CreateUserRequest;
import com.tecsup.lms.user.infrastructure.web.dto.UpdateUserRequest;
import com.tecsup.lms.user.infrastructure.web.dto.UserResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserDtoMapper {
    
    User toDomain(CreateUserRequest request);
        
    User toDomain(UpdateUserRequest request);
        
    UserResponse toResponse(User user);
        
    List<UserResponse> toResponseList(List<User> users);
}
