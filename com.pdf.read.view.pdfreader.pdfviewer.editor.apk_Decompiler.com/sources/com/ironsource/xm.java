package com.ironsource;

import android.content.Context;
import android.os.Handler;
import android.view.Choreographer;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.integration.IntegrationHelper;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.qt;
import com.unity3d.mediation.LevelPlay;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00OoO0o.BsUTWEAMAI;
import oOOO0O0O.o0oo0OoO.C6607OooOoo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public class xm {
    @NotNull
    private final fj a = new fj((Handler) null, 1, (C8263OyIbF7L6XB) null);

    public static final class a extends ks {
        final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        public void a() {
            this.a.run();
        }
    }

    public static final class b extends ks {
        final /* synthetic */ Function0<Unit> a;

        public b(Function0<Unit> function0) {
            this.a = function0;
        }

        public void a() {
            this.a.invoke();
        }
    }

    @NotNull
    public final Handler a() {
        return this.a.a();
    }

    public final void b(@NotNull ks ksVar) {
        C8255OooO0o0.OooOOO0(ksVar, "safeRunnable");
        this.a.a(ksVar);
    }

    public final void c(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        a(this, (Runnable) new C6607OooOoo0(this, runnable, 1), 0, 2, (Object) null);
    }

    public final void d(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        this.a.b(runnable);
    }

    public final void e(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, runnable, 0, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void b(xm xmVar, Runnable runnable) {
        C8255OooO0o0.OooOOO0(xmVar, "this$0");
        C8255OooO0o0.OooOOO0(runnable, "$runnable");
        Choreographer.getInstance().postFrameCallback(new BsUTWEAMAI(1, xmVar, runnable));
    }

    @NotNull
    public final IronSource.AD_UNIT a(@NotNull LevelPlay.AdFormat adFormat) {
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        return com.unity3d.mediation.a.a(adFormat);
    }

    private final String a(String str, long j) {
        return "responseOrigin=" + str + ";delayTimeAfterInitProcess=" + j;
    }

    public final void b(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        a(this, (Runnable) new C6607OooOoo0(this, runnable, 0), 0, 2, (Object) null);
    }

    public final void a(long j, @NotNull qt.a aVar, long j2) {
        C8255OooO0o0.OooOOO0(aVar, "responseOrigin");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isMultipleAdUnits", 1);
        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
        String a2 = aVar.a();
        C8255OooO0o0.OooOO0o(a2, "responseOrigin.value");
        jSONObject.put(IronSourceConstants.EVENTS_EXT1, a(a2, j2));
        av.a(ac.SDK_INIT_SUCCESS, jSONObject);
    }

    public final void b(@NotNull String str, int i, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(IronSourceConstants.EVENTS_ERROR_CODE, i);
        jSONObject.putOpt("reason", str2);
        jSONObject.put("mediationAdUnitId", str);
        jSONObject.put("isMultipleAdUnits", 1);
        av.a(ac.TROUBLESHOOTING_AD_UNIT_REWARD_PARSE_ERROR, jSONObject);
    }

    public final void a(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        IntegrationHelper.validateIntegration(context.getApplicationContext());
    }

    public final void a(@NotNull ks ksVar) {
        C8255OooO0o0.OooOOO0(ksVar, "safeRunnable");
        a(this, ksVar, 0, 2, (Object) null);
    }

    public final void a(@NotNull ks ksVar, long j) {
        C8255OooO0o0.OooOOO0(ksVar, "safeRunnable");
        this.a.a(ksVar, j);
    }

    public final void a(@NotNull ps psVar, long j) {
        C8255OooO0o0.OooOOO0(psVar, "error");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(IronSourceConstants.EVENTS_ERROR_CODE, psVar.c());
        jSONObject.put("reason", psVar.d());
        jSONObject.put("isMultipleAdUnits", 1);
        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
        av.a(ac.SDK_INIT_FAILED, jSONObject);
    }

    public static /* synthetic */ void a(xm xmVar, ks ksVar, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                j = 0;
            }
            xmVar.a(ksVar, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postTask");
    }

    /* access modifiers changed from: private */
    public static final void a(xm xmVar, Runnable runnable) {
        C8255OooO0o0.OooOOO0(xmVar, "this$0");
        C8255OooO0o0.OooOOO0(runnable, "$runnable");
        xmVar.a.b(runnable);
    }

    /* access modifiers changed from: private */
    public static final void a(xm xmVar, Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(xmVar, "this$0");
        C8255OooO0o0.OooOOO0(runnable, "$runnable");
        xmVar.b(runnable);
    }

    public static /* synthetic */ void a(xm xmVar, Runnable runnable, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                j = 0;
            }
            xmVar.a(runnable, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postOnUIThread");
    }

    public static /* synthetic */ void a(xm xmVar, Function0 function0, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                j = 0;
            }
            xmVar.a((Function0<Unit>) function0, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postTask");
    }

    public final void a(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "callback");
        this.a.a(runnable);
    }

    public final void a(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(runnable), j);
    }

    public final void a(@NotNull String str, int i, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(IronSourceConstants.EVENTS_ERROR_CODE, i);
        jSONObject.putOpt("reason", str2);
        jSONObject.put("mediationAdUnitId", str);
        jSONObject.put("isMultipleAdUnits", 1);
        av.a(ac.TROUBLESHOOTING_AD_UNIT_CAPPING_PARSE_ERROR, jSONObject);
    }

    public final void a(@NotNull String str, @NotNull LevelPlay.AdFormat adFormat, int i, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, uq.d);
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(IronSourceConstants.EVENTS_ERROR_CODE, i);
        jSONObject.putOpt("reason", str2);
        jSONObject.put("placement", str);
        jSONObject.put(gm.f, adFormat.getValue());
        jSONObject.put("adf", av.b(com.unity3d.mediation.a.a(adFormat)));
        jSONObject.put("isMultipleAdUnits", 1);
        av.a(ac.TROUBLESHOOTING_PLACEMENT_CAPPING_PARSE_ERROR, jSONObject);
    }

    public final void a(@NotNull Function0<Unit> function0, long j) {
        C8255OooO0o0.OooOOO0(function0, "action");
        a((ks) new b(function0), j);
    }

    public final boolean a(@NotNull AdapterBaseInterface adapterBaseInterface, @NotNull IronSource.AD_UNIT ad_unit, @NotNull String str) {
        C8255OooO0o0.OooOOO0(adapterBaseInterface, "networkAdapter");
        C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
        C8255OooO0o0.OooOOO0(str, "providerName");
        return av.a(adapterBaseInterface, ad_unit, str);
    }

    @NotNull
    public final IronSource.AD_UNIT[] a(@NotNull LevelPlay.AdFormat... adFormatArr) {
        C8255OooO0o0.OooOOO0(adFormatArr, "adFormats");
        ArrayList arrayList = new ArrayList();
        for (LevelPlay.AdFormat a2 : adFormatArr) {
            arrayList.add(a(a2));
        }
        return (IronSource.AD_UNIT[]) arrayList.toArray(new IronSource.AD_UNIT[0]);
    }
}
