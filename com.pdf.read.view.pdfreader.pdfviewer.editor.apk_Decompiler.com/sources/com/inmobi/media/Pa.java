package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public final class Pa implements C5762c2 {
    public final /* synthetic */ Ya a;

    public Pa(Ya ya) {
        this.a = ya;
    }

    public final void a(String str, String str2, C6017t6 t6Var) {
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(str2, "api");
        this.a.getLandingPageHandler().a(str, str2, t6Var);
    }

    public final void b() {
        C5810f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$cp(...)");
            ((C5825g5) f5Var).a(str, "onCCTScreenDisplayed");
        }
        this.a.getListener().e(this.a);
        Ya.a(this.a, (String) null, (String) null, (String) null);
        Ya ya = this.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, "customTabOpen");
        ya.a(jSONObject);
    }

    public final void c() {
        C5810f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$cp(...)");
            ((C5825g5) f5Var).a(str, "onCCTPageLoadedSuccessfully");
        }
        this.a.m();
    }

    public final void a(C5841h6 h6Var, C6017t6 t6Var, Integer num) {
        C8255OooO0o0.OooOOO0(h6Var, "landingPageFunnelState");
        C5946o6 landingPageHandler = this.a.getLandingPageHandler();
        landingPageHandler.getClass();
        C5901l6.a(h6Var, t6Var, num, (Function2) new C5931n6(landingPageHandler));
    }

    public final void a() {
        C5810f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$cp(...)");
            ((C5825g5) f5Var).a(str, "onCCTScreenDismissed");
        }
        this.a.w();
        Ya ya = this.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, "customTabClose");
        ya.a(jSONObject);
    }

    public final void a(int i, int i2, int i3, int i4, int i5) {
        C5810f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$cp(...)");
            ((C5825g5) f5Var).a(str, "onCCTLayout");
        }
        Ya ya = this.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, "customTabLayout");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("left", C6083y2.a(i));
        jSONObject2.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, C6083y2.a(i2));
        jSONObject2.put(TtmlNode.RIGHT, C6083y2.a(i3));
        jSONObject2.put("bottom", C6083y2.a(i4));
        jSONObject2.put("state", i5);
        Unit unit = Unit.INSTANCE;
        jSONObject.put(TtmlNode.TAG_LAYOUT, jSONObject2);
        ya.a(jSONObject);
    }
}
