package oOOO0O0O.o0oooOoO;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeReorderActivity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o0oOoOOo.C6384eyd3OXAZgV;
import oOOO0O0O.o0oooooo.C7164OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooOO0  reason: case insensitive filesystem */
public final /* synthetic */ class C7048OooOO0 implements Function1 {
    public final /* synthetic */ MergeChooseFileActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7048OooOO0(MergeChooseFileActivity mergeChooseFileActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = mergeChooseFileActivity;
    }

    public final Object invoke(Object obj) {
        MergeChooseFileActivity mergeChooseFileActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = MergeChooseFileActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((OooOo00) obj, "$this$addCallback");
                ConstraintLayout constraintLayout = mergeChooseFileActivity.OooOO0().R7N8DF4OVS.DxDJysLV5r;
                C8255OooO0o0.OooOO0o(constraintLayout, "containerSerchview");
                if (constraintLayout.getVisibility() == 0) {
                    mergeChooseFileActivity.hideKeyboard(mergeChooseFileActivity);
                    C7164OooOOO0 oooOOO0 = mergeChooseFileActivity.OooOO0().R7N8DF4OVS;
                    ConstraintLayout constraintLayout2 = oooOOO0.DxDJysLV5r;
                    C8255OooO0o0.OooOO0o(constraintLayout2, "containerSerchview");
                    HISPj7KHQ7.HISPj7KHQ7(constraintLayout2);
                    TextView textView = oooOOO0.cWbN6pumKk;
                    C8255OooO0o0.OooOO0o(textView, "tvTitle");
                    HISPj7KHQ7.DxDJysLV5r(textView);
                    AppCompatImageView appCompatImageView = oooOOO0.eyd3OXAZgV;
                    C8255OooO0o0.OooOO0o(appCompatImageView, "btnSearch");
                    HISPj7KHQ7.DxDJysLV5r(appCompatImageView);
                    mergeChooseFileActivity.OooO("");
                } else {
                    Oooo000 oooo000 = new Oooo000(mergeChooseFileActivity, 8);
                    int i2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.HISPj7KHQ7;
                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(mergeChooseFileActivity, R.string.screen_merge_pdf, true, oooo000);
                }
                return Unit.INSTANCE;
            case 1:
                return MergeChooseFileActivity.OooO0o0(mergeChooseFileActivity, (ArrayList) obj);
            case 2:
                return MergeChooseFileActivity.OooO0o(mergeChooseFileActivity, (View) obj);
            default:
                ArrayList arrayList = (ArrayList) obj;
                int i3 = MergeChooseFileActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(arrayList, "selectedList");
                C6384eyd3OXAZgV instance = C6384eyd3OXAZgV.getInstance();
                if (instance != null) {
                    instance.setMergePdfList(arrayList);
                }
                C8255OooO0o0.OooOOO0(mergeChooseFileActivity, "context");
                mergeChooseFileActivity.startActivity(new Intent(mergeChooseFileActivity, MergeReorderActivity.class));
                return Unit.INSTANCE;
        }
    }
}
