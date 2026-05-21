package com.example.accountcoreservice.service;

import com.example.accountcoreservice.entity.Account;
import com.example.accountcoreservice.repository.AccountRepository;
import com.example.banking.grpc.AccountRequest;
import com.example.banking.grpc.AccountResponse;
import com.example.banking.grpc.AccountServiceGrpc.AccountServiceImplBase;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.Optional;


@Slf4j
@GrpcService
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountGrpcService extends AccountServiceImplBase {
    AccountRepository accountRepository;

    public void getAccountByNumber(AccountRequest request, StreamObserver<AccountResponse> responseObserver) {
        String accountNumber = request.getAccountNumber();

        log.info(">>> [TEST] Đã nhận được yêu cầu tìm tài khoản: " + accountNumber);
        try {
            Optional<Account> accountOpt = accountRepository.findByAccountNumber(accountNumber);

            if (accountOpt.isPresent()) {
                Account entity = accountOpt.get();
                AccountResponse response = AccountResponse.newBuilder()
                        .setAccountNumber(entity.getAccountNumber())
                        .setAccountHolder(entity.getAccountHolder())
                        .setBalance(entity.getBalance().toString())
                        .setCurrency(entity.getCurrency())
                        .setStatus(entity.getStatus().toString())
                        .build();

                responseObserver.onNext(response);

                responseObserver.onCompleted();
                System.out.println(">>> [TEST] Đã trả về thành công!");
            } else {
                responseObserver.onError(Status.NOT_FOUND
                        .withDescription("ACCOUNT NOT FOUND WITH ACCOUNT NUMBER: " + accountNumber)
                        .asRuntimeException());
            }
        } catch (Exception e) {
            System.err.println(">>> [TEST] CÓ LỖI XẢY RA: " + e.getMessage());
            e.printStackTrace();
            responseObserver.onError(io.grpc.Status.INTERNAL
                    .withDescription("Lỗi hệ thống: " + e.getMessage())
                    .asRuntimeException());
        }
    }
}
