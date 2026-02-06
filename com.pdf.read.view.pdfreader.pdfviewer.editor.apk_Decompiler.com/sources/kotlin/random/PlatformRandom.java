package kotlin.random;

import java.io.Serializable;
import java.util.Random;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOo0.C8289BsUTWEAMAI;
import oOOO0O0O.oO0oOOo0.C8291HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

final class PlatformRandom extends C8291HISPj7KHQ7 implements Serializable {
    @NotNull
    private static final C8289BsUTWEAMAI Companion = new Object();
    private static final long serialVersionUID = 0;
    @NotNull
    private final Random impl;

    public PlatformRandom(@NotNull Random random) {
        C8255OooO0o0.OooOOO0(random, "impl");
        this.impl = random;
    }

    @NotNull
    public Random getImpl() {
        return this.impl;
    }
}
