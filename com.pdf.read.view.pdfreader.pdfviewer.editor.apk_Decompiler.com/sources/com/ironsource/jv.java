package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class jv {
    @Nullable
    private final String a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f4867b;
    private final boolean c;
    @Nullable
    private final Boolean d;

    public jv(@Nullable String str, boolean z, @Nullable Boolean bool, @Nullable String str2) {
        this.a = str2;
        this.f4867b = str;
        this.c = z;
        this.d = bool;
    }

    @Nullable
    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return C8255OooO0o0.OooO0o(this.d, Boolean.TRUE);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jv(String str, boolean z, Boolean bool, String str2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, z, (i & 4) != 0 ? Boolean.FALSE : bool, (i & 8) != 0 ? null : str2);
    }

    public final boolean a(@NotNull NetworkSettings networkSettings, @NotNull IronSource.AD_UNIT ad_unit) {
        C8255OooO0o0.OooOOO0(networkSettings, "networkSettings");
        C8255OooO0o0.OooOOO0(ad_unit, "adUnit");
        String str = this.f4867b;
        if (str == null || str.length() == 0) {
            return true;
        }
        qv qvVar = qv.a;
        return C8255OooO0o0.OooO0o(qvVar.a(networkSettings), this.f4867b) && qvVar.a(networkSettings, ad_unit) == this.c;
    }
}
