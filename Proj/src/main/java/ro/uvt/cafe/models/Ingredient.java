package ro.uvt.cafe.models;

import jakarta.persistence.Entity;
import ro.uvt.cafe.visitors.Visitor;

@Entity
public class Ingredient extends Element {

    private String name;
    private Integer ml;

    protected Ingredient() {
    }

    public Ingredient(String name, Integer ml) {
        this.name = name;
        this.ml = ml;
    }

    public String getName() {
        return name;
    }

    public Integer getMl() {
        return ml;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMl(Integer ml) {
        this.ml = ml;
    }
}