package com.wiremit.transfers.controller;

import com.wiremit.transfers.model.Customer;
import com.wiremit.transfers.model.Recipient;
import com.wiremit.transfers.model.Transfer;
import com.wiremit.transfers.model.TransferStatus;
import com.wiremit.transfers.service.TransferService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TransferController.class)
class TransferControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TransferService transferService;

    private Transfer createSampleTransfer() {
        Customer customer = new Customer();
        customer.setId(1L);

        Recipient recipient = new Recipient();
        recipient.setId(1L);
        recipient.setCustomer(customer);

        Transfer transfer = new Transfer();
        transfer.setId(11L);
        transfer.setCustomer(customer);
        transfer.setRecipient(recipient);
        transfer.setAmount(new BigDecimal("100.00"));
        transfer.setFee(new BigDecimal("3.00"));
        transfer.setTotal(new BigDecimal("103.00"));
        transfer.setStatus(TransferStatus.PENDING);
        transfer.setCreatedAt(LocalDateTime.now());

        return transfer;
    }

    @Test
    void shouldCreateTransferSuccessfully() throws Exception {
        when(transferService.createTransfer(
                1L, 1L, new BigDecimal("100.00")
        )).thenReturn(createSampleTransfer());

        mockMvc.perform(post("/transfers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "customerId": 1,
                                  "recipientId": 1,
                                  "amount": 100.00
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.amount").value(100.00))
                .andExpect(jsonPath("$.fee").value(3.00))
                .andExpect(jsonPath("$.total").value(103.00))
                .andExpect(jsonPath("$.status").value("PENDING"));
    }

    @Test
    void shouldRetrieveTransferSuccessfully() throws Exception {
        when(transferService.getTransfer(11L))
                .thenReturn(createSampleTransfer());

        mockMvc.perform(get("/transfers/11"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(11))
                .andExpect(jsonPath("$.amount").value(100.00))
                .andExpect(jsonPath("$.status").value("PENDING"));
    }

    @Test
    void shouldRejectInvalidTransferAmount() throws Exception {
        mockMvc.perform(post("/transfers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "customerId": 1,
                                  "recipientId": 1,
                                  "amount": 5.00
                                }
                                """))
                .andExpect(status().isBadRequest());

        verify(transferService, never())
                .createTransfer(anyLong(), anyLong(), any());
    }
}
