package androidx.activity;

import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooo000.C0599OooOoO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2 extends Lambda implements Function1<View, C0599OooOoO> {
    public static final ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2 INSTANCE = new ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2();

    public ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2() {
        super(1);
    }

    public final C0599OooOoO invoke(View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
        if (tag instanceof C0599OooOoO) {
            return (C0599OooOoO) tag;
        }
        return null;
    }
}
