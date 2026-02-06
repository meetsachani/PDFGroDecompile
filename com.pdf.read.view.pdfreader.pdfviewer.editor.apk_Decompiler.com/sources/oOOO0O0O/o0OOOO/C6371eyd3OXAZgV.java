package oOOO0O0O.o0oOoO;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.grow.common.utilities.subscription_module.data.PaywallModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.CustomViewReceiver;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oOOoo0.C6332eyd3OXAZgV;
import oOOO0O0O.o0oooo0.C7103HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7166OooOOOo;
import oOOO0O0O.oO0000O.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C6371eyd3OXAZgV implements Function1 {
    public final /* synthetic */ Function1 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ C6371eyd3OXAZgV(Object obj, Object obj2, Object obj3, Function1 function1, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000Oo0 = obj3;
        this.o0000OO = function1;
    }

    public final Object invoke(Object obj) {
        Object obj2 = this.o0000OOo;
        Function1 function1 = this.o0000OO;
        Object obj3 = this.o0000Oo0;
        Object obj4 = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                return C6366BsUTWEAMAI.eyd3OXAZgV((Context) obj2, (List) obj3, (List) obj, function1, (C6366BsUTWEAMAI) obj4);
            case 1:
                return HISPj7KHQ7.Wja3o2vx62((Activity) obj4, (PaywallModel) obj2, (HISPj7KHQ7) obj3, function1, ((Boolean) obj).booleanValue());
            default:
                Function1 function12 = (Function1) obj;
                int i = CustomViewReceiver.HISPj7KHQ7;
                C8255OooO0o0.OooOOO0(function12, "callback");
                if (!C6332eyd3OXAZgV.DxDJysLV5r()) {
                    C6332eyd3OXAZgV.SJowARcXwM(true);
                    Activity activity = (Activity) obj4;
                    String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_call_end, activity);
                    boolean isSubscribed = PreferenceHolder.INSTANCE.isSubscribed(activity);
                    ConstraintLayout HISPj7KHQ7 = ((C7166OooOOOo) obj3).HISPj7KHQ7();
                    C8255OooO0o0.OooOO0o(HISPj7KHQ7, "getRoot(...)");
                    eyd3OXAZgV.OooOo0O(activity, OooOo0o, isSubscribed, (FrameLayout) obj2, HISPj7KHQ7, new C7103HISPj7KHQ7(function1, 4), new C7103HISPj7KHQ7(function1, 5));
                } else {
                    function12.invoke(Boolean.FALSE);
                }
                return Unit.INSTANCE;
        }
    }
}
