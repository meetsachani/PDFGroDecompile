package oOOO0O0O.o0o0OO;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o0o0OoO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0OO.R7N8DF4OVS  reason: case insensitive filesystem */
public final /* synthetic */ class C6260R7N8DF4OVS implements Function0 {
    public final /* synthetic */ Ref$ObjectRef o0000OO;
    public final /* synthetic */ AdDataModel o0000OO0;
    public final /* synthetic */ NativeAdView o0000OOO;
    public final /* synthetic */ NativeAdListener o0000OOo;
    public final /* synthetic */ Context o0000Oo;
    public final /* synthetic */ String o0000Oo0;
    public final /* synthetic */ String o0000OoO;
    public final /* synthetic */ ViewGroup o0000o;
    public final /* synthetic */ boolean o0000o0;
    public final /* synthetic */ boolean o0000o0O;
    public final /* synthetic */ FrameLayout o0000o0o;
    public final /* synthetic */ Pair o0000oO0;
    public final /* synthetic */ String o0000oOO;
    public final /* synthetic */ Function1 o0000oOo;

    public /* synthetic */ C6260R7N8DF4OVS(AdDataModel adDataModel, Ref$ObjectRef ref$ObjectRef, NativeAdView nativeAdView, NativeAdListener nativeAdListener, String str, Context context, String str2, boolean z, boolean z2, FrameLayout frameLayout, ViewGroup viewGroup, Pair pair, String str3, eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO0 = adDataModel;
        this.o0000OO = ref$ObjectRef;
        this.o0000OOO = nativeAdView;
        this.o0000OOo = nativeAdListener;
        this.o0000Oo0 = str;
        this.o0000Oo = context;
        this.o0000OoO = str2;
        this.o0000o0 = z;
        this.o0000o0O = z2;
        this.o0000o0o = frameLayout;
        this.o0000o = viewGroup;
        this.o0000oO0 = pair;
        this.o0000oOO = str3;
        this.o0000oOo = eyd3oxazgv;
    }

    public final Object invoke() {
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        AdDataModel adDataModel = this.o0000OO0;
        T t = null;
        adDataModel.setMNativeAd((NativeAd) null);
        adDataModel.setOldActName((String) null);
        adDataModel.setMNativeAdId("");
        adDataModel.setMAdUnitName("");
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("native");
        String str = this.o0000oOO;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str)) {
                    break;
                }
            }
            AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
            if (!(adsCachedModel == null || (cachedAdList = adsCachedModel.getCachedAdList()) == null)) {
                Iterator<T> it3 = cachedAdList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    T next = it3.next();
                    AdDataModel adDataModel2 = (AdDataModel) next;
                    if (Wja3o2vx62.Wja3o2vx62(str)) {
                        t = next;
                        break;
                    }
                }
                t = (AdDataModel) t;
            }
        }
        this.o0000OO.element = Integer.valueOf(Wja3o2vx62.eyd3OXAZgV(this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, this.o0000OoO, this.o0000o0, this.o0000o0O, this.o0000o0o, this.o0000o, this.o0000oO0, str, false, t, (eyd3OXAZgV) this.o0000oOo));
        return Unit.INSTANCE;
    }
}
