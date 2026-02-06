package oOOO0O0O.o0ooO0oo;

/* renamed from: oOOO0O0O.o0ooO0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6795HISPj7KHQ7 {
    private int[] hyphenPoints;
    private int len;
    private String word;

    public C6795HISPj7KHQ7(String str, int[] iArr) {
        this.word = str;
        this.hyphenPoints = iArr;
        this.len = iArr.length;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        for (int i2 = 0; i2 < this.len; i2++) {
            stringBuffer.append(this.word.substring(i, this.hyphenPoints[i2]));
            stringBuffer.append('-');
            i = this.hyphenPoints[i2];
        }
        stringBuffer.append(this.word.substring(i));
        return stringBuffer.toString();
    }
}
