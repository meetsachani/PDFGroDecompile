package oOOO0O0O.o00O0OOo;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.WindowManager;
import java.util.Map;
import oOOO0O0O.o00O000.C1901OoooOo0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O0OO0.C2126o00ooo;

public final class OooO00o extends C1901OoooOo0 {
    /* access modifiers changed from: private */
    public boolean allowAudioMixedChannelCountAdaptiveness;
    /* access modifiers changed from: private */
    public boolean allowAudioMixedDecoderSupportAdaptiveness;
    /* access modifiers changed from: private */
    public boolean allowAudioMixedMimeTypeAdaptiveness;
    /* access modifiers changed from: private */
    public boolean allowAudioMixedSampleRateAdaptiveness;
    /* access modifiers changed from: private */
    public boolean allowAudioNonSeamlessAdaptiveness;
    /* access modifiers changed from: private */
    public boolean allowInvalidateSelectionsOnRendererCapabilitiesChange;
    /* access modifiers changed from: private */
    public boolean allowMultipleAdaptiveSelections;
    /* access modifiers changed from: private */
    public boolean allowVideoMixedDecoderSupportAdaptiveness;
    /* access modifiers changed from: private */
    public boolean allowVideoMixedMimeTypeAdaptiveness;
    /* access modifiers changed from: private */
    public boolean allowVideoNonSeamlessAdaptiveness;
    /* access modifiers changed from: private */
    public boolean constrainAudioChannelCountToDeviceCapabilities;
    /* access modifiers changed from: private */
    public boolean exceedAudioConstraintsIfNecessary;
    /* access modifiers changed from: private */
    public boolean exceedRendererCapabilitiesIfNecessary;
    /* access modifiers changed from: private */
    public boolean exceedVideoConstraintsIfNecessary;
    /* access modifiers changed from: private */
    public final SparseBooleanArray rendererDisabledFlags = new SparseBooleanArray();
    /* access modifiers changed from: private */
    public final SparseArray<Map<C2126o00ooo, Object>> selectionOverrides = new SparseArray<>();
    /* access modifiers changed from: private */
    public boolean tunnelingEnabled;

    public OooO00o(Context context) {
        super.OooOo00(context);
        Oooo0oO(context);
        Oooo0o();
    }

    public final C1901OoooOo0 OooOo0(int i, int i2) {
        super.OooOo0(i, i2);
        return this;
    }

    public final void Oooo0o() {
        this.exceedVideoConstraintsIfNecessary = true;
        this.allowVideoMixedMimeTypeAdaptiveness = false;
        this.allowVideoNonSeamlessAdaptiveness = true;
        this.allowVideoMixedDecoderSupportAdaptiveness = false;
        this.exceedAudioConstraintsIfNecessary = true;
        this.allowAudioMixedMimeTypeAdaptiveness = false;
        this.allowAudioMixedSampleRateAdaptiveness = false;
        this.allowAudioMixedChannelCountAdaptiveness = false;
        this.allowAudioMixedDecoderSupportAdaptiveness = false;
        this.allowAudioNonSeamlessAdaptiveness = true;
        this.constrainAudioChannelCountToDeviceCapabilities = true;
        this.exceedRendererCapabilitiesIfNecessary = true;
        this.tunnelingEnabled = false;
        this.allowMultipleAdaptiveSelections = true;
        this.allowInvalidateSelectionsOnRendererCapabilitiesChange = false;
    }

    public final void Oooo0oO(Context context) {
        Point point;
        int i = C1919OooOo0o.HISPj7KHQ7;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        int displayId = display.getDisplayId();
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        if (displayId == 0 && C1919OooOo0o.OooOo0(context)) {
            String OooOOOO = i2 < 28 ? C1919OooOo0o.OooOOOO("sys.display-size") : C1919OooOo0o.OooOOOO("vendor.display-size");
            if (!TextUtils.isEmpty(OooOOOO)) {
                try {
                    String[] split = OooOOOO.trim().split("x", -1);
                    if (split.length == 2) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        if (parseInt > 0 && parseInt2 > 0) {
                            point = new Point(parseInt, parseInt2);
                            OooOo0(point.x, point.y);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                OooO.eyd3OXAZgV("Util", "Invalid display size: " + OooOOOO);
            }
            if ("Sony".equals(C1919OooOo0o.eyd3OXAZgV) && C1919OooOo0o.DxDJysLV5r.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                point = new Point(3840, 2160);
                OooOo0(point.x, point.y);
            }
        }
        point = new Point();
        if (i2 >= 23) {
            Display.Mode mode = display.getMode();
            point.x = mode.getPhysicalWidth();
            point.y = mode.getPhysicalHeight();
        } else {
            display.getRealSize(point);
        }
        OooOo0(point.x, point.y);
    }

    public OooO00o() {
        Oooo0o();
    }
}
