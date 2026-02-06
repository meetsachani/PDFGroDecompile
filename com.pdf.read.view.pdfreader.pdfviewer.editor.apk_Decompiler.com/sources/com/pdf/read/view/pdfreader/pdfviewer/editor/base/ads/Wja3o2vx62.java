package com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final /* synthetic */ class Wja3o2vx62 implements Function6 {
    public final /* synthetic */ Context o0000OO0;

    public /* synthetic */ Wja3o2vx62(Context context) {
        this.o0000OO0 = context;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        String str = (String) obj2;
        long longValue = ((Long) obj3).longValue();
        String str2 = (String) obj4;
        int intValue = ((Integer) obj5).intValue();
        String str3 = (String) obj6;
        C8255OooO0o0.OooOOO0((String) obj, "<unused var>");
        C8255OooO0o0.OooOOO0(str, "impression");
        C8255OooO0o0.OooOOO0(str2, "currencyCode");
        C8255OooO0o0.OooOOO0(str3, "adUnitId");
        HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new AdController$loadAdsData$builder$2$1(this.o0000OO0, longValue, str2, intValue, str3, str, (C9872eyd3OXAZgV<? super AdController$loadAdsData$builder$2$1>) null), 3);
        return Unit.INSTANCE;
    }
}
