package oOOO0O0O.o0oOoO0;

import android.os.Bundle;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOoO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C6372HISPj7KHQ7 implements Function3 {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6372HISPj7KHQ7(int i) {
        this.o0000OO0 = i;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        switch (this.o0000OO0) {
            case 0:
                ((Boolean) obj3).booleanValue();
                C8255OooO0o0.OooOOO0(str, "<unused var>");
                C8255OooO0o0.OooOOO0((Bundle) obj2, "<unused var>");
                return Unit.INSTANCE;
            case 1:
                C8255OooO0o0.OooOOO0(str, "<unused var>");
                C8255OooO0o0.OooOOO0((String) obj2, "<unused var>");
                C8255OooO0o0.OooOOO0((String) obj3, "<unused var>");
                return Unit.INSTANCE;
            case 2:
                int i = SplashActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(str, "<unused var>");
                C8255OooO0o0.OooOOO0((String) obj2, "<unused var>");
                C8255OooO0o0.OooOOO0((String) obj3, "<unused var>");
                return Unit.INSTANCE;
            default:
                int i2 = PaywallActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(str, "price");
                C8255OooO0o0.OooOOO0((String) obj2, IronSourceConstants.EVENTS_DURATION);
                C8255OooO0o0.OooOOO0((String) obj3, "trialPeriod");
                return Unit.INSTANCE;
        }
    }
}
