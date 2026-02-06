package oOOO0O0O.o0o0OO;

import android.content.Context;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.all_ads.p000native.eyd3OXAZgV;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0OO.OooO00o  reason: case insensitive filesystem */
public final /* synthetic */ class C6257OooO00o implements Function0 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ Context o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ Ref$ObjectRef o0000OOo;
    public final /* synthetic */ Pair o0000Oo;
    public final /* synthetic */ String o0000Oo0;
    public final /* synthetic */ Function1 o0000OoO;
    public final /* synthetic */ NativeAdListener o0000o0;

    public /* synthetic */ C6257OooO00o(Context context, String str, boolean z, Ref$ObjectRef ref$ObjectRef, String str2, Pair pair, C6259OyIbF7L6XB oyIbF7L6XB, NativeAdListener nativeAdListener) {
        this.o0000OO0 = context;
        this.o0000OO = str;
        this.o0000OOO = z;
        this.o0000OOo = ref$ObjectRef;
        this.o0000Oo0 = str2;
        this.o0000Oo = pair;
        this.o0000OoO = oyIbF7L6XB;
        this.o0000o0 = nativeAdListener;
    }

    public final Object invoke() {
        int i = eyd3OXAZgV.HISPj7KHQ7;
        Ref$ObjectRef ref$ObjectRef = this.o0000OOo;
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS((Object) (C6259OyIbF7L6XB) this.o0000OoO, 13, (Object) ref$ObjectRef, (Object) this.o0000o0);
        Context context = this.o0000OO0;
        C8255OooO0o0.OooOOO0(context, "context");
        String str = this.o0000OO;
        C8255OooO0o0.OooOOO0(str, "actName");
        String str2 = this.o0000Oo0;
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromNativeAdIdModelMap");
        Pair pair = this.o0000Oo;
        C8255OooO0o0.OooOOO0(pair, "adUnitId");
        eyd3OXAZgV.BsUTWEAMAI(context, str, this.o0000OOO, (AdDataModel) ref$ObjectRef.element, -1, str2, pair, (CommonAdModelListener) null, r7n8df4ovs, true);
        return Unit.INSTANCE;
    }
}
