package oOOO0O0O.o0oooo;

import android.content.Context;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdInListDataModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oOo0OO.C6355eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooo.cWbN6pumKk  reason: case insensitive filesystem */
public final /* synthetic */ class C7099cWbN6pumKk implements Function2 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ Context o0000OO0;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ AdInListDataModel o0000OOo;
    public final /* synthetic */ Function2 o0000Oo;
    public final /* synthetic */ int o0000Oo0;
    public final /* synthetic */ Function2 o0000OoO;

    public /* synthetic */ C7099cWbN6pumKk(Context context, String str, boolean z, AdInListDataModel adInListDataModel, int i, C7091OooO0oo oooO0oo, C6355eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO0 = context;
        this.o0000OO = str;
        this.o0000OOO = z;
        this.o0000OOo = adInListDataModel;
        this.o0000Oo0 = i;
        this.o0000Oo = oooO0oo;
        this.o0000OoO = eyd3oxazgv;
    }

    public final Object invoke(Object obj, Object obj2) {
        AdDataModel adDataModel = (AdDataModel) obj;
        String str = (String) obj2;
        C8255OooO0o0.OooOOO0(adDataModel, "dataModel");
        C8255OooO0o0.OooOOO0(str, "key");
        AdModuleController.Companion.with().removeNativeAdItem(adDataModel, str);
        eyd3OXAZgV.OooOO0O(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, (C7091OooO0oo) this.o0000Oo, (C6355eyd3OXAZgV) this.o0000OoO);
        return Unit.INSTANCE;
    }
}
