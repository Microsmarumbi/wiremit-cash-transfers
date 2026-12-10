package com.wiremit.transfers.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreateTransferRequest {

    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotNull(message = "Recipient ID is required")
    private Long recipientId;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "10.00", message = "Minimum transfer amount is USD 10")
    @DecimalMax(value = "1000.00", message = "Maximum transfer amount is USD 1000")
    private BigDecimal amount;
}
