package com.PaymentService.PaymentService.Controller;

import com.PaymentService.PaymentService.Entity.Payment;
import com.PaymentService.PaymentService.RequestDTO.Orders;
import com.PaymentService.PaymentService.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController{

    @Autowired
    PaymentService paymentservice;
  
    @GetMapping("/paymentorder/{orderId}")
    public Payment getPayment(@PathVariable String orderid)
    {
      return paymentservice.getByOrderId(orderid);
    }

}
