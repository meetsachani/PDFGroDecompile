package oOOO0O0O.o0oooo;

import com.grow.common.utilities.ads.model.AdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdInListDataModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: oOOO0O0O.o0oooo.OooO0Oo  reason: case insensitive filesystem */
public final /* synthetic */ class C7087OooO0Oo implements Function2 {
    public final /* synthetic */ Function2 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7087OooO0Oo(Function2 function2, int i) {
        this.o0000OO0 = i;
        this.o0000OO = function2;
    }

    public final Object invoke(Object obj, Object obj2) {
        int i = this.o0000OO0;
        AdDataModel adDataModel = (AdDataModel) obj;
        Integer num = (Integer) obj2;
        num.intValue();
        switch (i) {
            case 0:
                if (adDataModel != null) {
                    this.o0000OO.invoke(new AdInListDataModel(adDataModel), num);
                }
                return Unit.INSTANCE;
            default:
                if (adDataModel != null) {
                    this.o0000OO.invoke(new AdInListDataModel(adDataModel), num);
                }
                return Unit.INSTANCE;
        }
    }
}
