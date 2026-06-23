package br.edu.infnet.musicstreaming.catalog.domain; import java.util.*;
public interface SongRepository { Song save(Song song); Optional<Song> findById(UUID id); List<Song> findAll(); }
