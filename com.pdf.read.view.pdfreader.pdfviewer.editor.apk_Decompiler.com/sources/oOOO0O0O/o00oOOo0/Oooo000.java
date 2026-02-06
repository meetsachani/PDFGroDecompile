package oOOO0O0O.o00OoOO0;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import com.grow.common.utilities.caller.activity.CallEndActivity;
import com.grow.common.utilities.caller.receiver.CallerSetupCallerCardReceiver;
import com.grow.common.utilities.caller.receiver.HISPj7KHQ7;
import com.grow.common.utilities.subscription_module.helper.ProductPurchaseFoundListener;
import com.grow.pdfpro.ui.activities.ShareImageActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ExitScreenActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ObFullScreenAdSession02Activity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingAllSetActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingTwoActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OverlayPermissionActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SearchActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ThemeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.dialog.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o00OooO0.C2640cWbN6pumKk;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0oOOoo0.C6332eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7061OooOo0o;
import oOOO0O0O.o0oooo0O.C7133R7N8DF4OVS;
import oOOO0O0O.oO000o0.OooO0OO;
import oOOO0O0O.oO0Ooo0O.C8005HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class Oooo000 implements Function0 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Oooo000(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final Object invoke() {
        Object obj = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return ((C2486Oooo00O) obj).Wja3o2vx62();
            case 1:
                return C2640cWbN6pumKk.Wja3o2vx62((C2640cWbN6pumKk) obj);
            case 2:
                return ((Runnable) obj).run();
            case 3:
                int i = CallerSetupCallerCardReceiver.HISPj7KHQ7;
                C6332eyd3OXAZgV.BsUTWEAMAI(false);
                C6332eyd3OXAZgV.SJowARcXwM(false);
                Context context = (Context) obj;
                Intent intent = new Intent(context, CallEndActivity.class);
                intent.setAction(intent.getAction());
                intent.addFlags(335544320);
                context.startActivity(intent);
                HISPj7KHQ7.Wja3o2vx62();
                return Unit.INSTANCE;
            case 4:
                ProductPurchaseFoundListener productPurchaseFoundListener = (ProductPurchaseFoundListener) obj;
                if (productPurchaseFoundListener != null) {
                    productPurchaseFoundListener.onPurchaseNotFound("subs");
                }
                return Unit.INSTANCE;
            case 5:
                return ShareImageActivity.OooO0o((ShareImageActivity) obj);
            case 6:
                int i2 = ChooseFileActivity.o0000OOO;
                ((ChooseFileActivity) obj).finish();
                return Unit.INSTANCE;
            case 7:
                int i3 = ExitScreenActivity.o0000OOO;
                ((ExitScreenActivity) obj).finishAffinity();
                return Unit.INSTANCE;
            case 8:
                int i4 = MergeChooseFileActivity.o0000OOO;
                ((MergeChooseFileActivity) obj).finish();
                return Unit.INSTANCE;
            case 9:
                int i5 = ObFullScreenAdSession02Activity.o0000OOO;
                ObFullScreenAdSession02Activity obFullScreenAdSession02Activity = (ObFullScreenAdSession02Activity) obj;
                obFullScreenAdSession02Activity.setResult(-1);
                obFullScreenAdSession02Activity.finish();
                return Unit.INSTANCE;
            case 10:
                return OnBoardingAllSetActivity.OooO0oo((OnBoardingAllSetActivity) obj);
            case 11:
                int i6 = OnBoardingTwoActivity.o0000OOO;
                C7061OooOo0o oooOo0o = C7061OooOo0o.o0000OO0;
                OnBoardingTwoActivity onBoardingTwoActivity = (OnBoardingTwoActivity) obj;
                Intent intent2 = new Intent(onBoardingTwoActivity, HomeActivity.class);
                oooOo0o.invoke(intent2);
                onBoardingTwoActivity.startActivity(intent2, (Bundle) null);
                onBoardingTwoActivity.finish();
                return Unit.INSTANCE;
            case 12:
                int i7 = OverlayPermissionActivity.o0000OOO;
                OverlayPermissionActivity overlayPermissionActivity = (OverlayPermissionActivity) obj;
                overlayPermissionActivity.getClass();
                RCCommonDetailsModel eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV();
                if (eyd3OXAZgV == null || !eyd3OXAZgV.isAppMonitorServiceEnable() || !Settings.canDrawOverlays(overlayPermissionActivity)) {
                    C3595DxDJysLV5r.OoooOO0(overlayPermissionActivity);
                } else {
                    C3595DxDJysLV5r.OoooO(overlayPermissionActivity);
                }
                overlayPermissionActivity.finish();
                return Unit.INSTANCE;
            case 13:
                int i8 = SearchActivity.o0000OOO;
                ((SearchActivity) obj).finish();
                return Unit.INSTANCE;
            case 14:
                int i9 = ThemeActivity.o0000OOO;
                ((ThemeActivity) obj).finish();
                return Unit.INSTANCE;
            case 15:
                int i10 = ParentBaseActivity.o0000OO;
                ParentBaseActivity parentBaseActivity = (ParentBaseActivity) obj;
                parentBaseActivity.runOnUiThread(new C7133R7N8DF4OVS(parentBaseActivity, 0));
                return Unit.INSTANCE;
            case 16:
                C8005HISPj7KHQ7 OooOOO0 = ((Wja3o2vx62) obj).listener;
                if (OooOOO0 != null) {
                    ((com.pdf.read.view.pdfreader.pdfviewer.editor.utils.Wja3o2vx62) OooOOO0).HISPj7KHQ7();
                }
                return Unit.INSTANCE;
            case 17:
                return OooO0OO.OooO0oo((OooO0OO) obj);
            case 18:
                ((MasterDocsFragment) obj).OooO0oo(true);
                return Unit.INSTANCE;
            case 19:
                int i11 = AppMonitorService.o0000OO0;
                Object systemService = ((AppMonitorService) obj).getSystemService("notification");
                C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                return (NotificationManager) systemService;
            case 20:
                return C3595DxDJysLV5r.Oooo00o((Object[]) obj);
            default:
                return obj;
        }
    }
}
