package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.unity3d.mediation.LevelPlay;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class zq {
    /* access modifiers changed from: private */
    @NotNull
    public final u2 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<bp> f5391b;
    @NotNull
    private final u1 c;
    @NotNull
    private final IronSource.AD_UNIT d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.unity3d.mediation.LevelPlay$AdFormat[] r0 = com.unity3d.mediation.LevelPlay.AdFormat.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.unity3d.mediation.LevelPlay$AdFormat r1 = com.unity3d.mediation.LevelPlay.AdFormat.REWARDED     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.unity3d.mediation.LevelPlay$AdFormat r1 = com.unity3d.mediation.LevelPlay.AdFormat.INTERSTITIAL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.unity3d.mediation.LevelPlay$AdFormat r1 = com.unity3d.mediation.LevelPlay.AdFormat.BANNER     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.unity3d.mediation.LevelPlay$AdFormat r1 = com.unity3d.mediation.LevelPlay.AdFormat.NATIVE_AD     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.zq.a.<clinit>():void");
        }
    }

    public static final class b extends ks {
        final /* synthetic */ zq a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ NetworkSettings f5392b;
        final /* synthetic */ AdapterBaseInterface c;
        final /* synthetic */ AdData d;

        public b(zq zqVar, NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface, AdData adData) {
            this.a = zqVar;
            this.f5392b = networkSettings;
            this.c = adapterBaseInterface;
            this.d = adData;
        }

        public void a() {
            zq zqVar = this.a;
            NetworkSettings networkSettings = this.f5392b;
            AdapterBaseInterface adapterBaseInterface = this.c;
            C8255OooO0o0.OooOO0o(adapterBaseInterface, "networkAdapter");
            zqVar.a(networkSettings, adapterBaseInterface, this.d);
        }

        public void a(@NotNull Throwable th) {
            C8255OooO0o0.OooOOO0(th, "t");
            lw h = this.a.a.e().h();
            h.g("initProvider - exception while calling networkAdapter.init with " + this.f5392b.getProviderName() + " - " + th);
        }
    }

    public zq(@NotNull u2 u2Var, @NotNull LevelPlay.AdFormat adFormat, @NotNull List<bp> list, @NotNull u1 u1Var) {
        C8255OooO0o0.OooOOO0(u2Var, "adUnitTools");
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        C8255OooO0o0.OooOOO0(list, "providers");
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        this.a = u2Var;
        this.f5391b = list;
        this.c = u1Var;
        this.d = a(adFormat);
    }

    private final IronSource.AD_UNIT a(LevelPlay.AdFormat adFormat) {
        int i = a.a[adFormat.ordinal()];
        if (i == 1) {
            return IronSource.AD_UNIT.REWARDED_VIDEO;
        }
        if (i == 2) {
            return IronSource.AD_UNIT.INTERSTITIAL;
        }
        if (i == 3) {
            return IronSource.AD_UNIT.BANNER;
        }
        if (i == 4) {
            return IronSource.AD_UNIT.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void a() {
        IronLog.INTERNAL.verbose(m1.a(this.a, (String) null, (String) null, 3, (Object) null));
        UUID randomUUID = UUID.randomUUID();
        for (bp f : this.f5391b) {
            NetworkSettings f2 = f.f();
            AdapterBaseInterface b2 = c.b().b(f2, this.d, randomUUID);
            if (a(f2, b2)) {
                bv.a(bv.a, new b(this, f2, b2, this.c.a(f2)), 0, 2, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface, AdData adData) {
        a("Start initializing provider %s on thread %s", networkSettings);
        adapterBaseInterface.init(adData, ContextProvider.getInstance().getApplicationContext(), (NetworkInitializationListener) null);
        a("Done initializing provider %s on thread %s", networkSettings);
    }

    private final void a(String str, NetworkSettings networkSettings) {
        IronLog.INTERNAL.verbose(m1.a(this.a, String.format(str, Arrays.copyOf(new Object[]{networkSettings.getProviderInstanceName(), Thread.currentThread().getName()}, 2)), (String) null, 2, (Object) null));
    }

    private final boolean a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (adapterBaseInterface == null) {
            return false;
        }
        u2 u2Var = this.a;
        IronSource.AD_UNIT ad_unit = this.d;
        String providerInstanceName = networkSettings.getProviderInstanceName();
        C8255OooO0o0.OooOO0o(providerInstanceName, "providerSettings.providerInstanceName");
        if (u2Var.a(adapterBaseInterface, ad_unit, providerInstanceName)) {
            return false;
        }
        return networkSettings.shouldEarlyInit() || networkSettings.isIronSource() || networkSettings.isBidder(this.d);
    }
}
