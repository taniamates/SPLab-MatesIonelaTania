package ro.uvt.cafe.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import ro.uvt.cafe.visitors.Visitor;

@Entity
public class Photo extends Element {

    @Column(length = 1000)
    private String url;

    protected Photo() {
    }

    public Photo(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
    public void setUrl(String url) {
        this.url = url;
    }
}