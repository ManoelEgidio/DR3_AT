package br.edu.infnet.musicstreaming.billing.domain;import org.springframework.stereotype.Component;import java.time.*;import java.util.*;
public final class FraudRules{private FraudRules(){}
 @Component public static class InactiveCard implements FraudRule{public Optional<String> findViolation(TransactionAttempt a,List<Transaction> r){return a.card().active()?Optional.empty():Optional.of("cartão-não-ativo");}}
 @Component public static class HighFrequency implements FraudRule{public Optional<String> findViolation(TransactionAttempt a,List<Transaction> r){long count=r.stream().filter(t->!t.getOccurredAt().isBefore(a.occurredAt().minus(Duration.ofMinutes(2)))).count();return count>=3?Optional.of("alta-frequência-pequeno-intervalo"):Optional.empty();}}
 @Component public static class DuplicatedTransaction implements FraudRule{public Optional<String> findViolation(TransactionAttempt a,List<Transaction> r){long count=r.stream().filter(t->t.getMoney().equals(a.money())&&t.getMerchant().equalsIgnoreCase(a.merchant())).count();return count>=2?Optional.of("transação-duplicada"):Optional.empty();}}
}
