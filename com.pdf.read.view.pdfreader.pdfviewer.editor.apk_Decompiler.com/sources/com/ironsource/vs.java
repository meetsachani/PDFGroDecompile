package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class vs {
    @NotNull
    private final String a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f5302b;
    @NotNull
    private final List<IronSource.AD_UNIT> c;

    public vs(@NotNull String str, @Nullable String str2, @NotNull List<IronSource.AD_UNIT> list) {
        C8255OooO0o0.OooOOO0(str, "appKey");
        C8255OooO0o0.OooOOO0(list, "legacyAdFormats");
        this.a = str;
        this.f5302b = str2;
        this.c = list;
    }

    public static /* synthetic */ vs a(vs vsVar, String str, String str2, List<IronSource.AD_UNIT> list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vsVar.a;
        }
        if ((i & 2) != 0) {
            str2 = vsVar.f5302b;
        }
        if ((i & 4) != 0) {
            list = vsVar.c;
        }
        return vsVar.a(str, str2, list);
    }

    @Nullable
    public final String b() {
        return this.f5302b;
    }

    @NotNull
    public final List<IronSource.AD_UNIT> c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    @NotNull
    public final List<IronSource.AD_UNIT> e() {
        return this.c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vs)) {
            return false;
        }
        vs vsVar = (vs) obj;
        return C8255OooO0o0.OooO0o(this.a, vsVar.a) && C8255OooO0o0.OooO0o(this.f5302b, vsVar.f5302b) && C8255OooO0o0.OooO0o(this.c, vsVar.c);
    }

    @Nullable
    public final String f() {
        return this.f5302b;
    }

    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.f5302b;
        return this.c.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @NotNull
    public String toString() {
        return "SdkInitRequest(appKey=" + this.a + ", userId=" + this.f5302b + ", legacyAdFormats=" + this.c + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vs(String str, String str2, List list, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, (i & 2) != 0 ? null : str2, list);
    }

    @NotNull
    public final vs a(@NotNull String str, @Nullable String str2, @NotNull List<IronSource.AD_UNIT> list) {
        C8255OooO0o0.OooOOO0(str, "appKey");
        C8255OooO0o0.OooOOO0(list, "legacyAdFormats");
        return new vs(str, str2, list);
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final void a(@NotNull List<? extends IronSource.AD_UNIT> list) {
        C8255OooO0o0.OooOOO0(list, "adFormats");
        this.c.clear();
        this.c.addAll(list);
    }
}
