package com.jspiders.project.bms;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="metadata")
public class MovieMetadata {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="genere",nullable = false)
    private String genere;
    @Column(name="rating",nullable = false)
    private Double rating;
    @Column(name = "format",nullable = false)
    private String format;
    @Column(name="realease_date",nullable = false)
    private LocalDate realease_date;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGenere() {
        return genere;
    }

    public void setGenere(String genere) {
        this.genere = genere;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public LocalDate getRealease_date() {
        return realease_date;
    }

    public void setRealease_date(LocalDate realease_date) {
        this.realease_date = realease_date;
    }

    @Override
    public String toString() {
        return "MovieMetadata{" +
                "id=" + id +
                ", genere='" + genere + '\'' +
                ", rating=" + rating +
                ", format='" + format + '\'' +
                ", realease_date=" + realease_date +
                '}';
    }
}
