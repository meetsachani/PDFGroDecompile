package oOOO0O0O.o0oOo0o0;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oOo0o0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4833DxDJysLV5r {
    private static final int OFF = 0;
    private static final int ON = 1;
    private int backgroundColor;
    private int bold = -1;
    private boolean combineUpright = false;
    private int fontColor;
    @Nullable
    private String fontFamily = null;
    private float fontSize;
    private int fontSizeUnit = -1;
    private boolean hasBackgroundColor = false;
    private boolean hasFontColor = false;
    private int italic = -1;
    private int linethrough = -1;
    private int rubyPosition = -1;
    private Set<String> targetClasses = Collections.emptySet();
    private String targetId = "";
    private String targetTag = "";
    private String targetVoice = "";
    private int underline = -1;

    public static int OooOOoo(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }

    public final float BsUTWEAMAI() {
        return this.fontSize;
    }

    public final String DxDJysLV5r() {
        return this.fontFamily;
    }

    public final int HISPj7KHQ7() {
        if (this.hasBackgroundColor) {
            return this.backgroundColor;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public final void OooO(String str) {
        this.fontFamily = C5362HISPj7KHQ7.eyd3OXAZgV(str);
    }

    public final boolean OooO00o() {
        return this.hasBackgroundColor;
    }

    public final boolean OooO0O0() {
        return this.hasFontColor;
    }

    public final boolean OooO0OO() {
        return this.linethrough == 1;
    }

    public final boolean OooO0Oo() {
        return this.underline == 1;
    }

    public final void OooO0o() {
        this.bold = 1;
    }

    public final void OooO0o0(int i) {
        this.backgroundColor = i;
        this.hasBackgroundColor = true;
    }

    public final void OooO0oO(boolean z) {
        this.combineUpright = z;
    }

    public final void OooO0oo(int i) {
        this.fontColor = i;
        this.hasFontColor = true;
    }

    public final void OooOO0(float f) {
        this.fontSize = f;
    }

    public final void OooOO0O(int i) {
        this.fontSizeUnit = i;
    }

    public final void OooOO0o() {
        this.italic = 1;
    }

    public final void OooOOO(String[] strArr) {
        this.targetClasses = new HashSet(Arrays.asList(strArr));
    }

    public final void OooOOO0(int i) {
        this.rubyPosition = i;
    }

    public final void OooOOOO(String str) {
        this.targetId = str;
    }

    public final void OooOOOo(String str) {
        this.targetTag = str;
    }

    public final void OooOOo() {
        this.underline = 1;
    }

    public final void OooOOo0(String str) {
        this.targetVoice = str;
    }

    public final int OyIbF7L6XB() {
        int i = this.bold;
        if (i == -1 && this.italic == -1) {
            return -1;
        }
        int i2 = 0;
        int i3 = i == 1 ? 1 : 0;
        if (this.italic == 1) {
            i2 = 2;
        }
        return i3 | i2;
    }

    public final int R7N8DF4OVS() {
        return this.fontSizeUnit;
    }

    public final int SJowARcXwM(String str, String str2, Set set, String str3) {
        if (this.targetId.isEmpty() && this.targetTag.isEmpty() && this.targetClasses.isEmpty() && this.targetVoice.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int OooOOoo = OooOOoo(OooOOoo(OooOOoo(0, this.targetId, str, 1073741824), this.targetTag, str2, 2), this.targetVoice, str3, 4);
        if (OooOOoo == -1 || !set.containsAll(this.targetClasses)) {
            return 0;
        }
        return (this.targetClasses.size() * 4) + OooOOoo;
    }

    public final boolean Wja3o2vx62() {
        return this.combineUpright;
    }

    public final int cWbN6pumKk() {
        return this.rubyPosition;
    }

    public final int eyd3OXAZgV() {
        if (this.hasFontColor) {
            return this.fontColor;
        }
        throw new IllegalStateException("Font color not defined");
    }
}
