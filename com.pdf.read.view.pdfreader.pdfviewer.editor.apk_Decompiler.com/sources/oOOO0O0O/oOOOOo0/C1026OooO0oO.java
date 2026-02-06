package oOOO0O0O.Oooooo0;

import androidx.compose.foundation.gestures.Orientation;
import com.ironsource.d9;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooooo0.OooO0oO  reason: case insensitive filesystem */
public final class C1026OooO0oO implements C1024OooO0o, OooOOO {
    private final /* synthetic */ OooOOO $$delegate_0;
    private final int afterContentPadding;
    private final boolean canScrollForward;
    private final float consumedScroll;
    private final C1034OooOOOo firstVisibleItem;
    private final int firstVisibleItemScrollOffset;
    private final Orientation orientation;
    private final boolean reverseLayout;
    private final int totalItemsCount;
    private final int viewportEndOffset;
    private final int viewportStartOffset;
    private final List<C1021OooO0O0> visibleItemsInfo;

    public C1026OooO0oO(C1034OooOOOo oooOOOo, int i, boolean z, float f, OooOOO oooOOO, List list, int i2, int i3, int i4, boolean z2, Orientation orientation2, int i5) {
        C8255OooO0o0.OooOOO0(oooOOO, "measureResult");
        C8255OooO0o0.OooOOO0(list, "visibleItemsInfo");
        C8255OooO0o0.OooOOO0(orientation2, d9.h.n);
        this.firstVisibleItemScrollOffset = i;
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
        return this.firstVisibleItemScrollOffset;
    }

    public final List Wja3o2vx62() {
        return this.visibleItemsInfo;
    }

    public final C1034OooOOOo cWbN6pumKk() {
        return this.firstVisibleItem;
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
