package com.example.accountcoreservice;

import com.example.banking.grpc.AccountRequest;
import com.example.banking.grpc.AccountResponse;
import com.example.banking.grpc.AccountServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException; // Nhớ import thư viện này

import java.util.concurrent.TimeUnit; // Nhớ import thư viện này

public class TestGrpcClient {
    public static void main(String[] args) {
        System.out.println(" Đang khởi tạo kết nối đến gRPC Server...");

        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 8586)
                .usePlaintext()
                .build();

        try {
            AccountServiceGrpc.AccountServiceBlockingStub stub = AccountServiceGrpc.newBlockingStub(channel)
                    .withDeadlineAfter(5, TimeUnit.SECONDS);

            AccountRequest request = AccountRequest.newBuilder()
                    .setAccountNumber("1903002")
                    .build();

            System.out.println("📡 Đang gửi yêu cầu tìm tài khoản: " + request.getAccountNumber());

            // Nếu quá 5 giây mà Server chưa trả về, dòng này sẽ lập tức ném ra lỗi
            AccountResponse response = stub.getAccountByNumber(request);

            System.out.println("THÀNH CÔNG! Dữ liệu trả về:");
            System.out.println("   - Chủ tài khoản: " + response.getAccountHolder());
            System.out.println("   - Số dư: " + response.getBalance());
            System.out.println("   - Loại tiền: " + response.getCurrency());
            System.out.println("   - Trạng thái: " + response.getStatus());

        } catch (StatusRuntimeException e) {
            if (e.getStatus().getCode() == io.grpc.Status.Code.DEADLINE_EXCEEDED) {
                System.err.println("⏱️ LỖI: Server phản hồi quá chậm (Vượt quá 5 giây)!");
            } else {
                System.err.println("LỖI gRPC: " + e.getStatus().getDescription());
            }
        } catch (Exception e) {
            System.err.println("LỖI HỆ THỐNG: " + e.getMessage());
        } finally {
            channel.shutdown();
            System.out.println("🔌 Đã đóng kết nối.");
        }
    }
}
