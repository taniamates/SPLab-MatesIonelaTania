package ro.uvt.cafe.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import ro.uvt.cafe.visitors.Visitor;

@Entity
public class Instruction extends Element {

    @Column(length = 1000)
    private String text;

    protected Instruction() {
    }

    public Instruction(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }


    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void setText(String text) {
        this.text = text;
    }
}