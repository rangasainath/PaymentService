package com.PaymentService.PaymentService.Repository;


import com.PaymentService.PaymentService.Entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface paymentRepository extends JpaRepository<Payment,Integer> {
   Payment findByOrderId(String orderId);
}
