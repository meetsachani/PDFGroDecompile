package com.example.basemodule.ads.auto_interstitial;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o0oOoO.C6367DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 {
    private static long defaultTime;
    /* access modifiers changed from: private */
    public static int tapCount;
    @NotNull
    private String approach = "";
    @Nullable
    private Integer autoMixCrossPosition;
    private boolean isBackTap;
    @Nullable
    private C8395OoooOoO job;
    private int repeatTapCount = -1;
    private int repeatTimeCount;
    private int startTapCount = -1;
    private int startTimeCount;

    public static void OooO0Oo() {
        defaultTime = System.currentTimeMillis();
    }

    public static void OooO0oO(int i) {
        tapCount = i;
    }

    public static void OooOO0o() {
        tapCount++;
    }

    public final int BsUTWEAMAI() {
        return this.repeatTimeCount;
    }

    public final C8395OoooOoO DxDJysLV5r() {
        return this.job;
    }

    public final boolean OooO() {
        int i;
        int i2;
        String str = this.approach;
        int hashCode = str.hashCode();
        if (hashCode != 108124) {
            if (hashCode != 114595) {
                if (hashCode == 3560141 && str.equals("time") && 1 <= (i2 = this.repeatTimeCount) && i2 < 16) {
                    return true;
                }
            } else if (str.equals("tap") && (i = this.repeatTapCount) >= 0 && i < 5) {
                return true;
            }
        } else if (str.equals("mix")) {
            int i3 = this.repeatTimeCount;
            if (1 <= i3 && i3 < 16) {
                return true;
            }
            int i4 = this.repeatTapCount;
            if (i4 >= 0 && i4 < 5) {
                return true;
            }
        }
        return false;
    }

    public final void OooO00o(long j, Function0 function0) {
        if (this.job == null) {
            this.job = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new AutoIntAdHelper$runWithDelay$1(j, function0, this, (C9872eyd3OXAZgV<? super AutoIntAdHelper$runWithDelay$1>) null), 3);
        }
    }

    public final void OooO0O0(Integer num) {
        this.autoMixCrossPosition = num;
    }

    public final void OooO0OO(String str, int i, int i2, int i3, boolean z, int i4) {
        this.startTapCount = i;
        this.repeatTapCount = i2;
        this.startTimeCount = i3;
        this.repeatTimeCount = i4;
        this.isBackTap = z;
        this.approach = str;
    }

    public final void OooO0o() {
        this.startTimeCount = -2;
    }

    public final void OooO0o0() {
        this.job = null;
    }

    public final void OooO0oo(C6367DxDJysLV5r dxDJysLV5r) {
        int i = this.startTapCount;
        int i2 = tapCount;
        if (i > 4 && i2 == i / 2) {
            dxDJysLV5r.invoke((Object) null);
        }
        int i3 = this.startTapCount;
        int i4 = this.repeatTapCount;
        int i5 = tapCount;
        if (i4 > 4) {
            int i6 = (((i5 - i3) / i4) * i4) + i3;
            if (i5 != ((i4 + i6) + i6) / 2) {
                return;
            }
            if (C8255OooO0o0.OooO0o(this.approach, "mix")) {
                dxDJysLV5r.invoke(Integer.valueOf(tapCount));
            } else {
                dxDJysLV5r.invoke((Object) null);
            }
        }
    }

    public final boolean OooOO0(long j) {
        int i = this.repeatTimeCount;
        return i >= 0 && i > 0 && (j - defaultTime) / ((long) 1000) >= ((long) i) && this.startTimeCount == -2;
    }

    public final boolean OooOO0O(long j) {
        int i = this.startTimeCount;
        return i > 0 && (j - defaultTime) / ((long) 1000) >= ((long) i);
    }

    public final boolean OyIbF7L6XB() {
        int i;
        int i2 = this.startTapCount;
        if (i2 != 0 && (i = tapCount) >= i2) {
            int i3 = this.repeatTapCount;
            if (i3 == -1 && i == i2) {
                return true;
            }
            return i3 != -1 && (i - i2) % (i3 + 1) == 0;
        }
    }

    public final int R7N8DF4OVS() {
        return this.startTapCount;
    }

    public final boolean SJowARcXwM() {
        return this.isBackTap;
    }

    public final String Wja3o2vx62() {
        return this.approach;
    }

    public final int cWbN6pumKk() {
        return this.startTimeCount;
    }

    public final Integer eyd3OXAZgV() {
        return this.autoMixCrossPosition;
    }
}
