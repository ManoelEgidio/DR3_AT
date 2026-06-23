package br.edu.infnet.musicstreaming.catalog.infrastructure; import br.edu.infnet.musicstreaming.catalog.domain.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.UUID;
public interface JpaSongRepository extends SongRepository,JpaRepository<Song,UUID>{}
