package com.swe.cos.domain.services;

import com.swe.cos.domain.entities.PaymentRequest;
import com.swe.cos.domain.entities.User;
import com.swe.cos.domain.enums.RequestStatus;
import com.swe.cos.domain.exceptions.InvalidStatusException;
import com.swe.cos.domain.repository.PaymentRequestRepository;
import com.swe.cos.domain.services.impl.PaymentRequestServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@Slf4j
@ExtendWith(MockitoExtension.class)
public class PaymentRequestServiceTest {

    /**
     * This class is not used but is needed for injection into the PaymentRequestService.
     */
    @Mock
    private PayrollService payrollService;

    @Mock
    private PaymentRequestRepository repository;

    @InjectMocks
    private PaymentRequestServiceImpl paymentRequestService;

    private PaymentRequest paymentRequest = new PaymentRequest();

    @BeforeEach
     void setUp() {

//        Mockito.when(repository.save(paymentRequest)).thenReturn(paymentRequest);
//        Mockito.when(payrollService.deductFromSalary("pat01",new BigDecimal("100.00")))
  //              .thenReturn(new BigDecimal("100.00"));

        paymentRequest.setPatron(new User("pat01",null));
        paymentRequest.setId("1");
        paymentRequest.setAmount(new BigDecimal("100.00"));
        Mockito.when(repository.findById("1")).thenReturn(java.util.Optional.of(paymentRequest));
        //Mockito.when(repository.save(paymentRequest)).thenReturn(paymentRequest);
    }

    @Test
    void whenRequestIsApproved_thenRequestCanBePaid() {
        paymentRequest.setStatus(RequestStatus.APPROVED);
        assertDoesNotThrow(() -> paymentRequestService.pay(paymentRequest.getId()));
        Assertions.assertEquals(RequestStatus.PAID,paymentRequest.getStatus());
    }

    @Test
    void whenRequestIsNotApproved_thenExceptionIsThrown() {
        paymentRequest.setStatus(RequestStatus.PENDING);
        Assertions.assertThrows(InvalidStatusException.class, () -> paymentRequestService.pay(paymentRequest.getId()));
    }
}
