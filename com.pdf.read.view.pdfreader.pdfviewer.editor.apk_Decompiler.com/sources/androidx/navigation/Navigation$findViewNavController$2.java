package androidx.navigation;

import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class Navigation$findViewNavController$2 extends Lambda implements Function1<View, BsUTWEAMAI> {
    public static final Navigation$findViewNavController$2 INSTANCE = new Navigation$findViewNavController$2();

    public Navigation$findViewNavController$2() {
        super(1);
    }

    public final BsUTWEAMAI invoke(View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        Object tag = view.getTag(R.id.nav_controller_view_tag);
        if (tag instanceof WeakReference) {
            return (BsUTWEAMAI) ((WeakReference) tag).get();
        }
        if (tag instanceof BsUTWEAMAI) {
            return (BsUTWEAMAI) tag;
        }
        return null;
    }
}
