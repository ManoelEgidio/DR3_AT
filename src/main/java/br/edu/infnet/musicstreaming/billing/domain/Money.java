package br.edu.infnet.musicstreaming.billing.domain; import jakarta.persistence.Embeddable;import java.math.*;
@Embeddable public record Money(BigDecimal amount){public Money{if(amount==null||amount.signum()<=0)throw new IllegalArgumentException("Valor deve ser positivo");amount=amount.setScale(2, RoundingMode.HALF_EVEN);}}
