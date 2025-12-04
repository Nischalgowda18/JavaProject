package com.jspiders.project.bms;

import jakarta.persistence.*;

@Entity
@Table(name = "audi_properties")
public class AudiProperties {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "screen_type",nullable = false)
    private String screenType;

    @Column(name = "sound_type",nullable = false)
    private String soundType;

    @OneToOne(mappedBy = "audiProperties")
    private Auditorium auditorium;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getScreenType() {
        return screenType;
    }

    public void setScreenType(String screenType) {
        this.screenType = screenType;
    }

    public String getSoundType() {
        return soundType;
    }

    public void setSoundType(String soundType) {
        this.soundType = soundType;
    }

    public Auditorium getAuditorium() {
        return auditorium;
    }

    public void setAuditorium(Auditorium auditorium) {
        this.auditorium = auditorium;
    }
}