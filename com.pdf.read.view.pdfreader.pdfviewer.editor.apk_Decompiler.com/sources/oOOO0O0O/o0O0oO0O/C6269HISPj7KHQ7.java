package oOOO0O0O.o0o0OO0O;

import android.widget.FrameLayout;
import com.grow.common.utilities.ads.shimmer.ShimmerFrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* renamed from: oOOO0O0O.o0o0OO0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C6269HISPj7KHQ7 implements Function0 {
    public final /* synthetic */ Ref$ObjectRef o0000OO;
    public final /* synthetic */ boolean o0000OO0;
    public final /* synthetic */ FrameLayout o0000OOO;

    public /* synthetic */ C6269HISPj7KHQ7(boolean z, Ref$ObjectRef ref$ObjectRef, FrameLayout frameLayout) {
        this.o0000OO0 = z;
        this.o0000OO = ref$ObjectRef;
        this.o0000OOO = frameLayout;
    }

    public final Object invoke() {
        if (this.o0000OO0) {
            Ref$ObjectRef ref$ObjectRef = this.o0000OO;
            ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) ref$ObjectRef.element;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.DxDJysLV5r();
            }
            ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) ref$ObjectRef.element;
            if (shimmerFrameLayout2 != null) {
                shimmerFrameLayout2.setVisibility(8);
            }
        }
        FrameLayout frameLayout = this.o0000OOO;
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
        return Unit.INSTANCE;
    }
}
