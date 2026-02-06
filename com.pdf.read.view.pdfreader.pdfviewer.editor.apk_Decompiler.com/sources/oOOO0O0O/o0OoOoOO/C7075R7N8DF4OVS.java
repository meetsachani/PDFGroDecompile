package oOOO0O0O.o0oooOoO;

import android.app.Activity;
import com.grow.common.utilities.subscription_module.model.PaywallAllDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oo00oO.SJowARcXwM;
import oOOO0O0O.oO0000Oo.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0oooOoO.R7N8DF4OVS  reason: case insensitive filesystem */
public final /* synthetic */ class C7075R7N8DF4OVS implements Function0 {
    public final /* synthetic */ ParentBaseActivity o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ C7075R7N8DF4OVS(ParentBaseActivity parentBaseActivity, Object obj, Object obj2, Object obj3, int i) {
        this.o0000OO0 = i;
        this.o0000OO = parentBaseActivity;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000Oo0 = obj3;
    }

    public final Object invoke() {
        Object obj = this.o0000OOo;
        ParentBaseActivity parentBaseActivity = this.o0000OO;
        Object obj2 = this.o0000Oo0;
        Object obj3 = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                int i = ChooseFileActivity.o0000OOO;
                Activity activity = (Activity) obj3;
                new SJowARcXwM((MasterDocsEntity) null, activity, ((ChooseFileActivity) parentBaseActivity).getResources().getString(R.string.loading), C6378HISPj7KHQ7.OooO0o0(), (String) null, (ArrayList) null, new C7078cWbN6pumKk(activity, 0), new C6368HISPj7KHQ7(21), (String) obj, (String) obj2, 48).show();
                return Unit.INSTANCE;
            default:
                return PaywallActivity.OooO0oO((PaywallActivity) parentBaseActivity, (PaywallAllDataModel.PaywallDetailsModel) obj3, (PaywallAllDataModel.PaywallDetailsModel.MainPaywall.PaywallPlanDetails) obj, (Wja3o2vx62) ((Function0) obj2));
        }
    }
}
