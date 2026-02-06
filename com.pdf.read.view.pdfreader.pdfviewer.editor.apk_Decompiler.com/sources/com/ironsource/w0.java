package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.InitListener;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class w0 implements v0 {
    @NotNull
    private final so a;

    public static final class a implements pp {
        final /* synthetic */ ti a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InitListener f5307b;

        public a(ti tiVar, InitListener initListener) {
            this.a = tiVar;
            this.f5307b = initListener;
        }

        public void onFail(@NotNull nh nhVar) {
            C8255OooO0o0.OooOOO0(nhVar, "error");
            IronLog ironLog = IronLog.ADAPTER_API;
            ironLog.verbose("initSDKWithNetworkConfigurations error: " + nhVar);
            this.f5307b.onInitFailed(wb.a.a(new IronSourceError(nhVar.a(), nhVar.b())));
        }

        public void onSuccess() {
            IronLog ironLog = IronLog.ADAPTER_API;
            ironLog.verbose("initSDKWithNetworkConfigurations success");
            StringBuilder sb = new StringBuilder("controllerURL = ");
            u0 e = this.a.e();
            Integer num = null;
            sb.append(e != null ? e.c() : null);
            ironLog.verbose(sb.toString());
            StringBuilder sb2 = new StringBuilder("controllerConfig = ");
            u0 e2 = this.a.e();
            sb2.append(e2 != null ? e2.a() : null);
            ironLog.verbose(sb2.toString());
            StringBuilder sb3 = new StringBuilder("debugMode = ");
            u0 e3 = this.a.e();
            if (e3 != null) {
                num = Integer.valueOf(e3.b());
            }
            sb3.append(num);
            ironLog.verbose(sb3.toString());
            ironLog.verbose("applicationKey = " + this.a.d());
            ironLog.verbose("userId = " + this.a.h());
            this.f5307b.onInitSuccess();
        }
    }

    public w0(@NotNull so soVar) {
        C8255OooO0o0.OooOOO0(soVar, "networkInitApi");
        this.a = soVar;
    }

    public void a(@NotNull Context context, @NotNull ti tiVar, @NotNull InitListener initListener) {
        JSONObject a2;
        String c;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(tiVar, "initConfig");
        C8255OooO0o0.OooOOO0(initListener, "initListener");
        so soVar = this.a;
        u0 e = tiVar.e();
        soVar.a(e != null ? e.b() : 0);
        u0 e2 = tiVar.e();
        if (!(e2 == null || (c = e2.c()) == null)) {
            this.a.b(c);
        }
        u0 e3 = tiVar.e();
        if (!(e3 == null || (a2 = e3.a()) == null)) {
            so soVar2 = this.a;
            String jSONObject = a2.toString();
            C8255OooO0o0.OooOO0o(jSONObject, "applicationConfig.toString()");
            soVar2.a(jSONObject);
        }
        Map<String, String> a3 = new qo().a();
        this.a.a((pp) new a(tiVar, initListener));
        this.a.a(context, tiVar.d(), tiVar.h(), a3);
    }
}
