package com.ironsource.mediationsdk;

import com.ironsource.f5;
import com.ironsource.mediationsdk.IronSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class i {
    @NotNull
    private final IronSource.AD_UNIT a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<f5> f4954b = new ArrayList<>();
    private boolean c;
    @NotNull
    private String d = "";
    private boolean e;
    @NotNull
    private Map<String, Object> f = new HashMap();
    @NotNull
    private List<String> g = new ArrayList();
    private int h = -1;
    @Nullable
    private h i;
    @Nullable
    private IronSourceSegment j;
    @NotNull
    private String k = "";
    @Nullable
    private ISBannerSize l;
    private boolean m;
    private boolean n;
    private boolean o;
    @Nullable
    private String p;
    @Nullable
    private String q;
    @Nullable
    private Boolean r;
    @Nullable
    private Double s;

    public i(@NotNull IronSource.AD_UNIT ad_unit) {
        C8255OooO0o0.OooOOO0(ad_unit, "adUnit");
        this.a = ad_unit;
    }

    @C8197BsUTWEAMAI
    public static /* synthetic */ void i() {
    }

    @C8197BsUTWEAMAI
    public static /* synthetic */ void m() {
    }

    @NotNull
    public final IronSource.AD_UNIT a() {
        return this.a;
    }

    @Nullable
    public final String b() {
        return this.q;
    }

    @NotNull
    public final IronSource.AD_UNIT c() {
        return this.a;
    }

    @Nullable
    public final String d() {
        return this.p;
    }

    @Nullable
    public final h e() {
        return this.i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.a == ((i) obj).a;
    }

    @Nullable
    public final ISBannerSize f() {
        return this.l;
    }

    @Nullable
    public final Double g() {
        return this.s;
    }

    @NotNull
    public final Map<String, Object> h() {
        return this.f;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public final String j() {
        return this.d;
    }

    @NotNull
    public final ArrayList<f5> k() {
        return this.f4954b;
    }

    @NotNull
    public final List<String> l() {
        return this.g;
    }

    @Nullable
    public final IronSourceSegment n() {
        return this.j;
    }

    public final int o() {
        return this.h;
    }

    public final boolean p() {
        return this.n;
    }

    public final boolean q() {
        return this.o;
    }

    @NotNull
    public final String r() {
        return this.k;
    }

    public final boolean s() {
        return this.m;
    }

    public final boolean t() {
        return this.e;
    }

    @NotNull
    public String toString() {
        return "AuctionRequestParams(adUnit=" + this.a + ')';
    }

    @Nullable
    public final Boolean u() {
        return this.r;
    }

    public final boolean v() {
        return this.c;
    }

    @NotNull
    public final i a(@NotNull IronSource.AD_UNIT ad_unit) {
        C8255OooO0o0.OooOOO0(ad_unit, "adUnit");
        return new i(ad_unit);
    }

    public final void b(@Nullable String str) {
        this.p = str;
    }

    public final void c(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.d = str;
    }

    public final void d(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.k = str;
    }

    public final void e(boolean z) {
        this.o = z;
    }

    public static /* synthetic */ i a(i iVar, IronSource.AD_UNIT ad_unit, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            ad_unit = iVar.a;
        }
        return iVar.a(ad_unit);
    }

    public final void b(boolean z) {
        this.e = z;
    }

    public final void c(boolean z) {
        this.c = z;
    }

    public final void d(boolean z) {
        this.n = z;
    }

    public final void a(int i2) {
        this.h = i2;
    }

    public final void a(@NotNull f5 f5Var) {
        C8255OooO0o0.OooOOO0(f5Var, "instanceInfo");
        this.f4954b.add(f5Var);
    }

    public final void a(@Nullable ISBannerSize iSBannerSize) {
        this.l = iSBannerSize;
    }

    public final void a(@Nullable IronSourceSegment ironSourceSegment) {
        this.j = ironSourceSegment;
    }

    public final void a(@Nullable h hVar) {
        this.i = hVar;
    }

    public final void a(@Nullable Boolean bool) {
        this.r = bool;
    }

    public final void a(@Nullable Double d2) {
        this.s = d2;
    }

    public final void a(@Nullable String str) {
        this.q = str;
    }

    public final void a(@NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(list, "<set-?>");
        this.g = list;
    }

    public final void a(@NotNull Map<String, Object> map) {
        C8255OooO0o0.OooOOO0(map, "<set-?>");
        this.f = map;
    }

    public final void a(boolean z) {
        this.m = z;
    }
}
