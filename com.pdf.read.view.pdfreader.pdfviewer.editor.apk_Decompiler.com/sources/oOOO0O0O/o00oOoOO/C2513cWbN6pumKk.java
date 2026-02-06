package oOOO0O0O.o00OoOOo;

import com.facebook.appevents.UserDataStore;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2513cWbN6pumKk extends C2511SJowARcXwM {
    private final C2624OooO00o delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2513cWbN6pumKk(C2628Wja3o2vx62 wja3o2vx62, String str) {
        super(wja3o2vx62, str);
        C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
        C8255OooO0o0.OooOOO0(str, "sql");
        this.delegate = wja3o2vx62.OoooOoo(str);
    }

    public final String DxDJysLV5r(int i) {
        OooO0oo();
        Wja3o2vx62.OoooOo0(21, "no row");
        throw null;
    }

    public final boolean OooO0O0() {
        OooO0oo();
        this.delegate.execute();
        return false;
    }

    public final void close() {
        this.delegate.close();
        OyIbF7L6XB();
    }

    public final int getColumnCount() {
        OooO0oo();
        return 0;
    }

    public final String getColumnName(int i) {
        OooO0oo();
        Wja3o2vx62.OoooOo0(21, "no row");
        throw null;
    }

    public final long getLong(int i) {
        OooO0oo();
        Wja3o2vx62.OoooOo0(21, "no row");
        throw null;
    }

    public final boolean isNull(int i) {
        OooO0oo();
        Wja3o2vx62.OoooOo0(21, "no row");
        throw null;
    }

    public final void reset() {
    }
}
