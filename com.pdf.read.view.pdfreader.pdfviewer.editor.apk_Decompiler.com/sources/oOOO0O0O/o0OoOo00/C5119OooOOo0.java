package oOOO0O0O.o0OoOo00;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: oOOO0O0O.o0OoOo00.OooOOo0  reason: case insensitive filesystem */
public abstract class C5119OooOOo0 {
    private static final Comparator<View> VIEW_TOP_COMPARATOR = new OyIbF7L6XB(18);

    public static TextView HISPj7KHQ7(Toolbar toolbar) {
        ArrayList Wja3o2vx62 = Wja3o2vx62(toolbar, toolbar.getSubtitle());
        if (Wja3o2vx62.isEmpty()) {
            return null;
        }
        return (TextView) Collections.max(Wja3o2vx62, VIEW_TOP_COMPARATOR);
    }

    public static ArrayList Wja3o2vx62(Toolbar toolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < toolbar.getChildCount(); i++) {
            View childAt = toolbar.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    public static TextView eyd3OXAZgV(Toolbar toolbar) {
        ArrayList Wja3o2vx62 = Wja3o2vx62(toolbar, toolbar.getTitle());
        if (Wja3o2vx62.isEmpty()) {
            return null;
        }
        return (TextView) Collections.min(Wja3o2vx62, VIEW_TOP_COMPARATOR);
    }
}
