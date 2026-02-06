package com.inmobi.media;

import android.graphics.RectF;
import java.util.ArrayList;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class C {
    public final RectF a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f4336b;
    public final int c;
    public final int d;

    public C(RectF rectF, ArrayList arrayList, int i, int i2) {
        C8255OooO0o0.OooOOO0(rectF, "visibleRect");
        C8255OooO0o0.OooOOO0(arrayList, "obstructions");
        this.a = rectF;
        this.f4336b = arrayList;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c2 = (C) obj;
        return C8255OooO0o0.OooO0o(this.a, c2.a) && C8255OooO0o0.OooO0o(this.f4336b, c2.f4336b) && this.c == c2.c && this.d == c2.d;
    }

    public final int hashCode() {
        int hashCode = this.f4336b.hashCode();
        return Integer.hashCode(this.d) + C0810OooO0o.Wja3o2vx62(this.c, (hashCode + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExposureInputData(visibleRect=");
        sb.append(this.a);
        sb.append(", obstructions=");
        sb.append(this.f4336b);
        sb.append(", screenWidth=");
        sb.append(this.c);
        sb.append(", screenHeight=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.d, ')');
    }
}
