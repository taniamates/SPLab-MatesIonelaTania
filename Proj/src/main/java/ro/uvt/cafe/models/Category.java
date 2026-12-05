package ro.uvt.cafe.models;

import jakarta.persistence.Entity;
import ro.uvt.cafe.visitors.Visitor;

@Entity
public class Category extends CompositeElement {

    protected Category() {
    }

    public Category(String name) {
        super(name);
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
        acceptChildren(visitor);
    }
}