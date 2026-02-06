package androidx.compose.ui.viewinterop;

import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OOo.C1211OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class AndroidView_androidKt$AndroidView$3$valueProvider$1 extends Lambda implements Function0<SparseArray<Parcelable>> {
    final /* synthetic */ C1211OooOoO0 $viewFactoryHolderRef;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidView_androidKt$AndroidView$3$valueProvider$1(C1211OooOoO0 oooOoO0) {
        super(0);
        this.$viewFactoryHolderRef = oooOoO0;
    }

    public final SparseArray<Parcelable> invoke() {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        Object HISPj7KHQ7 = this.$viewFactoryHolderRef.HISPj7KHQ7();
        C8255OooO0o0.OooOO0(HISPj7KHQ7);
        View typedView$ui_release = ((ViewFactoryHolder) HISPj7KHQ7).getTypedView$ui_release();
        if (typedView$ui_release != null) {
            typedView$ui_release.saveHierarchyState(sparseArray);
        }
        return sparseArray;
    }
}
