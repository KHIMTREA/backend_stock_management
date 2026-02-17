//package com.testing.demo.feature.user;
//
//import com.testing.demo.feature.stock.dto.StockRequest;
//import com.testing.demo.feature.stock.dto.StockRequestUpdate;
//import com.testing.demo.feature.stock.dto.StockResponse;
//import com.testing.demo.feature.user.dto.UserRequest;
//import com.testing.demo.feature.user.dto.UserRequestUpdate;
//import com.testing.demo.feature.user.dto.UserResponse;
//import org.springframework.data.domain.Page;
//
//public interface UserService {
//    void createUser(UserRequest userRequest);
//    Page<UserResponse> getAllUsers(int pageNumber, int pageSize);
//    UserResponse getUserByUuid(String uuid);
//    UserResponse updateByUserUuid(String uuid, UserRequestUpdate userRequestUpdate);
//    void deleteByUserUuid (String uuid);
//}
