package oOOO0O0O.o0o0O;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.NativeAdListener;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0o0O.OooO0o0  reason: case insensitive filesystem */
public final /* synthetic */ class C6212OooO0o0 implements Function0 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ Context o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ boolean o0000Oo;
    public final /* synthetic */ boolean o0000Oo0;
    public final /* synthetic */ FrameLayout o0000OoO;
    public final /* synthetic */ Pair o0000o;
    public final /* synthetic */ ViewGroup o0000o0;
    public final /* synthetic */ Pair o0000o0O;
    public final /* synthetic */ String o0000o0o;
    public final /* synthetic */ boolean o0000oO0;
    public final /* synthetic */ NativeAdListener o0000oOO;

    public /* synthetic */ C6212OooO0o0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, FrameLayout frameLayout, ViewGroup viewGroup, Pair pair, String str2, Pair pair2, boolean z5, NativeAdListener nativeAdListener) {
        this.o0000OO0 = context;
        this.o0000OO = str;
        this.o0000OOO = z;
        this.o0000OOo = z2;
        this.o0000Oo0 = z3;
        this.o0000Oo = z4;
        this.o0000OoO = frameLayout;
        this.o0000o0 = viewGroup;
        this.o0000o0O = pair;
        this.o0000o0o = str2;
        this.o0000o = pair2;
        this.o0000oO0 = z5;
        this.o0000oOO = nativeAdListener;
    }

    public final Object invoke() {
        return AdModuleController.showSingleNativeAllAd$lambda$23(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, this.o0000OoO, this.o0000o0, this.o0000o0O, this.o0000o0o, this.o0000o, this.o0000oO0, this.o0000oOO);
    }
}
