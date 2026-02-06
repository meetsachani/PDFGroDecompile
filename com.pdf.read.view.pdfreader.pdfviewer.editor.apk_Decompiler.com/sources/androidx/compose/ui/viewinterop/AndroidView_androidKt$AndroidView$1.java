package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.ui.input.nestedscroll.HISPj7KHQ7;
import androidx.compose.ui.node.BsUTWEAMAI;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OOo.C1211OooOoO0;
import oOOO0O0O.o000OOo.C1444eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3002OooO0Oo;

final class AndroidView_androidKt$AndroidView$1 extends Lambda implements Function0<BsUTWEAMAI> {
    final /* synthetic */ Context $context;
    final /* synthetic */ HISPj7KHQ7 $dispatcher;
    final /* synthetic */ Function1<Context, View> $factory;
    final /* synthetic */ C3002OooO0Oo $parentReference;
    final /* synthetic */ String $stateKey;
    final /* synthetic */ C1444eyd3OXAZgV $stateRegistry;
    final /* synthetic */ C1211OooOoO0 $viewFactoryHolderRef;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidView_androidKt$AndroidView$1(Context context, C3002OooO0Oo oooO0Oo, HISPj7KHQ7 hISPj7KHQ7, Function1<? super Context, View> function1, C1444eyd3OXAZgV eyd3oxazgv, String str, C1211OooOoO0 oooOoO0) {
        super(0);
        this.$context = context;
        this.$parentReference = oooO0Oo;
        this.$dispatcher = hISPj7KHQ7;
        this.$factory = function1;
        this.$stateRegistry = eyd3oxazgv;
        this.$stateKey = str;
        this.$viewFactoryHolderRef = oooOoO0;
    }

    public final BsUTWEAMAI invoke() {
        View typedView$ui_release;
        ViewFactoryHolder viewFactoryHolder = new ViewFactoryHolder(this.$context, this.$parentReference, this.$dispatcher);
        viewFactoryHolder.setFactory(this.$factory);
        C1444eyd3OXAZgV eyd3oxazgv = this.$stateRegistry;
        SparseArray sparseArray = null;
        Object DxDJysLV5r = eyd3oxazgv != null ? eyd3oxazgv.DxDJysLV5r(this.$stateKey) : null;
        if (DxDJysLV5r instanceof SparseArray) {
            sparseArray = (SparseArray) DxDJysLV5r;
        }
        if (!(sparseArray == null || (typedView$ui_release = viewFactoryHolder.getTypedView$ui_release()) == null)) {
            typedView$ui_release.restoreHierarchyState(sparseArray);
        }
        this.$viewFactoryHolderRef.Wja3o2vx62(viewFactoryHolder);
        return viewFactoryHolder.getLayoutNode();
    }
}
