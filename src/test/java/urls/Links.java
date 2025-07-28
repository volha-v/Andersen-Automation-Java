package urls;

public enum Links {
    REGISTRATION_PAGE("https://qa-course-01.andersenlab.com/registration"),
    SIGN_IN_PAGE("https://qa-course-01.andersenlab.com/login");

    private String link;

    Links(String link) {
        this.link = link;
    }

    public String getLink() {
        return link;
    }
}
