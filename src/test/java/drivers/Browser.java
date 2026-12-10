
package drivers;

import java.util.Arrays;

public enum Browser {
    CHROME,
    FIREFOX;

    public static Browser from(String name) {
        try {
            return valueOf(name.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Unsupported browser '" + name + "'. Use one of: "
                    + Arrays.toString(values()));
        }
    }
}
