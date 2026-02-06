package oOOO0O0O.o0o0O;

import android.app.Activity;
import android.widget.FrameLayout;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.BannerAdListener;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0o0O.cWbN6pumKk  reason: case insensitive filesystem */
public final /* synthetic */ class C6218cWbN6pumKk implements Function0 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ Activity o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ FrameLayout o0000Oo;
    public final /* synthetic */ boolean o0000Oo0;
    public final /* synthetic */ String o0000OoO;
    public final /* synthetic */ BannerAdListener o0000o;
    public final /* synthetic */ Pair o0000o0;
    public final /* synthetic */ boolean o0000o0O;
    public final /* synthetic */ boolean o0000o0o;

    public /* synthetic */ C6218cWbN6pumKk(Activity activity, String str, String str2, boolean z, boolean z2, FrameLayout frameLayout, String str3, Pair pair, boolean z3, boolean z4, BannerAdListener bannerAdListener) {
        this.o0000OO0 = activity;
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OOo = z;
        this.o0000Oo0 = z2;
        this.o0000Oo = frameLayout;
        this.o0000OoO = str3;
        this.o0000o0 = pair;
        this.o0000o0O = z3;
        this.o0000o0o = z4;
        this.o0000o = bannerAdListener;
    }

    public final Object invoke() {
        return AdModuleController.runtimeLoadBannerAdsWithLegacyClass$lambda$19(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, this.o0000OoO, this.o0000o0, this.o0000o0O, this.o0000o0o, this.o0000o);
    }
}
