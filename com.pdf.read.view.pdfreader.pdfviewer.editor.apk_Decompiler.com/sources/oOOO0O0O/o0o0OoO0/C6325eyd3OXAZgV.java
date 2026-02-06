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

/* renamed from: oOOO0O0O.o0o0Ooo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C6325eyd3OXAZgV implements Function1 {
    public final /* synthetic */ C6322DxDJysLV5r o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6325eyd3OXAZgV(C6322DxDJysLV5r dxDJysLV5r, int i) {
        this.o0000OO0 = i;
        this.o0000OO = dxDJysLV5r;
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0(view, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, this.o0000OO.getResources().getString(R.string.event_caller_end_compress_pdf_click));
                CallerDataHelper$Companion callerDataHelper$Companion = C6326HISPj7KHQ7.HISPj7KHQ7;
                Function1 BsUTWEAMAI = callerDataHelper$Companion.with().BsUTWEAMAI();
                if (BsUTWEAMAI != null) {
                    BsUTWEAMAI.invoke(Integer.valueOf(R.string.key_redirect_compress_pdf));
                }
                Function0 OooO0OO = callerDataHelper$Companion.with().OooO0OO();
                if (OooO0OO != null) {
                    OooO0OO.invoke();
                }
                return Unit.INSTANCE;
            case 1:
                C8255OooO0o0.OooOOO0(view, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, this.o0000OO.getResources().getString(R.string.event_caller_end_lock_pdf_click));
                CallerDataHelper$Companion callerDataHelper$Companion2 = C6326HISPj7KHQ7.HISPj7KHQ7;
                Function1 SJowARcXwM = callerDataHelper$Companion2.with().SJowARcXwM();
                if (SJowARcXwM != null) {
                    SJowARcXwM.invoke(Integer.valueOf(R.string.key_redirect_lock_pdf));
                }
                Function0 OooO0OO2 = callerDataHelper$Companion2.with().OooO0OO();
                if (OooO0OO2 != null) {
                    OooO0OO2.invoke();
                }
                return Unit.INSTANCE;
            default:
                C8255OooO0o0.OooOOO0(view, "it");
                HISPj7KHQ7.OooO0o((Bundle) null, this.o0000OO.getResources().getString(R.string.event_caller_end_unlock_pdf_click));
                CallerDataHelper$Companion callerDataHelper$Companion3 = C6326HISPj7KHQ7.HISPj7KHQ7;
                Function1 OooO0oO = callerDataHelper$Companion3.with().OooO0oO();
                if (OooO0oO != null) {
                    OooO0oO.invoke(Integer.valueOf(R.string.key_redirect_unlock_pdf));
                }
                Function0 OooO0OO3 = callerDataHelper$Companion3.with().OooO0OO();
                if (OooO0OO3 != null) {
                    OooO0OO3.invoke();
                }
                return Unit.INSTANCE;
        }
    }
}
