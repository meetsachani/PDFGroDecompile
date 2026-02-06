package oOOO0O0O.o0o000OO;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.OnAdInspectorClosedListener;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.google.firebase.inappmessaging.FirebaseInAppMessaging;
import com.google.firebase.inappmessaging.internal.AnalyticsEventsManager;
import com.google.firebase.inappmessaging.internal.MetricsLoggerClient;
import com.google.firebase.inappmessaging.internal.ProgramaticContextualTriggers;
import com.google.firebase.inappmessaging.internal.ProxyAnalyticsConnector;
import com.google.firebase.inappmessaging.internal.TestDeviceHelper;
import com.google.firebase.inappmessaging.internal.injection.modules.ProgrammaticContextualTriggerFlowableModule;
import com.google.firebase.inappmessaging.internal.injection.modules.TransportClientModule;
import com.google.firebase.inappmessaging.model.TriggeredInAppMessage;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.sessions.EventGDTLogger;
import com.google.firebase.sessions.SessionEvent;
import com.grow.common.utilities.ads.AdModuleController;
import com.ironsource.a0;
import com.ironsource.c0;
import com.ironsource.g0;
import com.ironsource.ho;
import com.ironsource.l6;
import com.ironsource.mediationsdk.p;
import com.ironsource.n6;
import com.ironsource.ot;
import com.ironsource.qd;
import com.ironsource.v5;
import com.ironsource.z;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.PermissionActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.SplashAdController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.feature.deeplink.DeepLinkActivity;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.o000Oooo.C1526OooOo0o;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o000o000.C1582Wja3o2vx62;
import oOOO0O0O.o0OOOo.C4046SJowARcXwM;
import oOOO0O0O.o0OOOo.C4048cWbN6pumKk;
import oOOO0O0O.o0OOOoOo.C4100OooOOo;
import oOOO0O0O.o0Ooo0O.C5327HISPj7KHQ7;
import oOOO0O0O.o0o00oOO.C5567OooO0o;
import oOOO0O0O.o0oOO0Oo.C5588OooO00o;
import oOOO0O0O.o0oOO0Oo.C5592OooO0o;
import oOOO0O0O.o0oooOoO.C7064OooOoOO;
import oOOO0O0O.o0oooo00.C7110OooO00o;
import oOOO0O0O.oO000.OyIbF7L6XB;
import oOOO0O0O.oO000o.C7234Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7799R7N8DF4OVS;
import oOOO0O0O.oO0OOO0.C7802cWbN6pumKk;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00ooo.C9920Wja3o2vx62;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.internal.Util;

/* renamed from: oOOO0O0O.o0o000OO.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C4762BsUTWEAMAI implements Continuation, C7869cWbN6pumKk, Deferred.DeferredHandler, C7802cWbN6pumKk, ProgramaticContextualTriggers.Listener, MetricsLoggerClient.EngagementMetricsLoggerInterface, C4048cWbN6pumKk, SuccessContinuation, OnAdInspectorClosedListener, C1582Wja3o2vx62, c0, p.c, n6, HISPj7KHQ7, C1526OooOo0o, OnSuccessListener, C5592OooO0o, EventListener.Factory {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4762BsUTWEAMAI(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public void HISPj7KHQ7(Object obj) {
        Object obj2 = this.o0000OO;
        ActivityResult activityResult = (ActivityResult) obj;
        switch (this.o0000OO0) {
            case 19:
                int i = PermissionActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(activityResult, "result");
                PermissionActivity permissionActivity = (PermissionActivity) obj2;
                C7064OooOoOO oooOoOO = new C7064OooOoOO(permissionActivity, 1);
                permissionActivity.getClass();
                SplashAdController.showSplashInterstitialAd$default(SplashAdController.INSTANCE, permissionActivity, true, (String) null, oooOoOO, 4, (Object) null);
                return;
            default:
                int i2 = DeepLinkActivity.o0000OO;
                C8255OooO0o0.OooOOO0(activityResult, "result");
                DeepLinkActivity deepLinkActivity = (DeepLinkActivity) obj2;
                Intent intent = new Intent(deepLinkActivity, HomeActivity.class);
                Unit unit = Unit.INSTANCE;
                deepLinkActivity.startActivity(intent, (Bundle) null);
                deepLinkActivity.finishAffinity();
                return;
        }
    }

    public oo0o0Oo OooO0o(View view, oo0o0Oo oo0o0oo) {
        OyIbF7L6XB.HISPj7KHQ7((OyIbF7L6XB) this.o0000OO, view, oo0o0oo);
        return oo0o0oo;
    }

    public l6 a(boolean z) {
        return v5.a((v5) this.o0000OO, z);
    }

    public void accept(Object obj) {
        switch (this.o0000OO0) {
            case 2:
                ((FirebaseInAppMessaging) this.o0000OO).triggerInAppMessage((TriggeredInAppMessage) obj);
                return;
            case 3:
                ((AnalyticsEventsManager) this.o0000OO).updateContextualTriggers((C5567OooO0o) obj);
                return;
            default:
                ((TestDeviceHelper) this.o0000OO).processCampaignFetch((C5567OooO0o) obj);
                return;
        }
    }

    public Object apply(Object obj) {
        return ((EventGDTLogger) this.o0000OO).encode((SessionEvent) obj);
    }

    public EventListener create(Call call) {
        return Util.m4591asFactory$lambda8((EventListener) this.o0000OO, call);
    }

    public void eyd3OXAZgV(C5588OooO00o oooO00o, int i) {
        C7110OooO00o OooO0oo = ((C7234Wja3o2vx62) this.o0000OO).OooO0oo();
        oooO00o.OooO0o0(OooO0oo != null ? OooO0oo.OooO0O0(i) : null);
    }

    public void handle(Provider provider) {
        ((ProxyAnalyticsConnector) this.o0000OO).lambda$new$0(provider);
    }

    public void logEvent(byte[] bArr) {
        TransportClientModule.lambda$providesMetricsLoggerClient$1((C4100OooOOo) ((C4046SJowARcXwM) this.o0000OO), bArr);
    }

    public void onAdInspectorClosed(AdInspectorError adInspectorError) {
        AdModuleController.loadAdOpenInspector$lambda$6((Function2) this.o0000OO, adInspectorError);
    }

    public void onEventTrigger(String str) {
        ((C7799R7N8DF4OVS) this.o0000OO).onNext(str);
    }

    public void onSuccess(Object obj) {
        switch (this.o0000OO0) {
            case 21:
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.inappupdate.HISPj7KHQ7.Wja3o2vx62((com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.inappupdate.HISPj7KHQ7) this.o0000OO, (C5327HISPj7KHQ7) obj);
                return;
            default:
                C9920Wja3o2vx62.m4455updateAppSetID$lambda4((C9920Wja3o2vx62) this.o0000OO, (AppSetIdInfo) obj);
                return;
        }
    }

    public void subscribe(C7799R7N8DF4OVS r7n8df4ovs) {
        ((ProgrammaticContextualTriggerFlowableModule) this.o0000OO).lambda$providesProgramaticContextualTriggerStream$1(r7n8df4ovs);
    }

    public Task then(Object obj) {
        return Tasks.forResult((ConfigFetchHandler.FetchResponse) this.o0000OO);
    }

    public z a(a0 a0Var, g0 g0Var) {
        switch (this.o0000OO0) {
            case 14:
                return ho.a((ho) this.o0000OO, a0Var, g0Var);
            case 15:
                return l6.a((l6) this.o0000OO, a0Var, g0Var);
            default:
                return qd.a((qd) this.o0000OO, a0Var, g0Var);
        }
    }

    public Object then(Task task) {
        switch (this.o0000OO0) {
            case 0:
                return ((CountDownLatch) this.o0000OO).countDown();
            case 1:
                return CrashlyticsWorker.lambda$submitTaskOnSuccess$5((SuccessContinuation) this.o0000OO, task);
            default:
                return FirebaseRemoteConfig.lambda$ensureInitialized$0((Task) this.o0000OO, task);
        }
    }

    public void a(String str) {
        ot.a((Ref$ObjectRef) this.o0000OO, str);
    }
}
