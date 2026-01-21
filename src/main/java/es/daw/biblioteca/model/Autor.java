package es.daw.biblioteca.model;

public class Autor {
    private Integer id;
    private String name;

    public Autor(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Autor(String name) {
        this.name = name;
    }

    public Autor() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Autor{" +
                "name='" + name + '\'' +
                ", id=" + id +
                '}';
    }
}