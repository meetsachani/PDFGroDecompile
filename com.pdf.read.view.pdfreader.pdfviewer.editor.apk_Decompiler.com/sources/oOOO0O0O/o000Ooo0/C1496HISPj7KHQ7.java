package oOOO0O0O.o000Ooo0;

import android.text.TextUtils;
import java.util.Locale;

/* renamed from: oOOO0O0O.o000Ooo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1496HISPj7KHQ7 {
    private int mFlags;
    private boolean mIsRtlContext;
    private C1497R7N8DF4OVS mTextDirectionHeuristicCompat;

    public C1496HISPj7KHQ7() {
        this.mIsRtlContext = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) != 1 ? false : true;
        this.mTextDirectionHeuristicCompat = C1500eyd3OXAZgV.HISPj7KHQ7;
        this.mFlags = 2;
    }

    public final C1500eyd3OXAZgV HISPj7KHQ7() {
        return (this.mFlags == 2 && this.mTextDirectionHeuristicCompat == C1500eyd3OXAZgV.HISPj7KHQ7) ? this.mIsRtlContext ? C1500eyd3OXAZgV.eyd3OXAZgV : C1500eyd3OXAZgV.Wja3o2vx62 : new C1500eyd3OXAZgV(this.mIsRtlContext, this.mFlags, this.mTextDirectionHeuristicCompat);
    }
}
