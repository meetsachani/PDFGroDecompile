package oOOO0O0O.o0o0OO0O;

import android.content.Context;
import android.widget.FrameLayout;
import com.google.android.gms.ads.AdView;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o0o0OoO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0OO0O.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C6268DxDJysLV5r implements Function0 {
    public final /* synthetic */ Ref$ObjectRef o0000OO;
    public final /* synthetic */ AdDataModel o0000OO0;
    public final /* synthetic */ Context o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ String o0000Oo;
    public final /* synthetic */ String o0000Oo0;
    public final /* synthetic */ String o0000OoO;
    public final /* synthetic */ int o0000o;
    public final /* synthetic */ FrameLayout o0000o0;
    public final /* synthetic */ boolean o0000o0O;
    public final /* synthetic */ boolean o0000o0o;
    public final /* synthetic */ BannerAdListener o0000oO0;

    public /* synthetic */ C6268DxDJysLV5r(AdDataModel adDataModel, Ref$ObjectRef ref$ObjectRef, Context context, String str, String str2, String str3, String str4, FrameLayout frameLayout, boolean z, boolean z2, int i, BannerAdListener bannerAdListener) {
        this.o0000OO0 = adDataModel;
        this.o0000OO = ref$ObjectRef;
        this.o0000OOO = context;
        this.o0000OOo = str;
        this.o0000Oo0 = str2;
        this.o0000Oo = str3;
        this.o0000OoO = str4;
        this.o0000o0 = frameLayout;
        this.o0000o0O = z;
        this.o0000o0o = z2;
        this.o0000o = i;
        this.o0000oO0 = bannerAdListener;
    }

    public final Object invoke() {
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        AdDataModel adDataModel = this.o0000OO0;
        T t = null;
        adDataModel.setMBannerAdView((AdView) null);
        adDataModel.setOldActName((String) null);
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("banner");
        String str = this.o0000Oo0;
        String str2 = this.o0000Oo;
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
                    if (adDataModel2.getMBannerAdView() != null && !adDataModel2.isBannerAndNativeInUse() && C8255OooO0o0.OooO0o(str2, adDataModel2.getBannerAdType())) {
                        t = next;
                        break;
                    }
                }
                t = (AdDataModel) t;
            }
        }
        this.o0000OO.element = Integer.valueOf(C6272R7N8DF4OVS.SJowARcXwM(this.o0000OOO, this.o0000OOo, str, str2, this.o0000OoO, this.o0000o0, this.o0000o0O, this.o0000o0o, this.o0000o, t, this.o0000oO0));
        return Unit.INSTANCE;
    }
}
