package oOOO0O0O.o0o0O;

import android.app.Activity;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.FullScreenLoadListener;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0o0O.OooO0OO  reason: case insensitive filesystem */
public final /* synthetic */ class C6209OooO0OO implements Function0 {
    public final /* synthetic */ Activity o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ int o0000Oo;
    public final /* synthetic */ String o0000Oo0;
    public final /* synthetic */ boolean o0000OoO;
    public final /* synthetic */ FullScreenLoadListener o0000o0;

    public /* synthetic */ C6209OooO0OO(int i, int i2, Activity activity, FullScreenLoadListener fullScreenLoadListener, String str, String str2, String str3, boolean z) {
        this.o0000OO0 = i2;
        this.o0000OO = activity;
        this.o0000OOO = str;
        this.o0000OOo = str2;
        this.o0000Oo0 = str3;
        this.o0000Oo = i;
        this.o0000OoO = z;
        this.o0000o0 = fullScreenLoadListener;
    }

    public final Object invoke() {
        int i = this.o0000OO0;
        boolean z = this.o0000OoO;
        FullScreenLoadListener fullScreenLoadListener = this.o0000o0;
        Activity activity = this.o0000OO;
        String str = this.o0000OOO;
        String str2 = this.o0000OOo;
        String str3 = this.o0000Oo0;
        int i2 = this.o0000Oo;
        switch (i) {
            case 0:
                return AdModuleController.loadCachedInterstitialAd$lambda$8(activity, str, str2, str3, i2, z, fullScreenLoadListener);
            default:
                return AdModuleController.loadCachedRewardAd$lambda$9(activity, str, str2, str3, i2, z, fullScreenLoadListener);
        }
    }
}
