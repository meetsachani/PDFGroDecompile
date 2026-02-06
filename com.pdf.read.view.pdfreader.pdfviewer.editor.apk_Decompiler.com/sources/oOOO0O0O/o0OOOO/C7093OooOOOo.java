package oOOO0O0O.o0oooo;

import android.app.Activity;
import com.grow.common.utilities.ads.FullScreenShowListener;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;

/* renamed from: oOOO0O0O.o0oooo.OooOOOo  reason: case insensitive filesystem */
public final class C7093OooOOOo implements FullScreenShowListener {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ Function1 o0000OO0;
    public final /* synthetic */ Activity o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ boolean o0000Oo;
    public final /* synthetic */ String o0000Oo0;
    public final /* synthetic */ Function0 o0000OoO;

    public C7093OooOOOo(Function1 function1, boolean z, Activity activity, String str, String str2, boolean z2, C7053OooOOOO oooOOOO) {
        this.o0000OO0 = function1;
        this.o0000OO = z;
        this.o0000OOO = activity;
        this.o0000OOo = str;
        this.o0000Oo0 = str2;
        this.o0000Oo = z2;
        this.o0000OoO = oooOOOO;
    }

    public final void onAdClick() {
    }

    public final void onAdDisable() {
        this.o0000OO0.invoke(1);
    }

    public final void onAdDismissed() {
        this.o0000OoO.invoke();
        this.o0000OO0.invoke(1);
        if (this.o0000OO) {
            eyd3OXAZgV.OyIbF7L6XB(this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, 16);
        }
    }

    public final void onAdException() {
        this.o0000OO0.invoke(2);
    }

    public final void onAdFailToShow() {
        this.o0000OO0.invoke(2);
        if (this.o0000OO) {
            eyd3OXAZgV.OyIbF7L6XB(this.o0000OOO, this.o0000OOo, this.o0000Oo0, this.o0000Oo, 16);
        }
    }

    public final void onAdFree() {
        this.o0000OO0.invoke(1);
    }

    public final void onAdImpression() {
    }

    public final void onAdNoInternet() {
        this.o0000OO0.invoke(3);
    }

    public final void onAdShow() {
    }
}
