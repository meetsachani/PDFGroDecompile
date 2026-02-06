package oOOO0O0O.o000o000;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: oOOO0O0O.o000o000.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1579HISPj7KHQ7 extends ClickableSpan {
    private final int mClickableSpanActionId;
    private final R7N8DF4OVS mNodeInfoCompat;
    private final int mOriginalClickableSpanId;

    public C1579HISPj7KHQ7(int i, R7N8DF4OVS r7n8df4ovs, int i2) {
        this.mOriginalClickableSpanId = i;
        this.mNodeInfoCompat = r7n8df4ovs;
        this.mClickableSpanActionId = i2;
    }

    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.mOriginalClickableSpanId);
        this.mNodeInfoCompat.OooOo00(this.mClickableSpanActionId, bundle);
    }
}
