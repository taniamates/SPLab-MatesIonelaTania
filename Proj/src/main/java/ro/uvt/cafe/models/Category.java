package ro.uvt.cafe.models;

import jakarta.persistence.Entity;

@Entity
public class Category extends CompositeElement {

    protected Category() {
    }

    public Category(String name) {
        super(name);
    }
}