package br.edu.infnet.musicstreaming.playlist.domain;
import jakarta.persistence.*; import java.util.*;
@Entity @Table(name="playlists") public class Playlist { @Id private UUID id; private UUID ownerId; @Column(nullable=false) private String name; @ElementCollection private List<UUID> songIds=new ArrayList<>();
 protected Playlist(){} private Playlist(UUID ownerId,String name){id=UUID.randomUUID();this.ownerId=Objects.requireNonNull(ownerId);rename(name);} public static Playlist create(UUID ownerId,String name){return new Playlist(ownerId,name);}
 public void addSong(UUID songId){if(!songIds.contains(songId))songIds.add(Objects.requireNonNull(songId));} public void rename(String value){if(value==null||value.isBlank())throw new IllegalArgumentException("Nome da playlist obrigatório");name=value.trim();}
 public UUID getId(){return id;} public UUID getOwnerId(){return ownerId;} public String getName(){return name;} public List<UUID> getSongIds(){return List.copyOf(songIds);}}
