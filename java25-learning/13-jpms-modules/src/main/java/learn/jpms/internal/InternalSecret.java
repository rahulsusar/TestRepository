package learn.jpms.internal;

/** Intentionally NOT exported — demonstrates module encapsulation. */
public final class InternalSecret {
    private InternalSecret() {}

    public static String token() {
        return "module-private-token";
    }
}
