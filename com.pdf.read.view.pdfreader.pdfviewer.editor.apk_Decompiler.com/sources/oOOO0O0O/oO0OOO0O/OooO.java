package oOOO0O0O.oO0OOO0O;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooO implements Runnable {
    @NotNull
    private final ArrayList<View> invisibleViews = new ArrayList<>();
    final /* synthetic */ OooOO0 this$0;
    @NotNull
    private final ArrayList<View> visibleViews = new ArrayList<>();

    public OooO(OooOO0 oooOO0) {
        this.this$0 = oooOO0;
    }

    public void run() {
        C7806OooO0oO impressionListener;
        C7806OooO0oO impressionListener2;
        this.this$0.isVisibilityScheduled = false;
        for (Map.Entry entry : this.this$0.trackedViews.entrySet()) {
            View view = (View) entry.getKey();
            if (this.this$0.isVisible(view, ((C7807OooO0oo) entry.getValue()).getMinViewablePercent())) {
                this.visibleViews.add(view);
            } else {
                this.invisibleViews.add(view);
            }
        }
        Iterator<View> it2 = this.visibleViews.iterator();
        while (it2.hasNext()) {
            View next = it2.next();
            C7807OooO0oo oooO0oo = (C7807OooO0oo) this.this$0.trackedViews.get(next);
            if (!(oooO0oo == null || (impressionListener2 = oooO0oo.getImpressionListener()) == null)) {
                impressionListener2.onImpression(next);
            }
            OooOO0 oooOO0 = this.this$0;
            C8255OooO0o0.OooOO0o(next, "view");
            oooOO0.removeView(next);
        }
        this.visibleViews.clear();
        Iterator<View> it3 = this.invisibleViews.iterator();
        while (it3.hasNext()) {
            View next2 = it3.next();
            C7807OooO0oo oooO0oo2 = (C7807OooO0oo) this.this$0.trackedViews.get(next2);
            if (!(oooO0oo2 == null || (impressionListener = oooO0oo2.getImpressionListener()) == null)) {
                impressionListener.onViewInvisible(next2);
            }
        }
        this.invisibleViews.clear();
        if ((!this.this$0.trackedViews.isEmpty()) && !this.this$0.setViewTreeObserverSucceed) {
            this.this$0.scheduleVisibilityCheck();
        }
    }
}
