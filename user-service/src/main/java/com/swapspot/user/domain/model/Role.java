package com.swapspot.user.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@AllArgsConstructor
@Getter
@Setter
public class Role {
    private Integer id;
    private String name;
    public boolean isColeccionistaBase(){
        return Objects.equals(this.name, "COLECCIONISTA BASE");
    }
}