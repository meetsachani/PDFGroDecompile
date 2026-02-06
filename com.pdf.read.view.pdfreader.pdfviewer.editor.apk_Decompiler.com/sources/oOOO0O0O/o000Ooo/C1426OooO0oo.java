package oOOO0O0O.o000OOO;

import android.app.Notification;
import android.app.PendingIntent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import androidx.core.graphics.drawable.IconCompat;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o000OOO.OooO0oo  reason: case insensitive filesystem */
public abstract class C1426OooO0oo {
    public static OooOO0 HISPj7KHQ7(Notification.BubbleMetadata bubbleMetadata) {
        OooO oooO;
        if (bubbleMetadata == null) {
            return null;
        }
        if (bubbleMetadata.getShortcutId() != null) {
            oooO = new OooO(bubbleMetadata.getShortcutId());
        } else {
            PendingIntent intent = bubbleMetadata.getIntent();
            Icon icon = bubbleMetadata.getIcon();
            PorterDuff.Mode mode = IconCompat.OooO0O0;
            oooO = new OooO(intent, C8253OooO0Oo.OooOOo0(icon));
        }
        oooO.BsUTWEAMAI(1, bubbleMetadata.getAutoExpandBubble());
        oooO.Wja3o2vx62(bubbleMetadata.getDeleteIntent());
        oooO.BsUTWEAMAI(2, bubbleMetadata.isNotificationSuppressed());
        if (bubbleMetadata.getDesiredHeight() != 0) {
            oooO.eyd3OXAZgV(bubbleMetadata.getDesiredHeight());
        }
        if (bubbleMetadata.getDesiredHeightResId() != 0) {
            oooO.DxDJysLV5r(bubbleMetadata.getDesiredHeightResId());
        }
        return oooO.HISPj7KHQ7();
    }
}
