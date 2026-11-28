package com.campusbank.model;
import java.math.BigDecimal;
public record Account(long id,String accountNumber,String accountType,BigDecimal balance) {}