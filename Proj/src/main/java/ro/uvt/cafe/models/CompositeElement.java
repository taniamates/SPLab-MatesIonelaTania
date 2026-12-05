package ro.uvt.cafe.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;
import java.util.ArrayList;
import java.util.List;
import ro.uvt.cafe.visitors.Visitor;

@Entity
public abstract class CompositeElement extends Element {

    private String name;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn
    private List<Element> children = new ArrayList<>();

    protected CompositeElement() {
    }

    protected CompositeElement(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Element> getChildren() {
        return children;
    }

    public void add(Element child) {
        children.add(child);
    }

    protected void acceptChildren(Visitor visitor) {
        for (Element child : children) {
            child.accept(visitor);
        }
    }
    public void setName(String name) {
        this.name = name;
    }
}