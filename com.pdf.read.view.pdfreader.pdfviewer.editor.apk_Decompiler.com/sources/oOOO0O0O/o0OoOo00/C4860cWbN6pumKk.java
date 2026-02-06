package oOOO0O0O.o0oOoo00;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0Oo0.o0OoOo0;

/* renamed from: oOOO0O0O.o0oOoo00.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4860cWbN6pumKk extends OooOOO {
    /* access modifiers changed from: private */
    public boolean allowAudioMixedChannelCountAdaptiveness;
    /* access modifiers changed from: private */
    public boolean allowAudioMixedDecoderSupportAdaptiveness;
    /* access modifiers changed from: private */
    public boolean allowAudioMixedMimeTypeAdaptiveness;
    /* access modifiers changed from: private */
    public boolean allowAudioMixedSampleRateAdaptiveness;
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
    public final SparseBooleanArray rendererDisabledFlags;
    /* access modifiers changed from: private */
    public final SparseArray<Map<o0OoOo0, C4856OyIbF7L6XB>> selectionOverrides;
    /* access modifiers changed from: private */
    public boolean tunnelingEnabled;

    public C4860cWbN6pumKk(Context context) {
        super.OooOo0O(context);
        Oooo0oo(context);
        this.selectionOverrides = new SparseArray<>();
        this.rendererDisabledFlags = new SparseBooleanArray();
        Oooo0oO();
    }

    public final OooOOO OooOo(int i, int i2) {
        super.OooOo(i, i2);
        return this;
    }

    public final void Oooo0oO() {
        this.exceedVideoConstraintsIfNecessary = true;
        this.allowVideoMixedMimeTypeAdaptiveness = false;
        this.allowVideoNonSeamlessAdaptiveness = true;
        this.allowVideoMixedDecoderSupportAdaptiveness = false;
        this.exceedAudioConstraintsIfNecessary = true;
        this.allowAudioMixedMimeTypeAdaptiveness = false;
        this.allowAudioMixedSampleRateAdaptiveness = false;
        this.allowAudioMixedChannelCountAdaptiveness = false;
        this.allowAudioMixedDecoderSupportAdaptiveness = false;
        this.constrainAudioChannelCountToDeviceCapabilities = true;
        this.exceedRendererCapabilitiesIfNecessary = true;
        this.tunnelingEnabled = false;
        this.allowMultipleAdaptiveSelections = true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r3 = (android.hardware.display.DisplayManager) r9.getSystemService("display");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo0oo(android.content.Context r9) {
        /*
            r8 = this;
            int r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r1 = 0
            r2 = 17
            if (r0 < r2) goto L_0x0016
            java.lang.String r3 = "display"
            java.lang.Object r3 = r9.getSystemService(r3)
            android.hardware.display.DisplayManager r3 = (android.hardware.display.DisplayManager) r3
            if (r3 == 0) goto L_0x0016
            android.view.Display r3 = r3.getDisplay(r1)
            goto L_0x0017
        L_0x0016:
            r3 = 0
        L_0x0017:
            if (r3 != 0) goto L_0x0028
            java.lang.String r3 = "window"
            java.lang.Object r3 = r9.getSystemService(r3)
            android.view.WindowManager r3 = (android.view.WindowManager) r3
            r3.getClass()
            android.view.Display r3 = r3.getDefaultDisplay()
        L_0x0028:
            int r4 = r3.getDisplayId()
            if (r4 != 0) goto L_0x00ae
            boolean r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOOoo(r9)
            if (r4 == 0) goto L_0x00ae
            r4 = 28
            if (r0 >= r4) goto L_0x003f
            java.lang.String r4 = "sys.display-size"
            java.lang.String r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOOO(r4)
            goto L_0x0045
        L_0x003f:
            java.lang.String r4 = "vendor.display-size"
            java.lang.String r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOOO(r4)
        L_0x0045:
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L_0x0084
            java.lang.String r5 = r4.trim()     // Catch:{ NumberFormatException -> 0x0071 }
            java.lang.String r6 = "x"
            r7 = -1
            java.lang.String[] r5 = r5.split(r6, r7)     // Catch:{ NumberFormatException -> 0x0071 }
            int r6 = r5.length     // Catch:{ NumberFormatException -> 0x0071 }
            r7 = 2
            if (r6 != r7) goto L_0x0071
            r1 = r5[r1]     // Catch:{ NumberFormatException -> 0x0071 }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x0071 }
            r6 = 1
            r5 = r5[r6]     // Catch:{ NumberFormatException -> 0x0071 }
            int r5 = java.lang.Integer.parseInt(r5)     // Catch:{ NumberFormatException -> 0x0071 }
            if (r1 <= 0) goto L_0x0071
            if (r5 <= 0) goto L_0x0071
            android.graphics.Point r6 = new android.graphics.Point     // Catch:{ NumberFormatException -> 0x0071 }
            r6.<init>(r1, r5)     // Catch:{ NumberFormatException -> 0x0071 }
            goto L_0x00d1
        L_0x0071:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "Invalid display size: "
            r1.<init>(r5)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "Util"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.eyd3OXAZgV(r4, r1)
        L_0x0084:
            java.lang.String r1 = "Sony"
            java.lang.String r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.eyd3OXAZgV
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x00ae
            java.lang.String r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.DxDJysLV5r
            java.lang.String r4 = "BRAVIA"
            boolean r1 = r1.startsWith(r4)
            if (r1 == 0) goto L_0x00ae
            android.content.pm.PackageManager r9 = r9.getPackageManager()
            java.lang.String r1 = "com.sony.dtv.hardware.panel.qfhd"
            boolean r9 = r9.hasSystemFeature(r1)
            if (r9 == 0) goto L_0x00ae
            android.graphics.Point r6 = new android.graphics.Point
            r9 = 3840(0xf00, float:5.381E-42)
            r0 = 2160(0x870, float:3.027E-42)
            r6.<init>(r9, r0)
            goto L_0x00d1
        L_0x00ae:
            android.graphics.Point r6 = new android.graphics.Point
            r6.<init>()
            r9 = 23
            if (r0 < r9) goto L_0x00c8
            android.view.Display$Mode r9 = r3.getMode()
            int r0 = r9.getPhysicalWidth()
            r6.x = r0
            int r9 = r9.getPhysicalHeight()
            r6.y = r9
            goto L_0x00d1
        L_0x00c8:
            if (r0 < r2) goto L_0x00ce
            r3.getRealSize(r6)
            goto L_0x00d1
        L_0x00ce:
            r3.getSize(r6)
        L_0x00d1:
            int r9 = r6.x
            int r0 = r6.y
            r8.OooOo(r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOoo00.C4860cWbN6pumKk.Oooo0oo(android.content.Context):void");
    }

    public C4860cWbN6pumKk(C4858SJowARcXwM sJowARcXwM) {
        OooOOoo(sJowARcXwM);
        this.exceedVideoConstraintsIfNecessary = sJowARcXwM.o000O0Oo;
        this.allowVideoMixedMimeTypeAdaptiveness = sJowARcXwM.o000OO0O;
        this.allowVideoNonSeamlessAdaptiveness = sJowARcXwM.o000O0O0;
        this.allowVideoMixedDecoderSupportAdaptiveness = sJowARcXwM.o000O0o0;
        this.exceedAudioConstraintsIfNecessary = sJowARcXwM.o000O0oO;
        this.allowAudioMixedMimeTypeAdaptiveness = sJowARcXwM.o000O0oo;
        this.allowAudioMixedSampleRateAdaptiveness = sJowARcXwM.o000O;
        this.allowAudioMixedChannelCountAdaptiveness = sJowARcXwM.o000OO00;
        this.allowAudioMixedDecoderSupportAdaptiveness = sJowARcXwM.o0OoO0o;
        this.constrainAudioChannelCountToDeviceCapabilities = sJowARcXwM.o000OO0o;
        this.exceedRendererCapabilitiesIfNecessary = sJowARcXwM.o000OOO;
        this.tunnelingEnabled = sJowARcXwM.o000OOo0;
        this.allowMultipleAdaptiveSelections = sJowARcXwM.o000OOoO;
        SparseArray HISPj7KHQ7 = sJowARcXwM.selectionOverrides;
        SparseArray<Map<o0OoOo0, C4856OyIbF7L6XB>> sparseArray = new SparseArray<>();
        for (int i = 0; i < HISPj7KHQ7.size(); i++) {
            sparseArray.put(HISPj7KHQ7.keyAt(i), new HashMap((Map) HISPj7KHQ7.valueAt(i)));
        }
        this.selectionOverrides = sparseArray;
        this.rendererDisabledFlags = sJowARcXwM.rendererDisabledFlags.clone();
    }

    public C4860cWbN6pumKk() {
        this.selectionOverrides = new SparseArray<>();
        this.rendererDisabledFlags = new SparseBooleanArray();
        Oooo0oO();
    }
}
