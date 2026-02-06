package oOOO0O0O.o000OOO;

import android.app.PendingIntent;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

public final class OooO {
    private PendingIntent mDeleteIntent;
    private int mDesiredHeight;
    private int mDesiredHeightResId;
    private int mFlags;
    private IconCompat mIcon;
    private PendingIntent mPendingIntent;
    private String mShortcutId;

    public OooO(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mShortcutId = str;
            return;
        }
        throw new NullPointerException("Bubble requires a non-null shortcut id");
    }

    public final void BsUTWEAMAI(int i, boolean z) {
        if (z) {
            this.mFlags = i | this.mFlags;
            return;
        }
        this.mFlags = (~i) & this.mFlags;
    }

    public final void DxDJysLV5r(int i) {
        this.mDesiredHeightResId = i;
        this.mDesiredHeight = 0;
    }

    public final OooOO0 HISPj7KHQ7() {
        String str = this.mShortcutId;
        if (str == null && this.mPendingIntent == null) {
            throw new NullPointerException("Must supply pending intent or shortcut to bubble");
        } else if (str == null && this.mIcon == null) {
            throw new NullPointerException("Must supply an icon or shortcut for the bubble");
        } else {
            PendingIntent pendingIntent = this.mPendingIntent;
            PendingIntent pendingIntent2 = this.mDeleteIntent;
            IconCompat iconCompat = this.mIcon;
            int i = this.mDesiredHeight;
            int i2 = this.mDesiredHeightResId;
            int i3 = this.mFlags;
            OooOO0 oooOO0 = new OooOO0(pendingIntent, pendingIntent2, iconCompat, i, i2, i3, str);
            oooOO0.HISPj7KHQ7(i3);
            return oooOO0;
        }
    }

    public final void Wja3o2vx62(PendingIntent pendingIntent) {
        this.mDeleteIntent = pendingIntent;
    }

    public final void eyd3OXAZgV(int i) {
        this.mDesiredHeight = Math.max(i, 0);
        this.mDesiredHeightResId = 0;
    }

    public OooO(PendingIntent pendingIntent, IconCompat iconCompat) {
        if (pendingIntent != null) {
            this.mPendingIntent = pendingIntent;
            this.mIcon = iconCompat;
            return;
        }
        throw new NullPointerException("Bubble requires non-null pending intent");
    }
}
