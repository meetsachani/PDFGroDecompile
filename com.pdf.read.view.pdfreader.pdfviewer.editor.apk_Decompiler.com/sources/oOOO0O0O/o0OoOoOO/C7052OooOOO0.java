package oOOO0O0O.o0oooOoO;

import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeReorderActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00oO.C2013OooO;
import oOOO0O0O.oO000O0O.C7200OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooOOO0  reason: case insensitive filesystem */
public final /* synthetic */ class C7052OooOOO0 implements Function1 {
    public final /* synthetic */ MergeReorderActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7052OooOOO0(MergeReorderActivity mergeReorderActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = mergeReorderActivity;
    }

    public final Object invoke(Object obj) {
        MergeReorderActivity mergeReorderActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = MergeReorderActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((OooOo00) obj, "$this$addCallback");
                mergeReorderActivity.OooO0oO();
                return Unit.INSTANCE;
            case 1:
                long longValue = ((Long) obj).longValue();
                int i2 = MergeReorderActivity.o0000OOO;
                mergeReorderActivity.runOnUiThread(new C2013OooO(mergeReorderActivity, longValue, 7));
                return Unit.INSTANCE;
            case 2:
                int i3 = MergeReorderActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                mergeReorderActivity.finish();
                return Unit.INSTANCE;
            case 3:
                int i4 = MergeReorderActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                mergeReorderActivity.OooO0o().BsUTWEAMAI.animate().translationY(-((float) mergeReorderActivity.OooO0o().BsUTWEAMAI.getHeight())).alpha(0.0f).setListener(new C0385OooOo0O(mergeReorderActivity, 14));
                return Unit.INSTANCE;
            default:
                int i5 = MergeReorderActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                MergeReorderActivity mergeReorderActivity2 = this.o0000OO;
                mergeReorderActivity2.getClass();
                String BsUTWEAMAI = OooOOO0.BsUTWEAMAI(System.currentTimeMillis(), "Merged");
                R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(mergeReorderActivity2);
                String string = mergeReorderActivity2.getResources().getString(R.string.screen_reorder_merge_pdf);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                new C7200OooO0o0(mergeReorderActivity2, BsUTWEAMAI, r7n8df4ovs, string, true).show();
                return Unit.INSTANCE;
        }
    }
}
