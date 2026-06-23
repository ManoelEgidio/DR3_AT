package br.edu.infnet.musicstreaming.billing.domain;import java.time.Instant;import java.util.*;
public interface FraudRule{Optional<String> findViolation(TransactionAttempt attempt,List<Transaction> recent);record TransactionAttempt(UUID userId,Money money,String merchant,Instant occurredAt,CreditCard card){}}
