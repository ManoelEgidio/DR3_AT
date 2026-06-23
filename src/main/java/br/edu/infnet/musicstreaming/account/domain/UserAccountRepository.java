package br.edu.infnet.musicstreaming.account.domain;
import java.util.*;
public interface UserAccountRepository { UserAccount save(UserAccount account); Optional<UserAccount> findById(UUID id); boolean existsByEmail(String email); }
