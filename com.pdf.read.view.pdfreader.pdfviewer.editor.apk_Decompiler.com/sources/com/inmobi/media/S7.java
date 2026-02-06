package com.inmobi.media;

import java.util.ArrayList;
import java.util.List;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public final class S7 extends D7 {
    public final String x;
    public final C8218SJowARcXwM y;

    public /* synthetic */ S7(String str, String str2, E7 e7, String str3, String str4, JSONObject jSONObject) {
        this(str, str2, e7, str3, new ArrayList(), str4, jSONObject);
    }

    public static final C6043v4 a(S7 s7, String str) {
        s7.getClass();
        return new V0(str);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public S7(String str, String str2, E7 e7, String str3, List list, String str4, JSONObject jSONObject) {
        super(str, str2, "GIF", e7, list);
        C8255OooO0o0.OooOOO0(str, "assetId");
        C8255OooO0o0.OooOOO0(str2, "assetName");
        C8255OooO0o0.OooOOO0(e7, "assetStyle");
        C8255OooO0o0.OooOOO0(str3, "url");
        C8255OooO0o0.OooOOO0(list, "trackers");
        C8255OooO0o0.OooOOO0(str4, "interactionMode");
        this.x = "S7";
        this.y = HISPj7KHQ7.Wja3o2vx62(new R7(this, str3));
        Kb.a((Runnable) new C3377HISPj7KHQ7(str3, (Object) this, (Object) jSONObject, (Comparable) str4, 24));
    }

    public static final void a(String str, S7 s7, JSONObject jSONObject, String str2) {
        C8255OooO0o0.OooOOO0(str, "$url");
        C8255OooO0o0.OooOOO0(s7, "this$0");
        C8255OooO0o0.OooOOO0(str2, "$interactionMode");
        C5864j b2 = Db.a().b(str);
        s7.e = b2 != null ? b2.c : null;
        if (jSONObject != null) {
            s7.g = str2;
        }
    }
}
