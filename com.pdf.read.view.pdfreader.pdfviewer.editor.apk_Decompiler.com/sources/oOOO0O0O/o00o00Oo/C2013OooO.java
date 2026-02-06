package oOOO0O0O.o00O00oO;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.google.android.material.datepicker.cWbN6pumKk;
import com.grow.pdfpro.ui.activities.ExecutingSuccessActivity;
import com.grow.pdfpro.ui.activities.ShareImageActivity;
import com.grow.pdfpro.ui.activities.SplitChooseFileActivity;
import com.ironsource.hm;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeReorderActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.dialog.Wja3o2vx62;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import oOOO0O0O.o0OOo0Oo.C4236OooO0oo;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00O00oO.OooO  reason: case insensitive filesystem */
public final /* synthetic */ class C2013OooO implements Runnable {
    public final /* synthetic */ long o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C2013OooO(Object obj, long j, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = j;
    }

    public final void run() {
        Class<ExecutingSuccessActivity> cls = ExecutingSuccessActivity.class;
        long j = this.o0000OO;
        Object obj = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                C2024OooOO0o.BsUTWEAMAI((C2024OooOO0o) obj, j);
                return;
            case 1:
                C4236OooO0oo.HISPj7KHQ7((C4236OooO0oo) obj, j);
                return;
            case 2:
                cWbN6pumKk.HISPj7KHQ7((cWbN6pumKk) obj, j);
                return;
            case 3:
                int i = ShareImageActivity.o0000OOO;
                int OooO = C6378HISPj7KHQ7.OooO();
                ShareImageActivity shareImageActivity = (ShareImageActivity) obj;
                if (shareImageActivity != null) {
                    Intent intent = new Intent(shareImageActivity, cls);
                    intent.putExtra("DOCUMENT_ID", j);
                    intent.putExtra("TOOL_TYPE", OooO);
                    shareImageActivity.startActivity(intent);
                }
                shareImageActivity.finish();
                return;
            case 4:
                int i2 = SplitChooseFileActivity.o0000OOO;
                int OooOOO0 = C6378HISPj7KHQ7.OooOOO0();
                SplitChooseFileActivity splitChooseFileActivity = (SplitChooseFileActivity) obj;
                if (splitChooseFileActivity != null) {
                    Intent intent2 = new Intent(splitChooseFileActivity, cls);
                    intent2.putExtra("DOCUMENT_ID", j);
                    intent2.putExtra("TOOL_TYPE", OooOOO0);
                    splitChooseFileActivity.startActivity(intent2);
                }
                splitChooseFileActivity.finish();
                return;
            case 5:
                hm.a((hm) obj, j);
                return;
            case 6:
                int i3 = ChooseFileActivity.o0000OOO;
                int OooO0o0 = C6378HISPj7KHQ7.OooO0o0();
                Activity activity = (Activity) obj;
                if (activity != null) {
                    Intent intent3 = new Intent(activity, cls);
                    intent3.putExtra("DOCUMENT_ID", j);
                    intent3.putExtra("TOOL_TYPE", OooO0o0);
                    activity.startActivity(intent3);
                }
                activity.finish();
                return;
            case 7:
                int i4 = MergeReorderActivity.o0000OOO;
                int OooO0oO = C6378HISPj7KHQ7.OooO0oO();
                MergeReorderActivity mergeReorderActivity = (MergeReorderActivity) obj;
                if (mergeReorderActivity != null) {
                    Intent intent4 = new Intent(mergeReorderActivity, cls);
                    intent4.putExtra("DOCUMENT_ID", j);
                    intent4.putExtra("TOOL_TYPE", OooO0oO);
                    mergeReorderActivity.startActivity(intent4);
                }
                mergeReorderActivity.finish();
                return;
            case 8:
                View view = (View) obj;
                if (C8255OooO0o0.OooO0o(view.getTag(), Long.valueOf(j))) {
                    view.setBackgroundColor(0);
                    return;
                }
                return;
            case 9:
                Wja3o2vx62.OooOO0O((Wja3o2vx62) obj, j);
                return;
            default:
                MRAIDPresenter.m4372processCommand$lambda12((MRAIDPresenter) obj, j);
                return;
        }
    }
}
