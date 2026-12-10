package drivers;

public enum Browser {
    CHROME,
    FIREFOX;

    public static Browser from(String name){
        return valueOf(name.trim().toUpperCase());
    }
}
