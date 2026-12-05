package ro.uvt.cafe.models;

import jakarta.persistence.Entity;
import ro.uvt.cafe.visitors.Visitor;

@Entity
public class PrepTime extends Element {

    private Integer seconds;

    protected PrepTime() {
    }

    public PrepTime(Integer seconds) {
        this.seconds = seconds;
    }

    public Integer getSeconds() {
        return seconds;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
    public void setSeconds(Integer seconds) {
        this.seconds = seconds;
    }
}