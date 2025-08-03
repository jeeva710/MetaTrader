package com.clone.MetaTrader5.controller;

import com.clone.MetaTrader5.DTO.LoginDTO;
import com.clone.MetaTrader5.DTO.OrderDTO;
import com.clone.MetaTrader5.DTO.UserDTO;
import com.clone.MetaTrader5.model.Demo;
import com.clone.MetaTrader5.service.MetaTraderService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping
public class MetaTraderController {
    @Autowired
    private MetaTraderService service;
    @GetMapping("/orders")
    public String orders(){
        return "This is the order page";
    }

    @PostMapping("/name")
    public String name(@RequestBody Demo demo){
        return demo.getName();
    }

    @GetMapping("/csrf-token")
    public CsrfToken getToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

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
