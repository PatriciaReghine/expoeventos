package com.expoeventos.expoenventos.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "tbl_conference")
public class Conference implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id_config;

    private String name;
    private String endereco;

    @OneToMany(mappedBy = "conference")
    private List<Session> sessions;

    public Conference(){

    }
    public Conference(Long id_config,String name,String endereco){
        this.id_config = id_config;
        this.name = name;
        this.endereco = endereco;
    }

    public Long getId_config() {
        return id_config;
    }

    public void setId_config(Long id_config) {
        this.id_config = id_config;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Conference that = (Conference) o;
        return Objects.equals(id_config, that.id_config) && Objects.equals(name, that.name) && Objects.equals(endereco, that.endereco);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_config, name, endereco);
    }
}
