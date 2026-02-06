package oOOO0O0O.oO00000o;

import com.grow.common.utilities.ads.model.AdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdInListDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

public final /* synthetic */ class HISPj7KHQ7 implements Function2 {
    public final /* synthetic */ MasterDocsEntity.AdContent o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Function3 o0000OOO;
    public final /* synthetic */ int o0000OOo;

    public /* synthetic */ HISPj7KHQ7(MasterDocsEntity.AdContent adContent, Function3 function3, int i, int i2) {
        this.o0000OO0 = i2;
        this.o0000OO = adContent;
        this.o0000OOO = function3;
        this.o0000OOo = i;
    }

    public final Object invoke(Object obj, Object obj2) {
        int i = this.o0000OO0;
        AdInListDataModel adInListDataModel = (AdInListDataModel) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                if (adInListDataModel != null) {
                    AdDataModel adDataModel = adInListDataModel.getAdDataModel();
                    MasterDocsEntity.AdContent adContent = this.o0000OO;
                    adContent.setAdsData(adDataModel);
                    adContent.setAdRequested(false);
                    adContent.setBannerAdGotLoaded(false);
                    adContent.setBannerAdGotFailed(true);
                    this.o0000OOO.invoke(Integer.valueOf(this.o0000OOo), adContent, Boolean.FALSE);
                }
                return Unit.INSTANCE;
            default:
                if (adInListDataModel != null) {
                    AdDataModel adDataModel2 = adInListDataModel.getAdDataModel();
                    MasterDocsEntity.AdContent adContent2 = this.o0000OO;
                    adContent2.setAdsData(adDataModel2);
                    adContent2.setAdRequested(false);
                    adContent2.setBannerAdGotLoaded(true);
                    adContent2.setBannerAdGotFailed(false);
                    this.o0000OOO.invoke(Integer.valueOf(this.o0000OOo), adContent2, Boolean.TRUE);
                }
                return Unit.INSTANCE;
        }
    }
}
