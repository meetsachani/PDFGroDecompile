package oOOO0O0O.o0oooo;

import android.content.Context;
import com.grow.common.utilities.ads.BannerAdListener;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOo00.OooOO0;

public final class OooOOO0 implements BannerAdListener {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ Function1 o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ Context o0000OOo;
    public final /* synthetic */ String o0000Oo;
    public final /* synthetic */ String o0000Oo0;
    public final /* synthetic */ boolean o0000OoO;
    public final /* synthetic */ boolean o0000o0;

    public OooOOO0(Function1 function1, String str, boolean z, Context context, String str2, String str3, boolean z2, boolean z3) {
        this.o0000OO0 = function1;
        this.o0000OO = str;
        this.o0000OOO = z;
        this.o0000OOo = context;
        this.o0000Oo0 = str2;
        this.o0000Oo = str3;
        this.o0000OoO = z2;
        this.o0000o0 = z3;
    }

    public final void onAdClick() {
    }

    public final void onAdClosed() {
    }

    public final void onAdDisable() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdException() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdFailToLoad() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdFree() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdImpression() {
        if (OooOO0.o0Oo0oo(this.o0000OO, EventKeys.backUpID, false) ? true : this.o0000OOO) {
            eyd3OXAZgV.cWbN6pumKk(448, this.o0000OOo, eyd3OXAZgV.HISPj7KHQ7, this.o0000Oo0, this.o0000OO, this.o0000Oo, (Function1) null, this.o0000OoO, this.o0000o0, false);
        }
    }

    public final void onAdLoad() {
        this.o0000OO0.invoke(1);
    }

    public final void onAdNoIDFound() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdNoInternet() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdOpened() {
    }
}
