package oOOO0O0O.o0O000oo;

import android.os.Trace;
import com.bumptech.glide.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Ooooo.C2642HISPj7KHQ7;
import oOOO0O0O.o0O0OO0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0O000oo.OooO00o  reason: case insensitive filesystem */
public final class C3597OooO00o implements SJowARcXwM {
    public final /* synthetic */ HISPj7KHQ7 HISPj7KHQ7;
    public final /* synthetic */ List Wja3o2vx62;
    private boolean isInitializing;

    public C3597OooO00o(HISPj7KHQ7 hISPj7KHQ7, ArrayList arrayList, C8275HISPj7KHQ7 hISPj7KHQ72) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.Wja3o2vx62 = arrayList;
    }

    public final Object get() {
        if (!this.isInitializing) {
            C2642HISPj7KHQ7.HISPj7KHQ7("Glide registry");
            this.isInitializing = true;
            try {
                return C8259OooOO0O.OooOOO0(this.HISPj7KHQ7, (ArrayList) this.Wja3o2vx62);
            } finally {
                this.isInitializing = false;
                Trace.endSection();
            }
        } else {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
    }
}
