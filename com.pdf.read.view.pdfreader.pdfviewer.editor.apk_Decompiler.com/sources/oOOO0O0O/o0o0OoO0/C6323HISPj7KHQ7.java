package oOOO0O0O.o0o0Ooo0;

import android.os.Bundle;
import android.view.View;
import com.grow.common.utilities.caller.helper.CallerDataHelper$Companion;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oOOoOO.C6326HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0Ooo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C6323HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ C6324Wja3o2vx62 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6323HISPj7KHQ7(C6324Wja3o2vx62 wja3o2vx62, int i) {
        this.o0000OO0 = i;
        this.o0000OO = wja3o2vx62;
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0(view, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, this.o0000OO.getResources().getString(R.string.event_caller_end_image_to_pdf_click));
                CallerDataHelper$Companion callerDataHelper$Companion = C6326HISPj7KHQ7.HISPj7KHQ7;
                Function1 R7N8DF4OVS = callerDataHelper$Companion.with().R7N8DF4OVS();
                if (R7N8DF4OVS != null) {
                    R7N8DF4OVS.invoke(Integer.valueOf(R.string.key_redirect_image_to_pdf));
                }
                Function0 OooO0OO = callerDataHelper$Companion.with().OooO0OO();
                if (OooO0OO != null) {
                    OooO0OO.invoke();
                }
                return Unit.INSTANCE;
            case 1:
                C8255OooO0o0.OooOOO0(view, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, this.o0000OO.getResources().getString(R.string.event_caller_end_pdf_to_image_click));
                CallerDataHelper$Companion callerDataHelper$Companion2 = C6326HISPj7KHQ7.HISPj7KHQ7;
                Function1 OooO0O0 = callerDataHelper$Companion2.with().OooO0O0();
                if (OooO0O0 != null) {
                    OooO0O0.invoke(Integer.valueOf(R.string.key_redirect_caller_pdf_to_image));
                }
                Function0 OooO0OO2 = callerDataHelper$Companion2.with().OooO0OO();
                if (OooO0OO2 != null) {
                    OooO0OO2.invoke();
                }
                return Unit.INSTANCE;
            case 2:
                C8255OooO0o0.OooOOO0(view, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, this.o0000OO.getResources().getString(R.string.event_caller_end_split_pdf_click));
                CallerDataHelper$Companion callerDataHelper$Companion3 = C6326HISPj7KHQ7.HISPj7KHQ7;
                Function1 OooO0o0 = callerDataHelper$Companion3.with().OooO0o0();
                if (OooO0o0 != null) {
                    OooO0o0.invoke(Integer.valueOf(R.string.key_redirect_split_pdf));
                }
                Function0 OooO0OO3 = callerDataHelper$Companion3.with().OooO0OO();
                if (OooO0OO3 != null) {
                    OooO0OO3.invoke();
                }
                return Unit.INSTANCE;
            default:
                C8255OooO0o0.OooOOO0(view, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, this.o0000OO.getResources().getString(R.string.event_caller_end_merge_pdf_click));
                CallerDataHelper$Companion callerDataHelper$Companion4 = C6326HISPj7KHQ7.HISPj7KHQ7;
                Function1 OyIbF7L6XB = callerDataHelper$Companion4.with().OyIbF7L6XB();
                if (OyIbF7L6XB != null) {
                    OyIbF7L6XB.invoke(Integer.valueOf(R.string.key_redirect_merge_pdf));
                }
                Function0 OooO0OO4 = callerDataHelper$Companion4.with().OooO0OO();
                if (OooO0OO4 != null) {
                    OooO0OO4.invoke();
                }
                return Unit.INSTANCE;
        }
    }
}
