package com.wiremit.transfers.repository;

import com.wiremit.transfers.model.Transfer;
import com.wiremit.transfers.model.TransferStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, Long> {

    List<Transfer> findByCustomerIdOrderByCreatedAtDesc(Long customerId);

    List<Transfer> findByCustomerIdAndStatusOrderByCreatedAtDesc(
            Long customerId,
            TransferStatus status
    );
}
