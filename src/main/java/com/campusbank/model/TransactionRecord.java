package com.campusbank.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record TransactionRecord(long id,String type,BigDecimal amount,String description,LocalDateTime createdAt) {}