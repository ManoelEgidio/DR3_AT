package br.edu.infnet.musicstreaming.account.domain;
import java.util.regex.Pattern;
public record Email(String value) {
  private static final Pattern FORMAT = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
  public Email { if (value == null || !FORMAT.matcher(value).matches()) throw new IllegalArgumentException("E-mail inválido"); value = value.toLowerCase(); }
}
