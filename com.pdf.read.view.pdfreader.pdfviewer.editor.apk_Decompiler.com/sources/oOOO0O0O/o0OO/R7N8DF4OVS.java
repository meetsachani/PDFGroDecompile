package oOOO0O0O.o0OO;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.TypedValue;
import com.facebook.internal.ImageRequest;
import com.facebook.internal.ImageResponse;
import com.facebook.login.widget.ProfilePictureView;
import com.five_corp.ad.AdLoader$LoadBannerAdCallback;
import com.five_corp.ad.AdLoader$LoadInterstitialAdCallback;
import com.five_corp.ad.AdLoader$LoadNativeAdCallback;
import com.five_corp.ad.AdLoader$LoadRewardAdCallback;
import com.five_corp.ad.FiveAdErrorCode;
import com.five_corp.ad.i;
import com.five_corp.ad.internal.context.l;
import com.five_corp.ad.internal.hub.ad_instance.g;
import com.five_corp.ad.internal.hub.ad_instance.h;
import com.five_corp.ad.internal.n;
import com.five_corp.ad.internal.time.b;
import com.five_corp.ad.internal.view.a;
import com.five_corp.ad.internal.view.f;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponentDeferredProxy;
import com.google.firebase.crashlytics.internal.CrashlyticsRemoteConfigListener;
import com.google.firebase.crashlytics.internal.RemoteConfigDeferredProxy;
import com.google.firebase.crashlytics.internal.common.SessionReportingCoordinator;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0O00Oo.C3648OyIbF7L6XB;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0o0o.C3991HISPj7KHQ7;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOOO0o.HISPj7KHQ7;
import oOOO0O0O.o0OOOooO.C4116HISPj7KHQ7;
import oOOO0O0O.o0OOOooO.C4123Wja3o2vx62;
import oOOO0O0O.o0OOo00.OooO00o;
import oOOO0O0O.o0OOo00.OooO0OO;
import oOOO0O0O.o0OOo00O.BsUTWEAMAI;
import oOOO0O0O.o0OOo00O.DxDJysLV5r;
import oOOO0O0O.o0OOo00O.OooO;
import oOOO0O0O.o0OOo00o.C4136HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4150OooOO0;
import oOOO0O0O.o0OOo0O.C4186Ooooo00;
import oOOO0O0O.o0OOo0O.C4207o00oO0o;
import oOOO0O0O.o0OOo0O.OooOo00;
import oOOO0O0O.o0OOo0OO.C4218DxDJysLV5r;
import oOOO0O0O.o0OOo0OO.C4220OooO0Oo;
import oOOO0O0O.o0OOo0OO.C4224Wja3o2vx62;
import oOOO0O0O.o0OOo0o0.C4304R7N8DF4OVS;
import oOOO0O0O.o0OOo0o0.SJowARcXwM;
import oOOO0O0O.o0OOo0oO.C4323OooOOO;
import oOOO0O0O.o0OOo0oO.C4346eyd3OXAZgV;
import oOOO0O0O.o0Oo0.C4526Oooo00O;
import oOOO0O0O.o0Oo0.OooOO0;
import oOOO0O0O.o0Oo0O0.C4558BsUTWEAMAI;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooOO0O;
import oOOO0O0O.o0Oo0OoO.C4689OooO0o0;
import oOOO0O0O.o0oOoo00.OooOOOO;

public final /* synthetic */ class R7N8DF4OVS implements b, ImageRequest.Callback, i, com.five_corp.ad.internal.ad_report.b, a, com.five_corp.ad.internal.view.b, f, C4136HISPj7KHQ7, OooOO0O, C4346eyd3OXAZgV, C4526Oooo00O, SJowARcXwM, C4689OooO0o0, Deferred.DeferredHandler, Continuation {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ R7N8DF4OVS(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public long DxDJysLV5r(long j) {
        C4323OooOOO oooOOO = (C4323OooOOO) this.o0000OO;
        return C4650Oooo0o0.OooO00o((j * ((long) oooOOO.BsUTWEAMAI)) / 1000000, 0, oooOOO.OooO00o - 1);
    }

    public void a() {
        switch (this.o0000OO0) {
            case 0:
                ((l) this.o0000OO).a(new cWbN6pumKk(n.LOAD_AD_ERROR_RESOURCE_LOAD_TIMEOUT_ERROR, (String) null, (Throwable) null));
                return;
            case 6:
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.o0000OO;
                String str = (String) wja3o2vx62.DxDJysLV5r;
                if (str != null) {
                    ((C4017HISPj7KHQ7) wja3o2vx62.R7N8DF4OVS).eyd3OXAZgV(str);
                    return;
                }
                return;
            default:
                ((SJowARcXwM) this.o0000OO).BsUTWEAMAI();
                return;
        }
    }

    public Object execute() {
        Cursor rawQuery;
        Object obj = this.o0000OO;
        switch (this.o0000OO0) {
            case 10:
                OooO00o.eyd3OXAZgV((OooO00o) obj);
                return null;
            case 11:
                OooO oooO = (OooO) ((DxDJysLV5r) obj);
                oooO.getClass();
                int i = C4123Wja3o2vx62.HISPj7KHQ7;
                C4116HISPj7KHQ7 hISPj7KHQ7 = new C4116HISPj7KHQ7();
                HashMap hashMap = new HashMap();
                SQLiteDatabase OooO0oo = oooO.OooO0oo();
                OooO0oo.beginTransaction();
                try {
                    rawQuery = OooO0oo.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]);
                    C4123Wja3o2vx62 eyd3OXAZgV = OooO.eyd3OXAZgV(oooO, hashMap, hISPj7KHQ7, rawQuery);
                    rawQuery.close();
                    OooO0oo.setTransactionSuccessful();
                    OooO0oo.endTransaction();
                    return eyd3OXAZgV;
                } catch (Throwable th) {
                    OooO0oo.endTransaction();
                    throw th;
                }
            case 12:
                return Integer.valueOf(((OooO) ((BsUTWEAMAI) obj)).OooO0O0());
            default:
                OooO0OO.HISPj7KHQ7((OooO0OO) obj);
                return null;
        }
    }

    public void handle(Provider provider) {
        switch (this.o0000OO0) {
            case 27:
                ((CrashlyticsNativeComponentDeferredProxy) this.o0000OO).lambda$new$0(provider);
                return;
            default:
                RemoteConfigDeferredProxy.lambda$setupListener$0((CrashlyticsRemoteConfigListener) this.o0000OO, provider);
                return;
        }
    }

    public void invoke(Object obj) {
        switch (this.o0000OO0) {
            case 14:
                ((C4207o00oO0o) obj).OooO0o0((C4186Ooooo00) this.o0000OO);
                return;
            case 15:
                ((C4207o00oO0o) obj).OooO0o((OooOOOO) this.o0000OO);
                return;
            case 16:
                ((C4207o00oO0o) obj).OooO((C4558BsUTWEAMAI) this.o0000OO);
                return;
            case 17:
                ((C4207o00oO0o) obj).OooO0o0(((OooOo00) this.o0000OO).o0000OO0.mediaMetadata);
                return;
            case 18:
                ((C4207o00oO0o) obj).OooO0oo((Metadata) this.o0000OO);
                return;
            case 19:
                ((C4207o00oO0o) obj).OooOOoo((C4150OooOO0) this.o0000OO);
                return;
            case 20:
                ((C4220OooO0Oo) ((C4218DxDJysLV5r) obj)).OyIbF7L6XB((PlaybackException) this.o0000OO);
                return;
            case 21:
                ((C4220OooO0Oo) ((C4218DxDJysLV5r) obj)).OooO0Oo((C4304R7N8DF4OVS) this.o0000OO);
                return;
            default:
                ((C4220OooO0Oo) ((C4218DxDJysLV5r) obj)).SJowARcXwM((C2087OooOo0) this.o0000OO);
                return;
        }
    }

    public void onCompleted(ImageResponse imageResponse) {
        ProfilePictureView.HISPj7KHQ7((ProfilePictureView) this.o0000OO, imageResponse);
    }

    public void onError(FiveAdErrorCode fiveAdErrorCode) {
        switch (this.o0000OO0) {
            case 2:
                ((AdLoader$LoadRewardAdCallback) this.o0000OO).onError(fiveAdErrorCode);
                return;
            case 3:
                ((AdLoader$LoadBannerAdCallback) this.o0000OO).onError(fiveAdErrorCode);
                return;
            case 4:
                ((AdLoader$LoadNativeAdCallback) this.o0000OO).onError(fiveAdErrorCode);
                return;
            default:
                ((AdLoader$LoadInterstitialAdCallback) this.o0000OO).onError(fiveAdErrorCode);
                return;
        }
    }

    public Object then(Task task) {
        return Boolean.valueOf(((SessionReportingCoordinator) this.o0000OO).onReportSendComplete(task));
    }

    public /* synthetic */ R7N8DF4OVS(C4224Wja3o2vx62 wja3o2vx62, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public /* synthetic */ R7N8DF4OVS(C4224Wja3o2vx62 wja3o2vx62, OooOO0 oooOO0, C2087OooOo0 oooOo0, IOException iOException, boolean z) {
        this.o0000OO0 = 22;
        this.o0000OO = oooOo0;
    }

    public void a(float f, float f2) {
        HISPj7KHQ7 hISPj7KHQ7;
        ArrayList arrayList;
        oOOO0O0O.o0OOO0oO.Wja3o2vx62 wja3o2vx62 = (oOOO0O0O.o0OOO0oO.Wja3o2vx62) this.o0000OO;
        C3991HISPj7KHQ7 HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7(f, f2);
        if (HISPj7KHQ7 != null) {
            switch (C3968OooO0oO.HISPj7KHQ7(HISPj7KHQ7.HISPj7KHQ7)) {
                case 1:
                    Iterator it2 = wja3o2vx62.DxDJysLV5r.eyd3OXAZgV.OooOOOo().iterator();
                    while (it2.hasNext()) {
                        ((com.five_corp.ad.HISPj7KHQ7) ((g) it2.next())).SJowARcXwM.cWbN6pumKk();
                    }
                    return;
                case 2:
                    wja3o2vx62.SJowARcXwM.a();
                    return;
                case 3:
                    wja3o2vx62.SJowARcXwM.e();
                    return;
                case 4:
                    Iterator it3 = wja3o2vx62.DxDJysLV5r.DxDJysLV5r.OooOOOo().iterator();
                    while (it3.hasNext()) {
                        com.moloco.sdk.internal.publisher.R7N8DF4OVS r7n8df4ovs = ((com.five_corp.ad.HISPj7KHQ7) ((h) it3.next())).OooO0o0;
                        boolean HISPj7KHQ72 = r7n8df4ovs.DxDJysLV5r().HISPj7KHQ7();
                        synchronized (r7n8df4ovs.o0000OO) {
                            HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) r7n8df4ovs.o0000OOO;
                            hISPj7KHQ7 = new HISPj7KHQ7(!HISPj7KHQ72 ? 2 : 3, hISPj7KHQ72.Wja3o2vx62, hISPj7KHQ72.eyd3OXAZgV, hISPj7KHQ72.DxDJysLV5r);
                            r7n8df4ovs.o0000OOO = hISPj7KHQ7;
                            oOOO0O0O.o0OO0oo0.R7N8DF4OVS r7n8df4ovs2 = (oOOO0O0O.o0OO0oo0.R7N8DF4OVS) r7n8df4ovs.o0000OOo;
                            r7n8df4ovs2.getClass();
                            arrayList = new ArrayList();
                            r7n8df4ovs2.Wja3o2vx62(arrayList);
                        }
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            com.five_corp.ad.HISPj7KHQ7 hISPj7KHQ73 = (com.five_corp.ad.HISPj7KHQ7) ((com.five_corp.ad.internal.soundstate.b) it4.next());
                            hISPj7KHQ73.getClass();
                            hISPj7KHQ73.DxDJysLV5r.post(new C3419BsUTWEAMAI(21, hISPj7KHQ73, hISPj7KHQ7));
                        }
                    }
                    return;
                case 5:
                    wja3o2vx62.SJowARcXwM.d();
                    return;
                case 6:
                    wja3o2vx62.DxDJysLV5r.HISPj7KHQ7();
                    return;
                case 7:
                    String str = HISPj7KHQ7.SJowARcXwM;
                    if (str != null) {
                        wja3o2vx62.DxDJysLV5r.eyd3OXAZgV(str);
                        return;
                    }
                    return;
                case 8:
                    wja3o2vx62.SJowARcXwM.c();
                    return;
                default:
                    return;
            }
        }
    }

    public int a(int i) {
        return (int) TypedValue.applyDimension(1, (float) i, ((C3648OyIbF7L6XB) this.o0000OO).HISPj7KHQ7.getResources().getDisplayMetrics());
    }
}
