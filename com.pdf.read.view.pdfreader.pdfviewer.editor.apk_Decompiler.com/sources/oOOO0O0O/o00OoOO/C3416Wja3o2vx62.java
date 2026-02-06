package oOOO0O0O.o00ooOo;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.g4;
import com.applovin.impl.mediation.MaxAdapterParametersImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.h;
import com.applovin.impl.r4;
import com.applovin.impl.sdk.k;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.five_corp.ad.i;
import com.five_corp.ad.internal.beacon.f;
import com.five_corp.ad.internal.context.g;
import com.ironsource.d8;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.l;
import kotlinx.serialization.json.DxDJysLV5r;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0Ooo.BsUTWEAMAI;
import oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0oo0.C4000eyd3OXAZgV;
import oOOO0O0O.o0OOOO0o.HISPj7KHQ7;
import oOOO0O0O.oO00oOo.C7534SJowARcXwM;
import oOOO0O0O.oO00oOo0.OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00ooOo.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C3416Wja3o2vx62 implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo;
    public final /* synthetic */ Object o0000Oo0;
    public final /* synthetic */ Object o0000OoO;

    public /* synthetic */ C3416Wja3o2vx62(MaxFullscreenAdImpl maxFullscreenAdImpl, String str, String str2, Activity activity, ViewGroup viewGroup, Lifecycle lifecycle) {
        this.o0000OO0 = 2;
        this.o0000Oo = maxFullscreenAdImpl;
        this.o0000Oo0 = str;
        this.o0000OO = str2;
        this.o0000OOO = activity;
        this.o0000OoO = viewGroup;
        this.o0000OOo = lifecycle;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((MediationServiceImpl) this.o0000Oo).a((g4) this.o0000Oo0, (h) this.o0000OO, (MaxAdapterParametersImpl) this.o0000OoO, (r4) this.o0000OOo, (Activity) this.o0000OOO);
                return;
            case 1:
                ((h) this.o0000OO).a((MaxSignalProvider) this.o0000Oo, (MaxAdapterSignalCollectionParameters) this.o0000OoO, (Activity) this.o0000OOO, (r4) this.o0000OOo, (g4) this.o0000Oo0);
                return;
            case 2:
                ((MaxFullscreenAdImpl) this.o0000Oo).a((String) this.o0000Oo0, (String) this.o0000OO, (Activity) this.o0000OOO, (ViewGroup) this.o0000OoO, (Lifecycle) this.o0000OOo);
                return;
            case 3:
                a.a((String) this.o0000Oo, (String) this.o0000Oo0, (MaxAdFormat) this.o0000OO, (String) this.o0000OoO, (k) this.o0000OOo, (String) this.o0000OOO);
                return;
            case 4:
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) this.o0000Oo;
                bsUTWEAMAI.getClass();
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OO;
                ((i) this.o0000Oo0).onError(cwbn6pumkk.HISPj7KHQ7.f4090b);
                bsUTWEAMAI.OyIbF7L6XB.OooO00o(new C4000eyd3OXAZgV((C3975HISPj7KHQ7) this.o0000OoO, (eyd3OXAZgV) this.o0000OOo, (g) this.o0000OOO, cwbn6pumkk, new HISPj7KHQ7(1, 1, 1, bsUTWEAMAI.DxDJysLV5r.HISPj7KHQ7()), 0, (Long) null, (f) null));
                return;
            case 5:
                l.a((IronSourceBannerLayout) this.o0000Oo, (View) this.o0000Oo0, (ISBannerSize) this.o0000OO, (Context) this.o0000OoO, (FrameLayout.LayoutParams) this.o0000OOo, (d8) this.o0000OOO);
                return;
            default:
                OyIbF7L6XB.m4410shouldOverrideUrlLoading$lambda6$lambda5$lambda4((C7534SJowARcXwM) this.o0000Oo, (String) this.o0000Oo0, (DxDJysLV5r) this.o0000OO, (Handler) this.o0000OoO, (OyIbF7L6XB) this.o0000OOo, (WebView) this.o0000OOO);
                return;
        }
    }

    public /* synthetic */ C3416Wja3o2vx62(h hVar, MaxSignalProvider maxSignalProvider, MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, r4 r4Var, g4 g4Var) {
        this.o0000OO0 = 1;
        this.o0000OO = hVar;
        this.o0000Oo = maxSignalProvider;
        this.o0000OoO = maxAdapterSignalCollectionParameters;
        this.o0000OOO = activity;
        this.o0000OOo = r4Var;
        this.o0000Oo0 = g4Var;
    }

    public /* synthetic */ C3416Wja3o2vx62(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.o0000OO0 = i;
        this.o0000Oo = obj;
        this.o0000Oo0 = obj2;
        this.o0000OO = obj3;
        this.o0000OoO = obj4;
        this.o0000OOo = obj5;
        this.o0000OOO = obj6;
    }
}
