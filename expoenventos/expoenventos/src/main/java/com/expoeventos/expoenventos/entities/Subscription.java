package com.expoeventos.expoenventos.entities;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "tbl_subscription")
public class Subscription implements Serializable {

    @Serial
    private static final long serialVersionUID =1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_subscription;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "event_session_id")
    private Session session;

    public Subscription() {

    }

    public Subscription(Long id_subscription, User user, Session session) {
        this.id_subscription = id_subscription;
        this.user = user;
        this.session = session;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Long getId_subscription() {
        return id_subscription;
    }

    public void setId_subscription(Long id_subscription) {
        this.id_subscription = id_subscription;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Subscription that = (Subscription) o;
        return Objects.equals(id_subscription, that.id_subscription);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id_subscription);
    }
}
