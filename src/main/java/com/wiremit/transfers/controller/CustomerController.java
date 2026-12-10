package com.wiremit.transfers.controller;
import com.wiremit.transfers.dto.TransferResponse;
import com.wiremit.transfers.model.TransferStatus;
import com.wiremit.transfers.service.TransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5174")
public class CustomerController {

    private final TransferService transferService;

    @GetMapping("/{customerId}/transfers")
    public ResponseEntity<List<TransferResponse>> getCustomerTransfers(
            @PathVariable Long customerId,
            @RequestParam(required = false) TransferStatus status) {

        List<TransferResponse> transfers = transferService
                .getCustomerTransfers(customerId, status)
                .stream()
                .map(TransferResponse::new)
                .toList();

        return ResponseEntity.ok(transfers);
    }
}
