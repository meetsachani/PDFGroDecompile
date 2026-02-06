package oOOO0O0O.o0OOooO0;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import oOOO0O0O.o0OO0O0.BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0OOooO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4493DxDJysLV5r {
    public static final char[] HISPj7KHQ7 = new char[0];
    private final C4494HISPj7KHQ7 _allocator;
    private char[] _currentSegment;
    private int _currentSize;
    private boolean _hasSegments;
    private char[] _inputBuffer;
    private int _inputLen;
    private int _inputStart;
    private char[] _resultArray;
    private String _resultString;
    private int _segmentSize;
    private ArrayList<char[]> _segments;

    public C4493DxDJysLV5r(C4494HISPj7KHQ7 hISPj7KHQ7) {
        this._allocator = hISPj7KHQ7;
    }

    public final String BsUTWEAMAI() {
        String str;
        if (this._resultString == null) {
            char[] cArr = this._resultArray;
            if (cArr != null) {
                str = new String(cArr);
            } else {
                int i = this._inputStart;
                str = "";
                if (i >= 0) {
                    int i2 = this._inputLen;
                    if (i2 < 1) {
                        this._resultString = str;
                        return str;
                    }
                    str = new String(this._inputBuffer, i, i2);
                } else {
                    int i3 = this._segmentSize;
                    int i4 = this._currentSize;
                    if (i3 != 0) {
                        StringBuilder sb = new StringBuilder(i3 + i4);
                        ArrayList<char[]> arrayList = this._segments;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                char[] cArr2 = this._segments.get(i5);
                                sb.append(cArr2, 0, cArr2.length);
                            }
                        }
                        sb.append(this._currentSegment, 0, this._currentSize);
                        this._resultString = sb.toString();
                    } else if (i4 != 0) {
                        str = new String(this._currentSegment, 0, i4);
                    }
                }
            }
            this._resultString = str;
        }
        return this._resultString;
    }

    public final BigDecimal DxDJysLV5r() {
        char[] cArr;
        char[] cArr2;
        char[] cArr3 = this._resultArray;
        if (cArr3 != null) {
            return BsUTWEAMAI.HISPj7KHQ7(0, cArr3, cArr3.length);
        }
        int i = this._inputStart;
        if (i >= 0 && (cArr2 = this._inputBuffer) != null) {
            return BsUTWEAMAI.HISPj7KHQ7(i, cArr2, this._inputLen);
        }
        if (this._segmentSize == 0 && (cArr = this._currentSegment) != null) {
            return BsUTWEAMAI.HISPj7KHQ7(0, cArr, this._currentSize);
        }
        char[] eyd3OXAZgV = eyd3OXAZgV();
        String str = BsUTWEAMAI.HISPj7KHQ7;
        return BsUTWEAMAI.HISPj7KHQ7(0, eyd3OXAZgV, eyd3OXAZgV.length);
    }

    public final char[] HISPj7KHQ7(int i) {
        C4494HISPj7KHQ7 hISPj7KHQ7 = this._allocator;
        return hISPj7KHQ7 != null ? hISPj7KHQ7.Wja3o2vx62(2, i) : new char[Math.max(i, 1000)];
    }

    public final String OooO(int i) {
        this._currentSize = i;
        if (this._segmentSize > 0) {
            return BsUTWEAMAI();
        }
        String str = i == 0 ? "" : new String(this._currentSegment, 0, i);
        this._resultString = str;
        return str;
    }

    public final char[] OooO00o() {
        if (this._inputStart >= 0) {
            OooOO0o(1);
        } else {
            char[] cArr = this._currentSegment;
            if (cArr == null) {
                this._currentSegment = HISPj7KHQ7(0);
            } else if (this._currentSize >= cArr.length) {
                cWbN6pumKk();
            }
        }
        return this._currentSegment;
    }

    public final int OooO0O0() {
        return this._currentSize;
    }

    public final char[] OooO0OO() {
        if (this._inputStart >= 0) {
            return this._inputBuffer;
        }
        char[] cArr = this._resultArray;
        if (cArr != null) {
            return cArr;
        }
        String str = this._resultString;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this._resultArray = charArray;
            return charArray;
        } else if (this._hasSegments) {
            return eyd3OXAZgV();
        } else {
            char[] cArr2 = this._currentSegment;
            return cArr2 == null ? HISPj7KHQ7 : cArr2;
        }
    }

    public final int OooO0Oo() {
        int i = this._inputStart;
        if (i >= 0) {
            return i;
        }
        return 0;
    }

    public final void OooO0o(int i, char[] cArr, int i2) {
        this._inputBuffer = null;
        this._inputStart = -1;
        this._inputLen = 0;
        this._resultString = null;
        this._resultArray = null;
        if (this._hasSegments) {
            Wja3o2vx62();
        } else if (this._currentSegment == null) {
            this._currentSegment = HISPj7KHQ7(i2);
        }
        this._segmentSize = 0;
        this._currentSize = 0;
        if (this._inputStart >= 0) {
            OooOO0o(i2);
        }
        this._resultString = null;
        this._resultArray = null;
        char[] cArr2 = this._currentSegment;
        int length = cArr2.length;
        int i3 = this._currentSize;
        int i4 = length - i3;
        if (i4 >= i2) {
            System.arraycopy(cArr, i, cArr2, i3, i2);
            this._currentSize += i2;
            return;
        }
        if (i4 > 0) {
            System.arraycopy(cArr, i, cArr2, i3, i4);
            i += i4;
            i2 -= i4;
        }
        do {
            cWbN6pumKk();
            int min = Math.min(this._currentSegment.length, i2);
            System.arraycopy(cArr, i, this._currentSegment, 0, min);
            this._currentSize += min;
            i += min;
            i2 -= min;
        } while (i2 > 0);
    }

    public final void OooO0o0() {
        if (this._allocator == null) {
            this._inputStart = -1;
            this._currentSize = 0;
            this._inputLen = 0;
            this._inputBuffer = null;
            this._resultString = null;
            this._resultArray = null;
            if (this._hasSegments) {
                Wja3o2vx62();
            }
        } else if (this._currentSegment != null) {
            this._inputStart = -1;
            this._currentSize = 0;
            this._inputLen = 0;
            this._inputBuffer = null;
            this._resultString = null;
            this._resultArray = null;
            if (this._hasSegments) {
                Wja3o2vx62();
            }
            char[] cArr = this._currentSegment;
            this._currentSegment = null;
            this._allocator.Wja3o2vx62[2] = cArr;
        }
    }

    public final void OooO0oO(int i, char[] cArr, int i2) {
        this._resultString = null;
        this._resultArray = null;
        this._inputBuffer = cArr;
        this._inputStart = i;
        this._inputLen = i2;
        if (this._hasSegments) {
            Wja3o2vx62();
        }
    }

    public final void OooO0oo(String str) {
        this._inputBuffer = null;
        this._inputStart = -1;
        this._inputLen = 0;
        this._resultString = str;
        this._resultArray = null;
        if (this._hasSegments) {
            Wja3o2vx62();
        }
        this._currentSize = 0;
    }

    public final void OooOO0(int i) {
        this._currentSize = i;
    }

    public final int OooOO0O() {
        if (this._inputStart >= 0) {
            return this._inputLen;
        }
        char[] cArr = this._resultArray;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this._resultString;
        return str != null ? str.length() : this._segmentSize + this._currentSize;
    }

    public final void OooOO0o(int i) {
        int i2 = this._inputLen;
        this._inputLen = 0;
        char[] cArr = this._inputBuffer;
        this._inputBuffer = null;
        int i3 = this._inputStart;
        this._inputStart = -1;
        int i4 = i + i2;
        char[] cArr2 = this._currentSegment;
        if (cArr2 == null || i4 > cArr2.length) {
            this._currentSegment = HISPj7KHQ7(i4);
        }
        if (i2 > 0) {
            System.arraycopy(cArr, i3, this._currentSegment, 0, i2);
        }
        this._segmentSize = 0;
        this._currentSize = i2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002b, code lost:
        if (r0 > 262144) goto L_0x0027;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final char[] OyIbF7L6XB() {
        /*
            r2 = this;
            java.util.ArrayList<char[]> r0 = r2._segments
            if (r0 != 0) goto L_0x000b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2._segments = r0
        L_0x000b:
            r0 = 1
            r2._hasSegments = r0
            java.util.ArrayList<char[]> r0 = r2._segments
            char[] r1 = r2._currentSegment
            r0.add(r1)
            char[] r0 = r2._currentSegment
            int r0 = r0.length
            int r1 = r2._segmentSize
            int r1 = r1 + r0
            r2._segmentSize = r1
            r1 = 0
            r2._currentSize = r1
            int r1 = r0 >> 1
            int r0 = r0 + r1
            r1 = 1000(0x3e8, float:1.401E-42)
            if (r0 >= r1) goto L_0x0029
        L_0x0027:
            r0 = r1
            goto L_0x002e
        L_0x0029:
            r1 = 262144(0x40000, float:3.67342E-40)
            if (r0 <= r1) goto L_0x002e
            goto L_0x0027
        L_0x002e:
            char[] r0 = new char[r0]
            r2._currentSegment = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOooO0.C4493DxDJysLV5r.OyIbF7L6XB():char[]");
    }

    public final char[] R7N8DF4OVS() {
        this._inputStart = -1;
        this._currentSize = 0;
        this._inputLen = 0;
        this._inputBuffer = null;
        this._resultString = null;
        this._resultArray = null;
        if (this._hasSegments) {
            Wja3o2vx62();
        }
        char[] cArr = this._currentSegment;
        if (cArr != null) {
            return cArr;
        }
        char[] HISPj7KHQ72 = HISPj7KHQ7(0);
        this._currentSegment = HISPj7KHQ72;
        return HISPj7KHQ72;
    }

    public final char[] SJowARcXwM() {
        char[] cArr = this._currentSegment;
        int length = cArr.length;
        int i = (length >> 1) + length;
        if (i > 262144) {
            i = (length >> 2) + length;
        }
        char[] copyOf = Arrays.copyOf(cArr, i);
        this._currentSegment = copyOf;
        return copyOf;
    }

    public final void Wja3o2vx62() {
        this._hasSegments = false;
        this._segments.clear();
        this._segmentSize = 0;
        this._currentSize = 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002a, code lost:
        if (r0 > 262144) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk() {
        /*
            r3 = this;
            java.util.ArrayList<char[]> r0 = r3._segments
            if (r0 != 0) goto L_0x000b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3._segments = r0
        L_0x000b:
            char[] r0 = r3._currentSegment
            r1 = 1
            r3._hasSegments = r1
            java.util.ArrayList<char[]> r1 = r3._segments
            r1.add(r0)
            int r1 = r3._segmentSize
            int r2 = r0.length
            int r1 = r1 + r2
            r3._segmentSize = r1
            r1 = 0
            r3._currentSize = r1
            int r0 = r0.length
            int r1 = r0 >> 1
            int r0 = r0 + r1
            r1 = 1000(0x3e8, float:1.401E-42)
            if (r0 >= r1) goto L_0x0028
        L_0x0026:
            r0 = r1
            goto L_0x002d
        L_0x0028:
            r1 = 262144(0x40000, float:3.67342E-40)
            if (r0 <= r1) goto L_0x002d
            goto L_0x0026
        L_0x002d:
            char[] r0 = new char[r0]
            r3._currentSegment = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOooO0.C4493DxDJysLV5r.cWbN6pumKk():void");
    }

    public final char[] eyd3OXAZgV() {
        int i;
        char[] cArr = this._resultArray;
        if (cArr == null) {
            String str = this._resultString;
            if (str != null) {
                cArr = str.toCharArray();
            } else {
                int i2 = this._inputStart;
                char[] cArr2 = HISPj7KHQ7;
                if (i2 >= 0) {
                    int i3 = this._inputLen;
                    if (i3 >= 1) {
                        cArr = i2 == 0 ? Arrays.copyOf(this._inputBuffer, i3) : Arrays.copyOfRange(this._inputBuffer, i2, i3 + i2);
                    }
                } else {
                    int OooOO0O = OooOO0O();
                    if (OooOO0O >= 1) {
                        cArr = new char[OooOO0O];
                        ArrayList<char[]> arrayList = this._segments;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            i = 0;
                            for (int i4 = 0; i4 < size; i4++) {
                                char[] cArr3 = this._segments.get(i4);
                                int length = cArr3.length;
                                System.arraycopy(cArr3, 0, cArr, i, length);
                                i += length;
                            }
                        } else {
                            i = 0;
                        }
                        System.arraycopy(this._currentSegment, 0, cArr, i, this._currentSize);
                    }
                }
                cArr = cArr2;
            }
            this._resultArray = cArr;
        }
        return cArr;
    }

    public final String toString() {
        return BsUTWEAMAI();
    }
}
