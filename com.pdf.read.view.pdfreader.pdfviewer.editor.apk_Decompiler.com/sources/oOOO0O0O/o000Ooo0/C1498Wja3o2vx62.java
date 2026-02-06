package oOOO0O0O.o000Ooo0;

/* renamed from: oOOO0O0O.o000Ooo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1498Wja3o2vx62 {
    private static final byte[] DIR_TYPE_CACHE = new byte[DIR_TYPE_CACHE_SIZE];
    private static final int DIR_TYPE_CACHE_SIZE = 1792;
    private int charIndex;
    private final boolean isHtml = false;
    private char lastChar;
    private final int length;
    private final CharSequence text;

    static {
        for (int i = 0; i < DIR_TYPE_CACHE_SIZE; i++) {
            DIR_TYPE_CACHE[i] = Character.getDirectionality(i);
        }
    }

    public C1498Wja3o2vx62(CharSequence charSequence) {
        this.text = charSequence;
        this.length = charSequence.length();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0081, code lost:
        r7.charIndex = r0;
        r7.lastChar = '>';
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte HISPj7KHQ7() {
        /*
            r7 = this;
            java.lang.CharSequence r0 = r7.text
            int r1 = r7.charIndex
            int r1 = r1 + -1
            char r0 = r0.charAt(r1)
            r7.lastChar = r0
            boolean r0 = java.lang.Character.isLowSurrogate(r0)
            if (r0 == 0) goto L_0x0028
            java.lang.CharSequence r0 = r7.text
            int r1 = r7.charIndex
            int r0 = java.lang.Character.codePointBefore(r0, r1)
            int r1 = r7.charIndex
            int r2 = java.lang.Character.charCount(r0)
            int r1 = r1 - r2
            r7.charIndex = r1
            byte r0 = java.lang.Character.getDirectionality(r0)
            return r0
        L_0x0028:
            int r0 = r7.charIndex
            int r0 = r0 + -1
            r7.charIndex = r0
            char r0 = r7.lastChar
            r1 = 1792(0x700, float:2.511E-42)
            if (r0 >= r1) goto L_0x0039
            byte[] r1 = DIR_TYPE_CACHE
            byte r0 = r1[r0]
            goto L_0x003d
        L_0x0039:
            byte r0 = java.lang.Character.getDirectionality(r0)
        L_0x003d:
            boolean r1 = r7.isHtml
            if (r1 == 0) goto L_0x00a9
            char r1 = r7.lastChar
            r2 = 13
            r3 = 12
            r4 = 62
            if (r1 != r4) goto L_0x0087
            int r0 = r7.charIndex
        L_0x004d:
            int r1 = r7.charIndex
            if (r1 <= 0) goto L_0x0081
            java.lang.CharSequence r5 = r7.text
            int r1 = r1 + -1
            r7.charIndex = r1
            char r1 = r5.charAt(r1)
            r7.lastChar = r1
            r5 = 60
            if (r1 != r5) goto L_0x0063
        L_0x0061:
            r0 = r3
            goto L_0x00a9
        L_0x0063:
            if (r1 != r4) goto L_0x0066
            goto L_0x0081
        L_0x0066:
            r5 = 34
            if (r1 == r5) goto L_0x006e
            r5 = 39
            if (r1 != r5) goto L_0x004d
        L_0x006e:
            int r5 = r7.charIndex
            if (r5 <= 0) goto L_0x004d
            java.lang.CharSequence r6 = r7.text
            int r5 = r5 + -1
            r7.charIndex = r5
            char r5 = r6.charAt(r5)
            r7.lastChar = r5
            if (r5 == r1) goto L_0x004d
            goto L_0x006e
        L_0x0081:
            r7.charIndex = r0
            r7.lastChar = r4
        L_0x0085:
            r0 = r2
            goto L_0x00a9
        L_0x0087:
            r4 = 59
            if (r1 != r4) goto L_0x00a9
            int r0 = r7.charIndex
        L_0x008d:
            int r1 = r7.charIndex
            if (r1 <= 0) goto L_0x00a4
            java.lang.CharSequence r5 = r7.text
            int r1 = r1 + -1
            r7.charIndex = r1
            char r1 = r5.charAt(r1)
            r7.lastChar = r1
            r5 = 38
            if (r1 != r5) goto L_0x00a2
            goto L_0x0061
        L_0x00a2:
            if (r1 != r4) goto L_0x008d
        L_0x00a4:
            r7.charIndex = r0
            r7.lastChar = r4
            goto L_0x0085
        L_0x00a9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000Ooo0.C1498Wja3o2vx62.HISPj7KHQ7():byte");
    }

    /* JADX WARNING: Removed duplicated region for block: B:52:0x00d7 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00d8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Wja3o2vx62() {
        /*
            r13 = this;
            r0 = 0
            r13.charIndex = r0
            r1 = r0
            r2 = r1
            r3 = r2
        L_0x0006:
            int r4 = r13.charIndex
            int r5 = r13.length
            r6 = -1
            r7 = 1
            if (r4 >= r5) goto L_0x00d5
            if (r1 != 0) goto L_0x00d5
            java.lang.CharSequence r5 = r13.text
            char r4 = r5.charAt(r4)
            r13.lastChar = r4
            boolean r4 = java.lang.Character.isHighSurrogate(r4)
            if (r4 == 0) goto L_0x0035
            java.lang.CharSequence r4 = r13.text
            int r5 = r13.charIndex
            int r4 = java.lang.Character.codePointAt(r4, r5)
            int r5 = r13.charIndex
            int r8 = java.lang.Character.charCount(r4)
            int r8 = r8 + r5
            r13.charIndex = r8
            byte r4 = java.lang.Character.getDirectionality(r4)
            goto L_0x00ae
        L_0x0035:
            int r4 = r13.charIndex
            int r4 = r4 + r7
            r13.charIndex = r4
            char r4 = r13.lastChar
            r5 = 1792(0x700, float:2.511E-42)
            if (r4 >= r5) goto L_0x0045
            byte[] r5 = DIR_TYPE_CACHE
            byte r4 = r5[r4]
            goto L_0x0049
        L_0x0045:
            byte r4 = java.lang.Character.getDirectionality(r4)
        L_0x0049:
            boolean r5 = r13.isHtml
            if (r5 == 0) goto L_0x00ae
            char r5 = r13.lastChar
            r8 = 12
            r9 = 60
            if (r5 != r9) goto L_0x0093
            int r4 = r13.charIndex
        L_0x0057:
            int r5 = r13.charIndex
            int r10 = r13.length
            if (r5 >= r10) goto L_0x008b
            java.lang.CharSequence r10 = r13.text
            int r11 = r5 + 1
            r13.charIndex = r11
            char r5 = r10.charAt(r5)
            r13.lastChar = r5
            r10 = 62
            if (r5 != r10) goto L_0x006e
            goto L_0x0091
        L_0x006e:
            r10 = 34
            if (r5 == r10) goto L_0x0076
            r10 = 39
            if (r5 != r10) goto L_0x0057
        L_0x0076:
            int r10 = r13.charIndex
            int r11 = r13.length
            if (r10 >= r11) goto L_0x0057
            java.lang.CharSequence r11 = r13.text
            int r12 = r10 + 1
            r13.charIndex = r12
            char r10 = r11.charAt(r10)
            r13.lastChar = r10
            if (r10 == r5) goto L_0x0057
            goto L_0x0076
        L_0x008b:
            r13.charIndex = r4
            r13.lastChar = r9
            r8 = 13
        L_0x0091:
            r4 = r8
            goto L_0x00ae
        L_0x0093:
            r9 = 38
            if (r5 != r9) goto L_0x00ae
        L_0x0097:
            int r4 = r13.charIndex
            int r5 = r13.length
            if (r4 >= r5) goto L_0x0091
            java.lang.CharSequence r5 = r13.text
            int r9 = r4 + 1
            r13.charIndex = r9
            char r4 = r5.charAt(r4)
            r13.lastChar = r4
            r5 = 59
            if (r4 == r5) goto L_0x0091
            goto L_0x0097
        L_0x00ae:
            if (r4 == 0) goto L_0x00cf
            if (r4 == r7) goto L_0x00cc
            r5 = 2
            if (r4 == r5) goto L_0x00cc
            r5 = 9
            if (r4 == r5) goto L_0x0006
            switch(r4) {
                case 14: goto L_0x00c7;
                case 15: goto L_0x00c7;
                case 16: goto L_0x00c2;
                case 17: goto L_0x00c2;
                case 18: goto L_0x00bd;
                default: goto L_0x00bc;
            }
        L_0x00bc:
            goto L_0x00d2
        L_0x00bd:
            int r3 = r3 + -1
            r2 = r0
            goto L_0x0006
        L_0x00c2:
            int r3 = r3 + 1
            r2 = r7
            goto L_0x0006
        L_0x00c7:
            int r3 = r3 + 1
            r2 = r6
            goto L_0x0006
        L_0x00cc:
            if (r3 != 0) goto L_0x00d2
            return r7
        L_0x00cf:
            if (r3 != 0) goto L_0x00d2
            return r6
        L_0x00d2:
            r1 = r3
            goto L_0x0006
        L_0x00d5:
            if (r1 != 0) goto L_0x00d8
            return r0
        L_0x00d8:
            if (r2 == 0) goto L_0x00db
            return r2
        L_0x00db:
            int r2 = r13.charIndex
            if (r2 <= 0) goto L_0x00f3
            byte r2 = r13.HISPj7KHQ7()
            switch(r2) {
                case 14: goto L_0x00f0;
                case 15: goto L_0x00f0;
                case 16: goto L_0x00ea;
                case 17: goto L_0x00ea;
                case 18: goto L_0x00e7;
                default: goto L_0x00e6;
            }
        L_0x00e6:
            goto L_0x00db
        L_0x00e7:
            int r3 = r3 + 1
            goto L_0x00db
        L_0x00ea:
            if (r1 != r3) goto L_0x00ed
            return r7
        L_0x00ed:
            int r3 = r3 + -1
            goto L_0x00db
        L_0x00f0:
            if (r1 != r3) goto L_0x00ed
            return r6
        L_0x00f3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000Ooo0.C1498Wja3o2vx62.Wja3o2vx62():int");
    }

    public final int eyd3OXAZgV() {
        this.charIndex = this.length;
        int i = 0;
        while (true) {
            int i2 = i;
            while (this.charIndex > 0) {
                byte HISPj7KHQ7 = HISPj7KHQ7();
                if (HISPj7KHQ7 != 0) {
                    if (HISPj7KHQ7 == 1 || HISPj7KHQ7 == 2) {
                        if (i == 0) {
                            return 1;
                        }
                        if (i2 == 0) {
                        }
                    } else if (HISPj7KHQ7 != 9) {
                        switch (HISPj7KHQ7) {
                            case 14:
                            case 15:
                                if (i2 == i) {
                                    return -1;
                                }
                                break;
                            case 16:
                            case 17:
                                if (i2 == i) {
                                    return 1;
                                }
                                break;
                            case 18:
                                i++;
                                break;
                            default:
                                if (i2 != 0) {
                                    break;
                                } else {
                                    continue;
                                }
                        }
                        i--;
                    } else {
                        continue;
                    }
                } else if (i == 0) {
                    return -1;
                } else {
                    if (i2 == 0) {
                    }
                }
            }
            return 0;
        }
    }
}
