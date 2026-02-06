package oOOO0O0O.o00ooOoO;

import android.app.job.JobParameters;
import android.graphics.Bitmap;
import android.media.AudioTrack;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.r;
import com.applovin.impl.t2;
import com.applovin.mediation.adapters.AppLovinAdapterAdViewListener;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.artifex.sonui.ChoosePathActivity;
import com.artifex.sonui.FileBrowser;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.aam.MetadataViewObserver;
import com.facebook.appevents.codeless.CodelessLoggingEventListener;
import com.facebook.appevents.codeless.ViewIndexer;
import com.facebook.appevents.codeless.ViewIndexer$schedule$indexingTask$1;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.widget.LoginButton;
import com.five_corp.ad.AdLoader$CollectSignalCallback;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TimerTask;
import oOOO0O0O.o00OoO.C2452o0ooOoO;
import oOOO0O0O.o00OoOO0.C2483OooOoo0;
import oOOO0O0O.o0OO.OooO0O0;
import oOOO0O0O.o0OO.OooO0OO;
import oOOO0O0O.o0OO.OyIbF7L6XB;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0ooo.C4011SJowARcXwM;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOO0oO.DxDJysLV5r;
import oOOO0O0O.o0OOOOOO.HISPj7KHQ7;
import oOOO0O0O.o0OOOOoO.C4038Wja3o2vx62;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4162OooOoOO;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o0OOO0o;
import oOOO0O0O.o0OOo0Oo.C4236OooO0oo;
import oOOO0O0O.o0OOo0Oo.C4250OooOooO;
import oOOO0O0O.o0OOo0o.C4297SJowARcXwM;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00ooOoO.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C3419BsUTWEAMAI implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C3419BsUTWEAMAI(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final void run() {
        OooO0OO oooO0OO;
        cWbN6pumKk cwbn6pumkk;
        FetchedAppSettings fetchedAppSettings;
        Object obj = this.o0000OOO;
        Object obj2 = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                ((MaxFullscreenAdImpl.b) obj2).a((t2) obj);
                return;
            case 1:
                ((AppLovinAdLoadListener) obj2).adReceived((b) obj);
                return;
            case 2:
                ((k) obj2).a((AppLovinSdkInitializationConfiguration) obj);
                return;
            case 3:
                ((k) obj2).b((String) obj);
                return;
            case 4:
                ((l) obj2).b((AppLovinBidTokenCollectionListener) obj);
                return;
            case 5:
                ((n) obj2).a((Long) obj);
                return;
            case 6:
                ((r) obj2).a((List) obj);
                return;
            case 7:
                ((r) obj2).a((String) obj);
                return;
            case 8:
                ((com.applovin.impl.sdk.nativeAd.b) obj2).b((AppLovinNativeAdImpl) obj);
                return;
            case 9:
                ((ImageView) obj2).setImageBitmap((Bitmap) obj);
                return;
            case 10:
                ((AppLovinAdapterAdViewListener) obj2).lambda$adReceived$0((AppLovinAd) obj);
                return;
            case 11:
                ((ChoosePathActivity) obj2).lambda$onCreate$0((FileBrowser) obj);
                return;
            case 12:
                View view = (View) obj2;
                MetadataViewObserver metadataViewObserver = (MetadataViewObserver) obj;
                MetadataViewObserver.Companion companion = MetadataViewObserver.Companion;
                Class<MetadataViewObserver> cls = MetadataViewObserver.class;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(view, "$view");
                        C8255OooO0o0.OooOOO0(metadataViewObserver, "this$0");
                        if (view instanceof EditText) {
                            metadataViewObserver.Wja3o2vx62(view);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                        return;
                    }
                } else {
                    return;
                }
            case 13:
                String str = (String) obj2;
                Bundle bundle = (Bundle) obj;
                Class<CodelessLoggingEventListener> cls2 = CodelessLoggingEventListener.class;
                if (!CrashShieldHandler.isObjectCrashing(cls2)) {
                    try {
                        C8255OooO0o0.OooOOO0(str, "$eventName");
                        C8255OooO0o0.OooOOO0(bundle, "$parameters");
                        AppEventsLogger.Companion.newLogger(FacebookSdk.getApplicationContext()).logEvent(str, bundle);
                        return;
                    } catch (Throwable th2) {
                        CrashShieldHandler.handleThrowable(th2, cls2);
                        return;
                    }
                } else {
                    return;
                }
            case 14:
                ViewIndexer.Wja3o2vx62((ViewIndexer) obj2, (ViewIndexer$schedule$indexingTask$1) ((TimerTask) obj));
                return;
            case 15:
                ViewIndexer.HISPj7KHQ7((ViewIndexer) obj, (String) obj2);
                return;
            case 16:
                OooO0O0 oooO0O0 = (OooO0O0) obj2;
                oooO0O0.getClass();
                C4011SJowARcXwM sJowARcXwM = (C4011SJowARcXwM) obj;
                oooO0O0.cWbN6pumKk = sJowARcXwM.Wja3o2vx62;
                oooO0O0.SJowARcXwM = sJowARcXwM.HISPj7KHQ7;
                ArrayList arrayList = new ArrayList();
                for (OyIbF7L6XB oyIbF7L6XB : oooO0O0.R7N8DF4OVS) {
                    eyd3OXAZgV eyd3oxazgv = oyIbF7L6XB.HISPj7KHQ7;
                    C2483OooOoo0 eyd3OXAZgV = oooO0O0.Wja3o2vx62.eyd3OXAZgV();
                    Iterator it2 = oooO0O0.SJowARcXwM.HISPj7KHQ7.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            C4038Wja3o2vx62 wja3o2vx62 = (C4038Wja3o2vx62) it2.next();
                            if (wja3o2vx62.HISPj7KHQ7.equals(eyd3oxazgv.Wja3o2vx62)) {
                                oooO0OO = new OooO0OO(eyd3oxazgv, oooO0O0.SJowARcXwM, wja3o2vx62, eyd3OXAZgV);
                            }
                        } else {
                            oooO0OO = null;
                        }
                    }
                    if (oooO0OO == null) {
                        cwbn6pumkk = new cWbN6pumKk(com.five_corp.ad.internal.n.LOAD_AD_ERROR_SIGNAL_COLLECT_UNKNOWN_SLOT, (String) null, (Throwable) null);
                    } else if (!oooO0OO.eyd3OXAZgV.Wja3o2vx62) {
                        cwbn6pumkk = new cWbN6pumKk(com.five_corp.ad.internal.n.LOAD_AD_ERROR_SIGNAL_COLLECT_NOT_DELIVERABLE_SLOT, (String) null, (Throwable) null);
                    } else {
                        oyIbF7L6XB.eyd3OXAZgV.a(oooO0OO);
                    }
                    oyIbF7L6XB.DxDJysLV5r.a(cwbn6pumkk);
                }
                oooO0O0.R7N8DF4OVS = arrayList;
                return;
            case 17:
                OooO0O0 oooO0O02 = (OooO0O0) obj2;
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
                oooO0O02.OyIbF7L6XB = hISPj7KHQ7;
                if (hISPj7KHQ7.HISPj7KHQ7()) {
                    for (OyIbF7L6XB oyIbF7L6XB2 : oooO0O02.R7N8DF4OVS) {
                        oyIbF7L6XB2.DxDJysLV5r.a(new cWbN6pumKk(com.five_corp.ad.internal.n.LOAD_AD_ERROR_SIGNAL_COLLECT_GDPR_USER, (String) null, (Throwable) null));
                    }
                    oooO0O02.R7N8DF4OVS = Collections.emptyList();
                    return;
                }
                return;
            case 18:
                LoginButton.Companion companion2 = LoginButton.Companion;
                String str2 = (String) obj2;
                C8255OooO0o0.OooOOO0(str2, "$appId");
                LoginButton loginButton = (LoginButton) obj;
                C8255OooO0o0.OooOOO0(loginButton, "this$0");
                loginButton.getActivity().runOnUiThread(new C3419BsUTWEAMAI(19, loginButton, FetchedAppSettingsManager.queryAppSettings(str2, false)));
                return;
            case 19:
                LoginButton.Companion companion3 = LoginButton.Companion;
                LoginButton loginButton2 = (LoginButton) obj2;
                C8255OooO0o0.OooOOO0(loginButton2, "this$0");
                if (!CrashShieldHandler.isObjectCrashing(loginButton2) && (fetchedAppSettings = (FetchedAppSettings) obj) != null) {
                    try {
                        if (fetchedAppSettings.getNuxEnabled() && loginButton2.getVisibility() == 0) {
                            loginButton2.OooO00o(fetchedAppSettings.getNuxContent());
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        CrashShieldHandler.handleThrowable(th3, loginButton2);
                        return;
                    }
                } else {
                    return;
                }
            case 20:
                ((AdLoader$CollectSignalCallback) obj2).onError(((cWbN6pumKk) obj).HISPj7KHQ7.f4090b);
                return;
            case 21:
                com.five_corp.ad.HISPj7KHQ7 hISPj7KHQ72 = (com.five_corp.ad.HISPj7KHQ7) obj2;
                hISPj7KHQ72.getClass();
                boolean HISPj7KHQ7 = ((oOOO0O0O.o0OOOO0o.HISPj7KHQ7) obj).HISPj7KHQ7();
                hISPj7KHQ72.SJowARcXwM.Wja3o2vx62(HISPj7KHQ7);
                Wja3o2vx62 wja3o2vx622 = hISPj7KHQ72.OooOOO;
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) wja3o2vx622.o0000OOO;
                wja3o2vx622.OooO0o(DxDJysLV5r.HISPj7KHQ7(dxDJysLV5r.HISPj7KHQ7, dxDJysLV5r.eyd3OXAZgV, dxDJysLV5r.BsUTWEAMAI, HISPj7KHQ7, dxDJysLV5r.cWbN6pumKk));
                return;
            case 22:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 wja3o2vx623 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62) obj2;
                String str3 = (String) wja3o2vx623.DxDJysLV5r;
                if (str3 != null) {
                    ((C4017HISPj7KHQ7) wja3o2vx623.R7N8DF4OVS).eyd3OXAZgV(str3);
                }
                ((SJowARcXwM) obj).BsUTWEAMAI();
                return;
            case 23:
                ((oOOO0O0O.o0OOOO00.OyIbF7L6XB) obj2).OooO0o0((C2452o0ooOoO) obj);
                return;
            case 24:
                int i = JobInfoSchedulerService.o0000OO0;
                ((JobInfoSchedulerService) obj2).jobFinished((JobParameters) obj, false);
                return;
            case 25:
                C4159OooOo0o.OooOo0O((C4159OooOo0o) obj2, (C4162OooOoOO) obj);
                return;
            case 26:
                o0OOO0o o0ooo0o = (o0OOO0o) obj;
                ((com.google.android.exoplayer2.HISPj7KHQ7) obj2).getClass();
                try {
                    com.google.android.exoplayer2.HISPj7KHQ7.cWbN6pumKk(o0ooo0o);
                    return;
                } catch (ExoPlaybackException e) {
                    C4632OooOOOo.DxDJysLV5r("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    throw new RuntimeException(e);
                }
            case 27:
                C4236OooO0oo.eyd3OXAZgV((C4236OooO0oo) obj2, (String) obj);
                return;
            case 28:
                C4250OooOooO.HISPj7KHQ7((AudioTrack) obj2, (R7N8DF4OVS) obj);
                return;
            default:
                C4297SJowARcXwM.HISPj7KHQ7((C4297SJowARcXwM) obj2, (Oooo000) obj);
                return;
        }
    }
}
