package oOOO0O0O.o0o0O;

import android.app.Activity;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.FullScreenShowListener;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0o0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C6206HISPj7KHQ7 implements Function0 {
    public final /* synthetic */ Activity o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ Object o0000Oo;
    public final /* synthetic */ boolean o0000Oo0;
    public final /* synthetic */ Object o0000OoO;

    public /* synthetic */ C6206HISPj7KHQ7(Activity activity, String str, String str2, String str3, boolean z, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = activity;
        this.o0000OOO = str;
        this.o0000OOo = str2;
        this.o0000Oo = str3;
        this.o0000Oo0 = z;
        this.o0000OoO = obj;
    }

    public final Object invoke() {
        int i = this.o0000OO0;
        boolean z = this.o0000Oo0;
        switch (i) {
            case 0:
                return AdModuleController.showAppOpenInResume$lambda$14((List) this.o0000Oo, this.o0000OO, this.o0000OOO, this.o0000OOo, z, (FullScreenShowListener) this.o0000OoO);
            case 1:
                return AdModuleController.showRewardAd$lambda$7(this.o0000OO, this.o0000OOO, this.o0000OOo, (String) this.o0000Oo, z, (C6211OooO0o) this.o0000OoO);
            default:
                return AdModuleController.showInterstitialAd$lambda$3(this.o0000OO, this.o0000OOO, this.o0000OOo, (String) this.o0000Oo, z, (FullScreenShowListener) this.o0000OoO);
        }
    }

    public /* synthetic */ C6206HISPj7KHQ7(List list, Activity activity, String str, String str2, boolean z, FullScreenShowListener fullScreenShowListener) {
        this.o0000OO0 = 0;
        this.o0000Oo = list;
        this.o0000OO = activity;
        this.o0000OOO = str;
        this.o0000OOo = str2;
        this.o0000Oo0 = z;
        this.o0000OoO = fullScreenShowListener;
    }
}
