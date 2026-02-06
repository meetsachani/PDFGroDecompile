package oOOO0O0O.o0o0O;

import android.content.Context;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.NativeAdListener;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0o0O.OooO0Oo  reason: case insensitive filesystem */
public final /* synthetic */ class C6210OooO0Oo implements Function0 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ Context o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ boolean o0000Oo;
    public final /* synthetic */ Pair o0000Oo0;
    public final /* synthetic */ NativeAdListener o0000OoO;

    public /* synthetic */ C6210OooO0Oo(Context context, String str, boolean z, String str2, Pair pair, boolean z2, NativeAdListener nativeAdListener) {
        this.o0000OO0 = context;
        this.o0000OO = str;
        this.o0000OOO = z;
        this.o0000OOo = str2;
        this.o0000Oo0 = pair;
        this.o0000Oo = z2;
        this.o0000OoO = nativeAdListener;
    }

    public final Object invoke() {
        return AdModuleController.preloadSingleNativeAllAd$lambda$22(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, this.o0000OoO);
    }
}
