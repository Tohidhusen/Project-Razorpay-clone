package com.project.RazorpayClone.payment.repository;

import com.project.RazorpayClone.common.enums.OutboxStatus;
import com.project.RazorpayClone.payment.Entity.OutboxEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OutboxEventRepository extends JpaRepository<OutboxEvent, UUID> {
    List<OutboxEvent> findByStatusOrderByCreatedAtAsc(OutboxStatus status);
}
