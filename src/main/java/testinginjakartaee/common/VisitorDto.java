package testinginjakartaee.common;

public class VisitorDto {
    private String name;

    public VisitorDto() {}

    public VisitorDto(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}