package oOOO0O0O.o0oooOoO;

import android.text.Editable;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeChooseFileActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oooooo.C7164OooOOO0;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OyIbF7L6XB  reason: case insensitive filesystem */
public final /* synthetic */ class C7074OyIbF7L6XB implements Function1 {
    public final /* synthetic */ C7164OooOOO0 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7074OyIbF7L6XB(C7164OooOOO0 oooOOO0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooOOO0;
    }

    public final Object invoke(Object obj) {
        C7164OooOOO0 oooOOO0 = this.o0000OO;
        View view = (View) obj;
        switch (this.o0000OO0) {
            case 0:
                int i = ChooseFileActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(view, "it");
                Editable text = oooOOO0.BsUTWEAMAI.getText();
                C8255OooO0o0.OooOO0o(text, "getText(...)");
                if (text.length() > 0) {
                    int i2 = C8065Wja3o2vx62.HISPj7KHQ7;
                    C8065Wja3o2vx62.DxDJysLV5r(view);
                }
                Editable text2 = oooOOO0.BsUTWEAMAI.getText();
                if (text2 != null) {
                    text2.clear();
                }
                return Unit.INSTANCE;
            default:
                int i3 = MergeChooseFileActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(view, "it");
                Editable text3 = oooOOO0.BsUTWEAMAI.getText();
                C8255OooO0o0.OooOO0o(text3, "getText(...)");
                if (text3.length() > 0) {
                    int i4 = C8065Wja3o2vx62.HISPj7KHQ7;
                    C8065Wja3o2vx62.DxDJysLV5r(view);
                }
                Editable text4 = oooOOO0.BsUTWEAMAI.getText();
                if (text4 != null) {
                    text4.clear();
                }
                return Unit.INSTANCE;
        }
    }
}
