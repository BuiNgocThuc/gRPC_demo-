package com.example.accountcoreservice.scripts;

import com.example.accountcoreservice.entity.Account;
import com.example.accountcoreservice.enums.AccountStatus;
import com.example.accountcoreservice.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initDatabase(AccountRepository repository) {
        return args -> {
            // Kiểm tra nếu DB chưa có tài khoản nào thì mới nạp dữ liệu mẫu
            if (repository.count() == 0) {

                // Mảng tên 10 người dùng mẫu
                String[] names = {
                        "NGUYEN VAN A", "TRAN THI B", "LE VAN C", "PHAM THI D", "HOANG VAN E",
                        "NGO THI F", "VU VAN G", "DO THI H", "BUI VAN I", "DANG THI K"
                };

                // Mảng số dư tương ứng (Dùng Double hoặc BigDecimal tùy cấu hình Entity của bạn)
                double[] balances = {
                        5000000.0, 1000.0, 2500000.0, 500.0, 12000000.0,
                        75000.0, 300000.0, 1500.0, 90000000.0, 4500.0
                };

                // Mảng loại tiền tệ tương ứng
                String[] currencies = {
                        "VND", "USD", "VND", "USD", "VND",
                        "VND", "VND", "USD", "VND", "USD"
                };

                System.out.println("⏳ Đang khởi tạo 10 tài khoản mẫu vào Database...");

                // Vòng lặp tự động tạo 10 tài khoản
                for (int i = 0; i < 10; i++) {
                    // Tạo số tài khoản tự động tăng: 1903001, 1903002, ..., 1903010
                    String accountNumber = String.format("1903%03d", i + 1);

                    Account account = Account.builder()
                            .accountNumber(accountNumber)
                            .accountHolder(names[i])
                            .balance(BigDecimal.valueOf(balances[i])) // Nếu Entity dùng BigDecimal, đổi thành: BigDecimal.valueOf(balances[i])
                            .currency(currencies[i])
                            .status(AccountStatus.ACTIVE)
                            .build();

                    repository.save(account);
                }

                System.out.println("✅ Đã khởi tạo 10 dữ liệu tài khoản mẫu thành công!");
            } else {
                System.out.println("ℹ️ Database đã có dữ liệu, bỏ qua bước khởi tạo mẫu.");
            }
        };
    }
}
