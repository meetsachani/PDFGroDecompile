package oOOO0O0O.o0O00o0o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.HISPj7KHQ7;
import java.security.MessageDigest;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4728OooO0O0;

public final class OooOOO0 implements C4728OooO0O0 {
    private final boolean isRequired;
    private final C4728OooO0O0 wrapped;

    public OooOOO0(C4728OooO0O0 oooO0O0, boolean z) {
        this.wrapped = oooO0O0;
        this.isRequired = z;
    }

    public final void HISPj7KHQ7(MessageDigest messageDigest) {
        this.wrapped.HISPj7KHQ7(messageDigest);
    }

    public final C3627OooOoo Wja3o2vx62(Context context, C3627OooOoo oooOoo, int i, int i2) {
        DxDJysLV5r eyd3OXAZgV = HISPj7KHQ7.HISPj7KHQ7(context).eyd3OXAZgV();
        Drawable drawable = (Drawable) oooOoo.get();
        C3718BsUTWEAMAI HISPj7KHQ7 = C3730OooOO0o.HISPj7KHQ7(eyd3OXAZgV, drawable, i, i2);
        if (HISPj7KHQ7 != null) {
            C3627OooOoo Wja3o2vx62 = this.wrapped.Wja3o2vx62(context, HISPj7KHQ7, i, i2);
            if (!Wja3o2vx62.equals(HISPj7KHQ7)) {
                return new C3736OooOo0O(context.getResources(), Wja3o2vx62);
            }
            Wja3o2vx62.HISPj7KHQ7();
            return oooOoo;
        } else if (!this.isRequired) {
            return oooOoo;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof OooOOO0) {
            return this.wrapped.equals(((OooOOO0) obj).wrapped);
        }
        return false;
    }

    public final int hashCode() {
        return this.wrapped.hashCode();
    }
}
