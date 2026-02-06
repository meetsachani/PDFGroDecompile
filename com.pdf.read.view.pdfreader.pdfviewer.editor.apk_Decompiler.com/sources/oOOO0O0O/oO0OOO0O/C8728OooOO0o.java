package oOOO0O0O.oO0ooO0O;

import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOO0o  reason: case insensitive filesystem */
public final class C8728OooOO0o {
    @NotNull
    private char[] array = C8747cWbN6pumKk.HISPj7KHQ7.Wja3o2vx62();
    private int size;

    public final void BsUTWEAMAI(String str) {
        int i;
        int i2;
        C8255OooO0o0.OooOOO0(str, "text");
        HISPj7KHQ7(this.size, str.length() + 2);
        char[] cArr = this.array;
        int i3 = this.size;
        int i4 = i3 + 1;
        cArr[i3] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i4);
        int i5 = length + i4;
        int i6 = i4;
        while (i < i5) {
            char c = cArr[i];
            if (c >= C8742OooOoo0.HISPj7KHQ7().length || C8742OooOoo0.HISPj7KHQ7()[c] == 0) {
                i6 = i + 1;
            } else {
                int length2 = str.length();
                for (int i7 = i - i4; i7 < length2; i7++) {
                    HISPj7KHQ7(i, 2);
                    char charAt = str.charAt(i7);
                    if (charAt < C8742OooOoo0.HISPj7KHQ7().length) {
                        byte b2 = C8742OooOoo0.HISPj7KHQ7()[charAt];
                        if (b2 == 0) {
                            i2 = i + 1;
                            this.array[i] = (char) charAt;
                        } else {
                            if (b2 == 1) {
                                String str2 = C8742OooOoo0.Wja3o2vx62()[charAt];
                                C8255OooO0o0.OooOO0(str2);
                                HISPj7KHQ7(i, str2.length());
                                str2.getChars(0, str2.length(), this.array, i);
                                int length3 = str2.length() + i;
                                this.size = length3;
                                i = length3;
                            } else {
                                char[] cArr2 = this.array;
                                cArr2[i] = '\\';
                                cArr2[i + 1] = (char) b2;
                                i += 2;
                                this.size = i;
                            }
                        }
                    } else {
                        i2 = i + 1;
                        this.array[i] = (char) charAt;
                    }
                    i = i2;
                }
                HISPj7KHQ7(i, 1);
                this.array[i] = '\"';
                this.size = i + 1;
                return;
            }
        }
        cArr[i5] = '\"';
        this.size = i5 + 1;
    }

    public final void DxDJysLV5r(char c) {
        HISPj7KHQ7(this.size, 1);
        char[] cArr = this.array;
        int i = this.size;
        this.size = i + 1;
        cArr[i] = c;
    }

    public final void HISPj7KHQ7(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = this.array;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            char[] copyOf = Arrays.copyOf(cArr, i3);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
            this.array = copyOf;
        }
    }

    public final void Wja3o2vx62() {
        C8747cWbN6pumKk cwbn6pumkk = C8747cWbN6pumKk.HISPj7KHQ7;
        char[] cArr = this.array;
        cwbn6pumkk.getClass();
        C8255OooO0o0.OooOOO0(cArr, "array");
        cwbn6pumkk.HISPj7KHQ7(cArr);
    }

    public final void eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "text");
        int length = str.length();
        if (length != 0) {
            HISPj7KHQ7(this.size, length);
            str.getChars(0, str.length(), this.array, this.size);
            this.size += length;
        }
    }

    public final String toString() {
        return new String(this.array, 0, this.size);
    }
}
