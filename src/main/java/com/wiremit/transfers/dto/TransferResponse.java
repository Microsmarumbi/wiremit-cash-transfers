package com.wiremit.transfers.dto;

import com.wiremit.transfers.model.Transfer;
import com.wiremit.transfers.model.TransferStatus;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class TransferResponse {

    private final Long id;
    private final Long customerId;
    private final Long recipientId;
    private final BigDecimal amount;
    private final BigDecimal fee;
    private final BigDecimal total;
    private final TransferStatus status;
    private final LocalDateTime createdAt;

    public TransferResponse(Transfer transfer) {
        this.id = transfer.getId();
        this.customerId = transfer.getCustomer().getId();
        this.recipientId = transfer.getRecipient().getId();
        this.amount = transfer.getAmount();
        this.fee = transfer.getFee();
        this.total = transfer.getTotal();
        this.status = transfer.getStatus();
        this.createdAt = transfer.getCreatedAt();
    }
}
