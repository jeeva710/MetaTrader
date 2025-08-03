package com.clone.MetaTrader5.service;

import com.clone.MetaTrader5.DTO.LoginDTO;
import com.clone.MetaTrader5.DTO.OrderDTO;
import com.clone.MetaTrader5.DTO.UserDTO;
import com.clone.MetaTrader5.model.Order;
import com.clone.MetaTrader5.model.User;
import com.clone.MetaTrader5.repository.OrderRepository;
import com.clone.MetaTrader5.repository.Userepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.security.Principal;

import java.time.LocalDateTime;

@Service

public class MetaTraderService {
    @Autowired
    private Userepository userepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private JWTService jwtService;
    public MetaTraderService(Userepository userrepository){
        this.userepository=userrepository;
    }
    public ResponseEntity<?> registerUser(UserDTO request){
        if(userepository.existsByEmail(request.getEmail())){
            return new ResponseEntity<>(Map.of("message","Email already Exists"),HttpStatus.CONFLICT);
            //throw new RuntimeException("Email already Exists");
        }
        if(userepository.existsByUserName(request.getUserName())){
            return new ResponseEntity<>(Map.of("message","User Name already Exists"),HttpStatus.CONFLICT);
            //throw new RuntimeException("User name already Exists");
        }
        User user=new User();
        user.setUserName(request.getUserName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setCreatedAt(LocalDateTime.now());
        user.setRole("USER");
        userepository.save(user);
        return new ResponseEntity<>(Map.of("message","Registered Successfully"),HttpStatus.OK);
    }

    public ResponseEntity<?> login(LoginDTO request){
        User user=userepository.findByEmailIgnoreCaseAndPassword(request.getEmail(),request.getPassword());

        if(user==null){
           return new ResponseEntity<>("Invalid user", HttpStatus.UNAUTHORIZED);
        }
        String token=jwtService.generateToken(user);
        return new ResponseEntity<>(Map.of(
                "message","Login Successful",
                "token",token
        ),
        HttpStatus.OK);
        //return token;
    }
    public ResponseEntity<?> placeOrder(OrderDTO orderDTO,String authheader) {
        try {
            String token = authheader.replace("Bearer ", "");
            String email = jwtService.extractEmail(token);
            User user = userepository.findByEmail(email);
            Order order = new Order();
            order.setSymbol(orderDTO.getSymbol());
            order.setType(orderDTO.getType());
            order.setQuantity(orderDTO.getQuantity());
            order.setPrice(orderDTO.getPrice());
            order.setPlacedAt(LocalDateTime.now());
            order.setUser(user);
            orderRepository.save(order);
            return new ResponseEntity<>(Map.of("message", "Order Placed Successfully"), HttpStatus.OK);

        }
        catch(Exception e){
            return new ResponseEntity<>(Map.of("message","Error occured while placing the order"),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<?> displayOrder(Principal principal){
        String email=principal.getName();
        System.out.println(email);
        User user=userepository.findByEmail(email);
        List<Order> orders = orderRepository.findByUser(user);
        System.out.println(orders);
        return ResponseEntity.ok(orders);
    }
}
