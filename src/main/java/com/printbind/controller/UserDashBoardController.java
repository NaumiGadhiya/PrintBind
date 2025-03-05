package com.printbind.controller;

import com.printbind.model.DashBoardItem;
import com.printbind.service.UserDashBoardService;
import com.printbind.util.GlobalConstant;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dashboard")
public class UserDashBoardController extends BaseController{

    private final UserDashBoardService userDashBoardService;

    public UserDashBoardController(UserDashBoardService userDashBoardService) {
        this.userDashBoardService = userDashBoardService;
    }

    @GetMapping("/admin/{userId}")
    public ResponseEntity<?> fetchDashBoardDetails(@PathVariable Long userId) {
        List<DashBoardItem> payload = userDashBoardService.fetchDashboardData(userId);
        return ok(payload, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }
}
