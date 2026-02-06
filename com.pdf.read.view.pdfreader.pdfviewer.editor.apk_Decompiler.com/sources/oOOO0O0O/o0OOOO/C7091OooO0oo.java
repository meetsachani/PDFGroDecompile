package oOOO0O0O.o0oooo;

import android.app.Activity;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdInListDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.oO00000o.HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8217R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooo.OooO0oo  reason: case insensitive filesystem */
public final /* synthetic */ class C7091OooO0oo implements Function2 {
    public final /* synthetic */ Activity o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ C8217R7N8DF4OVS o0000Oo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ C7091OooO0oo(Object obj, Activity activity, String str, boolean z, C8217R7N8DF4OVS r7n8df4ovs, int i) {
        this.o0000OO0 = i;
        this.o0000Oo0 = obj;
        this.o0000OO = activity;
        this.o0000OOO = str;
        this.o0000OOo = z;
        this.o0000Oo = r7n8df4ovs;
    }

    public final Object invoke(Object obj, Object obj2) {
        switch (this.o0000OO0) {
            case 0:
                RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                C8255OooO0o0.OooOOO0(rCBackupAdAdIdDataModel, "item");
                String adID = ((AdsCacheController) this.o0000Oo0).getAdID("int", rCBackupAdAdIdDataModel.getAdid());
                String keyFrom = rCBackupAdAdIdDataModel.getKeyFrom();
                C7053OooOOOO oooOOOO = new C7053OooOOOO(27);
                AdModuleController with = AdModuleController.Companion.with();
                PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
                Activity activity = this.o0000OO;
                boolean isSubscribed = preferenceHolder.isSubscribed(activity);
                String str = this.o0000OOO;
                boolean z = this.o0000OOo;
                AdModuleController.showInterstitialAd$default(with, activity, str, keyFrom, adID, z, isSubscribed, false, new C7093OooOOOo((Function1) this.o0000Oo, booleanValue, activity, str, keyFrom, z, oooOOOO), 64, (Object) null);
                return Unit.INSTANCE;
            default:
                AdInListDataModel adInListDataModel = (AdInListDataModel) obj;
                int intValue = ((Integer) obj2).intValue();
                if (adInListDataModel != null) {
                    AdDataModel adDataModel = adInListDataModel.getAdDataModel();
                    MasterDocsEntity.AdContent adContent = (MasterDocsEntity.AdContent) this.o0000Oo0;
                    adContent.setAdsData(adDataModel);
                    adContent.setAdGotLoaded(false);
                    adContent.setAdGotFailed(true);
                    Function3 function3 = (Function3) this.o0000Oo;
                    HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(adContent, function3, intValue, 0);
                    HISPj7KHQ7 hISPj7KHQ72 = new HISPj7KHQ7(adContent, function3, intValue, 1);
                    eyd3OXAZgV.BsUTWEAMAI(this.o0000OO, this.o0000OOO, this.o0000OOo, adInListDataModel, intValue, hISPj7KHQ7, hISPj7KHQ72);
                }
                return Unit.INSTANCE;
        }
    }
}
