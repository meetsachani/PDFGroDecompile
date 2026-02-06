package oOOO0O0O.Oooooo;

import androidx.compose.foundation.gestures.Orientation;
import com.ironsource.d9;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooooo.OooO0o0  reason: case insensitive filesystem */
public final class C1002OooO0o0 implements C1001OooO0Oo, OooOOO {
    private final /* synthetic */ OooOOO $$delegate_0;
    private final int afterContentPadding;
    private final boolean canScrollForward;
    private final float consumedScroll;
    private final OooOOOO firstVisibleLine;
    private final int firstVisibleLineScrollOffset;
    private final Orientation orientation;
    private final boolean reverseLayout;
    private final int totalItemsCount;
    private final int viewportEndOffset;
    private final int viewportStartOffset;
    private final List<C1011R7N8DF4OVS> visibleItemsInfo;

    public C1002OooO0o0(OooOOOO oooOOOO, int i, boolean z, float f, OooOOO oooOOO, List list, int i2, int i3, int i4, boolean z2, Orientation orientation2, int i5) {
        C8255OooO0o0.OooOOO0(oooOOO, "measureResult");
        C8255OooO0o0.OooOOO0(list, "visibleItemsInfo");
        C8255OooO0o0.OooOOO0(orientation2, d9.h.n);
        this.firstVisibleLine = oooOOOO;
        this.firstVisibleLineScrollOffset = i;
        this.canScrollForward = z;
        this.consumedScroll = f;
        this.visibleItemsInfo = list;
        this.viewportStartOffset = i2;
        this.viewportEndOffset = i3;
        this.totalItemsCount = i4;
        this.reverseLayout = z2;
        this.orientation = orientation2;
        this.afterContentPadding = i5;
        this.$$delegate_0 = oooOOO;
    }

    public final boolean BsUTWEAMAI() {
        return this.canScrollForward;
    }

    public final Map DxDJysLV5r() {
        return this.$$delegate_0.DxDJysLV5r();
    }

    public final int HISPj7KHQ7() {
        return this.totalItemsCount;
    }

    public final float R7N8DF4OVS() {
        return this.consumedScroll;
    }

    public final int SJowARcXwM() {
        return this.firstVisibleLineScrollOffset;
    }

    public final List Wja3o2vx62() {
        return this.visibleItemsInfo;
    }

    public final OooOOOO cWbN6pumKk() {
        return this.firstVisibleLine;
    }

    public final void eyd3OXAZgV() {
        this.$$delegate_0.eyd3OXAZgV();
    }

    public final int getHeight() {
        return this.$$delegate_0.getHeight();
    }

    public final int getWidth() {
        return this.$$delegate_0.getWidth();
    }
}
