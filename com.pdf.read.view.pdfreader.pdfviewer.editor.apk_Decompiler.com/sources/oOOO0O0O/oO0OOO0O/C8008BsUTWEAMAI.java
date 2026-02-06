package oOOO0O0O.oO0Ooo0o;

import com.pdf.read.view.pdfreader.pdfviewer.editor.service.CustomViewReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oOoO.C6367DxDJysLV5r;

/* renamed from: oOOO0O0O.oO0Ooo0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C8008BsUTWEAMAI implements Function1 {
    public final /* synthetic */ Function1 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Function1 o0000OOO;

    public /* synthetic */ C8008BsUTWEAMAI(Function1 function1, Function1 function12, int i) {
        this.o0000OO0 = i;
        this.o0000OO = function1;
        this.o0000OOO = function12;
    }

    public final Object invoke(Object obj) {
        Function1 function1 = this.o0000OO;
        Function1 function12 = this.o0000OOO;
        int i = this.o0000OO0;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        switch (i) {
            case 0:
                int i2 = CustomViewReceiver.HISPj7KHQ7;
                if (!booleanValue) {
                    function1.invoke(new C6367DxDJysLV5r(function12, 5));
                } else {
                    function12.invoke(Boolean.TRUE);
                }
                return Unit.INSTANCE;
            default:
                int i3 = CustomViewReceiver.HISPj7KHQ7;
                if (!booleanValue) {
                    function1.invoke(new C6367DxDJysLV5r(function12, 6));
                } else {
                    function12.invoke(Boolean.TRUE);
                }
                return Unit.INSTANCE;
        }
    }
}
