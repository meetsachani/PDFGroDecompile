package oOOO0O0O.o0O00000;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.artifex.sonui.ChoosePathActivity;
import com.artifex.sonui.editor.NUIDocView;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.pdfpro.ui.activities.ReorderPhotoActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.LoadAutoIntClickEvent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.dialog.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.CustomViewReceiver;
import java.io.File;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.o0ooooO0.C7139DxDJysLV5r;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000o.C7231BsUTWEAMAI;
import oOOO0O0O.oO000o0.C7236HISPj7KHQ7;
import oOOO0O0O.oO0o0o.C8134Wja3o2vx62;
import oOOO0O0O.oOOO0OO.C9203BsUTWEAMAI;

public final /* synthetic */ class HISPj7KHQ7 implements Function0 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ HISPj7KHQ7(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final Object invoke() {
        String str;
        T t;
        Object obj = this.o0000OOO;
        Object obj2 = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return ((ChoosePathActivity) obj2).lambda$showAutoInterstitialAd$2((Runnable) obj);
            case 1:
                return ((NUIDocView) obj2).lambda$saveIntoDatabase$1((MasterDocsEntity) obj);
            case 2:
                int i = ReorderPhotoActivity.o0000OOO;
                ((OooOo00) obj2).OooO00o(false);
                ((ReorderPhotoActivity) obj).getOnBackPressedDispatcher().OyIbF7L6XB();
                return Unit.INSTANCE;
            case 3:
                int i2 = ChooseFileActivity.o0000OOO;
                ((Function1) obj2).invoke(new File((String) obj));
                return Unit.INSTANCE;
            case 4:
                C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new LoadAutoIntClickEvent());
                ((com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7) obj2).openDocument.invoke((MasterDocsEntity) obj);
                return Unit.INSTANCE;
            case 5:
                ((cWbN6pumKk) obj2).OooO0oO((Activity) obj);
                return Unit.INSTANCE;
            case 6:
                ((C7231BsUTWEAMAI) obj2).R7N8DF4OVS((View) obj);
                return Unit.INSTANCE;
            case 7:
                return Wja3o2vx62.OooOO0((Wja3o2vx62) obj2, (C7236HISPj7KHQ7) ((Function1) obj));
            case 8:
                int i3 = CustomViewReceiver.HISPj7KHQ7;
                ((CustomViewReceiver) obj2).getClass();
                AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
                boolean isCallEndTopEnable = HISPj7KHQ7.getControl().getCallerScreen().isCallEndTopEnable();
                boolean isCallEndBottomEnable = HISPj7KHQ7.getControl().getCallerScreen().isCallEndBottomEnable();
                AdModuleController.Companion companion = AdModuleController.Companion;
                companion.with().setBannerAdAsNullObjectAndRemove(EventKeys.call_end_top);
                Context context = (Context) obj;
                String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_call_end, context);
                String OooOo0o2 = C3607eyd3OXAZgV.OooOo0o(R.string.ADLIB_CONST_ADAPTIVE_BANNER, context);
                PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
                PreferenceHolder preferenceHolder2 = preferenceHolder;
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOO0o(context, OooOo0o, EventKeys.call_end_top, OooOo0o2, preferenceHolder.isSubscribed(context), isCallEndTopEnable, new C7139DxDJysLV5r(18), new C7139DxDJysLV5r(19));
                companion.with().setBannerAdAsNullObjectAndRemove(EventKeys.call_end);
                String OooOo0o3 = C3607eyd3OXAZgV.OooOo0o(R.string.screen_call_end, context);
                String OooOo0o4 = C3607eyd3OXAZgV.OooOo0o(R.string.ADLIB_CONST_SQUARE_BANNER, context);
                boolean isSubscribed = preferenceHolder2.isSubscribed(context);
                C7139DxDJysLV5r dxDJysLV5r = new C7139DxDJysLV5r(20);
                C7139DxDJysLV5r dxDJysLV5r2 = new C7139DxDJysLV5r(21);
                String str2 = EventKeys.call_end;
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOO0o(context, OooOo0o3, EventKeys.call_end, OooOo0o4, isSubscribed, isCallEndBottomEnable, dxDJysLV5r, dxDJysLV5r2);
                companion.with().setNativeAdAsNullObjectAndRemove(str2);
                String OooOo0o5 = C3607eyd3OXAZgV.OooOo0o(R.string.screen_call_end, context);
                boolean z = isCallEndTopEnable || isCallEndBottomEnable;
                boolean isSubscribed2 = preferenceHolder2.isSubscribed(context);
                AdsCacheController adsCacheController = new AdsCacheController();
                RCBackupAdAdIdDataModel adMobMainID = adsCacheController.getAdMobMainID("native", EventKeys.call_end, "ca-app-pub-2613001078711441/4001245171");
                Iterator<T> it2 = adsCacheController.getAdmobBackUpID("native").iterator();
                while (true) {
                    str = null;
                    if (it2.hasNext()) {
                        t = it2.next();
                        if (AdModuleController.Companion.with().isNativeAdLoaded(((RCBackupAdAdIdDataModel) t).getKeyFrom())) {
                        }
                    } else {
                        t = null;
                    }
                }
                RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) t;
                String adID = adsCacheController.getAdID("native", adMobMainID.getAdid());
                if (rCBackupAdAdIdDataModel != null) {
                    str = rCBackupAdAdIdDataModel.getAdid();
                }
                if (str == null) {
                    str = "";
                }
                AdModuleController.Companion.with().preloadSingleNativeAllAd(context, OooOo0o5, EventKeys.call_end, new Pair(adID, adsCacheController.getAdID("native", str)), z, isSubscribed2, false, true, new C6668Wja3o2vx62(19));
                return Unit.INSTANCE;
            default:
                Toast.makeText((Context) new C8134Wja3o2vx62((Context) obj2).HISPj7KHQ7(), (CharSequence) obj, 0).show();
                return Unit.INSTANCE;
        }
    }
}
