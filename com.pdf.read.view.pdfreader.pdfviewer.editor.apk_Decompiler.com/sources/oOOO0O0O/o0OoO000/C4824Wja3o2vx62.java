package oOOO0O0O.o0oOo000;

import com.google.common.collect.ImmutableSet;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0oOo000.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4824Wja3o2vx62 {
    private static final ImmutableSet<String> MARK_FILL_VALUES = ImmutableSet.of("filled", MRAIDPresenter.OPEN);
    private static final ImmutableSet<String> MARK_SHAPE_VALUES = ImmutableSet.of("dot", "sesame", "circle");
    private static final ImmutableSet<String> POSITION_VALUES = ImmutableSet.of("after", "before", "outside");
    private static final ImmutableSet<String> SINGLE_STYLE_VALUES = ImmutableSet.of("auto", "none");
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    public C4824Wja3o2vx62(int i, int i2, int i3) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = i3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0133  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0oOo000.C4824Wja3o2vx62 HISPj7KHQ7(java.lang.String r9) {
        /*
            r0 = 0
            if (r9 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.String r9 = r9.trim()
            java.lang.String r9 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r9)
            boolean r1 = r9.isEmpty()
            if (r1 == 0) goto L_0x0013
            return r0
        L_0x0013:
            java.util.regex.Pattern r0 = WHITESPACE_PATTERN
            java.lang.String[] r9 = android.text.TextUtils.split(r9, r0)
            com.google.common.collect.ImmutableSet r9 = com.google.common.collect.ImmutableSet.copyOf((E[]) r9)
            com.google.common.collect.ImmutableSet<java.lang.String> r0 = POSITION_VALUES
            oOOO0O0O.o0Ooo.o000o0O0 r0 = com.google.common.collect.C4924OoooOoO.OooO0oO(r0, r9)
            oOOO0O0O.o0Ooo.o000000 r1 = new oOOO0O0O.o0Ooo.o000000
            r1.<init>(r0)
            java.lang.String r0 = "outside"
            java.lang.Object r1 = com.moloco.sdk.internal.publisher.C6887OooO0oo.Oooo000(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
            int r2 = r1.hashCode()
            r3 = -1392885889(0xffffffffacfa3f7f, float:-7.112477E-12)
            r4 = -1
            r5 = 2
            r6 = 0
            r7 = 1
            if (r2 == r3) goto L_0x005a
            r3 = -1106037339(0xffffffffbe1335a5, float:-0.14375933)
            if (r2 == r3) goto L_0x0052
            r0 = 92734940(0x58705dc, float:1.2697491E-35)
            if (r2 == r0) goto L_0x0048
            goto L_0x0064
        L_0x0048:
            java.lang.String r0 = "after"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0064
            r0 = r6
            goto L_0x0065
        L_0x0052:
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0064
            r0 = r7
            goto L_0x0065
        L_0x005a:
            java.lang.String r0 = "before"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0064
            r0 = r5
            goto L_0x0065
        L_0x0064:
            r0 = r4
        L_0x0065:
            if (r0 == 0) goto L_0x006d
            if (r0 == r7) goto L_0x006b
            r0 = r7
            goto L_0x006e
        L_0x006b:
            r0 = -2
            goto L_0x006e
        L_0x006d:
            r0 = r5
        L_0x006e:
            com.google.common.collect.ImmutableSet<java.lang.String> r1 = SINGLE_STYLE_VALUES
            oOOO0O0O.o0Ooo.o000o0O0 r1 = com.google.common.collect.C4924OoooOoO.OooO0oO(r1, r9)
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L_0x00ab
            oOOO0O0O.o0Ooo.o000000 r9 = new oOOO0O0O.o0Ooo.o000000
            r9.<init>(r1)
            java.lang.Object r9 = r9.next()
            java.lang.String r9 = (java.lang.String) r9
            int r1 = r9.hashCode()
            r2 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r1 == r2) goto L_0x009e
            r2 = 3387192(0x33af38, float:4.746467E-39)
            if (r1 == r2) goto L_0x0094
            goto L_0x00a4
        L_0x0094:
            java.lang.String r1 = "none"
            boolean r9 = r9.equals(r1)
            if (r9 == 0) goto L_0x00a4
            r4 = r6
            goto L_0x00a4
        L_0x009e:
            java.lang.String r1 = "auto"
            boolean r9 = r9.equals(r1)
        L_0x00a4:
            oOOO0O0O.o0oOo000.Wja3o2vx62 r9 = new oOOO0O0O.o0oOo000.Wja3o2vx62
            r9.<init>(r4, r6, r0)
            goto L_0x013d
        L_0x00ab:
            com.google.common.collect.ImmutableSet<java.lang.String> r1 = MARK_FILL_VALUES
            oOOO0O0O.o0Ooo.o000o0O0 r1 = com.google.common.collect.C4924OoooOoO.OooO0oO(r1, r9)
            com.google.common.collect.ImmutableSet<java.lang.String> r2 = MARK_SHAPE_VALUES
            oOOO0O0O.o0Ooo.o000o0O0 r9 = com.google.common.collect.C4924OoooOoO.OooO0oO(r2, r9)
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x00ca
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto L_0x00ca
            oOOO0O0O.o0oOo000.Wja3o2vx62 r9 = new oOOO0O0O.o0oOo000.Wja3o2vx62
            r9.<init>(r4, r6, r0)
            goto L_0x013d
        L_0x00ca:
            oOOO0O0O.o0Ooo.o000000 r2 = new oOOO0O0O.o0Ooo.o000000
            r2.<init>(r1)
            java.lang.String r1 = "filled"
            java.lang.Object r2 = com.moloco.sdk.internal.publisher.C6887OooO0oo.Oooo000(r2, r1)
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r2.hashCode()
            r8 = -1274499742(0xffffffffb408ad62, float:-1.2729063E-7)
            if (r3 == r8) goto L_0x00f0
            r1 = 3417674(0x34264a, float:4.789181E-39)
            if (r3 == r1) goto L_0x00e6
            goto L_0x00f4
        L_0x00e6:
            java.lang.String r1 = "open"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x00f4
            r1 = r5
            goto L_0x00f5
        L_0x00f0:
            boolean r1 = r2.equals(r1)
        L_0x00f4:
            r1 = r7
        L_0x00f5:
            oOOO0O0O.o0Ooo.o000000 r2 = new oOOO0O0O.o0Ooo.o000000
            r2.<init>(r9)
            java.lang.String r9 = "circle"
            java.lang.Object r2 = com.moloco.sdk.internal.publisher.C6887OooO0oo.Oooo000(r2, r9)
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r2.hashCode()
            r8 = -1360216880(0xffffffffaeecbcd0, float:-1.0765577E-10)
            if (r3 == r8) goto L_0x012a
            r9 = -905816648(0xffffffffca0255b8, float:-2135406.0)
            if (r3 == r9) goto L_0x0120
            r9 = 99657(0x18549, float:1.39649E-40)
            if (r3 == r9) goto L_0x0116
            goto L_0x0131
        L_0x0116:
            java.lang.String r9 = "dot"
            boolean r9 = r2.equals(r9)
            if (r9 == 0) goto L_0x0131
            r4 = r6
            goto L_0x0131
        L_0x0120:
            java.lang.String r9 = "sesame"
            boolean r9 = r2.equals(r9)
            if (r9 == 0) goto L_0x0131
            r4 = r7
            goto L_0x0131
        L_0x012a:
            boolean r9 = r2.equals(r9)
            if (r9 == 0) goto L_0x0131
            r4 = r5
        L_0x0131:
            if (r4 == 0) goto L_0x0138
            if (r4 == r7) goto L_0x0137
            r5 = r7
            goto L_0x0138
        L_0x0137:
            r5 = 3
        L_0x0138:
            oOOO0O0O.o0oOo000.Wja3o2vx62 r9 = new oOOO0O0O.o0oOo000.Wja3o2vx62
            r9.<init>(r5, r1, r0)
        L_0x013d:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo000.C4824Wja3o2vx62.HISPj7KHQ7(java.lang.String):oOOO0O0O.o0oOo000.Wja3o2vx62");
    }
}
