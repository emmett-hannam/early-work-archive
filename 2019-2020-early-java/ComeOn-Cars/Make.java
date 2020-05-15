public class Make {
    private String make_display;
    private String make_country;

    public String getMake_display() {
        return make_display;
    }

    public void setMake_display(String make_display) {
        this.make_display = make_display;
    }

    public String getMake_country() {
        return make_country;
    }

    public void setMake_country(String make_country) {
        this.make_country = make_country;
    }

    public String toString() {
        return make_display + " " + make_country;
    }

}
