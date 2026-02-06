package oOOO0O0O.o00O00o0;

import android.content.Context;
import oOOO0O0O.o00O0O00.OooOOOO;
import oOOO0O0O.o00O0O00.OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00O00o0.OooO0oo  reason: case insensitive filesystem */
public final class C1963OooO0oo {
    private static final String TAG = "DefaultRenderersFactory";
    private long allowedVideoJoiningTimeMs = 5000;
    private final OyIbF7L6XB codecAdapterFactory;
    private final Context context;
    private boolean enableAudioTrackPlaybackParams;
    private boolean enableDecoderFallback;
    private boolean enableFloatOutput;
    private int extensionRendererMode = 0;
    private OooOOOO mediaCodecSelector = OooOOOO.OooO0O0;

    public C1963OooO0oo(Context context2) {
        this.context = context2;
        this.codecAdapterFactory = new OyIbF7L6XB(context2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0070, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x007b, code lost:
        throw new java.lang.RuntimeException("Error instantiating VP9 extension", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00ac, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00b7, code lost:
        throw new java.lang.RuntimeException("Error instantiating AV1 extension", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x015f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x016a, code lost:
        throw new java.lang.RuntimeException("Error instantiating MIDI extension", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0196, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x019a, code lost:
        r5 = r22;
        r6 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x019d, code lost:
        r0 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01a0, code lost:
        r5 = r22;
        r6 = r0;
        r3 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01ad, code lost:
        throw new java.lang.RuntimeException("Error instantiating Opus extension", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01ae, code lost:
        r7 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01d2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01dd, code lost:
        throw new java.lang.RuntimeException("Error instantiating FLAC extension", r0);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0070 A[ExcHandler: Exception (r0v20 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:6:0x0043] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00ac A[ExcHandler: Exception (r0v19 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:19:0x007f] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x015f A[ExcHandler: Exception (r0v16 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:45:0x013c] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0196 A[ExcHandler: Exception (r0v14 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:58:0x016e] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01d2 A[ExcHandler: Exception (r0v11 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:82:0x01b1] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00O00o0.o0OoOo0[] HISPj7KHQ7(android.os.Handler r20, oOOO0O0O.o00O00o0.OooOo r21, oOOO0O0O.o00O00o0.OooOo r22, oOOO0O0O.o00O00o0.OooOo r23, oOOO0O0O.o00O00o0.OooOo r24) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            r11 = r21
            r12 = r22
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            android.content.Context r3 = r1.context
            int r14 = r1.extensionRendererMode
            oOOO0O0O.o00O0O00.OooOOOO r5 = r1.mediaCodecSelector
            boolean r8 = r1.enableDecoderFallback
            long r9 = r1.allowedVideoJoiningTimeMs
            java.lang.Class<oOOO0O0O.oo0oOO0.OooOo00> r15 = oOOO0O0O.oo0oOO0.OooOo00.class
            oOOO0O0O.oo0oOO0.OooO0o0 r6 = new oOOO0O0O.oo0oOO0.OooO0o0
            oOOO0O0O.o00O0O00.OyIbF7L6XB r4 = r1.codecAdapterFactory
            r2 = r6
            r12 = r6
            r6 = r9
            r16 = r9
            r9 = r20
            r10 = r21
            r2.<init>(r3, r4, r5, r6, r8, r9, r10)
            r13.add(r12)
            java.lang.String r10 = "Error instantiating FFmpeg extension"
            r12 = 2
            java.lang.Class<android.os.Handler> r9 = android.os.Handler.class
            java.lang.String r8 = "DefaultRenderersFactory"
            if (r14 != 0) goto L_0x0037
            goto L_0x00ed
        L_0x0037:
            int r2 = r13.size()
            if (r14 != r12) goto L_0x003f
            int r2 = r2 + -1
        L_0x003f:
            r3 = 50
            java.lang.String r4 = "androidx.media3.decoder.vp9.LibvpxVideoRenderer"
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ ClassNotFoundException -> 0x007c, Exception -> 0x0070 }
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch:{ ClassNotFoundException -> 0x007c, Exception -> 0x0070 }
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ ClassNotFoundException -> 0x007c, Exception -> 0x0070 }
            java.lang.Class[] r5 = new java.lang.Class[]{r5, r9, r15, r6}     // Catch:{ ClassNotFoundException -> 0x007c, Exception -> 0x0070 }
            java.lang.reflect.Constructor r4 = r4.getConstructor(r5)     // Catch:{ ClassNotFoundException -> 0x007c, Exception -> 0x0070 }
            java.lang.Long r5 = java.lang.Long.valueOf(r16)     // Catch:{ ClassNotFoundException -> 0x007c, Exception -> 0x0070 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)     // Catch:{ ClassNotFoundException -> 0x007c, Exception -> 0x0070 }
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r0, r11, r6}     // Catch:{ ClassNotFoundException -> 0x007c, Exception -> 0x0070 }
            java.lang.Object r4 = r4.newInstance(r5)     // Catch:{ ClassNotFoundException -> 0x007c, Exception -> 0x0070 }
            oOOO0O0O.o00O00o0.o0OoOo0 r4 = (oOOO0O0O.o00O00o0.o0OoOo0) r4     // Catch:{ ClassNotFoundException -> 0x007c, Exception -> 0x0070 }
            int r5 = r2 + 1
            r13.add(r2, r4)     // Catch:{ ClassNotFoundException -> 0x0072, Exception -> 0x0070 }
            java.lang.String r2 = "Loaded LibvpxVideoRenderer."
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r8, r2)     // Catch:{ ClassNotFoundException -> 0x0072, Exception -> 0x0070 }
            goto L_0x007d
        L_0x0070:
            r0 = move-exception
            goto L_0x0074
        L_0x0072:
            r2 = r5
            goto L_0x007c
        L_0x0074:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Error instantiating VP9 extension"
            r2.<init>(r3, r0)
            throw r2
        L_0x007c:
            r5 = r2
        L_0x007d:
            java.lang.String r2 = "androidx.media3.decoder.av1.Libgav1VideoRenderer"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x00b8, Exception -> 0x00ac }
            java.lang.Class r4 = java.lang.Long.TYPE     // Catch:{ ClassNotFoundException -> 0x00b8, Exception -> 0x00ac }
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ ClassNotFoundException -> 0x00b8, Exception -> 0x00ac }
            java.lang.Class[] r4 = new java.lang.Class[]{r4, r9, r15, r6}     // Catch:{ ClassNotFoundException -> 0x00b8, Exception -> 0x00ac }
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch:{ ClassNotFoundException -> 0x00b8, Exception -> 0x00ac }
            java.lang.Long r4 = java.lang.Long.valueOf(r16)     // Catch:{ ClassNotFoundException -> 0x00b8, Exception -> 0x00ac }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)     // Catch:{ ClassNotFoundException -> 0x00b8, Exception -> 0x00ac }
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r0, r11, r6}     // Catch:{ ClassNotFoundException -> 0x00b8, Exception -> 0x00ac }
            java.lang.Object r2 = r2.newInstance(r4)     // Catch:{ ClassNotFoundException -> 0x00b8, Exception -> 0x00ac }
            oOOO0O0O.o00O00o0.o0OoOo0 r2 = (oOOO0O0O.o00O00o0.o0OoOo0) r2     // Catch:{ ClassNotFoundException -> 0x00b8, Exception -> 0x00ac }
            int r4 = r5 + 1
            r13.add(r5, r2)     // Catch:{ ClassNotFoundException -> 0x00ae, Exception -> 0x00ac }
            java.lang.String r2 = "Loaded Libgav1VideoRenderer."
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r8, r2)     // Catch:{ ClassNotFoundException -> 0x00ae, Exception -> 0x00ac }
            goto L_0x00b9
        L_0x00ac:
            r0 = move-exception
            goto L_0x00b0
        L_0x00ae:
            r5 = r4
            goto L_0x00b8
        L_0x00b0:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Error instantiating AV1 extension"
            r2.<init>(r3, r0)
            throw r2
        L_0x00b8:
            r4 = r5
        L_0x00b9:
            java.lang.String r2 = "androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x00ed, Exception -> 0x00e6 }
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch:{ ClassNotFoundException -> 0x00ed, Exception -> 0x00e6 }
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ ClassNotFoundException -> 0x00ed, Exception -> 0x00e6 }
            java.lang.Class[] r5 = new java.lang.Class[]{r5, r9, r15, r6}     // Catch:{ ClassNotFoundException -> 0x00ed, Exception -> 0x00e6 }
            java.lang.reflect.Constructor r2 = r2.getConstructor(r5)     // Catch:{ ClassNotFoundException -> 0x00ed, Exception -> 0x00e6 }
            java.lang.Long r5 = java.lang.Long.valueOf(r16)     // Catch:{ ClassNotFoundException -> 0x00ed, Exception -> 0x00e6 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ ClassNotFoundException -> 0x00ed, Exception -> 0x00e6 }
            java.lang.Object[] r3 = new java.lang.Object[]{r5, r0, r11, r3}     // Catch:{ ClassNotFoundException -> 0x00ed, Exception -> 0x00e6 }
            java.lang.Object r2 = r2.newInstance(r3)     // Catch:{ ClassNotFoundException -> 0x00ed, Exception -> 0x00e6 }
            oOOO0O0O.o00O00o0.o0OoOo0 r2 = (oOOO0O0O.o00O00o0.o0OoOo0) r2     // Catch:{ ClassNotFoundException -> 0x00ed, Exception -> 0x00e6 }
            r13.add(r4, r2)     // Catch:{ ClassNotFoundException -> 0x00ed, Exception -> 0x00e6 }
            java.lang.String r2 = "Loaded FfmpegVideoRenderer."
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r8, r2)     // Catch:{ ClassNotFoundException -> 0x00ed, Exception -> 0x00e6 }
            goto L_0x00ed
        L_0x00e6:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r10, r0)
            throw r2
        L_0x00ed:
            android.content.Context r2 = r1.context
            boolean r3 = r1.enableFloatOutput
            boolean r4 = r1.enableAudioTrackPlaybackParams
            oOOO0O0O.o00O00oO.OooOooO r5 = new oOOO0O0O.o00O00oO.OooOooO
            r5.<init>(r2)
            r5.OooO0O0(r3)
            r5.OooO00o(r4)
            oOOO0O0O.o00O00oO.Oooo0oO r11 = r5.OyIbF7L6XB()
            android.content.Context r14 = r1.context
            int r15 = r1.extensionRendererMode
            oOOO0O0O.o00O0O00.OooOOOO r5 = r1.mediaCodecSelector
            boolean r6 = r1.enableDecoderFallback
            java.lang.Class<oOOO0O0O.o00O00oO.OooOOOO> r7 = oOOO0O0O.o00O00oO.OooOOOO.class
            java.lang.Class<oOOO0O0O.o00O00oO.OooOOO0> r4 = oOOO0O0O.o00O00oO.C2026OooOOO0.class
            oOOO0O0O.o00O00oO.OoooO0 r3 = new oOOO0O0O.o00O00oO.OoooO0
            oOOO0O0O.o00O0O00.OyIbF7L6XB r2 = r1.codecAdapterFactory
            r16 = r2
            r2 = r3
            r12 = r3
            r3 = r14
            r1 = r4
            r4 = r16
            r16 = r10
            r10 = r7
            r7 = r20
            r0 = r8
            r8 = r22
            r18 = r9
            r9 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r13.add(r12)
            if (r15 != 0) goto L_0x0131
            r0 = r20
            goto L_0x0209
        L_0x0131:
            int r2 = r13.size()
            r3 = 2
            if (r15 != r3) goto L_0x013a
            int r2 = r2 + -1
        L_0x013a:
            java.lang.String r3 = "androidx.media3.decoder.midi.MidiRenderer"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ ClassNotFoundException -> 0x016b, Exception -> 0x015f }
            java.lang.Class<android.content.Context> r4 = android.content.Context.class
            java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch:{ ClassNotFoundException -> 0x016b, Exception -> 0x015f }
            java.lang.reflect.Constructor r3 = r3.getConstructor(r4)     // Catch:{ ClassNotFoundException -> 0x016b, Exception -> 0x015f }
            java.lang.Object[] r4 = new java.lang.Object[]{r14}     // Catch:{ ClassNotFoundException -> 0x016b, Exception -> 0x015f }
            java.lang.Object r3 = r3.newInstance(r4)     // Catch:{ ClassNotFoundException -> 0x016b, Exception -> 0x015f }
            oOOO0O0O.o00O00o0.o0OoOo0 r3 = (oOOO0O0O.o00O00o0.o0OoOo0) r3     // Catch:{ ClassNotFoundException -> 0x016b, Exception -> 0x015f }
            int r4 = r2 + 1
            r13.add(r2, r3)     // Catch:{ ClassNotFoundException -> 0x0161, Exception -> 0x015f }
            java.lang.String r2 = "Loaded MidiRenderer."
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r0, r2)     // Catch:{ ClassNotFoundException -> 0x0161, Exception -> 0x015f }
            goto L_0x016c
        L_0x015f:
            r0 = move-exception
            goto L_0x0163
        L_0x0161:
            r2 = r4
            goto L_0x016b
        L_0x0163:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating MIDI extension"
            r1.<init>(r2, r0)
            throw r1
        L_0x016b:
            r4 = r2
        L_0x016c:
            java.lang.String r2 = "androidx.media3.decoder.opus.LibopusAudioRenderer"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x01a0, Exception -> 0x0196 }
            r3 = r18
            java.lang.Class[] r5 = new java.lang.Class[]{r3, r1, r10}     // Catch:{ ClassNotFoundException -> 0x019a, Exception -> 0x0196 }
            java.lang.reflect.Constructor r2 = r2.getConstructor(r5)     // Catch:{ ClassNotFoundException -> 0x019a, Exception -> 0x0196 }
            r5 = r22
            r6 = r0
            r0 = r20
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r5, r11}     // Catch:{ ClassNotFoundException -> 0x01ae, Exception -> 0x0196 }
            java.lang.Object r2 = r2.newInstance(r7)     // Catch:{ ClassNotFoundException -> 0x01ae, Exception -> 0x0196 }
            oOOO0O0O.o00O00o0.o0OoOo0 r2 = (oOOO0O0O.o00O00o0.o0OoOo0) r2     // Catch:{ ClassNotFoundException -> 0x01ae, Exception -> 0x0196 }
            int r7 = r4 + 1
            r13.add(r4, r2)     // Catch:{ ClassNotFoundException -> 0x0198, Exception -> 0x0196 }
            java.lang.String r2 = "Loaded LibopusAudioRenderer."
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r6, r2)     // Catch:{ ClassNotFoundException -> 0x0198, Exception -> 0x0196 }
            goto L_0x01af
        L_0x0196:
            r0 = move-exception
            goto L_0x01a6
        L_0x0198:
            r4 = r7
            goto L_0x01ae
        L_0x019a:
            r5 = r22
            r6 = r0
        L_0x019d:
            r0 = r20
            goto L_0x01ae
        L_0x01a0:
            r5 = r22
            r6 = r0
            r3 = r18
            goto L_0x019d
        L_0x01a6:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating Opus extension"
            r1.<init>(r2, r0)
            throw r1
        L_0x01ae:
            r7 = r4
        L_0x01af:
            java.lang.String r2 = "androidx.media3.decoder.flac.LibflacAudioRenderer"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x01de, Exception -> 0x01d2 }
            java.lang.Class[] r4 = new java.lang.Class[]{r3, r1, r10}     // Catch:{ ClassNotFoundException -> 0x01de, Exception -> 0x01d2 }
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch:{ ClassNotFoundException -> 0x01de, Exception -> 0x01d2 }
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r5, r11}     // Catch:{ ClassNotFoundException -> 0x01de, Exception -> 0x01d2 }
            java.lang.Object r2 = r2.newInstance(r4)     // Catch:{ ClassNotFoundException -> 0x01de, Exception -> 0x01d2 }
            oOOO0O0O.o00O00o0.o0OoOo0 r2 = (oOOO0O0O.o00O00o0.o0OoOo0) r2     // Catch:{ ClassNotFoundException -> 0x01de, Exception -> 0x01d2 }
            int r4 = r7 + 1
            r13.add(r7, r2)     // Catch:{ ClassNotFoundException -> 0x01d4, Exception -> 0x01d2 }
            java.lang.String r2 = "Loaded LibflacAudioRenderer."
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r6, r2)     // Catch:{ ClassNotFoundException -> 0x01d4, Exception -> 0x01d2 }
            goto L_0x01df
        L_0x01d2:
            r0 = move-exception
            goto L_0x01d6
        L_0x01d4:
            r7 = r4
            goto L_0x01de
        L_0x01d6:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating FLAC extension"
            r1.<init>(r2, r0)
            throw r1
        L_0x01de:
            r4 = r7
        L_0x01df:
            java.lang.String r2 = "androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x0209, Exception -> 0x0200 }
            java.lang.Class[] r1 = new java.lang.Class[]{r3, r1, r10}     // Catch:{ ClassNotFoundException -> 0x0209, Exception -> 0x0200 }
            java.lang.reflect.Constructor r1 = r2.getConstructor(r1)     // Catch:{ ClassNotFoundException -> 0x0209, Exception -> 0x0200 }
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r5, r11}     // Catch:{ ClassNotFoundException -> 0x0209, Exception -> 0x0200 }
            java.lang.Object r1 = r1.newInstance(r2)     // Catch:{ ClassNotFoundException -> 0x0209, Exception -> 0x0200 }
            oOOO0O0O.o00O00o0.o0OoOo0 r1 = (oOOO0O0O.o00O00o0.o0OoOo0) r1     // Catch:{ ClassNotFoundException -> 0x0209, Exception -> 0x0200 }
            r13.add(r4, r1)     // Catch:{ ClassNotFoundException -> 0x0209, Exception -> 0x0200 }
            java.lang.String r1 = "Loaded FfmpegAudioRenderer."
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r6, r1)     // Catch:{ ClassNotFoundException -> 0x0209, Exception -> 0x0200 }
            goto L_0x0209
        L_0x0200:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r2 = r16
            r1.<init>(r2, r0)
            throw r1
        L_0x0209:
            android.os.Looper r1 = r20.getLooper()
            oOOO0O0O.o00O0OOO.SJowARcXwM r2 = new oOOO0O0O.o00O0OOO.SJowARcXwM
            r3 = r23
            r2.<init>(r3, r1)
            r13.add(r2)
            android.os.Looper r0 = r20.getLooper()
            oOOO0O0O.o00O0O0.eyd3OXAZgV r1 = new oOOO0O0O.o00O0O0.eyd3OXAZgV
            r2 = r24
            r1.<init>(r2, r0)
            r13.add(r1)
            oOOO0O0O.o00O0Oo.Wja3o2vx62 r0 = new oOOO0O0O.o00O0Oo.Wja3o2vx62
            r0.<init>()
            r13.add(r0)
            oOOO0O0O.o00O0.OooO0O0 r0 = new oOOO0O0O.o00O0.OooO0O0
            oOOO0O0O.o00O0.eyd3OXAZgV r1 = oOOO0O0O.o00O0.BsUTWEAMAI.HISPj7KHQ7
            r0.<init>(r1)
            r13.add(r0)
            r0 = 0
            oOOO0O0O.o00O00o0.o0OoOo0[] r0 = new oOOO0O0O.o00O00o0.o0OoOo0[r0]
            java.lang.Object[] r0 = r13.toArray(r0)
            oOOO0O0O.o00O00o0.o0OoOo0[] r0 = (oOOO0O0O.o00O00o0.o0OoOo0[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o0.C1963OooO0oo.HISPj7KHQ7(android.os.Handler, oOOO0O0O.o00O00o0.OooOo, oOOO0O0O.o00O00o0.OooOo, oOOO0O0O.o00O00o0.OooOo, oOOO0O0O.o00O00o0.OooOo):oOOO0O0O.o00O00o0.o0OoOo0[]");
    }
}
