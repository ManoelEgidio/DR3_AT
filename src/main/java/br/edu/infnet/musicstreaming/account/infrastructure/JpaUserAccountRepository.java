package br.edu.infnet.musicstreaming.account.infrastructure;
import br.edu.infnet.musicstreaming.account.domain.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.UUID;
public interface JpaUserAccountRepository extends UserAccountRepository, JpaRepository<UserAccount,UUID> { boolean existsByEmail(String email); }
