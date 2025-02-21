//package com.printbind.controller;
//
//import com.printbind.model.UserInfo;
//import com.printbind.service.UserInfoService;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Mockito;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.util.ArrayList;
//
//@SpringBootTest
//public class TestControllerTest {
//
//    @Mock
//    private final TestController testController;
//
//    @InjectMocks
//    private final UserInfoService userService;
//
//    public TestControllerTest(TestController testController, UserInfoService userService) {
//        this.testController = testController;
//        this.userService = userService;
//    }
//
//    @Test
//    void testApi(){
//        ArrayList userList = new ArrayList();
//        UserInfo userInfo = UserInfo.builder()
//                .id(1L)
//                .lastName("abc")
//                .build();
//        userList.add(userInfo);
//        Mockito.when(userService.getAll()).thenReturn(userList);
//    }
//}
