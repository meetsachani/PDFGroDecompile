package oOOO0O0O.oO0O0o0O;

import io.ktor.util.Platform;

public abstract class OooO0O0 {
    private static final boolean IS_BROWSER;
    private static final boolean IS_DEVELOPMENT_MODE;
    private static final boolean IS_JVM = true;
    private static final boolean IS_NATIVE;
    private static final boolean IS_NEW_MM_ENABLED = true;
    private static final boolean IS_NODE;

    static {
        Platform platform = Platform.Jvm;
        boolean z = false;
        IS_BROWSER = platform == Platform.Browser;
        IS_NODE = platform == Platform.Node;
        IS_NATIVE = platform == Platform.Native;
        String property = System.getProperty("io.ktor.development");
        if (property != null && Boolean.parseBoolean(property)) {
            z = true;
        }
        IS_DEVELOPMENT_MODE = z;
    }

    public static boolean HISPj7KHQ7() {
        return IS_BROWSER;
    }

    public static boolean Wja3o2vx62() {
        return IS_DEVELOPMENT_MODE;
    }

    public static boolean eyd3OXAZgV() {
        return IS_NATIVE;
    }
}
