package oOOO0O0O.o0oOoOOo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.grow.pdfpro.listener.OpeningDocumentListener;
import com.grow.pdfpro.ui.activities.PdfViewActivity;
import java.io.File;
import oOOO0O0O.Oooo0.DxDJysLV5r;

/* renamed from: oOOO0O0O.o0oOoOOo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C6379OyIbF7L6XB implements OpeningDocumentListener {
    public final /* synthetic */ File o0000OO;
    public final /* synthetic */ Context o0000OO0;
    public final /* synthetic */ long o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ Activity o0000Oo;
    public final /* synthetic */ DxDJysLV5r o0000Oo0;

    public C6379OyIbF7L6XB(Context context, File file, long j, String str, DxDJysLV5r dxDJysLV5r, Activity activity) {
        this.o0000OO0 = context;
        this.o0000OO = file;
        this.o0000OOO = j;
        this.o0000OOo = str;
        this.o0000Oo0 = dxDJysLV5r;
        this.o0000Oo = activity;
    }

    public final void onException(Throwable th) {
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [java.util.function.Predicate, java.lang.Object] */
    public final void onIntroduceCompleted() {
        Context context = this.o0000OO0;
        Intent intent = new Intent(context, PdfViewActivity.class);
        Uri fromFile = Uri.fromFile(this.o0000OO);
        intent.putExtra("id", this.o0000OOO);
        intent.putExtra("password", this.o0000OOo);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(fromFile);
        Activity activity = this.o0000Oo;
        DxDJysLV5r dxDJysLV5r = this.o0000Oo0;
        if (dxDJysLV5r == null || !(activity instanceof FragmentActivity) || activity.isFinishing() || activity.isDestroyed() || !((FragmentActivity) activity).getSupportFragmentManager().Oooo0o().stream().anyMatch(new Object())) {
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                activity.startActivity(intent);
            } else if (context instanceof Activity) {
                Activity activity2 = (Activity) context;
                if (!activity2.isFinishing() && !activity2.isDestroyed()) {
                    activity2.startActivity(intent);
                }
            } else {
                intent.addFlags(268435456);
                context.startActivity(intent);
            }
        } else if (activity.isFinishing() || activity.isDestroyed()) {
            activity.startActivity(intent);
        } else {
            dxDJysLV5r.Wja3o2vx62(intent);
        }
    }
}
