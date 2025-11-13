package com.expoeventos.expoenventos.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Timer;

@Entity
@Table(name = "tbl_session")
public class Session implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id_secao;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'", timezone = "GTM")
    private Instant moment;

    private String titulo;
    private LocalDate data;
    private LocalTime time;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "config_id")
    private Conference conference;

    @OneToMany(mappedBy = "session")
    private List<Subscription> subscriptions;

    public Session(){ }

    public Session(Long id_secao,String titulo,LocalDate data,LocalTime time, Conference conference){

        this.id_secao = id_secao;
        this.titulo = titulo;
        this.data = data;
        this.time = time;
        this.conference = conference;

    }

    public Long getId_secao() {
        return id_secao;
    }

    public void setId_secao(Long id_secao) {
        this.id_secao = id_secao;
    }

    public Instant getMoment() {
        return moment;
    }

    public void setMoment(Instant moment) {
        this.moment = moment;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public Conference getConference() {
        return conference;
    }

    public void setConference(Conference conference) {
        this.conference = conference;
    }

    public List<Subscription> getSubscriptions() {
        return subscriptions;
    }

    public void setSubscriptions(List<Subscription> subscriptions) {
        this.subscriptions = subscriptions;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Session session = (Session) o;
        return Objects.equals(id_secao, session.id_secao) && Objects.equals(titulo, session.titulo) && Objects.equals(data, session.data) && Objects.equals(time, session.time);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_secao, titulo, data, time);
    }
}
