package ro.uvt.cafe.models;

import jakarta.persistence.Entity;

@Entity
public class Drink extends CompositeElement {

    protected Drink() {
    }

    public Drink(String name) {
        super(name);
    }
}