package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;

public class AlertController$RecycleListView extends ListView {
    private final int mPaddingBottomNoButtons;
    private final int mPaddingTopNoTitle;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0615HISPj7KHQ7.OooOO0O);
        this.mPaddingBottomNoButtons = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.mPaddingTopNoTitle = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }

    public final void HISPj7KHQ7(boolean z, boolean z2) {
        if (!z2 || !z) {
            setPadding(getPaddingLeft(), z ? getPaddingTop() : this.mPaddingTopNoTitle, getPaddingRight(), z2 ? getPaddingBottom() : this.mPaddingBottomNoButtons);
        }
    }
}
