package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.UUID;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class g0 {
    @NotNull
    private final u1 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final NetworkSettings f4784b;
    @NotNull
    private final C8218SJowARcXwM c;

    public static final class a extends Lambda implements Function0<BaseAdAdapter<?, ?>> {
        final /* synthetic */ u2 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g0 f4785b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(u2 u2Var, g0 g0Var) {
            super(0);
            this.a = u2Var;
            this.f4785b = g0Var;
        }

        @Nullable
        /* renamed from: a */
        public final BaseAdAdapter<?, ?> invoke() {
            return this.a.a(this.f4785b.e(), this.f4785b.a(), this.f4785b.d());
        }
    }

    public g0(@NotNull u2 u2Var, @NotNull u1 u1Var, @NotNull NetworkSettings networkSettings) {
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        C8255OooO0o0.OooOOO0(networkSettings, xs.f5349b);
        this.a = u1Var;
        this.f4784b = networkSettings;
        this.c = HISPj7KHQ7.Wja3o2vx62(new a(u2Var, this));
    }

    @NotNull
    public final IronSource.AD_UNIT a() {
        return this.a.b().a();
    }

    @Nullable
    public final BaseAdAdapter<?, ?> b() {
        return (BaseAdAdapter) this.c.getValue();
    }

    @NotNull
    public final String c() {
        String providerName = this.f4784b.getProviderName();
        C8255OooO0o0.OooOO0o(providerName, "providerSettings.providerName");
        return providerName;
    }

    @NotNull
    public final UUID d() {
        return this.a.b().b();
    }

    @NotNull
    public final NetworkSettings e() {
        return this.f4784b;
    }
}
