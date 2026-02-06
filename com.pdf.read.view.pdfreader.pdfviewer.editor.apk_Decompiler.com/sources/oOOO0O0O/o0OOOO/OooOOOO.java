package oOOO0O0O.o0oooo;

import android.app.Activity;
import com.grow.common.utilities.ads.FullScreenShowListener;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;

public final class OooOOOO implements FullScreenShowListener {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ Function1 o0000OO0;
    public final /* synthetic */ List o0000OOO;
    public final /* synthetic */ Activity o0000OOo;
    public final /* synthetic */ String o0000Oo;
    public final /* synthetic */ String o0000Oo0;
    public final /* synthetic */ boolean o0000OoO;
    public final /* synthetic */ int o0000o0;

    public OooOOOO(Function1 function1, boolean z, ArrayList arrayList, Activity activity, String str, String str2, boolean z2, int i) {
        this.o0000OO0 = function1;
        this.o0000OO = z;
        this.o0000OOO = arrayList;
        this.o0000OOo = activity;
        this.o0000Oo0 = str;
        this.o0000Oo = str2;
        this.o0000OoO = z2;
        this.o0000o0 = i;
    }

    public final void onAdClick() {
    }

    public final void onAdDisable() {
        this.o0000OO0.invoke(1);
    }

    public final void onAdDismissed() {
        this.o0000OO0.invoke(1);
        if (this.o0000OO) {
            eyd3OXAZgV eyd3oxazgv = eyd3OXAZgV.HISPj7KHQ7;
            Iterable<Class> iterable = this.o0000OOO;
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
            for (Class add : iterable) {
                arrayList.add(add);
            }
            eyd3OXAZgV.DxDJysLV5r(eyd3oxazgv, this.o0000OOo, OooOO0.o0000ooO(arrayList), this.o0000Oo0, this.o0000Oo, this.o0000OoO, this.o0000o0);
        }
    }

    public final void onAdException() {
    }

    public final void onAdFailToShow() {
        this.o0000OO0.invoke(2);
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
