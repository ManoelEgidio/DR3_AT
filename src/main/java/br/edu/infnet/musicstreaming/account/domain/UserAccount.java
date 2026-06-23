package br.edu.infnet.musicstreaming.account.domain;
import jakarta.persistence.*; import java.util.*;
@Entity @Table(name="user_accounts")
public class UserAccount {
 @Id private UUID id; @Column(nullable=false) private String name; @Column(nullable=false,unique=true) private String email;
 @ElementCollection private Set<UUID> favoriteSongIds = new HashSet<>();
 protected UserAccount() {}
 private UserAccount(UUID id,String name,Email email){this.id=id;this.name=requireName(name);this.email=email.value();}
 public static UserAccount open(String name,Email email){return new UserAccount(UUID.randomUUID(),name,email);}
 public void favorite(UUID songId){if(songId==null)throw new IllegalArgumentException("Música obrigatória");favoriteSongIds.add(songId);}
 private String requireName(String value){if(value==null||value.isBlank())throw new IllegalArgumentException("Nome obrigatório");return value.trim();}
 public UUID getId(){return id;} public String getName(){return name;} public String getEmail(){return email;} public Set<UUID> getFavoriteSongIds(){return Set.copyOf(favoriteSongIds);}
}
