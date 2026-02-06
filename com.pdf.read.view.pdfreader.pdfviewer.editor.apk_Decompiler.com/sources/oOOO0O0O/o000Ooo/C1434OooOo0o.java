package oOOO0O0O.o000OOO;

import android.content.res.Configuration;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000OOO.OooOo0o  reason: case insensitive filesystem */
public final class C1434OooOo0o {
    private final boolean isInPictureInPictureMode;
    private Configuration newConfiguration;

    public C1434OooOo0o(boolean z) {
        this.isInPictureInPictureMode = z;
    }

    public final boolean HISPj7KHQ7() {
        return this.isInPictureInPictureMode;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C1434OooOo0o(boolean z, Configuration configuration) {
        this(z);
        C8255OooO0o0.OooOOO0(configuration, "newConfig");
        this.newConfiguration = configuration;
    }
}
