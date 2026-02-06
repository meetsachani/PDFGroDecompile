package oOOO0O0O.o0O0O0Oo;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.OooOO0O;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.HISPj7KHQ7;
import java.util.HashMap;
import oOOO0O0O.o0O000oo.C3601OooO0o0;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0O0OO0O.OooO0o;

/* renamed from: oOOO0O0O.o0O0O0Oo.OooO0o0  reason: case insensitive filesystem */
public final class C3754OooO0o0 {
    public final HashMap HISPj7KHQ7 = new HashMap();
    @NonNull
    private final C3755OooO0oO factory;

    public C3754OooO0o0(C3755OooO0oO oooO0oO) {
        this.factory = oooO0oO;
    }

    public final C3601OooO0o0 HISPj7KHQ7(Context context, HISPj7KHQ7 hISPj7KHQ7, Lifecycle lifecycle, OooOO0O oooOO0O, boolean z) {
        OooO0o.HISPj7KHQ7();
        OooO0o.HISPj7KHQ7();
        HashMap hashMap = this.HISPj7KHQ7;
        C3601OooO0o0 oooO0o0 = (C3601OooO0o0) hashMap.get(lifecycle);
        if (oooO0o0 != null) {
            return oooO0o0;
        }
        OooO00o oooO00o = new OooO00o(lifecycle);
        C3755OooO0oO oooO0oO = this.factory;
        C3753OooO0Oo oooO0Oo = new C3753OooO0Oo(this, oooOO0O);
        ((C3711cWbN6pumKk) oooO0oO).getClass();
        C3601OooO0o0 oooO0o02 = new C3601OooO0o0(hISPj7KHQ7, oooO00o, oooO0Oo, context);
        hashMap.put(lifecycle, oooO0o02);
        oooO00o.OyIbF7L6XB(new OooO0OO(this, lifecycle));
        if (z) {
            oooO0o02.onStart();
        }
        return oooO0o02;
    }
}
