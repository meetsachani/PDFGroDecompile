package oOOO0O0O.o0O0O0oo;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import oOOO0O0O.o0O0O0oO.C3768eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O0O0oo.OooO00o  reason: case insensitive filesystem */
public abstract class C3772OooO00o extends C3771HISPj7KHQ7 {
    private static final String TAG = "ViewTarget";
    private static boolean isTagUsedAtLeastOnce = false;
    private static int tagId = 2131362526;
    @Nullable
    private View.OnAttachStateChangeListener attachStateListener;
    private boolean isAttachStateListenerAdded;
    private boolean isClearedByUs;
    public final View o0000OO0;
    private final C3773OyIbF7L6XB sizeDeterminer;

    public C3772OooO00o(View view) {
        C8368OooOo0o.OooOOo0(view, "Argument must not be null");
        this.o0000OO0 = view;
        this.sizeDeterminer = new C3773OyIbF7L6XB(view);
    }

    public final C3768eyd3OXAZgV getRequest() {
        Object tag = this.o0000OO0.getTag(tagId);
        if (tag == null) {
            return null;
        }
        if (tag instanceof C3768eyd3OXAZgV) {
            return (C3768eyd3OXAZgV) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public final void getSize(C3774R7N8DF4OVS r7n8df4ovs) {
        this.sizeDeterminer.eyd3OXAZgV(r7n8df4ovs);
    }

    public void onLoadCleared(Drawable drawable) {
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        this.sizeDeterminer.Wja3o2vx62();
        if (!this.isClearedByUs && (onAttachStateChangeListener = this.attachStateListener) != null && this.isAttachStateListenerAdded) {
            this.o0000OO0.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.isAttachStateListenerAdded = false;
        }
    }

    public void onLoadStarted(Drawable drawable) {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.attachStateListener;
        if (onAttachStateChangeListener != null && !this.isAttachStateListenerAdded) {
            this.o0000OO0.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.isAttachStateListenerAdded = true;
        }
    }

    public final void removeCallback(C3774R7N8DF4OVS r7n8df4ovs) {
        this.sizeDeterminer.cWbN6pumKk(r7n8df4ovs);
    }

    public final void setRequest(C3768eyd3OXAZgV eyd3oxazgv) {
        isTagUsedAtLeastOnce = true;
        this.o0000OO0.setTag(tagId, eyd3oxazgv);
    }

    public final String toString() {
        return "Target for: " + this.o0000OO0;
    }
}
