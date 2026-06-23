package br.edu.infnet.musicstreaming.playlist.domain; import java.util.*;
public interface PlaylistRepository{Playlist save(Playlist p);Optional<Playlist> findById(UUID id);List<Playlist> findByOwnerId(UUID ownerId);}
