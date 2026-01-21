package es.daw.biblioteca.model;

public class Libro {
    private Integer id;
    private String title;
    private Integer author_id;
    private String publication_date;

    public Libro(Integer id, String title, Integer author_id, String publication_date) {
        this.id = id;
        this.title = title;
        this.author_id = author_id;
        this.publication_date = publication_date;
    }

    public Libro(String title, Integer author_id, String publication_date) {
        this.title = title;
        this.author_id = author_id;
        this.publication_date = publication_date;
    }

    public Libro() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getAuthor_id() {
        return author_id;
    }

    public void setAuthor_id(Integer author_id) {
        this.author_id = author_id;
    }

    public String getPublication_date() {
        return publication_date;
    }

    public void setPublication_date(String publication_date) {
        this.publication_date = publication_date;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author_id=" + author_id +
                ", publication_date='" + publication_date + '\'' +
                '}';
    }
}
