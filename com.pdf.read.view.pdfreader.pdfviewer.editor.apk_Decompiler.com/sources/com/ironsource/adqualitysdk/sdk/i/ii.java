package com.ironsource.adqualitysdk.sdk.i;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.dc;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class ii {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2423 = 0;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2424 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f2425;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static final String[] f2426 = {m3441((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 16), "\u0004\u0000", 3 - (ViewConfiguration.getScrollBarSize() >> 8)).intern(), m3441((byte) (61 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), "\u0001\u0002©", 3 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern()};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char f2427;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private final d f2428;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private final SQLiteDatabase f2429;

    public static class d extends SQLiteOpenHelper {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static int f2430 = 0;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static char[] f2431 = {151, 301, 303, 299, 298, 301, 308, 288, 267, 275, 276, 278, 270, 265, 271, 268, 245, 264, 303, 309, 304, 20, '>', 'V', 'N', 'L', ':', 'F', 'f', 'k', 'K', '&', 'B', 'O', 'H', '5', '<', 'U', 'I', 'G', 'K', 'M', 'Q', '8', ':', 'V', 'N', 'L', ':', 'L', 'o', 'h', 'I', 'F', 'k', 'p', 'q', 's', 'i', 'j', 'p', 'E', '9', 'S', 'S', 'N', 'P', 'N', '2', ':', 'Q', 'N', '7', '3', 'G', '4', '2', 'H', 'G', 'A', 'J', ':', '2', 'L', 'J', 'C', 'K', 'J'};

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static int f2432 = 1;

        public d(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﾇ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3447(boolean r12, int[] r13, java.lang.String r14) {
            /*
                if (r14 == 0) goto L_0x0008
                java.lang.String r0 = "ISO-8859-1"
                byte[] r14 = r14.getBytes(r0)
            L_0x0008:
                byte[] r14 = (byte[]) r14
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
                monitor-enter(r0)
                r1 = 0
                r2 = r13[r1]     // Catch:{ all -> 0x0038 }
                r3 = 1
                r4 = r13[r3]     // Catch:{ all -> 0x0038 }
                r5 = 2
                r6 = r13[r5]     // Catch:{ all -> 0x0038 }
                r7 = 3
                r7 = r13[r7]     // Catch:{ all -> 0x0038 }
                char[] r8 = f2431     // Catch:{ all -> 0x0038 }
                char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
                if (r14 == 0) goto L_0x0049
                char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                r8 = r1
            L_0x0027:
                int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r10 >= r4) goto L_0x0048
                byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
                if (r11 != r3) goto L_0x003a
                char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                int r11 = r11 << r3
                int r11 = r11 + r3
                int r11 = r11 - r8
                char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                r2[r10] = r8     // Catch:{ all -> 0x0038 }
                goto L_0x0041
            L_0x0038:
                r12 = move-exception
                goto L_0x008b
            L_0x003a:
                char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                int r11 = r11 << r3
                int r11 = r11 - r8
                char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                r2[r10] = r8     // Catch:{ all -> 0x0038 }
            L_0x0041:
                char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
                int r10 = r10 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
                goto L_0x0027
            L_0x0048:
                r9 = r2
            L_0x0049:
                if (r7 <= 0) goto L_0x0058
                char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
                int r2 = r4 - r7
                java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
            L_0x0058:
                if (r12 == 0) goto L_0x006f
                char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            L_0x005e:
                int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r14 >= r4) goto L_0x006e
                int r2 = r4 - r14
                int r2 = r2 - r3
                char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
                r12[r14] = r2     // Catch:{ all -> 0x0038 }
                int r14 = r14 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
                goto L_0x005e
            L_0x006e:
                r9 = r12
            L_0x006f:
                if (r6 <= 0) goto L_0x0084
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            L_0x0073:
                int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r12 >= r4) goto L_0x0084
                char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
                r1 = r13[r5]     // Catch:{ all -> 0x0038 }
                int r14 = r14 - r1
                char r14 = (char) r14     // Catch:{ all -> 0x0038 }
                r9[r12] = r14     // Catch:{ all -> 0x0038 }
                int r12 = r12 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
                goto L_0x0073
            L_0x0084:
                java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
                r12.<init>(r9)     // Catch:{ all -> 0x0038 }
                monitor-exit(r0)     // Catch:{ all -> 0x0038 }
                return r12
            L_0x008b:
                monitor-exit(r0)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ii.d.m3447(boolean, int[], java.lang.String):java.lang.String");
        }

        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (!sQLiteDatabase.isReadOnly()) {
                int i = f2430 + 95;
                f2432 = i % 128;
                sQLiteDatabase.execSQL((i % 2 == 0 ? m3447(false, new int[]{0, 21, 197, 10}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001") : m3447(false, new int[]{0, 21, 197, 10}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001")).intern());
            }
            sQLiteDatabase.execSQL(m3447(true, new int[]{21, 67, 0, 0}, "\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001").intern());
            int i2 = f2432 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
            f2430 = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        }

        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            int i3 = f2432 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f2430 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }
    }

    static {
        m3440();
        int i = f2423 + 119;
        f2424 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public ii(Context context, String str) {
        d dVar = new d(context, str);
        this.f2428 = dVar;
        this.f2429 = dVar.getWritableDatabase();
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3440() {
        f2427 = 5;
        f2425 = new char[]{'v', 'a', 'l', 'k', 'e', 'y', ' ', dc.T, '?', '_', 's', 't', 'o', 'r', 'L', 'I', 'K', 'E', 'C', 'O', 'U', 'N', 'T', '(', ')'};
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final synchronized void m3442(String str, String str2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(m3441((byte) (60 - TextUtils.lastIndexOf("", '0', 0)), "\u0001\u0002©", View.getDefaultSize(0, 0) + 3).intern(), str2);
            if (this.f2429.update(m3441((byte) (33 - KeyEvent.keyCodeFromString("")), "\u0004\u0001\u0005\u000e\f\r\u000e\u0003", 8 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))).intern(), contentValues, m3441((byte) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 110), "\u0004\u0000\u0006\u0007\b\u0007­", 7 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), new String[]{str}) == 0) {
                f2424 = (f2423 + 7) % 128;
                contentValues.put(m3441((byte) ((ViewConfiguration.getEdgeSlop() >> 16) + 16), "\u0004\u0000", TextUtils.indexOf("", '0', 0, 0) + 4).intern(), str);
                this.f2429.replace(m3441((byte) ((Process.myPid() >> 22) + 33), "\u0004\u0001\u0005\u000e\f\r\u000e\u0003", View.MeasureSpec.getMode(0) + 8).intern(), (String) null, contentValues);
            }
            int i = f2424 + 75;
            f2423 = i % 128;
            if (i % 2 != 0) {
                int i2 = 40 / 0;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v2, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.util.HashMap<java.lang.String, java.lang.String> m3445(java.lang.String r17, int r18) {
        /*
            r16 = this;
            r1 = r16
            monitor-enter(r16)
            r0 = 42
            r2 = 37
            r3 = 0
            r4 = r17
            java.lang.String r0 = r4.replace(r0, r2)     // Catch:{ all -> 0x0043 }
            java.lang.String r2 = ""
            r4 = 48
            int r2 = android.text.TextUtils.lastIndexOf(r2, r4)     // Catch:{ all -> 0x0043 }
            int r2 = r2 + 26
            byte r2 = (byte) r2     // Catch:{ all -> 0x0043 }
            java.lang.String r4 = "\u0004\u0000\u0006\u0007\n\u0013\u0011\u0012\u0007\t"
            float r5 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0043 }
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            int r5 = r5 + 9
            java.lang.String r2 = m3441(r2, r4, r5)     // Catch:{ all -> 0x0043 }
            java.lang.String r10 = r2.intern()     // Catch:{ all -> 0x0043 }
            java.lang.String[] r11 = new java.lang.String[]{r0}     // Catch:{ all -> 0x0043 }
            r0 = 0
            if (r18 > 0) goto L_0x0049
            int r2 = f2424     // Catch:{ all -> 0x0046 }
            int r2 = r2 + 95
            int r4 = r2 % 128
            f2423 = r4     // Catch:{ all -> 0x0046 }
            int r2 = r2 % 2
            if (r2 == 0) goto L_0x0041
            r2 = 5
            int r2 = r2 / r0
        L_0x0041:
            r15 = r3
            goto L_0x004e
        L_0x0043:
            r0 = move-exception
            goto L_0x00d7
        L_0x0046:
            r0 = move-exception
            goto L_0x00dd
        L_0x0049:
            java.lang.String r2 = java.lang.Integer.toString(r18)     // Catch:{ all -> 0x0043 }
            r15 = r2
        L_0x004e:
            android.database.sqlite.SQLiteDatabase r7 = r1.f2429     // Catch:{ all -> 0x0043 }
            int r0 = android.view.View.resolveSize(r0, r0)     // Catch:{ all -> 0x0043 }
            int r0 = r0 + 33
            byte r0 = (byte) r0     // Catch:{ all -> 0x0043 }
            java.lang.String r2 = "\u0004\u0001\u0005\u000e\f\r\u000e\u0003"
            int r4 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0043 }
            byte r4 = (byte) r4     // Catch:{ all -> 0x0043 }
            int r4 = 7 - r4
            java.lang.String r0 = m3441(r0, r2, r4)     // Catch:{ all -> 0x0043 }
            java.lang.String r8 = r0.intern()     // Catch:{ all -> 0x0043 }
            java.lang.String[] r9 = f2426     // Catch:{ all -> 0x0043 }
            r13 = 0
            r14 = 0
            r12 = 0
            android.database.Cursor r3 = r7.query(r8, r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0043 }
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ all -> 0x0043 }
            r0.<init>()     // Catch:{ all -> 0x0043 }
        L_0x0076:
            if (r3 == 0) goto L_0x00c8
            boolean r2 = r3.moveToNext()     // Catch:{ all -> 0x0043 }
            if (r2 == 0) goto L_0x00c8
            float r2 = android.media.AudioTrack.getMinVolume()     // Catch:{ IllegalArgumentException -> 0x0076 }
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            int r2 = r2 + 61
            byte r2 = (byte) r2     // Catch:{ IllegalArgumentException -> 0x0076 }
            java.lang.String r4 = "\u0001\u0002©"
            int r5 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ IllegalArgumentException -> 0x0076 }
            int r5 = r5 >> 16
            int r5 = r5 + 3
            java.lang.String r2 = m3441(r2, r4, r5)     // Catch:{ IllegalArgumentException -> 0x0076 }
            java.lang.String r2 = r2.intern()     // Catch:{ IllegalArgumentException -> 0x0076 }
            int r2 = r3.getColumnIndexOrThrow(r2)     // Catch:{ IllegalArgumentException -> 0x0076 }
            int r4 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ IllegalArgumentException -> 0x0076 }
            int r4 = r4 >> 16
            int r4 = 16 - r4
            byte r4 = (byte) r4     // Catch:{ IllegalArgumentException -> 0x0076 }
            java.lang.String r5 = "\u0004\u0000"
            float r7 = android.media.AudioTrack.getMinVolume()     // Catch:{ IllegalArgumentException -> 0x0076 }
            int r7 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            int r7 = r7 + 3
            java.lang.String r4 = m3441(r4, r5, r7)     // Catch:{ IllegalArgumentException -> 0x0076 }
            java.lang.String r4 = r4.intern()     // Catch:{ IllegalArgumentException -> 0x0076 }
            int r4 = r3.getColumnIndexOrThrow(r4)     // Catch:{ IllegalArgumentException -> 0x0076 }
            java.lang.String r4 = r3.getString(r4)     // Catch:{ IllegalArgumentException -> 0x0076 }
            java.lang.String r2 = r3.getString(r2)     // Catch:{ IllegalArgumentException -> 0x0076 }
            r0.put(r4, r2)     // Catch:{ IllegalArgumentException -> 0x0076 }
            goto L_0x0076
        L_0x00c8:
            if (r3 == 0) goto L_0x00cd
            r3.close()     // Catch:{ all -> 0x0046 }
        L_0x00cd:
            int r2 = f2423     // Catch:{ all -> 0x0046 }
            int r2 = r2 + 31
            int r2 = r2 % 128
            f2424 = r2     // Catch:{ all -> 0x0046 }
            monitor-exit(r16)
            return r0
        L_0x00d7:
            if (r3 == 0) goto L_0x00dc
            r3.close()     // Catch:{ all -> 0x0046 }
        L_0x00dc:
            throw r0     // Catch:{ all -> 0x0046 }
        L_0x00dd:
            monitor-exit(r16)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ii.m3445(java.lang.String, int):java.util.HashMap");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00ba, code lost:
        return null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00be A[SYNTHETIC, Splitter:B:32:0x00be] */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String m3446(java.lang.String r17) {
        /*
            r16 = this;
            r1 = r16
            monitor-enter(r16)
            int r0 = f2423     // Catch:{ all -> 0x00b2 }
            int r0 = r0 + 119
            int r0 = r0 % 128
            f2424 = r0     // Catch:{ all -> 0x00b2 }
            r2 = 0
            int r0 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x00bb }
            int r0 = r0 >> 16
            int r0 = r0 + 110
            byte r0 = (byte) r0     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = "\u0004\u0000\u0006\u0007\b\u0007­"
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x00bb }
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            int r4 = 8 - r4
            java.lang.String r0 = m3441(r0, r3, r4)     // Catch:{ all -> 0x00bb }
            java.lang.String r11 = r0.intern()     // Catch:{ all -> 0x00bb }
            java.lang.String[] r12 = new java.lang.String[]{r17}     // Catch:{ all -> 0x00bb }
            android.database.sqlite.SQLiteDatabase r8 = r1.f2429     // Catch:{ all -> 0x00bb }
            r0 = 48
            char r3 = android.text.AndroidCharacter.getMirror(r0)     // Catch:{ all -> 0x00bb }
            int r3 = r3 + -15
            byte r3 = (byte) r3     // Catch:{ all -> 0x00bb }
            java.lang.String r4 = "\u0004\u0001\u0005\u000e\f\r\u000e\u0003"
            java.lang.String r5 = ""
            int r0 = android.text.TextUtils.indexOf(r5, r0)     // Catch:{ all -> 0x00bb }
            int r0 = r0 + 9
            java.lang.String r0 = m3441(r3, r4, r0)     // Catch:{ all -> 0x00bb }
            java.lang.String r9 = r0.intern()     // Catch:{ all -> 0x00bb }
            java.lang.String[] r10 = f2426     // Catch:{ all -> 0x00bb }
            r14 = 0
            r15 = 0
            r13 = 0
            android.database.Cursor r3 = r8.query(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x00bb }
            if (r3 == 0) goto L_0x00b4
            boolean r0 = r3.moveToNext()     // Catch:{ all -> 0x008c }
            if (r0 == 0) goto L_0x00b4
            int r0 = f2424     // Catch:{ all -> 0x00b2 }
            int r0 = r0 + 55
            int r2 = r0 % 128
            f2423 = r2     // Catch:{ all -> 0x00b2 }
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x008f
            int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x008c }
            int r0 = r0 << 35
            int r0 = r0 * 59
            byte r0 = (byte) r0     // Catch:{ all -> 0x008c }
            java.lang.String r2 = "\u0001\u0002©"
            r4 = 1
            int r4 = android.widget.ExpandableListView.getPackedPositionType(r4)     // Catch:{ all -> 0x008c }
            r5 = 4
            int r4 = r5 >> r4
            java.lang.String r0 = m3441(r0, r2, r4)     // Catch:{ all -> 0x008c }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x008c }
            int r0 = r3.getColumnIndexOrThrow(r0)     // Catch:{ all -> 0x008c }
        L_0x0087:
            java.lang.String r0 = r3.getString(r0)     // Catch:{ all -> 0x008c }
            goto L_0x00ad
        L_0x008c:
            r0 = move-exception
            r2 = r3
            goto L_0x00bc
        L_0x008f:
            int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x008c }
            int r0 = r0 >> 16
            int r0 = 61 - r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x008c }
            java.lang.String r2 = "\u0001\u0002©"
            int r4 = android.widget.ExpandableListView.getPackedPositionType(r6)     // Catch:{ all -> 0x008c }
            int r4 = r4 + 3
            java.lang.String r0 = m3441(r0, r2, r4)     // Catch:{ all -> 0x008c }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x008c }
            int r0 = r3.getColumnIndexOrThrow(r0)     // Catch:{ all -> 0x008c }
            goto L_0x0087
        L_0x00ad:
            r3.close()     // Catch:{ all -> 0x00b2 }
            monitor-exit(r16)
            return r0
        L_0x00b2:
            r0 = move-exception
            goto L_0x00c2
        L_0x00b4:
            if (r3 == 0) goto L_0x00b9
            r3.close()     // Catch:{ all -> 0x00b2 }
        L_0x00b9:
            monitor-exit(r16)
            return r2
        L_0x00bb:
            r0 = move-exception
        L_0x00bc:
            if (r2 == 0) goto L_0x00c1
            r2.close()     // Catch:{ all -> 0x00b2 }
        L_0x00c1:
            throw r0     // Catch:{ all -> 0x00b2 }
        L_0x00c2:
            monitor-exit(r16)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ii.m3446(java.lang.String):java.lang.String");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final synchronized void m3443(String str) {
        f2424 = (f2423 + 73) % 128;
        this.f2429.delete(m3441((byte) (32 - ((byte) KeyEvent.getModifierMetaStateMask())), "\u0004\u0001\u0005\u000e\f\r\u000e\u0003", Process.getGidForName("") + 9).intern(), m3441((byte) (82 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))), "\u0004\u0000\u0006\b", AndroidCharacter.getMirror('0') - '+').intern(), new String[]{str});
        int i = f2424 + 115;
        f2423 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3441(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f2425     // Catch:{ all -> 0x001e }
            char r2 = f2427     // Catch:{ all -> 0x001e }
            char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
            int r4 = r10 % 2
            if (r4 == 0) goto L_0x0021
            int r10 = r10 + -1
            char r4 = r9[r10]     // Catch:{ all -> 0x001e }
            int r4 = r4 - r8
            char r4 = (char) r4     // Catch:{ all -> 0x001e }
            r3[r10] = r4     // Catch:{ all -> 0x001e }
            goto L_0x0021
        L_0x001e:
            r8 = move-exception
            goto L_0x00e8
        L_0x0021:
            r4 = 1
            if (r10 <= r4) goto L_0x00e1
            r5 = 0
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
        L_0x0027:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            if (r5 >= r10) goto L_0x00e1
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x004f
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x004f:
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x0092
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x0092:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x00c1
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x00c1:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
        L_0x00d9:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + 2
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
            goto L_0x0027
        L_0x00e1:
            java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
            r8.<init>(r3)     // Catch:{ all -> 0x001e }
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return r8
        L_0x00e8:
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ii.m3441(byte, java.lang.String, int):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0092, code lost:
        return 0;
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized int m3444(java.lang.String r12) {
        /*
            r11 = this;
            monitor-enter(r11)
            r0 = 42
            r1 = 37
            r2 = 0
            java.lang.String r12 = r12.replace(r0, r1)     // Catch:{ all -> 0x008a }
            java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch:{ all -> 0x008a }
            android.database.sqlite.SQLiteDatabase r3 = r11.f2429     // Catch:{ all -> 0x008a }
            r12 = 0
            int r0 = android.view.View.MeasureSpec.getSize(r12)     // Catch:{ all -> 0x008a }
            int r0 = 33 - r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x008a }
            java.lang.String r1 = "\u0004\u0001\u0005\u000e\f\r\u000e\u0003"
            int r4 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x008a }
            int r4 = r4 >> 16
            int r4 = 8 - r4
            java.lang.String r0 = m3441(r0, r1, r4)     // Catch:{ all -> 0x008a }
            java.lang.String r4 = r0.intern()     // Catch:{ all -> 0x008a }
            int r0 = android.graphics.Color.green(r12)     // Catch:{ all -> 0x008a }
            int r0 = 70 - r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x008a }
            java.lang.String r1 = "\u0013\u000f\u0015\u0016\u0017\u0018\u0001\u0002\u0004\u0016"
            int r5 = android.graphics.Color.argb(r12, r12, r12, r12)     // Catch:{ all -> 0x008a }
            int r5 = 10 - r5
            java.lang.String r0 = m3441(r0, r1, r5)     // Catch:{ all -> 0x008a }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x008a }
            java.lang.String[] r5 = new java.lang.String[]{r0}     // Catch:{ all -> 0x008a }
            java.lang.String r0 = ""
            java.lang.String r1 = ""
            int r0 = android.text.TextUtils.indexOf(r0, r1, r12)     // Catch:{ all -> 0x008a }
            int r0 = r0 + 25
            byte r0 = (byte) r0     // Catch:{ all -> 0x008a }
            java.lang.String r1 = "\u0004\u0000\u0006\u0007\n\u0013\u0011\u0012\u0007\t"
            int r6 = android.view.View.resolveSize(r12, r12)     // Catch:{ all -> 0x008a }
            int r6 = 10 - r6
            java.lang.String r0 = m3441(r0, r1, r6)     // Catch:{ all -> 0x008a }
            java.lang.String r6 = r0.intern()     // Catch:{ all -> 0x008a }
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x008a }
            if (r2 == 0) goto L_0x008c
            boolean r0 = r2.moveToFirst()     // Catch:{ all -> 0x008a }
            if (r0 == 0) goto L_0x008c
            int r0 = f2423     // Catch:{ all -> 0x0088 }
            int r0 = r0 + 21
            int r0 = r0 % 128
            f2424 = r0     // Catch:{ all -> 0x0088 }
            int r12 = r2.getInt(r12)     // Catch:{ all -> 0x008a }
            int r0 = f2423     // Catch:{ all -> 0x0088 }
            int r0 = r0 + 21
            int r0 = r0 % 128
            f2424 = r0     // Catch:{ all -> 0x0088 }
            r2.close()     // Catch:{ all -> 0x0088 }
            monitor-exit(r11)
            return r12
        L_0x0088:
            r12 = move-exception
            goto L_0x0099
        L_0x008a:
            r12 = move-exception
            goto L_0x0093
        L_0x008c:
            if (r2 == 0) goto L_0x0091
            r2.close()     // Catch:{ all -> 0x0088 }
        L_0x0091:
            monitor-exit(r11)
            return r12
        L_0x0093:
            if (r2 == 0) goto L_0x0098
            r2.close()     // Catch:{ all -> 0x0088 }
        L_0x0098:
            throw r12     // Catch:{ all -> 0x0088 }
        L_0x0099:
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ii.m3444(java.lang.String):int");
    }
}
