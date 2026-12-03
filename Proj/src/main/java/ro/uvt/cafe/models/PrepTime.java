package ro.uvt.cafe.models;

import jakarta.persistence.Entity;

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
}