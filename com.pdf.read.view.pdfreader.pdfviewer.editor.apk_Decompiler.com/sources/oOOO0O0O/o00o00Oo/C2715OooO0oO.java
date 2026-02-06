package oOOO0O0O.o00o00Oo;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* renamed from: oOOO0O0O.o00o00Oo.OooO0oO  reason: case insensitive filesystem */
public final class C2715OooO0oO extends RecyclerView {
    public final /* synthetic */ ViewPager2 o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2715OooO0oO(ViewPager2 viewPager2, Context context) {
        super(context);
        this.o0000OO0 = viewPager2;
    }

    public final CharSequence getAccessibilityClassName() {
        this.o0000OO0.o0000Oo.getClass();
        return super.getAccessibilityClassName();
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        ViewPager2 viewPager2 = this.o0000OO0;
        accessibilityEvent.setFromIndex(viewPager2.o0000OO0);
        accessibilityEvent.setToIndex(viewPager2.o0000OO0);
        accessibilityEvent.setSource(viewPager2.o0000Oo.HISPj7KHQ7);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.o0000OO0.Wja3o2vx62() && super.onInterceptTouchEvent(motionEvent);
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.o0000OO0.Wja3o2vx62() && super.onTouchEvent(motionEvent);
    }
}
