package tiagoedu.entities.enums;

public enum Application {

    SERVER(1),
    CLIENT(2);

    private int i;

    Application(int i) {
        this.i = i;
    }

    public int getInt() {
        return i;
    }

    public static Application fromInt(int i) {
        for (Application application : values()) {
            if (application.i == i) {
                return application;
            }
        }
        return null;
    }
}
