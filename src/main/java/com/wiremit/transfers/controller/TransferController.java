package com.wiremit.transfers.controller;

import com.wiremit.transfers.dto.CreateTransferRequest;
import com.wiremit.transfers.dto.TransferResponse;
import com.wiremit.transfers.model.Transfer;
import com.wiremit.transfers.service.TransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transfers")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5174")
public class TransferController {

    private final TransferService transferService;

    @PostMapping
    public ResponseEntity<TransferResponse> createTransfer(
            @Valid @RequestBody CreateTransferRequest request) {

        Transfer transfer = transferService.createTransfer(
                request.getCustomerId(),
                request.getRecipientId(),
                request.getAmount()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new TransferResponse(transfer));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransferResponse> getTransfer(@PathVariable Long id) {

        Transfer transfer = transferService.getTransfer(id);

        return ResponseEntity.ok(new TransferResponse(transfer));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<TransferResponse> cancelTransfer(
            @PathVariable Long id) {

        Transfer transfer = transferService.cancelTransfer(id);

        return ResponseEntity.ok(new TransferResponse(transfer));
    }


}
