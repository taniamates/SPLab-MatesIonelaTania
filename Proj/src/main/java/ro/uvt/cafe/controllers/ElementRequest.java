package ro.uvt.cafe.controllers;

public record ElementRequest(String name, String text, String url, Integer ml, Integer seconds) {
}