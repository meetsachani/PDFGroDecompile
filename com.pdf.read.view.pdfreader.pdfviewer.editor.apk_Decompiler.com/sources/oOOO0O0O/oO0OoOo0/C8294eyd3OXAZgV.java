package oOOO0O0O.oO0oOOo0;

import java.util.Random;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOOo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8294eyd3OXAZgV extends C8291HISPj7KHQ7 {
    @NotNull
    private final C8293Wja3o2vx62 implStorage = new ThreadLocal();

    public final Random getImpl() {
        Object obj = this.implStorage.get();
        C8255OooO0o0.OooOO0o(obj, "get(...)");
        return (Random) obj;
    }
}
