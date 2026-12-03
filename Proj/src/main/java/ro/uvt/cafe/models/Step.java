package ro.uvt.cafe.models;

import jakarta.persistence.Entity;

@Entity
public class Step extends CompositeElement {

    protected Step() {
    }

    public Step(String name) {
        super(name);
    }
}