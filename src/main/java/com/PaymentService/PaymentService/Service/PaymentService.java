package com.PaymentService.PaymentService.Service;

import com.PaymentService.PaymentService.Entity.Payment;
import com.PaymentService.PaymentService.Repository.paymentRepository;
import com.PaymentService.PaymentService.RequestDTO.Orders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService{

    @Autowired
    paymentRepository paymentrepository;

    public Payment getByOrderId(String orderid)
    {
       Payment payment= new Payment();
      return paymentrepository.findByOrderId(orderid);

    }



}
