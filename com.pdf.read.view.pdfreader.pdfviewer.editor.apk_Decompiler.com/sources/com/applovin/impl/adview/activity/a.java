package com.applovin.impl.adview.activity;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.a2;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.applovin.impl.h2;
import com.applovin.impl.r1;
import com.applovin.impl.s5;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.t;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class a implements ServiceConnection {
    /* access modifiers changed from: private */
    public final k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final o f3266b;
    /* access modifiers changed from: private */
    public final WeakReference c;
    private final AtomicBoolean d = new AtomicBoolean();
    /* access modifiers changed from: private */
    public Messenger e;

    /* renamed from: com.applovin.impl.adview.activity.a$a  reason: collision with other inner class name */
    public class C0006a implements AppLovinAdLoadListener {
        public C0006a() {
        }

        public void adReceived(AppLovinAd appLovinAd) {
            AppLovinFullscreenActivity appLovinFullscreenActivity = (AppLovinFullscreenActivity) a.this.c.get();
            if (appLovinFullscreenActivity != null) {
                o unused = a.this.f3266b;
                if (o.a()) {
                    a.this.f3266b.a("AppLovinFullscreenActivity", "Presenting ad...");
                }
                b bVar = new b(a.this, (C0006a) null);
                r1.a((com.applovin.impl.sdk.ad.b) appLovinAd, bVar, bVar, bVar, (Map) null, a.this.a, appLovinFullscreenActivity, new C0007a(appLovinFullscreenActivity, appLovinAd, bVar));
                return;
            }
            o unused2 = a.this.f3266b;
            if (o.a()) {
                o b2 = a.this.f3266b;
                b2.b("AppLovinFullscreenActivity", "Unable to present ad, parent activity has been GC'd - " + appLovinAd);
            }
        }

        public void failedToReceiveAd(int i) {
            a.this.a("failed_to_receive_ad");
        }

        /* renamed from: com.applovin.impl.adview.activity.a$a$a  reason: collision with other inner class name */
        public class C0007a implements r1.f {
            final /* synthetic */ AppLovinFullscreenActivity a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AppLovinAd f3267b;
            final /* synthetic */ b c;

            public C0007a(AppLovinFullscreenActivity appLovinFullscreenActivity, AppLovinAd appLovinAd, b bVar) {
                this.a = appLovinFullscreenActivity;
                this.f3267b = appLovinAd;
                this.c = bVar;
            }

            public void a(r1 r1Var) {
                this.a.setPresenter(r1Var);
                r1Var.x();
            }

            public void a(String str, Throwable th) {
                h2.a((com.applovin.impl.sdk.ad.b) this.f3267b, (AppLovinAdDisplayListener) this.c, str, th, this.a);
                Map a2 = a2.a((AppLovinAdImpl) this.f3267b);
                CollectionUtils.putStringIfValid("source", "processAdResponse", a2);
                CollectionUtils.putStringIfValid("error_message", str, a2);
                CollectionUtils.putStringIfValid("top_main_method", th.toString(), a2);
                a.this.a.g().d(y1.s, a2);
            }
        }
    }

    public class b implements AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdVideoPlaybackListener {
        private b() {
        }

        private void a(FullscreenAdService.c cVar) {
            a((Bundle) null, cVar);
        }

        public void adClicked(AppLovinAd appLovinAd) {
            a(FullscreenAdService.c.AD_CLICKED);
        }

        public void adDisplayed(AppLovinAd appLovinAd) {
            a(FullscreenAdService.c.AD_DISPLAYED);
        }

        public void adHidden(AppLovinAd appLovinAd) {
            a(FullscreenAdService.c.AD_HIDDEN);
        }

        public void videoPlaybackBegan(AppLovinAd appLovinAd) {
            a(FullscreenAdService.c.AD_VIDEO_STARTED);
        }

        public void videoPlaybackEnded(AppLovinAd appLovinAd, double d, boolean z) {
            Bundle bundle = new Bundle();
            bundle.putDouble("percent_viewed", d);
            bundle.putBoolean("fully_watched", z);
            a(bundle, FullscreenAdService.c.AD_VIDEO_ENDED);
        }

        public /* synthetic */ b(a aVar, C0006a aVar2) {
            this();
        }

        private void a(Bundle bundle, FullscreenAdService.c cVar) {
            Message obtain = Message.obtain((Handler) null, cVar.b());
            if (bundle != null) {
                obtain.setData(bundle);
            }
            try {
                a.this.e.send(obtain);
            } catch (RemoteException e) {
                o unused = a.this.f3266b;
                if (o.a()) {
                    o b2 = a.this.f3266b;
                    b2.a("AppLovinFullscreenActivity", "Failed to forward callback (" + cVar.b() + ")", e);
                }
            }
        }
    }

    public static class c extends Handler {
        private final WeakReference a;

        public /* synthetic */ c(a aVar, C0006a aVar2) {
            this(aVar);
        }

        public void handleMessage(Message message) {
            a aVar;
            if (message.what != FullscreenAdService.c.AD.b() || (aVar = (a) this.a.get()) == null) {
                super.handleMessage(message);
            } else {
                aVar.b(message.getData().getString(FullscreenAdService.DATA_KEY_RAW_FULL_AD_RESPONSE));
            }
        }

        private c(a aVar) {
            this.a = new WeakReference(aVar);
        }
    }

    public a(AppLovinFullscreenActivity appLovinFullscreenActivity, k kVar) {
        this.a = kVar;
        this.f3266b = kVar.O();
        this.c = new WeakReference(appLovinFullscreenActivity);
    }

    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.d.compareAndSet(false, true)) {
            if (o.a()) {
                o oVar = this.f3266b;
                oVar.a("AppLovinFullscreenActivity", "Fullscreen ad service connected to " + componentName);
            }
            this.e = new Messenger(iBinder);
            Message obtain = Message.obtain((Handler) null, FullscreenAdService.c.AD.b());
            obtain.replyTo = new Messenger(new c(this, (C0006a) null));
            try {
                if (o.a()) {
                    this.f3266b.a("AppLovinFullscreenActivity", "Requesting ad from FullscreenAdService...");
                }
                this.e.send(obtain);
            } catch (RemoteException e2) {
                if (o.a()) {
                    this.f3266b.a("AppLovinFullscreenActivity", "Failed to send ad request message to FullscreenAdService", e2);
                }
                a("failed_to_send_ad_request");
            }
        }
    }

    public void onServiceDisconnected(ComponentName componentName) {
        if (this.d.compareAndSet(true, false) && o.a()) {
            o oVar = this.f3266b;
            oVar.a("AppLovinFullscreenActivity", "FullscreenAdService disconnected from " + componentName);
        }
    }

    /* access modifiers changed from: private */
    public void a(String str) {
        AppLovinFullscreenActivity appLovinFullscreenActivity = (AppLovinFullscreenActivity) this.c.get();
        if (appLovinFullscreenActivity != null) {
            if (o.a()) {
                this.f3266b.a("AppLovinFullscreenActivity", "Dismissing...");
            }
            appLovinFullscreenActivity.dismiss(str);
        } else if (o.a()) {
            this.f3266b.b("AppLovinFullscreenActivity", "Unable to dismiss parent Activity");
        }
    }

    /* access modifiers changed from: private */
    public void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = JsonUtils.getString(jSONObject, AppLovinUtils.ServerParameterKeys.ZONE_ID, "");
            if (!TextUtils.isEmpty(string)) {
                this.a.q0().a((w4) new s5(jSONObject, t.a(string), true, new C0006a(), this.a));
                return;
            }
            throw new IllegalStateException("No zone identifier found in ad response: " + jSONObject);
        } catch (JSONException e2) {
            if (o.a()) {
                o oVar = this.f3266b;
                oVar.a("AppLovinFullscreenActivity", "Unable to process ad: " + str, e2);
            }
            a("failed_to_process_ad");
        }
    }
}
