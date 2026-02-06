package oOOO0O0O.o0oooo;

import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdInListDataModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0oOo0OO.C6355eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooo.OyIbF7L6XB  reason: case insensitive filesystem */
public final /* synthetic */ class C7095OyIbF7L6XB implements Function2 {
    public final /* synthetic */ AdInListDataModel o0000OO;
    public final /* synthetic */ String o0000OO0;
    public final /* synthetic */ Function0 o0000OOO;
    public final /* synthetic */ Function2 o0000OOo;
    public final /* synthetic */ int o0000Oo0;

    public /* synthetic */ C7095OyIbF7L6XB(String str, AdInListDataModel adInListDataModel, C7097SJowARcXwM sJowARcXwM, C6355eyd3OXAZgV eyd3oxazgv, int i) {
        this.o0000OO0 = str;
        this.o0000OO = adInListDataModel;
        this.o0000OOO = sJowARcXwM;
        this.o0000OOo = eyd3oxazgv;
        this.o0000Oo0 = i;
    }

    public final Object invoke(Object obj, Object obj2) {
        AdDataModel adDataModel;
        AdDataModel adDataModel2 = (AdDataModel) obj;
        String str = (String) obj2;
        C8255OooO0o0.OooOOO0(adDataModel2, "dataModel");
        adDataModel2.setBannerAndNativeInUse(true);
        adDataModel2.setCurrentActName(this.o0000OO0);
        AdModuleController.Companion companion = AdModuleController.Companion;
        AdModuleController with = companion.with();
        AdInListDataModel adInListDataModel = this.o0000OO;
        with.setDataInListItem(adInListDataModel != null ? adInListDataModel.getAdDataModel() : null, adDataModel2);
        AdModuleController with2 = companion.with();
        if (str == null) {
            str = "";
        }
        with2.removeNativeAdItem(adDataModel2, str);
        if (!(adInListDataModel == null || (adDataModel = adInListDataModel.getAdDataModel()) == null)) {
            this.o0000OOo.invoke(new AdInListDataModel(adDataModel), Integer.valueOf(this.o0000Oo0));
        }
        this.o0000OOO.invoke();
        return Unit.INSTANCE;
    }
}
