package oOOO0O0O.o0o0OO;

import android.content.Context;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;

/* renamed from: oOOO0O0O.o0o0OO.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C6255DxDJysLV5r implements Function0 {
    public final /* synthetic */ Context o0000OO;
    public final /* synthetic */ Function0 o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ String o0000Oo;
    public final /* synthetic */ Ref$ObjectRef o0000Oo0;
    public final /* synthetic */ Function1 o0000OoO;
    public final /* synthetic */ NativeAdListener o0000o0;

    public /* synthetic */ C6255DxDJysLV5r(C6264eyd3OXAZgV eyd3oxazgv, Context context, String str, String str2, Ref$ObjectRef ref$ObjectRef, String str3, C6262Wja3o2vx62 wja3o2vx62, NativeAdListener nativeAdListener) {
        this.o0000OO0 = eyd3oxazgv;
        this.o0000OO = context;
        this.o0000OOO = str;
        this.o0000OOo = str2;
        this.o0000Oo0 = ref$ObjectRef;
        this.o0000Oo = str3;
        this.o0000OoO = wja3o2vx62;
        this.o0000o0 = nativeAdListener;
    }

    public final Object invoke() {
        this.o0000OO0.invoke();
        Ref$ObjectRef ref$ObjectRef = this.o0000Oo0;
        C2490Oooo0o0 oooo0o0 = new C2490Oooo0o0(6);
        NativeAdListener nativeAdListener = this.o0000o0;
        String str = this.o0000Oo;
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI((C6262Wja3o2vx62) this.o0000OoO, ref$ObjectRef, nativeAdListener, str, 10);
        String str2 = this.o0000OOO;
        String str3 = this.o0000OOo;
        Wja3o2vx62.DxDJysLV5r(this.o0000OO, str2, str3, (AdDataModel) ref$ObjectRef.element, -1, str, oooo0o0, (CommonAdModelListener) null, bsUTWEAMAI);
        return Unit.INSTANCE;
    }
}
