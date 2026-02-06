package oOOO0O0O.o0oooo;

import android.content.Context;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdInListDataModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO00000o.HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oooo.OooO  reason: case insensitive filesystem */
public final class C7083OooO implements CommonAdModelListener {
    public final /* synthetic */ boolean o0000OO = true;
    public final /* synthetic */ Function2 o0000OO0;
    public final /* synthetic */ Function2 o0000OOO;
    public final /* synthetic */ Context o0000OOo;
    public final /* synthetic */ boolean o0000Oo;
    public final /* synthetic */ String o0000Oo0;
    public final /* synthetic */ AdInListDataModel o0000OoO;
    public final /* synthetic */ Function2 o0000o0;
    public final /* synthetic */ Function2 o0000o0O;

    public C7083OooO(C7087OooO0Oo oooO0Oo, C7087OooO0Oo oooO0Oo2, Context context, String str, boolean z, AdInListDataModel adInListDataModel, HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72) {
        this.o0000OO0 = oooO0Oo;
        this.o0000OOO = oooO0Oo2;
        this.o0000OOo = context;
        this.o0000Oo0 = str;
        this.o0000Oo = z;
        this.o0000OoO = adInListDataModel;
        this.o0000o0 = hISPj7KHQ7;
        this.o0000o0O = hISPj7KHQ72;
    }

    public final Unit onFailedData(AdDataModel adDataModel, int i) {
        if (this.o0000OO) {
            this.o0000OOO.invoke(adDataModel, Integer.valueOf(i));
        } else {
            eyd3OXAZgV.BsUTWEAMAI(this.o0000OOo, this.o0000Oo0, this.o0000Oo, this.o0000OoO, i, (HISPj7KHQ7) this.o0000o0, (HISPj7KHQ7) this.o0000o0O);
        }
        return Unit.INSTANCE;
    }

    public final Unit onLoadData(AdDataModel adDataModel, int i) {
        this.o0000OO0.invoke(adDataModel, Integer.valueOf(i));
        return Unit.INSTANCE;
    }
}
