package ro.uvt.cafe.models;

import jakarta.persistence.Entity;
import ro.uvt.cafe.visitors.Visitor;

@Entity
public class Step extends CompositeElement {

    protected Step() {
    }

    public Step(String name) {
        super(name);
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
        acceptChildren(visitor);
    }
}