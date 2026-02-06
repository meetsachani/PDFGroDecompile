package oOOO0O0O.o0OOo00O;

import android.content.Context;
import oOOO0O0O.o0OOOoo.C4108Wja3o2vx62;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

public final class OyIbF7L6XB implements C4108Wja3o2vx62 {
    private final C8196HISPj7KHQ7 contextProvider;

    public OyIbF7L6XB(C8196HISPj7KHQ7 hISPj7KHQ7) {
        this.contextProvider = hISPj7KHQ7;
    }

    public final Object get() {
        String packageName = ((Context) this.contextProvider.get()).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
