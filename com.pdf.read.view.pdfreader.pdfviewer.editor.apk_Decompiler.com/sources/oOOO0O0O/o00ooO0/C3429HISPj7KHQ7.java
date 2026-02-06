package oOOO0O0O.o00ooo0;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.InputEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.c;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.network.d;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.facebook.appevents.iap.InAppPurchaseAutoLogger;
import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.five_corp.ad.h;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.messaging.EnhancedIntentService;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.B6;
import com.inmobi.media.C5783d8;
import com.inmobi.media.C5852i2;
import com.inmobi.media.C5862ic;
import com.inmobi.media.C5873j8;
import com.inmobi.media.C5922mc;
import com.inmobi.media.C5942o2;
import com.inmobi.media.C6069x2;
import com.inmobi.media.Ca;
import com.inmobi.media.Cd;
import com.inmobi.media.Mc;
import com.inmobi.media.Nd;
import com.inmobi.media.Pc;
import com.inmobi.media.Q0;
import com.inmobi.media.Q5;
import com.inmobi.media.Ya;
import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import com.ironsource.c7;
import com.ironsource.ck;
import com.ironsource.dh;
import com.ironsource.zj;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import com.unity3d.ironsourceads.InitListener;
import com.unity3d.ironsourceads.InitRequest;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o0O0ooOO.C3954HISPj7KHQ7;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO0Ooo.BsUTWEAMAI;
import oOOO0O0O.o0OO0o0.C3973BsUTWEAMAI;
import oOOO0O0O.o0OO0oo0.C3998HISPj7KHQ7;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOOO0o.HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4189OooooOO;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0Oo.C4236OooO0oo;
import oOOO0O0O.o0OOo0o.C4277OooO0o;
import oOOO0O0O.o0OOo0o.C4279OooO0oO;
import oOOO0O0O.o0OOo0o0.OooO00o;
import oOOO0O0O.o0Oo0.C4518OooOoO;
import oOOO0O0O.o0Oo0.C4519OooOoO0;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Oo0OoO.C4696OooOOO0;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

/* renamed from: oOOO0O0O.o00ooo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C3429HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ C3429HISPj7KHQ7(AppLovinAdServiceImpl appLovinAdServiceImpl, AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        this.o0000OO0 = 1;
        this.o0000OO = appLovinAdServiceImpl;
        this.o0000OOo = appLovinError;
        this.o0000OOO = appLovinAdLoadListener;
    }

    public final void run() {
        Object obj = this.o0000OO;
        Object obj2 = this.o0000OOo;
        Object obj3 = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                AppLovinAdServiceImpl appLovinAdServiceImpl = (AppLovinAdServiceImpl) obj;
                appLovinAdServiceImpl.a((AppLovinAdLoadListener) obj3, (AppLovinAd) obj2);
                return;
            case 1:
                ((AppLovinAdServiceImpl) obj).a((AppLovinError) obj2, (AppLovinAdLoadListener) obj3);
                return;
            case 2:
                ((c) obj).a((b) obj3, (c.b) obj2);
                return;
            case 3:
                ((n) obj).a((Long) obj3, obj2);
                return;
            case 4:
                ((r) obj).a((List) obj3, (InputEvent) obj2);
                return;
            case 5:
                ((com.applovin.impl.sdk.network.b) obj).b((d) obj3, (AppLovinPostbackListener) obj2);
                return;
            case 6:
                ImageViewUtils.a((k) obj, (Bitmap) obj3, (ImageView) obj2);
                return;
            case 7:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj;
                InAppPurchaseUtils.BillingClientVersion billingClientVersion = (InAppPurchaseUtils.BillingClientVersion) obj3;
                Context context = (Context) obj2;
                InAppPurchaseAutoLogger inAppPurchaseAutoLogger = InAppPurchaseAutoLogger.INSTANCE;
                Class<InAppPurchaseAutoLogger> cls = InAppPurchaseAutoLogger.class;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(ref$ObjectRef, "$billingClientWrapper");
                        C8255OooO0o0.OooOOO0(billingClientVersion, "$billingClientVersion");
                        C8255OooO0o0.OooOOO0(context, "$context");
                        ((InAppPurchaseBillingClientWrapper) ref$ObjectRef.element).queryPurchaseHistory(InAppPurchaseUtils.IAPProductType.SUBS, new C3954HISPj7KHQ7(billingClientVersion, context, 1));
                        return;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                        return;
                    }
                } else {
                    return;
                }
            case 8:
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
                bsUTWEAMAI.getClass();
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) obj2;
                ((h) obj3).a(dxDJysLV5r);
                bsUTWEAMAI.OyIbF7L6XB.cWbN6pumKk(new C3998HISPj7KHQ7(dxDJysLV5r, 5, new HISPj7KHQ7(1, 1, 1, bsUTWEAMAI.DxDJysLV5r.HISPj7KHQ7()), 0, 0.0d));
                return;
            case 9:
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
                wja3o2vx62.getClass();
                String str = ((C3973BsUTWEAMAI) obj3).eyd3OXAZgV;
                if (str != null) {
                    ((C4017HISPj7KHQ7) wja3o2vx62.R7N8DF4OVS).eyd3OXAZgV(str);
                }
                ((SJowARcXwM) obj2).BsUTWEAMAI();
                return;
            case 10:
                ((oOOO0O0O.o0OOo0OO.SJowARcXwM) ((C4189OooooOO) obj).analyticsCollector).Oooo0oo(((o00O0O) obj3).OoooooO(), (OooOo00) obj2);
                return;
            case 11:
                C4236OooO0oo.DxDJysLV5r((C4236OooO0oo) obj, (Oooo000) obj3, (OooO00o) obj2);
                return;
            case 12:
                C4277OooO0o oooO0o = (C4277OooO0o) obj;
                ((C4279OooO0oO) obj3).OooO0O0(oooO0o.HISPj7KHQ7, oooO0o.Wja3o2vx62, (Exception) obj2);
                return;
            case 13:
                C4519OooOoO0 oooOoO0 = (C4519OooOoO0) obj;
                ((C4518OooOoO) obj3).OooOOO0(oooOoO0.HISPj7KHQ7, oooOoO0.Wja3o2vx62, (C2087OooOo0) obj2);
                return;
            case 14:
                C4696OooOOO0.OyIbF7L6XB((C4696OooOOO0) obj, (Oooo000) obj3, (OooO00o) obj2);
                return;
            case 15:
                ((CrashlyticsCore) obj).lambda$logException$1((Throwable) obj3, (Map) obj2);
                return;
            case 16:
                ((EnhancedIntentService) obj).lambda$processIntent$0((Intent) obj3, (TaskCompletionSource) obj2);
                return;
            case 17:
                ((BiConsumer) obj).accept((String) obj3, (ConfigContainer) obj2);
                return;
            case 18:
                Ca.a((Ca) obj, (B6) obj3, (JSONObject) obj2);
                return;
            case 19:
                Cd.a((AdConfig.WebAssetCacheConfig) obj, (Cd) obj3, (Context) obj2);
                return;
            case 20:
                Mc.a((Q0) obj, (Mc) obj3, (InMobiAdRequestStatus) obj2);
                return;
            case 21:
                Pc.b((InMobiUnifiedIdInterface) obj, (JSONObject) obj3, (Error) obj2);
                return;
            case 22:
                Q0.a((Q0) obj, (Function0) obj3, (Function1) obj2);
                return;
            case 23:
                Q5.a((Q5) obj, (Ya) obj3, (Context) obj2);
                return;
            case 24:
                C5783d8.a((C5783d8) obj, (C5873j8) obj3, (ViewGroup) obj2);
                return;
            case 25:
                C5862ic.c((String) obj, (Map) obj3, (C5922mc) obj2);
                return;
            case 26:
                C5942o2.a((C5852i2) obj, (C5942o2) obj3, (Handler) obj2);
                return;
            case 27:
                C6069x2.a((C6069x2) obj, (ViewGroup) obj3, (Nd) obj2);
                return;
            case 28:
                c7.a((c7) obj, (zj) obj3, (dh) obj2);
                return;
            default:
                ck.a((InitRequest) obj, (Context) obj3, (InitListener) obj2);
                return;
        }
    }

    public /* synthetic */ C3429HISPj7KHQ7(Object obj, int i, Object obj2, Object obj3) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OOo = obj3;
    }
}
