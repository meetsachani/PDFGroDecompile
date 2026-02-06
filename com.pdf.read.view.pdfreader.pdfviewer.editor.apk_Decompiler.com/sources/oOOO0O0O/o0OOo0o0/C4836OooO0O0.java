package oOOO0O0O.o0oOo0o0;

import oOOO0O0O.o0Oo0O0.OyIbF7L6XB;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0oOo0o0.OooO0O0  reason: case insensitive filesystem */
public final class C4836OooO0O0 extends OyIbF7L6XB {
    private static final String COMMENT_START = "NOTE";
    private static final int EVENT_COMMENT = 1;
    private static final int EVENT_CUE = 3;
    private static final int EVENT_END_OF_FILE = 0;
    private static final int EVENT_NONE = -1;
    private static final int EVENT_STYLE_BLOCK = 2;
    private static final String STYLE_START = "STYLE";
    private final C4843eyd3OXAZgV cssParser = new C4843eyd3OXAZgV();
    private final C4643OooOoo0 parsableWebvttData = new C4643OooOoo0();

    public C4836OooO0O0() {
        super("WebvttDecoder");
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0033 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0Oo0O0.OooO00o R7N8DF4OVS(byte[] r10, int r11, boolean r12) {
        /*
            r9 = this;
            oOOO0O0O.o0Oo0Oo.OooOoo0 r12 = r9.parsableWebvttData
            r12.OooOoO0(r10, r11)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r11 = r9.parsableWebvttData     // Catch:{ ParserException -> 0x00f4 }
            int r12 = oOOO0O0O.o0oOo0o0.OooO0OO.HISPj7KHQ7     // Catch:{ ParserException -> 0x00f4 }
            int r12 = r11.BsUTWEAMAI()     // Catch:{ ParserException -> 0x00f4 }
            java.lang.String r0 = r11.OooO0OO()     // Catch:{ ParserException -> 0x00f4 }
            r1 = 0
            if (r0 == 0) goto L_0x00da
            java.lang.String r2 = "WEBVTT"
            boolean r0 = r0.startsWith(r2)     // Catch:{ ParserException -> 0x00f4 }
            if (r0 == 0) goto L_0x00da
        L_0x0021:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r11 = r9.parsableWebvttData
            java.lang.String r11 = r11.OooO0OO()
            boolean r11 = android.text.TextUtils.isEmpty(r11)
            if (r11 != 0) goto L_0x002e
            goto L_0x0021
        L_0x002e:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
        L_0x0033:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r12 = r9.parsableWebvttData
            r0 = -1
            r2 = 0
            r3 = r0
            r4 = r2
        L_0x0039:
            r5 = 3
            r6 = 1
            r7 = 2
            if (r3 != r0) goto L_0x0060
            int r4 = r12.BsUTWEAMAI()
            java.lang.String r3 = r12.OooO0OO()
            if (r3 != 0) goto L_0x004a
            r3 = r2
            goto L_0x0039
        L_0x004a:
            java.lang.String r8 = "STYLE"
            boolean r8 = r8.equals(r3)
            if (r8 == 0) goto L_0x0054
            r3 = r7
            goto L_0x0039
        L_0x0054:
            java.lang.String r7 = "NOTE"
            boolean r3 = r3.startsWith(r7)
            if (r3 == 0) goto L_0x005e
            r3 = r6
            goto L_0x0039
        L_0x005e:
            r3 = r5
            goto L_0x0039
        L_0x0060:
            r12.OooOoOO(r4)
            if (r3 == 0) goto L_0x00d4
            if (r3 != r6) goto L_0x0074
            oOOO0O0O.o0Oo0Oo.OooOoo0 r12 = r9.parsableWebvttData
        L_0x0069:
            java.lang.String r0 = r12.OooO0OO()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0033
            goto L_0x0069
        L_0x0074:
            if (r3 != r7) goto L_0x0095
            boolean r12 = r11.isEmpty()
            if (r12 == 0) goto L_0x008d
            oOOO0O0O.o0Oo0Oo.OooOoo0 r12 = r9.parsableWebvttData
            r12.OooO0OO()
            oOOO0O0O.o0oOo0o0.eyd3OXAZgV r12 = r9.cssParser
            oOOO0O0O.o0Oo0Oo.OooOoo0 r0 = r9.parsableWebvttData
            java.util.ArrayList r12 = r12.HISPj7KHQ7(r0)
            r10.addAll(r12)
            goto L_0x0033
        L_0x008d:
            com.google.android.exoplayer2.text.SubtitleDecoderException r10 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r11 = "A style block was found after the first cue."
            r10.<init>((java.lang.String) r11)
            throw r10
        L_0x0095:
            if (r3 != r5) goto L_0x0033
            oOOO0O0O.o0Oo0Oo.OooOoo0 r12 = r9.parsableWebvttData
            java.util.regex.Pattern r0 = oOOO0O0O.o0oOo0o0.C4835OooO00o.HISPj7KHQ7
            java.lang.String r0 = r12.OooO0OO()
            if (r0 != 0) goto L_0x00a3
        L_0x00a1:
            r12 = r1
            goto L_0x00cd
        L_0x00a3:
            java.util.regex.Pattern r2 = oOOO0O0O.o0oOo0o0.C4835OooO00o.HISPj7KHQ7
            java.util.regex.Matcher r3 = r2.matcher(r0)
            boolean r4 = r3.matches()
            if (r4 == 0) goto L_0x00b4
            oOOO0O0O.o0oOo0o0.BsUTWEAMAI r12 = oOOO0O0O.o0oOo0o0.C4835OooO00o.DxDJysLV5r(r1, r3, r12, r10)
            goto L_0x00cd
        L_0x00b4:
            java.lang.String r3 = r12.OooO0OO()
            if (r3 != 0) goto L_0x00bb
            goto L_0x00a1
        L_0x00bb:
            java.util.regex.Matcher r2 = r2.matcher(r3)
            boolean r3 = r2.matches()
            if (r3 == 0) goto L_0x00a1
            java.lang.String r0 = r0.trim()
            oOOO0O0O.o0oOo0o0.BsUTWEAMAI r12 = oOOO0O0O.o0oOo0o0.C4835OooO00o.DxDJysLV5r(r0, r2, r12, r10)
        L_0x00cd:
            if (r12 == 0) goto L_0x0033
            r11.add(r12)
            goto L_0x0033
        L_0x00d4:
            oOOO0O0O.o0oOo0o0.OooO0Oo r10 = new oOOO0O0O.o0oOo0o0.OooO0Oo
            r10.<init>(r11)
            return r10
        L_0x00da:
            r11.OooOoOO(r12)     // Catch:{ ParserException -> 0x00f4 }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ ParserException -> 0x00f4 }
            java.lang.String r12 = "Expected WEBVTT. Got "
            r10.<init>(r12)     // Catch:{ ParserException -> 0x00f4 }
            java.lang.String r11 = r11.OooO0OO()     // Catch:{ ParserException -> 0x00f4 }
            r10.append(r11)     // Catch:{ ParserException -> 0x00f4 }
            java.lang.String r10 = r10.toString()     // Catch:{ ParserException -> 0x00f4 }
            com.google.android.exoplayer2.ParserException r10 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r10, r1)     // Catch:{ ParserException -> 0x00f4 }
            throw r10     // Catch:{ ParserException -> 0x00f4 }
        L_0x00f4:
            r10 = move-exception
            com.google.android.exoplayer2.text.SubtitleDecoderException r11 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            r11.<init>((java.lang.Throwable) r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo0o0.C4836OooO0O0.R7N8DF4OVS(byte[], int, boolean):oOOO0O0O.o0Oo0O0.OooO00o");
    }
}
