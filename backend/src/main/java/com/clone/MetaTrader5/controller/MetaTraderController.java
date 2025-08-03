package com.clone.MetaTrader5.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clone.MetaTrader5.DTO.LoginDTO;
import com.clone.MetaTrader5.DTO.OrderDTO;
import com.clone.MetaTrader5.DTO.UserDTO;
import com.clone.MetaTrader5.service.MetaTraderService;

@RestController
@RequestMapping
public class MetaTraderController {
    @Autowired
    private MetaTraderService service;
    

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserDTO request){
        return service.registerUser(request);
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO request){
        //System.out.println(request.getPassword());
        return service.login(request);

    }

    @PostMapping("/order")
    public ResponseEntity<?> placeOrder(@RequestBody OrderDTO orderDTO,@RequestHeader
                                                    ("Authorization") String authhHeader
                                        ){
        return service.placeOrder(orderDTO,authhHeader);
    }

    @GetMapping("/order")
    public ResponseEntity<?> displayOrder(@RequestHeader("Authorization") String authHeader){
        System.out.println("daad"+authHeader);
        //System.out.println(principal.getName());
        //return service.displayOrder(principal);
        return null;
    }
}
