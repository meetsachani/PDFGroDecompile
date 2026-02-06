package oOOO0O0O.o0o0O;

import android.content.Context;
import android.widget.FrameLayout;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.BannerAdListener;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0o0O.SJowARcXwM  reason: case insensitive filesystem */
public final /* synthetic */ class C6216SJowARcXwM implements Function0 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ Context o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ Pair o0000OOo;
    public final /* synthetic */ boolean o0000Oo;
    public final /* synthetic */ String o0000Oo0;
    public final /* synthetic */ FrameLayout o0000OoO;
    public final /* synthetic */ boolean o0000o0;
    public final /* synthetic */ boolean o0000o0O;
    public final /* synthetic */ BannerAdListener o0000o0o;

    public /* synthetic */ C6216SJowARcXwM(Context context, String str, String str2, Pair pair, String str3, boolean z, FrameLayout frameLayout, boolean z2, boolean z3, BannerAdListener bannerAdListener) {
        this.o0000OO0 = context;
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OOo = pair;
        this.o0000Oo0 = str3;
        this.o0000Oo = z;
        this.o0000OoO = frameLayout;
        this.o0000o0 = z2;
        this.o0000o0O = z3;
        this.o0000o0o = bannerAdListener;
    }

    public final Object invoke() {
        return AdModuleController.loadBannerAdsWithoutCaching$lambda$20(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, this.o0000OoO, this.o0000o0, this.o0000o0O, this.o0000o0o);
    }
}
