package com.example.accountcoreservice.entity;

import com.example.accountcoreservice.enums.AccountStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@EntityListeners(AuditingEntityListener.class)
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;

    @Column(name = "account_number", unique = true, nullable = false)
    String accountNumber;

    @Column(name = "account_holder", nullable = false)
    String accountHolder;

    @Column(nullable = false)
    BigDecimal balance;

    @Column(nullable = false)
    String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    AccountStatus status;

    @CreatedDate
    LocalDateTime createdAt;

    @LastModifiedDate
    LocalDateTime updatedAt;
}
