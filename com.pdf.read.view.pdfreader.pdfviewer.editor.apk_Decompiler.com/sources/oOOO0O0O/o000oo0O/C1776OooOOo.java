package oOOO0O0O.o000oo0o;

import android.text.Editable;
import android.text.Selection;
import android.view.KeyEvent;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.o000oo.C1755HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000oo0o.OooOOo  reason: case insensitive filesystem */
public final class C1776OooOOo {
    private static final int ACTION_ADVANCE_BOTH = 1;
    private static final int ACTION_ADVANCE_END = 2;
    private static final int ACTION_FLUSH = 3;
    private static final int MAX_LOOK_AROUND_CHARACTER = 16;
    private final int[] mEmojiAsDefaultStyleExceptions = null;
    private C1769OooO0O0 mGlyphChecker;
    private final C1786OooOoo0 mMetadataRepo;
    private final OooO0o mSpanFactory;
    private final boolean mUseEmojiAsDefaultStyle = false;

    public C1776OooOOo(C1786OooOoo0 oooOoo0, OooO0o oooO0o, C1769OooO0O0 oooO0O0, Set set) {
        this.mSpanFactory = oooO0o;
        this.mMetadataRepo = oooOoo0;
        this.mGlyphChecker = oooO0O0;
        if (!set.isEmpty()) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                int[] iArr = (int[]) it2.next();
                String str = new String(iArr, 0, iArr.length);
                DxDJysLV5r(str, 0, str.length(), 1, true, new C1775OooOOOo(str));
            }
        }
    }

    public static boolean HISPj7KHQ7(Editable editable, KeyEvent keyEvent, boolean z) {
        C1778OooOOoo[] oooOOooArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!(selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd || (oooOOooArr = (C1778OooOOoo[]) editable.getSpans(selectionStart, selectionEnd, C1778OooOOoo.class)) == null || oooOOooArr.length <= 0)) {
            int length = oooOOooArr.length;
            int i = 0;
            while (i < length) {
                C1778OooOOoo oooOOoo = oooOOooArr[i];
                int spanStart = editable.getSpanStart(oooOOoo);
                int spanEnd = editable.getSpanEnd(oooOOoo);
                if ((!z || spanStart != selectionStart) && ((z || spanEnd != selectionStart) && (selectionStart <= spanStart || selectionStart >= spanEnd))) {
                    i++;
                } else {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public final Object DxDJysLV5r(CharSequence charSequence, int i, int i2, int i3, boolean z, OooOOOO oooOOOO) {
        int i4;
        C1777OooOOo0 oooOOo0 = new C1777OooOOo0(this.mMetadataRepo.DxDJysLV5r(), this.mUseEmojiAsDefaultStyle, this.mEmojiAsDefaultStyleExceptions);
        int codePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean z2 = true;
        loop0:
        while (true) {
            int i6 = codePointAt;
            while (true) {
                i4 = i;
                while (i < i2 && i5 < i3 && z2) {
                    int HISPj7KHQ7 = oooOOo0.HISPj7KHQ7(i6);
                    if (HISPj7KHQ7 == 1) {
                        i = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                        if (i < i2) {
                            break;
                        }
                    } else if (HISPj7KHQ7 == 2) {
                        int charCount = Character.charCount(i6) + i;
                        if (charCount < i2) {
                            i6 = Character.codePointAt(charSequence, charCount);
                        }
                        i = charCount;
                    } else if (HISPj7KHQ7 == 3) {
                        if (z || !Wja3o2vx62(charSequence, i4, i, oooOOo0.eyd3OXAZgV())) {
                            z2 = oooOOOO.HISPj7KHQ7(charSequence, i4, i, oooOOo0.eyd3OXAZgV());
                            i5++;
                        }
                    }
                }
            }
            codePointAt = Character.codePointAt(charSequence, i);
        }
        if (oooOOo0.DxDJysLV5r() && i5 < i3 && z2 && (z || !Wja3o2vx62(charSequence, i4, i, oooOOo0.Wja3o2vx62()))) {
            oooOOOO.HISPj7KHQ7(charSequence, i4, i, oooOOo0.Wja3o2vx62());
        }
        return oooOOOO.Wja3o2vx62();
    }

    public final boolean Wja3o2vx62(CharSequence charSequence, int i, int i2, C1788OooOooo oooOooo) {
        if (oooOooo.DxDJysLV5r() == 0) {
            C1769OooO0O0 oooO0O0 = this.mGlyphChecker;
            C1755HISPj7KHQ7 BsUTWEAMAI = oooOooo.BsUTWEAMAI();
            int HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7(8);
            if (HISPj7KHQ7 != 0) {
                BsUTWEAMAI.Wja3o2vx62.getShort(HISPj7KHQ7 + BsUTWEAMAI.HISPj7KHQ7);
            }
            oooOooo.SJowARcXwM(((C1791R7N8DF4OVS) oooO0O0).HISPj7KHQ7(i, i2, charSequence));
        }
        return oooOooo.DxDJysLV5r() == 2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0049 A[Catch:{ all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0066 A[Catch:{ all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ab  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.CharSequence eyd3OXAZgV(java.lang.CharSequence r11, int r12, int r13, int r14, boolean r15) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof oOOO0O0O.o000oo0o.C1787OooOooO
            if (r0 == 0) goto L_0x000a
            r1 = r11
            oOOO0O0O.o000oo0o.OooOooO r1 = (oOOO0O0O.o000oo0o.C1787OooOooO) r1
            r1.HISPj7KHQ7()
        L_0x000a:
            java.lang.Class<oOOO0O0O.o000oo0o.OooOOoo> r1 = oOOO0O0O.o000oo0o.C1778OooOOoo.class
            if (r0 != 0) goto L_0x002f
            boolean r2 = r11 instanceof android.text.Spannable     // Catch:{ all -> 0x002a }
            if (r2 == 0) goto L_0x0013
            goto L_0x002f
        L_0x0013:
            boolean r2 = r11 instanceof android.text.Spanned     // Catch:{ all -> 0x002a }
            if (r2 == 0) goto L_0x002d
            r2 = r11
            android.text.Spanned r2 = (android.text.Spanned) r2     // Catch:{ all -> 0x002a }
            int r3 = r12 + -1
            int r4 = r13 + 1
            int r2 = r2.nextSpanTransition(r3, r4, r1)     // Catch:{ all -> 0x002a }
            if (r2 > r13) goto L_0x002d
            oOOO0O0O.o000oo0o.Oooo00O r2 = new oOOO0O0O.o000oo0o.Oooo00O     // Catch:{ all -> 0x002a }
            r2.<init>((java.lang.CharSequence) r11)     // Catch:{ all -> 0x002a }
            goto L_0x0037
        L_0x002a:
            r12 = move-exception
            goto L_0x00b2
        L_0x002d:
            r2 = 0
            goto L_0x0037
        L_0x002f:
            oOOO0O0O.o000oo0o.Oooo00O r2 = new oOOO0O0O.o000oo0o.Oooo00O     // Catch:{ all -> 0x002a }
            r3 = r11
            android.text.Spannable r3 = (android.text.Spannable) r3     // Catch:{ all -> 0x002a }
            r2.<init>((android.text.Spannable) r3)     // Catch:{ all -> 0x002a }
        L_0x0037:
            r3 = 0
            if (r2 == 0) goto L_0x0063
            java.lang.Object[] r4 = r2.getSpans(r12, r13, r1)     // Catch:{ all -> 0x002a }
            oOOO0O0O.o000oo0o.OooOOoo[] r4 = (oOOO0O0O.o000oo0o.C1778OooOOoo[]) r4     // Catch:{ all -> 0x002a }
            if (r4 == 0) goto L_0x0063
            int r5 = r4.length     // Catch:{ all -> 0x002a }
            if (r5 <= 0) goto L_0x0063
            int r5 = r4.length     // Catch:{ all -> 0x002a }
            r6 = r3
        L_0x0047:
            if (r6 >= r5) goto L_0x0063
            r7 = r4[r6]     // Catch:{ all -> 0x002a }
            int r8 = r2.getSpanStart(r7)     // Catch:{ all -> 0x002a }
            int r9 = r2.getSpanEnd(r7)     // Catch:{ all -> 0x002a }
            if (r8 == r13) goto L_0x0058
            r2.removeSpan(r7)     // Catch:{ all -> 0x002a }
        L_0x0058:
            int r12 = java.lang.Math.min(r8, r12)     // Catch:{ all -> 0x002a }
            int r13 = java.lang.Math.max(r9, r13)     // Catch:{ all -> 0x002a }
            int r6 = r6 + 1
            goto L_0x0047
        L_0x0063:
            r4 = r13
            if (r12 == r4) goto L_0x00a9
            int r13 = r11.length()     // Catch:{ all -> 0x002a }
            if (r12 < r13) goto L_0x006d
            goto L_0x00a9
        L_0x006d:
            r13 = 2147483647(0x7fffffff, float:NaN)
            if (r14 == r13) goto L_0x0080
            if (r2 == 0) goto L_0x0080
            int r13 = r2.length()     // Catch:{ all -> 0x002a }
            java.lang.Object[] r13 = r2.getSpans(r3, r13, r1)     // Catch:{ all -> 0x002a }
            oOOO0O0O.o000oo0o.OooOOoo[] r13 = (oOOO0O0O.o000oo0o.C1778OooOOoo[]) r13     // Catch:{ all -> 0x002a }
            int r13 = r13.length     // Catch:{ all -> 0x002a }
            int r14 = r14 - r13
        L_0x0080:
            r5 = r14
            oOOO0O0O.o000oo0o.OooOOO r7 = new oOOO0O0O.o000oo0o.OooOOO     // Catch:{ all -> 0x002a }
            oOOO0O0O.o000oo0o.OooO0o r13 = r10.mSpanFactory     // Catch:{ all -> 0x002a }
            r7.<init>(r2, r13)     // Catch:{ all -> 0x002a }
            r1 = r10
            r2 = r11
            r3 = r12
            r6 = r15
            java.lang.Object r12 = r1.DxDJysLV5r(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x002a }
            oOOO0O0O.o000oo0o.Oooo00O r12 = (oOOO0O0O.o000oo0o.C1789Oooo00O) r12     // Catch:{ all -> 0x002a }
            if (r12 == 0) goto L_0x00a0
            android.text.Spannable r12 = r12.HISPj7KHQ7()     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x009f
            oOOO0O0O.o000oo0o.OooOooO r11 = (oOOO0O0O.o000oo0o.C1787OooOooO) r11
            r11.Wja3o2vx62()
        L_0x009f:
            return r12
        L_0x00a0:
            if (r0 == 0) goto L_0x00a8
            r12 = r11
            oOOO0O0O.o000oo0o.OooOooO r12 = (oOOO0O0O.o000oo0o.C1787OooOooO) r12
            r12.Wja3o2vx62()
        L_0x00a8:
            return r11
        L_0x00a9:
            if (r0 == 0) goto L_0x00b1
            r12 = r11
            oOOO0O0O.o000oo0o.OooOooO r12 = (oOOO0O0O.o000oo0o.C1787OooOooO) r12
            r12.Wja3o2vx62()
        L_0x00b1:
            return r11
        L_0x00b2:
            if (r0 == 0) goto L_0x00b9
            oOOO0O0O.o000oo0o.OooOooO r11 = (oOOO0O0O.o000oo0o.C1787OooOooO) r11
            r11.Wja3o2vx62()
        L_0x00b9:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000oo0o.C1776OooOOo.eyd3OXAZgV(java.lang.CharSequence, int, int, int, boolean):java.lang.CharSequence");
    }
}
