package oOOO0O0O.o0oO0O0o;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.HISPj7KHQ7;
import java.security.MessageDigest;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00o0o.C3718BsUTWEAMAI;
import oOOO0O0O.o0OoO00O.C4728OooO0O0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0oO0O0o.SJowARcXwM  reason: case insensitive filesystem */
public final class C4810SJowARcXwM implements C4728OooO0O0 {
    private final C4728OooO0O0 wrapped;

    public C4810SJowARcXwM(C4728OooO0O0 oooO0O0) {
        C8368OooOo0o.OooOOo0(oooO0O0, "Argument must not be null");
        this.wrapped = oooO0O0;
    }

    public final void HISPj7KHQ7(MessageDigest messageDigest) {
        this.wrapped.HISPj7KHQ7(messageDigest);
    }

    public final C3627OooOoo Wja3o2vx62(Context context, C3627OooOoo oooOoo, int i, int i2) {
        C4809R7N8DF4OVS r7n8df4ovs = (C4809R7N8DF4OVS) oooOoo.get();
        C3718BsUTWEAMAI bsUTWEAMAI = new C3718BsUTWEAMAI(r7n8df4ovs.Wja3o2vx62(), HISPj7KHQ7.HISPj7KHQ7(context).eyd3OXAZgV());
        C3627OooOoo Wja3o2vx62 = this.wrapped.Wja3o2vx62(context, bsUTWEAMAI, i, i2);
        if (!bsUTWEAMAI.equals(Wja3o2vx62)) {
            bsUTWEAMAI.HISPj7KHQ7();
        }
        r7n8df4ovs.R7N8DF4OVS(this.wrapped, (Bitmap) Wja3o2vx62.get());
        return oooOoo;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4810SJowARcXwM) {
            return this.wrapped.equals(((C4810SJowARcXwM) obj).wrapped);
        }
        return false;
    }

    public final int hashCode() {
        return this.wrapped.hashCode();
    }
}
