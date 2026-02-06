package oOOO0O0O.o000OOO;

import android.app.Notification;
import android.app.RemoteInput;
import android.app.Service;
import android.content.Context;
import android.content.LocusId;
import android.graphics.BlendMode;
import android.graphics.Insets;
import android.graphics.Paint;
import androidx.core.graphics.BlendModeCompat;
import oOOO0O0O.o000Oo00.C1449HISPj7KHQ7;

public abstract class R7N8DF4OVS {
    public static String BsUTWEAMAI(LocusId locusId) {
        return locusId.getId();
    }

    public static int DxDJysLV5r(RemoteInput remoteInput) {
        return remoteInput.getEditChoicesBeforeSending();
    }

    public static LocusId HISPj7KHQ7(String str) {
        return new LocusId(str);
    }

    public static Insets OooO00o(int i, int i2, int i3, int i4) {
        return Insets.of(i, i2, i3, i4);
    }

    public static void OooO0O0(Notification.Builder builder, boolean z) {
        builder.setAllowSystemGeneratedContextualActions(z);
    }

    public static void OooO0OO(Paint paint, Object obj) {
        paint.setBlendMode((BlendMode) obj);
    }

    public static void OooO0Oo(Notification.Builder builder) {
        builder.setBubbleMetadata((Notification.BubbleMetadata) null);
    }

    public static void OooO0o(RemoteInput.Builder builder, int i) {
        builder.setEditChoicesBeforeSending(i);
    }

    public static void OooO0o0(Notification.Action.Builder builder, boolean z) {
        builder.setContextual(z);
    }

    public static void OooO0oO(Service service, Notification notification, int i) {
        if (i == 0 || i == -1) {
            service.startForeground(101, notification, i);
        } else {
            service.startForeground(101, notification, 0);
        }
    }

    public static void OooO0oo(Service service, Notification notification, int i) {
        if (i == 0 || i == -1) {
            service.startForeground(101, notification, i);
        } else {
            service.startForeground(101, notification, i & 1073745919);
        }
    }

    public static Object OyIbF7L6XB(BlendModeCompat blendModeCompat) {
        switch (C1449HISPj7KHQ7.HISPj7KHQ7[blendModeCompat.ordinal()]) {
            case 1:
                return BlendMode.CLEAR;
            case 2:
                return BlendMode.SRC;
            case 3:
                return BlendMode.DST;
            case 4:
                return BlendMode.SRC_OVER;
            case 5:
                return BlendMode.DST_OVER;
            case 6:
                return BlendMode.SRC_IN;
            case 7:
                return BlendMode.DST_IN;
            case 8:
                return BlendMode.SRC_OUT;
            case 9:
                return BlendMode.DST_OUT;
            case 10:
                return BlendMode.SRC_ATOP;
            case 11:
                return BlendMode.DST_ATOP;
            case 12:
                return BlendMode.XOR;
            case 13:
                return BlendMode.PLUS;
            case 14:
                return BlendMode.MODULATE;
            case 15:
                return BlendMode.SCREEN;
            case 16:
                return BlendMode.OVERLAY;
            case 17:
                return BlendMode.DARKEN;
            case 18:
                return BlendMode.LIGHTEN;
            case 19:
                return BlendMode.COLOR_DODGE;
            case 20:
                return BlendMode.COLOR_BURN;
            case 21:
                return BlendMode.HARD_LIGHT;
            case 22:
                return BlendMode.SOFT_LIGHT;
            case 23:
                return BlendMode.DIFFERENCE;
            case 24:
                return BlendMode.EXCLUSION;
            case 25:
                return BlendMode.MULTIPLY;
            case 26:
                return BlendMode.HUE;
            case 27:
                return BlendMode.SATURATION;
            case 28:
                return BlendMode.COLOR;
            case 29:
                return BlendMode.LUMINOSITY;
            default:
                return null;
        }
    }

    public static LocusId R7N8DF4OVS(Notification notification) {
        return notification.getLocusId();
    }

    public static boolean SJowARcXwM(Notification.Action action) {
        return action.isContextual();
    }

    public static boolean Wja3o2vx62(Notification notification) {
        return notification.getAllowSystemGeneratedContextualActions();
    }

    public static String cWbN6pumKk(Context context) {
        return context.getOpPackageName();
    }

    public static Notification.BubbleMetadata eyd3OXAZgV(Notification notification) {
        return notification.getBubbleMetadata();
    }
}
