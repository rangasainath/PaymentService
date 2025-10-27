package com.PaymentService.PaymentService.Consumer;


import com.PaymentService.PaymentService.Entity.Payment;
import com.PaymentService.PaymentService.Repository.paymentRepository;
import com.PaymentService.PaymentService.RequestDTO.Orders;
import com.PaymentService.PaymentService.RequestDTO.User;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.criteria.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Date;

@Component
public class OrderProcessingConsumer {
    public static final String USER_SERVICE_URL = "http://looalhost:9098/users";

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private paymentRepository repository;

    @KafkaListener(topics = "ORDER-PAYMENT-TOPIC")
    public void processOrder(String  orderJsonString) throws JsonProcessingException
    {
//        try{
            Orders ordersdto = new ObjectMapper().readValue(orderJsonString, Orders.class);
//            Payment payment = Payment.builder()
        Payment payment = new Payment();
                    payment.setPayMode(ordersdto.getPaymentMode());
                    payment.setAmount(ordersdto.getPrice());
                    payment.setPaidDate(new Date());
                    payment.setUserId(ordersdto.getUserId());
                    payment.setOrderId(ordersdto.getOrderId());
//                    payment.build();
            if(payment.getPayMode().equals("COD"))
            {
                payment.setPaymentStatus("PENDING");
            }
            else{
                User user = restTemplate.getForObject(USER_SERVICE_URL+"/"+payment.getUserId(), User.class);
                if(payment.getAmount() > user.getAvailableAmount())
                {
                    throw new RuntimeException("Insufficient amount !");
                }
                else{
                    payment.setPaymentStatus("PAID");
                    restTemplate.put(USER_SERVICE_URL+"/"+payment.getUserId()+"/"+payment.getAmount(),null);
                }

            }

//        }
//        catch(Exception e)
//        {
//            System.out.println("this is exception from processOrder"+e);
//        }
    }



}
