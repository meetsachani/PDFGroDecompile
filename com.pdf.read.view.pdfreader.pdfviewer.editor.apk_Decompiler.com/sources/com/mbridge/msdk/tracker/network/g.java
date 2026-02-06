package com.mbridge.msdk.tracker.network;

import android.text.TextUtils;
import com.ironsource.d9;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class g {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6017b;

    public g(String str, String str2) {
        this.a = str;
        this.f6017b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.f6017b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return TextUtils.equals(this.a, gVar.a) && TextUtils.equals(this.f6017b, gVar.f6017b);
    }

    public int hashCode() {
        return this.f6017b.hashCode() + (this.a.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Header[name=");
        sb.append(this.a);
        sb.append(",value=");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.f6017b, d9.i.e);
    }
}
