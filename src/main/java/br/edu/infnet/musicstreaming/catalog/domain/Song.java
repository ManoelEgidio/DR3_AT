package br.edu.infnet.musicstreaming.catalog.domain;
import jakarta.persistence.*; import java.util.UUID;
@Entity public class Song { @Id private UUID id; @Column(nullable=false) private String title; @Column(nullable=false) private String artist;
 protected Song(){} private Song(String title,String artist){id=UUID.randomUUID();this.title=required(title);this.artist=required(artist);}
 public static Song release(String title,String artist){return new Song(title,artist);} private String required(String v){if(v==null||v.isBlank())throw new IllegalArgumentException("Título e artista são obrigatórios");return v.trim();}
 public UUID getId(){return id;} public String getTitle(){return title;} public String getArtist(){return artist;}}
