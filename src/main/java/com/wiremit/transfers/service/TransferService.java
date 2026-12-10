package com.wiremit.transfers.service;
import com.wiremit.transfers.model.Customer;
import com.wiremit.transfers.model.Recipient;
import com.wiremit.transfers.model.Transfer;
import com.wiremit.transfers.model.TransferStatus;
import com.wiremit.transfers.repository.CustomerRepository;
import com.wiremit.transfers.repository.RecipientRepository;
import com.wiremit.transfers.repository.TransferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final CustomerRepository customerRepository;
    private final RecipientRepository recipientRepository;
    private final TransferRepository transferRepository;
    private final FeeCalculator feeCalculator;

    @Transactional
    public Transfer createTransfer(Long customerId, Long recipientId, BigDecimal amount) {

        if (amount == null
                || amount.compareTo(new BigDecimal("10.00")) < 0
                || amount.compareTo(new BigDecimal("1000.00")) > 0) {
            throw new IllegalArgumentException(
                    "Transfer amount must be between USD 10 and USD 1000"
            );
        }

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        Recipient recipient = recipientRepository.findById(recipientId)
                .orElseThrow(() -> new ResourceNotFoundException("Recipient not found"));

        if (!recipient.getCustomer().getId().equals(customer.getId())) {
            throw new IllegalArgumentException(
                    "Recipient does not belong to this customer"
            );
        }

        BigDecimal fee = feeCalculator.calculateFee(amount);
        BigDecimal total = amount.add(fee);

        Transfer transfer = new Transfer();
        transfer.setCustomer(customer);
        transfer.setRecipient(recipient);
        transfer.setAmount(amount);
        transfer.setFee(fee);
        transfer.setTotal(total);
        transfer.setStatus(TransferStatus.PENDING);

        return transferRepository.save(transfer);
    }

    @Transactional(readOnly = true)
    public Transfer getTransfer(Long id) {

        return transferRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transfer not found"));
    }

    @Transactional
    public Transfer cancelTransfer(Long id) {

        Transfer transfer = getTransfer(id);

        if (transfer.getStatus() != TransferStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending transfers can be cancelled"
            );
        }

        transfer.setStatus(TransferStatus.CANCELLED);

        return transferRepository.save(transfer);
    }

    @Transactional(readOnly = true)
    public List<Transfer> getCustomerTransfers(
            Long customerId,
            TransferStatus status) {

        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer not found");
        }

        if (status == null) {
            return transferRepository
                    .findByCustomerIdOrderByCreatedAtDesc(customerId);
        }

        return transferRepository
                .findByCustomerIdAndStatusOrderByCreatedAtDesc(
                        customerId, status);
    }
}