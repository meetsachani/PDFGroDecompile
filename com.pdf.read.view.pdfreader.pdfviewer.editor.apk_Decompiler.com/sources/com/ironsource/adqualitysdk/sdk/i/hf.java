package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.media.MediaPlayer;
import android.text.TextUtils;

public final class hf extends gy<MediaPlayer.OnPreparedListener> implements MediaPlayer.OnPreparedListener {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static long f2235 = 6693895711888939753L;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2236 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2237 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private c f2238;

    public interface c {
        /* renamed from: ﾒ  reason: contains not printable characters */
        void m3184(hf hfVar, MediaPlayer mediaPlayer);
    }

    public hf(MediaPlayer.OnPreparedListener onPreparedListener, c cVar) {
        super(onPreparedListener);
        this.f2238 = cVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3183(java.lang.String r6, int r7) {
        /*
            if (r6 == 0) goto L_0x0006
            char[] r6 = r6.toCharArray()
        L_0x0006:
            char[] r6 = (char[]) r6
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
            monitor-enter(r0)
            com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
            int r7 = r6.length     // Catch:{ all -> 0x002d }
            char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
            r1 = 0
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
        L_0x0013:
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r2 = r6.length     // Catch:{ all -> 0x002d }
            if (r1 >= r2) goto L_0x002f
            char r2 = r6[r1]     // Catch:{ all -> 0x002d }
            int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
            int r3 = r3 * r1
            r2 = r2 ^ r3
            long r2 = (long) r2     // Catch:{ all -> 0x002d }
            long r4 = f2235     // Catch:{ all -> 0x002d }
            long r2 = r2 ^ r4
            int r2 = (int) r2     // Catch:{ all -> 0x002d }
            char r2 = (char) r2     // Catch:{ all -> 0x002d }
            r7[r1] = r2     // Catch:{ all -> 0x002d }
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r1 = r1 + 1
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
            goto L_0x0013
        L_0x002d:
            r6 = move-exception
            goto L_0x0036
        L_0x002f:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
            r6.<init>(r7)     // Catch:{ all -> 0x002d }
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            return r6
        L_0x0036:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hf.m3183(java.lang.String, int):java.lang.String");
    }

    public final void onPrepared(MediaPlayer mediaPlayer) {
        f2237 = (f2236 + 59) % 128;
        try {
            this.f2238.m3184(this, mediaPlayer);
        } catch (Throwable th) {
            kb.m3855(m3183("骦鸺鏃钬衸质蛦뮰뽤뀨뗇꺟ꉆ꜄񆦔템쨖쿧삋쑎龜", ImageFormat.getBitsPerPixel(0) + 1214).intern(), m3183("骬庨ዽ혟詗丶β쟢뭑罏㍃ꣁ気⁐?鷤儚ᕒ줵芩䛥㨬﹓뉷瞷⯩ꍋ杷", 50227 - TextUtils.getTrimmedLength("")).intern(), th, false);
        }
        if (m3150() != null) {
            ((MediaPlayer.OnPreparedListener) m3150()).onPrepared(mediaPlayer);
            f2237 = (f2236 + 21) % 128;
        }
    }
}
