package br.edu.infnet.musicstreaming.playlist.infrastructure; import br.edu.infnet.musicstreaming.playlist.domain.*;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface JpaPlaylistRepository extends PlaylistRepository,JpaRepository<Playlist,UUID>{List<Playlist> findByOwnerId(UUID ownerId);}
