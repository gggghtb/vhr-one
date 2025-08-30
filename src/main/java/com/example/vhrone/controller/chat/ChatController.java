package com.example.vhrone.controller.chat;

import com.example.vhrone.model.Hr;
import com.example.vhrone.service.HrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// 注意：这里需要改成 @Controller，因为 @MessageMapping 通常和 @Controller 配合使用
// 但为了让 /hrs 接口也能工作，我们把 ChatController 分成两个，或者把 @RestController 和 @Controller 混合
@RestController
@RequestMapping("/chat")
public class ChatController {

    @Autowired
    HrService hrService;


    // 这是你已有的方法，用来获取好友列表
    @GetMapping("/hrs")
    public List<Hr> getAllHrs() {
        return hrService.getAllHrsExceptCurrentHr();
    }

    // 保持 ChatController 仅处理 REST 接口
}