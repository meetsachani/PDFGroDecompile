package oOOO0O0O.o0oOoO;

import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.CustomViewReceiver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOoO.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C6367DxDJysLV5r implements Function1 {
    public final /* synthetic */ Function1 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6367DxDJysLV5r(Function1 function1, int i) {
        this.o0000OO0 = i;
        this.o0000OO = function1;
    }

    public final Object invoke(Object obj) {
        Function1 function1 = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                List list = (List) obj;
                C8255OooO0o0.OooOOO0(list, "productDetailsList");
                function1.invoke(list);
                return Unit.INSTANCE;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                if (function1 != null) {
                    function1.invoke(bool);
                }
                return Unit.INSTANCE;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                int i = MergeChooseFileActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(arrayList, "unlockedList");
                function1.invoke(arrayList);
                return Unit.INSTANCE;
            case 3:
                function1.invoke((Integer) obj);
                return Unit.INSTANCE;
            case 4:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                function1.invoke(bool2);
                return Unit.INSTANCE;
            case 5:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                int i2 = CustomViewReceiver.HISPj7KHQ7;
                function1.invoke(bool3);
                return Unit.INSTANCE;
            default:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                int i3 = CustomViewReceiver.HISPj7KHQ7;
                function1.invoke(bool4);
                return Unit.INSTANCE;
        }
    }
}
