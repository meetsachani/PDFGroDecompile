package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.p;
import com.ironsource.u0;
import com.unity3d.ironsourceads.InitListener;
import com.unity3d.ironsourceads.InitRequest;
import com.unity3d.ironsourceads.IronSourceAds;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class ck {
    @NotNull
    public static final ck a = new ck();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final bj f4669b = new bj();

    public static final class a implements InitListener {
        public void onInitFailed(@NotNull IronSourceError ironSourceError) {
            C8255OooO0o0.OooOOO0(ironSourceError, "error");
        }

        public void onInitSuccess() {
        }
    }

    public static final class b implements ts {
        final /* synthetic */ Context a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ib f4670b;
        final /* synthetic */ InitListener c;

        public b(Context context, ib ibVar, InitListener initListener) {
            this.a = context;
            this.f4670b = ibVar;
            this.c = initListener;
        }

        public void a(@NotNull ns nsVar) {
            C8255OooO0o0.OooOOO0(nsVar, "sdkConfig");
            ck.a.a(this.a, nsVar.d(), this.f4670b, this.c);
        }

        public void a(@NotNull ps psVar) {
            C8255OooO0o0.OooOOO0(psVar, "error");
            ck.a.a(this.c, this.f4670b, psVar);
        }
    }

    private ck() {
    }

    /* access modifiers changed from: private */
    public final void a(Context context, qt qtVar, ib ibVar, InitListener initListener) {
        String r = p.j().r();
        ti f = qtVar.f();
        C8255OooO0o0.OooOO0o(f, "serverResponse.initialConfiguration");
        NetworkSettings b2 = qtVar.k().b("IronSource");
        C8255OooO0o0.OooOO0o(b2, "serverResponse.providerS…s.IRONSOURCE_CONFIG_NAME)");
        JSONObject interstitialSettings = b2.getInterstitialSettings();
        C8255OooO0o0.OooOO0o(interstitialSettings, "networkSettings.interstitialSettings");
        f.a((u0) new u0.a(interstitialSettings));
        f.a(ConfigFile.getConfigFile().getPluginType());
        f.b(r);
        new w0(new to()).a(context, f, new a());
        a(qtVar, ibVar, initListener);
    }

    public final void a(@NotNull Context context, @NotNull InitRequest initRequest, @NotNull InitListener initListener) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(initRequest, "initRequest");
        C8255OooO0o0.OooOOO0(initListener, "initializationListener");
        IronLog ironLog = IronLog.API;
        ironLog.info("IronSourceAds.init() appkey: " + initRequest.getAppKey() + ", legacyAdFormats: " + initRequest.getLegacyAdFormats() + ", context: " + context.getClass().getSimpleName());
        f4669b.a((Runnable) new C3429HISPj7KHQ7(initRequest, 29, context, initListener));
    }

    /* access modifiers changed from: private */
    public static final void a(ps psVar, InitListener initListener) {
        C8255OooO0o0.OooOOO0(psVar, "$error");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InitListener.onInitFailed() error " + psVar);
        if (initListener != null) {
            initListener.onInitFailed(f4669b.a(psVar));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = r0.e();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a(com.ironsource.qt r4, com.ironsource.ib r5, com.unity3d.ironsourceads.InitListener r6) {
        /*
            r3 = this;
            com.ironsource.u8 r0 = r4.c()
            com.ironsource.z3 r0 = r0.b()
            if (r0 == 0) goto L_0x0015
            com.ironsource.i4 r0 = r0.e()
            if (r0 == 0) goto L_0x0015
            java.util.Map r0 = r0.b()
            goto L_0x0016
        L_0x0015:
            r0 = 0
        L_0x0016:
            com.ironsource.pn r1 = new com.ironsource.pn
            r1.<init>()
            r2 = 1
            r1.a(r0, r2)
            com.ironsource.mediationsdk.p r0 = com.ironsource.mediationsdk.p.j()
            java.lang.String r0 = r0.r()
            com.ironsource.mo$a r1 = com.ironsource.mo.e
            com.ironsource.mo r1 = r1.a()
            com.ironsource.er r2 = r4.k()
            r1.a((com.ironsource.er) r2)
            com.ironsource.u8 r2 = r4.c()
            r1.a((com.ironsource.u8) r2)
            java.lang.String r2 = "sessionId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            r1.a((java.lang.String) r0)
            r1.g()
            long r0 = com.ironsource.ib.a(r5)
            com.ironsource.bj r5 = f4669b
            com.ironsource.qt$a r4 = r4.h()
            java.lang.String r2 = "serverResponse.origin"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r2)
            r5.a((long) r0, (com.ironsource.qt.a) r4)
            oOOO0O0O.o0oo0OOO.cWbN6pumKk r4 = new oOOO0O0O.o0oo0OOO.cWbN6pumKk
            r0 = 20
            r4.<init>(r6, r0)
            r5.b(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ck.a(com.ironsource.qt, com.ironsource.ib, com.unity3d.ironsourceads.InitListener):void");
    }

    /* access modifiers changed from: private */
    public static final void a(InitListener initListener) {
        IronLog.CALLBACK.info("InitListener.onInitSuccess()");
        if (initListener != null) {
            initListener.onInitSuccess();
        }
    }

    /* access modifiers changed from: private */
    public final void a(InitListener initListener, ib ibVar, ps psVar) {
        long a2 = ib.a(ibVar);
        bj bjVar = f4669b;
        bjVar.a(psVar, a2);
        bjVar.b(new C6530OooOO0o(24, (Object) psVar, (Object) initListener));
    }

    /* access modifiers changed from: private */
    public static final void a(InitRequest initRequest, Context context, InitListener initListener) {
        C8255OooO0o0.OooOOO0(initRequest, "$initRequest");
        C8255OooO0o0.OooOOO0(context, "$context");
        C8255OooO0o0.OooOOO0(initListener, "$initializationListener");
        ib ibVar = new ib();
        ct.a.c(context, new vs(initRequest.getAppKey(), (String) null, C8179OooO0oO.o00000(f4669b.a((List<? extends IronSourceAds.AdFormat>) initRequest.getLegacyAdFormats())), 2, (C8263OyIbF7L6XB) null), new b(context, ibVar, initListener));
    }

    public final void a(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        p.j().a(str, (List<String>) arrayList);
    }
}
