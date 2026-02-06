package oOOO0O0O.o0o0O;

import android.content.Context;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0o0O.OooO00o  reason: case insensitive filesystem */
public final /* synthetic */ class C6207OooO00o implements Function0 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ Context o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ AdDataModel o0000Oo;
    public final /* synthetic */ int o0000Oo0;
    public final /* synthetic */ CommonAdModelListener o0000OoO;
    public final /* synthetic */ NativeAdListener o0000o0;

    public /* synthetic */ C6207OooO00o(Context context, String str, String str2, String str3, int i, AdDataModel adDataModel, CommonAdModelListener commonAdModelListener, NativeAdListener nativeAdListener) {
        this.o0000OO0 = context;
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OOo = str3;
        this.o0000Oo0 = i;
        this.o0000Oo = adDataModel;
        this.o0000OoO = commonAdModelListener;
        this.o0000o0 = nativeAdListener;
    }

    public final Object invoke() {
        return AdModuleController.loadNativeAdInList$lambda$1(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, this.o0000OoO, this.o0000o0);
    }
}
