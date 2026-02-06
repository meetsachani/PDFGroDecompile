package oOOO0O0O.o0o0O;

import android.content.Context;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o0o0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C6219eyd3OXAZgV implements Function0 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ Context o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ int o0000Oo;
    public final /* synthetic */ String o0000Oo0;
    public final /* synthetic */ AdDataModel o0000OoO;
    public final /* synthetic */ int o0000o0;
    public final /* synthetic */ CommonAdModelListener o0000o0O;
    public final /* synthetic */ BannerAdListener o0000o0o;

    public /* synthetic */ C6219eyd3OXAZgV(Context context, String str, String str2, String str3, String str4, int i, AdDataModel adDataModel, int i2, CommonAdModelListener commonAdModelListener, BannerAdListener bannerAdListener) {
        this.o0000OO0 = context;
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OOo = str3;
        this.o0000Oo0 = str4;
        this.o0000Oo = i;
        this.o0000OoO = adDataModel;
        this.o0000o0 = i2;
        this.o0000o0O = commonAdModelListener;
        this.o0000o0o = bannerAdListener;
    }

    public final Object invoke() {
        return AdModuleController.loadInlineBannerAdsInList$lambda$5(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, this.o0000OoO, this.o0000o0, this.o0000o0O, this.o0000o0o);
    }
}
