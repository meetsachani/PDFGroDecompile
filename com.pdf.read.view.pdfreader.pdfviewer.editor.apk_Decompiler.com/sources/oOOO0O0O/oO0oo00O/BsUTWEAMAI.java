package oOOO0O0O.oO0OO00O;

import java.util.HashSet;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BsUTWEAMAI {
    @NotNull
    public static final BsUTWEAMAI INSTANCE = new BsUTWEAMAI();

    private BsUTWEAMAI() {
    }

    public static final synchronized void addToSet(@NotNull HashSet<String> hashSet, @NotNull String str) {
        synchronized (BsUTWEAMAI.class) {
            C8255OooO0o0.OooOOO0(hashSet, "hashset");
            C8255OooO0o0.OooOOO0(str, "set");
            hashSet.add(str);
        }
    }

    @NotNull
    public static final synchronized HashSet<String> getNewHashSet(@Nullable HashSet<String> hashSet) {
        HashSet<String> hashSet2;
        synchronized (BsUTWEAMAI.class) {
            hashSet2 = new HashSet<>(hashSet);
        }
        return hashSet2;
    }
}
