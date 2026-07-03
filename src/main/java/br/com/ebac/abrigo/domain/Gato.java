package br.com.ebac.abrigo.domain;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("GATO")
public class Gato extends Animal {

    @Column
    private Boolean fivFelvNegativo;

    public Boolean getFivFelvNegativo() {
        return fivFelvNegativo;
    }

    public void setFivFelvNegativo(Boolean fivFelvNegativo) {
        this.fivFelvNegativo = fivFelvNegativo;
    }
}
