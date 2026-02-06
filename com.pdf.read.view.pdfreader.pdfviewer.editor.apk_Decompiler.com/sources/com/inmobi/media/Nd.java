package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public final class Nd {
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4394b;
    public final int c;
    public final int d;

    public Nd(int i, int i2, int i3, int i4) {
        this.a = i;
        this.f4394b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("left", C6083y2.a(this.a));
            jSONObject.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, C6083y2.a(this.f4394b));
            jSONObject.put(TtmlNode.RIGHT, C6083y2.a(this.c));
            jSONObject.put("bottom", C6083y2.a(this.d));
            return jSONObject;
        } catch (Exception e) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
            return new JSONObject();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Nd)) {
            return false;
        }
        Nd nd = (Nd) obj;
        return this.a == nd.a && this.f4394b == nd.f4394b && this.c == nd.c && this.d == nd.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + C0810OooO0o.Wja3o2vx62(this.c, C0810OooO0o.Wja3o2vx62(this.f4394b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets(left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.f4394b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.d, ')');
    }
}
