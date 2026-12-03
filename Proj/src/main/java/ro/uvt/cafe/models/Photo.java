package ro.uvt.cafe.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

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
}