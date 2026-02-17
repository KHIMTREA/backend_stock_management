//package com.testing.demo.mapper;
//import com.testing.demo.domain.User;
//import com.testing.demo.feature.user.dto.UserRequest;
//import com.testing.demo.feature.user.dto.UserRequestUpdate;
//import com.testing.demo.feature.user.dto.UserResponse;
//import org.mapstruct.BeanMapping;
//import org.mapstruct.Mapper;
//import org.mapstruct.MappingTarget;
//import org.mapstruct.NullValuePropertyMappingStrategy;
//
//
//@Mapper(componentModel = "spring")
//public interface UserMapper {
//    User fromUserRequest(UserRequest userRequest);
//    UserResponse toStockResponse(User user);
//    @BeanMapping(nullValuePropertyMappingStrategy= NullValuePropertyMappingStrategy.IGNORE)
//    void updateUserRequest(@MappingTarget User user, UserRequestUpdate userRequestUpdate);
//}
