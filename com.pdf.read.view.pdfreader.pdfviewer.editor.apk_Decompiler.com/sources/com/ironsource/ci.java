package com.ironsource;

import android.view.View;
import com.ironsource.d9;
import com.ironsource.yh;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class ci {
    @NotNull
    private yh a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private View f4667b;
    @Nullable
    private View c;
    @Nullable
    private View d;
    @Nullable
    private View e;
    @Nullable
    private View f;
    @Nullable
    private View g;
    @NotNull
    private View h;
    @Nullable
    private a i;

    public interface a {
        void a(@NotNull b bVar);

        void a(@NotNull zw zwVar);
    }

    public enum b {
        Title("title"),
        Advertiser(d9.h.F0),
        Body("body"),
        Cta("cta"),
        Icon("icon"),
        Container("container"),
        PrivacyIcon(d9.h.J0);
        
        @NotNull
        private final String a;

        private b(String str) {
            this.a = str;
        }

        @NotNull
        public final String b() {
            return this.a;
        }
    }

    public static final class c implements yh.a {
        final /* synthetic */ ci a;

        public c(ci ciVar) {
            this.a = ciVar;
        }

        public void a(@NotNull zw zwVar) {
            C8255OooO0o0.OooOOO0(zwVar, "viewVisibilityParams");
            a n = this.a.n();
            if (n != null) {
                n.a(zwVar);
            }
        }
    }

    public ci(@NotNull yh yhVar, @Nullable View view, @Nullable View view2, @Nullable View view3, @Nullable View view4, @Nullable View view5, @Nullable View view6, @NotNull View view7) {
        C8255OooO0o0.OooOOO0(yhVar, "containerView");
        C8255OooO0o0.OooOOO0(view7, "privacyIconView");
        this.a = yhVar;
        this.f4667b = view;
        this.c = view2;
        this.d = view3;
        this.e = view4;
        this.f = view5;
        this.g = view6;
        this.h = view7;
        r();
        s();
    }

    public static /* synthetic */ ci a(ci ciVar, yh yhVar, View view, View view2, View view3, View view4, View view5, View view6, View view7, int i2, Object obj) {
        ci ciVar2 = ciVar;
        int i3 = i2;
        return ciVar.a((i3 & 1) != 0 ? ciVar2.a : yhVar, (i3 & 2) != 0 ? ciVar2.f4667b : view, (i3 & 4) != 0 ? ciVar2.c : view2, (i3 & 8) != 0 ? ciVar2.d : view3, (i3 & 16) != 0 ? ciVar2.e : view4, (i3 & 32) != 0 ? ciVar2.f : view5, (i3 & 64) != 0 ? ciVar2.g : view6, (i3 & 128) != 0 ? ciVar2.h : view7);
    }

    private final void r() {
        a(this, this.f4667b, b.Title);
        a(this, this.c, b.Advertiser);
        a(this, this.e, b.Body);
        a(this, this.g, b.Cta);
        a(this, this.d, b.Icon);
        a(this, (View) this.a, b.Container);
        a(this, this.h, b.PrivacyIcon);
    }

    private final void s() {
        this.a.setListener$mediationsdk_release(new c(this));
    }

    @Nullable
    public final View b() {
        return this.f4667b;
    }

    @Nullable
    public final View c() {
        return this.c;
    }

    @Nullable
    public final View d() {
        return this.d;
    }

    @Nullable
    public final View e() {
        return this.e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci)) {
            return false;
        }
        ci ciVar = (ci) obj;
        return C8255OooO0o0.OooO0o(this.a, ciVar.a) && C8255OooO0o0.OooO0o(this.f4667b, ciVar.f4667b) && C8255OooO0o0.OooO0o(this.c, ciVar.c) && C8255OooO0o0.OooO0o(this.d, ciVar.d) && C8255OooO0o0.OooO0o(this.e, ciVar.e) && C8255OooO0o0.OooO0o(this.f, ciVar.f) && C8255OooO0o0.OooO0o(this.g, ciVar.g) && C8255OooO0o0.OooO0o(this.h, ciVar.h);
    }

    @Nullable
    public final View f() {
        return this.f;
    }

    @Nullable
    public final View g() {
        return this.g;
    }

    @NotNull
    public final View h() {
        return this.h;
    }

    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        View view = this.f4667b;
        int i2 = 0;
        int hashCode2 = (hashCode + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.c;
        int hashCode3 = (hashCode2 + (view2 == null ? 0 : view2.hashCode())) * 31;
        View view3 = this.d;
        int hashCode4 = (hashCode3 + (view3 == null ? 0 : view3.hashCode())) * 31;
        View view4 = this.e;
        int hashCode5 = (hashCode4 + (view4 == null ? 0 : view4.hashCode())) * 31;
        View view5 = this.f;
        int hashCode6 = (hashCode5 + (view5 == null ? 0 : view5.hashCode())) * 31;
        View view6 = this.g;
        if (view6 != null) {
            i2 = view6.hashCode();
        }
        return this.h.hashCode() + ((hashCode6 + i2) * 31);
    }

    @Nullable
    public final View i() {
        return this.c;
    }

    @Nullable
    public final View j() {
        return this.e;
    }

    @NotNull
    public final yh k() {
        return this.a;
    }

    @Nullable
    public final View l() {
        return this.g;
    }

    @Nullable
    public final View m() {
        return this.d;
    }

    @Nullable
    public final a n() {
        return this.i;
    }

    @Nullable
    public final View o() {
        return this.f;
    }

    @NotNull
    public final View p() {
        return this.h;
    }

    @Nullable
    public final View q() {
        return this.f4667b;
    }

    @NotNull
    public final JSONObject t() {
        boolean z = false;
        JSONObject put = new JSONObject().put("title", this.f4667b != null).put(d9.h.F0, this.c != null).put("body", this.e != null).put("cta", this.g != null).put("media", this.f != null);
        if (this.d != null) {
            z = true;
        }
        JSONObject put2 = put.put("icon", z);
        C8255OooO0o0.OooOO0o(put2, "JSONObject()\n        .pu…\"icon\", iconView != null)");
        return put2;
    }

    @NotNull
    public String toString() {
        return "ISNNativeAdViewHolder(containerView=" + this.a + ", titleView=" + this.f4667b + ", advertiserView=" + this.c + ", iconView=" + this.d + ", bodyView=" + this.e + ", mediaView=" + this.f + ", ctaView=" + this.g + ", privacyIconView=" + this.h + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ci(yh yhVar, View view, View view2, View view3, View view4, View view5, View view6, View view7, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(yhVar, (i2 & 2) != 0 ? null : view, (i2 & 4) != 0 ? null : view2, (i2 & 8) != 0 ? null : view3, (i2 & 16) != 0 ? null : view4, (i2 & 32) != 0 ? null : view5, (i2 & 64) != 0 ? null : view6, view7);
    }

    @NotNull
    public final ci a(@NotNull yh yhVar, @Nullable View view, @Nullable View view2, @Nullable View view3, @Nullable View view4, @Nullable View view5, @Nullable View view6, @NotNull View view7) {
        C8255OooO0o0.OooOOO0(yhVar, "containerView");
        View view8 = view7;
        C8255OooO0o0.OooOOO0(view8, "privacyIconView");
        return new ci(yhVar, view, view2, view3, view4, view5, view6, view8);
    }

    public final void b(@Nullable View view) {
        this.e = view;
    }

    public final void c(@Nullable View view) {
        this.g = view;
    }

    public final void d(@Nullable View view) {
        this.d = view;
    }

    public final void e(@Nullable View view) {
        this.f = view;
    }

    public final void f(@NotNull View view) {
        C8255OooO0o0.OooOOO0(view, "<set-?>");
        this.h = view;
    }

    public final void g(@Nullable View view) {
        this.f4667b = view;
    }

    @NotNull
    public final yh a() {
        return this.a;
    }

    public final void a(@Nullable View view) {
        this.c = view;
    }

    public final void a(@Nullable a aVar) {
        this.i = aVar;
    }

    private static final void a(ci ciVar, View view, b bVar) {
        if (view != null) {
            view.setOnClickListener(new HISPj7KHQ7(3, ciVar, bVar));
        }
    }

    /* access modifiers changed from: private */
    public static final void a(ci ciVar, b bVar, View view) {
        C8255OooO0o0.OooOOO0(ciVar, "this$0");
        C8255OooO0o0.OooOOO0(bVar, "$viewName");
        a aVar = ciVar.i;
        if (aVar != null) {
            aVar.a(bVar);
        }
    }

    public final void a(@NotNull yh yhVar) {
        C8255OooO0o0.OooOOO0(yhVar, "<set-?>");
        this.a = yhVar;
    }
}
