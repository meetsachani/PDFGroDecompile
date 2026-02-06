package oOOO0O0O.o000ooo0;

import androidx.fragment.app.Fragment;
import com.applovin.impl.l2;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.google.firebase.crashlytics.internal.common.SessionReportingCoordinator;
import com.google.firebase.crashlytics.internal.metadata.EventMetadata;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.inmobi.media.A8;
import com.inmobi.media.C8;
import com.inmobi.media.L8;
import com.ironsource.sdk.controller.v;
import java.util.Map;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.oO0OoooO.OooO;
import oOOO0O0O.oO0OoooO.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000ooo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C1827HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ C1827HISPj7KHQ7(Object obj, Object obj2, Object obj3, boolean z, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000Oo0 = obj3;
        this.o0000OO = z;
    }

    public final void run() {
        Object obj = this.o0000OOo;
        Object obj2 = this.o0000OOO;
        boolean z = this.o0000OO;
        Object obj3 = this.o0000Oo0;
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0((C0798eyd3OXAZgV) obj3, "$lastInViews");
                Fragment R7N8DF4OVS = ((Oooo0) obj2).R7N8DF4OVS();
                Fragment R7N8DF4OVS2 = ((Oooo0) obj).R7N8DF4OVS();
                C1848OooOoo0 oooOoo0 = C1844OooOoO.HISPj7KHQ7;
                C8255OooO0o0.OooOOO0(R7N8DF4OVS, "inFragment");
                C8255OooO0o0.OooOOO0(R7N8DF4OVS2, "outFragment");
                if (z) {
                    R7N8DF4OVS2.getEnterTransitionCallback();
                    return;
                } else {
                    R7N8DF4OVS.getEnterTransitionCallback();
                    return;
                }
            case 1:
                l2.a(z, (MaxAdListener) obj2, (String) obj, (MaxError) obj3);
                return;
            case 2:
                l2.a(z, (MaxNativeAdListener) obj2, (MaxNativeAdView) obj, (MaxAd) obj3);
                return;
            case 3:
                l2.a(z, (MaxAdListener) obj2, (MaxAd) obj, (MaxReward) obj3);
                return;
            case 4:
                l2.a(z, (MaxNativeAdListener) obj2, (String) obj, (MaxError) obj3);
                return;
            case 5:
                l2.a(z, (MaxAdExpirationListener) obj2, (MaxAd) obj, (MaxAd) obj3);
                return;
            case 6:
                l2.a(z, (MaxAdListener) obj2, (MaxAd) obj, (MaxError) obj3);
                return;
            case 7:
                ((EventServiceImpl) obj2).a((String) obj, (Map) obj3, z);
                return;
            case 8:
                ((SessionReportingCoordinator) obj2).lambda$persistEvent$0((CrashlyticsReport.Session.Event) obj, (EventMetadata) obj3, z);
                return;
            case 9:
                A8.a((C8) obj2, z, (A8) obj, (L8) obj3);
                return;
            case 10:
                ((v.r) obj2).a(z, (String) obj, (String) obj3);
                return;
            default:
                OooOO0O.m4427sendTpat$lambda1((OooOO0O) obj2, (OooO) obj, (String) obj3, z);
                return;
        }
    }

    public /* synthetic */ C1827HISPj7KHQ7(Object obj, boolean z, Object obj2, Object obj3, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = z;
        this.o0000OOo = obj2;
        this.o0000Oo0 = obj3;
    }

    public /* synthetic */ C1827HISPj7KHQ7(Oooo0 oooo0, Oooo0 oooo02, boolean z, C0798eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO0 = 0;
        this.o0000OOO = oooo0;
        this.o0000OOo = oooo02;
        this.o0000OO = z;
        this.o0000Oo0 = eyd3oxazgv;
    }

    public /* synthetic */ C1827HISPj7KHQ7(boolean z, Object obj, Object obj2, Object obj3, int i) {
        this.o0000OO0 = i;
        this.o0000OO = z;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000Oo0 = obj3;
    }
}
