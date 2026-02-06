package oOOO0O0O.o00OoOO0;

import androidx.lifecycle.LiveData;
import androidx.room.BsUTWEAMAI;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOO0.OooO0Oo  reason: case insensitive filesystem */
public final class C2467OooO0Oo {
    private final BsUTWEAMAI database;
    private final Set<LiveData<?>> liveDataSet;

    public C2467OooO0Oo(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "database");
        this.database = bsUTWEAMAI;
        Set<LiveData<?>> newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        C8255OooO0o0.OooOO0o(newSetFromMap, "newSetFromMap(...)");
        this.liveDataSet = newSetFromMap;
    }
}
