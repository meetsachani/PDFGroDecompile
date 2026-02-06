package oOOO0O0O.o0OOo0O;

import android.content.Context;
import oOOO0O0O.o0OOoo0O.C4479OooO0oo;
import oOOO0O0O.o0OOoo0O.SJowARcXwM;

/* renamed from: oOOO0O0O.o0OOo0O.OooO  reason: case insensitive filesystem */
public final class C4141OooO {
    private static final String TAG = "DefaultRenderersFactory";
    private long allowedVideoJoiningTimeMs = 5000;
    private final SJowARcXwM codecAdapterFactory = new SJowARcXwM();
    private final Context context;
    private boolean enableAudioTrackPlaybackParams;
    private boolean enableDecoderFallback;
    private boolean enableFloatOutput;
    private boolean enableOffload;
    private int extensionRendererMode = 0;
    private C4479OooO0oo mediaCodecSelector = C4479OooO0oo.OooOOOO;

    public C4141OooO(Context context2) {
        this.context = context2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x006e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0070, code lost:
        r2 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0079, code lost:
        throw new java.lang.RuntimeException("Error instantiating VP9 extension", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x011c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x011e, code lost:
        r2 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0127, code lost:
        throw new java.lang.RuntimeException("Error instantiating MIDI extension", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0151, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0155, code lost:
        r3 = r21;
        r5 = r0;
        r0 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0162, code lost:
        throw new java.lang.RuntimeException("Error instantiating Opus extension", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0187, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0189, code lost:
        r6 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0192, code lost:
        throw new java.lang.RuntimeException("Error instantiating FLAC extension", r0);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x006e A[ExcHandler: Exception (r0v18 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:6:0x0041] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x011c A[ExcHandler: Exception (r0v15 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:32:0x0102] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0151 A[ExcHandler: Exception (r0v13 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:45:0x012b] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0187 A[ExcHandler: Exception (r0v10 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:63:0x0166] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0OOo0O.o0O0O00[] HISPj7KHQ7(android.os.Handler r19, oOOO0O0O.o0OOo0O.OooOo00 r20, oOOO0O0O.o0OOo0O.OooOo00 r21, oOOO0O0O.o0OOo0O.OooOo00 r22, oOOO0O0O.o0OOo0O.OooOo00 r23) {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            r11 = r20
            r12 = r21
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            android.content.Context r3 = r1.context
            int r14 = r1.extensionRendererMode
            oOOO0O0O.o0OOoo0O.OooO0oo r5 = r1.mediaCodecSelector
            boolean r8 = r1.enableDecoderFallback
            long r9 = r1.allowedVideoJoiningTimeMs
            java.lang.Class<oOOO0O0O.o0Oo0OoO.OooOOO> r15 = oOOO0O0O.o0Oo0OoO.C4695OooOOO.class
            oOOO0O0O.o0Oo0OoO.OyIbF7L6XB r6 = new oOOO0O0O.o0Oo0OoO.OyIbF7L6XB
            oOOO0O0O.o0OOoo0O.SJowARcXwM r4 = r1.codecAdapterFactory
            r2 = r6
            r12 = r6
            r6 = r9
            r16 = r9
            r9 = r19
            r10 = r20
            r2.<init>(r3, r4, r5, r6, r8, r9, r10)
            r13.add(r12)
            r10 = 2
            java.lang.Class<android.os.Handler> r12 = android.os.Handler.class
            java.lang.String r9 = "DefaultRenderersFactory"
            if (r14 != 0) goto L_0x0035
            goto L_0x00b1
        L_0x0035:
            int r2 = r13.size()
            if (r14 != r10) goto L_0x003d
            int r2 = r2 + -1
        L_0x003d:
            r3 = 50
            java.lang.String r4 = "com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer"
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ ClassNotFoundException -> 0x007a, Exception -> 0x006e }
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch:{ ClassNotFoundException -> 0x007a, Exception -> 0x006e }
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ ClassNotFoundException -> 0x007a, Exception -> 0x006e }
            java.lang.Class[] r5 = new java.lang.Class[]{r5, r12, r15, r6}     // Catch:{ ClassNotFoundException -> 0x007a, Exception -> 0x006e }
            java.lang.reflect.Constructor r4 = r4.getConstructor(r5)     // Catch:{ ClassNotFoundException -> 0x007a, Exception -> 0x006e }
            java.lang.Long r5 = java.lang.Long.valueOf(r16)     // Catch:{ ClassNotFoundException -> 0x007a, Exception -> 0x006e }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)     // Catch:{ ClassNotFoundException -> 0x007a, Exception -> 0x006e }
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r0, r11, r6}     // Catch:{ ClassNotFoundException -> 0x007a, Exception -> 0x006e }
            java.lang.Object r4 = r4.newInstance(r5)     // Catch:{ ClassNotFoundException -> 0x007a, Exception -> 0x006e }
            oOOO0O0O.o0OOo0O.o0O0O00 r4 = (oOOO0O0O.o0OOo0O.o0O0O00) r4     // Catch:{ ClassNotFoundException -> 0x007a, Exception -> 0x006e }
            int r5 = r2 + 1
            r13.add(r2, r4)     // Catch:{ ClassNotFoundException -> 0x0070, Exception -> 0x006e }
            java.lang.String r2 = "Loaded LibvpxVideoRenderer."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.BsUTWEAMAI(r9, r2)     // Catch:{ ClassNotFoundException -> 0x0070, Exception -> 0x006e }
            goto L_0x007b
        L_0x006e:
            r0 = move-exception
            goto L_0x0072
        L_0x0070:
            r2 = r5
            goto L_0x007a
        L_0x0072:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Error instantiating VP9 extension"
            r2.<init>(r3, r0)
            throw r2
        L_0x007a:
            r5 = r2
        L_0x007b:
            java.lang.String r2 = "com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x00b1, Exception -> 0x00a8 }
            java.lang.Class r4 = java.lang.Long.TYPE     // Catch:{ ClassNotFoundException -> 0x00b1, Exception -> 0x00a8 }
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ ClassNotFoundException -> 0x00b1, Exception -> 0x00a8 }
            java.lang.Class[] r4 = new java.lang.Class[]{r4, r12, r15, r6}     // Catch:{ ClassNotFoundException -> 0x00b1, Exception -> 0x00a8 }
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch:{ ClassNotFoundException -> 0x00b1, Exception -> 0x00a8 }
            java.lang.Long r4 = java.lang.Long.valueOf(r16)     // Catch:{ ClassNotFoundException -> 0x00b1, Exception -> 0x00a8 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ ClassNotFoundException -> 0x00b1, Exception -> 0x00a8 }
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r0, r11, r3}     // Catch:{ ClassNotFoundException -> 0x00b1, Exception -> 0x00a8 }
            java.lang.Object r2 = r2.newInstance(r3)     // Catch:{ ClassNotFoundException -> 0x00b1, Exception -> 0x00a8 }
            oOOO0O0O.o0OOo0O.o0O0O00 r2 = (oOOO0O0O.o0OOo0O.o0O0O00) r2     // Catch:{ ClassNotFoundException -> 0x00b1, Exception -> 0x00a8 }
            r13.add(r5, r2)     // Catch:{ ClassNotFoundException -> 0x00b1, Exception -> 0x00a8 }
            java.lang.String r2 = "Loaded Libgav1VideoRenderer."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.BsUTWEAMAI(r9, r2)     // Catch:{ ClassNotFoundException -> 0x00b1, Exception -> 0x00a8 }
            goto L_0x00b1
        L_0x00a8:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Error instantiating AV1 extension"
            r2.<init>(r3, r0)
            throw r2
        L_0x00b1:
            android.content.Context r2 = r1.context
            boolean r3 = r1.enableFloatOutput
            boolean r4 = r1.enableAudioTrackPlaybackParams
            boolean r5 = r1.enableOffload
            oOOO0O0O.o0OOo0Oo.OooOo r6 = new oOOO0O0O.o0OOo0Oo.OooOo
            r6.<init>()
            oOOO0O0O.o0OOo0Oo.OooO0O0 r2 = oOOO0O0O.o0OOo0Oo.C4230OooO0O0.Wja3o2vx62(r2)
            r6.cWbN6pumKk(r2)
            r6.OyIbF7L6XB(r3)
            r6.SJowARcXwM(r4)
            r6.OooO00o(r5)
            oOOO0O0O.o0OOo0Oo.OooOooO r11 = r6.R7N8DF4OVS()
            android.content.Context r3 = r1.context
            int r14 = r1.extensionRendererMode
            oOOO0O0O.o0OOoo0O.OooO0oo r5 = r1.mediaCodecSelector
            boolean r6 = r1.enableDecoderFallback
            java.lang.Class<oOOO0O0O.o0OOo0Oo.OooOO0O> r15 = oOOO0O0O.o0OOo0Oo.OooOO0O.class
            java.lang.Class<oOOO0O0O.o0OOo0Oo.OooO> r8 = oOOO0O0O.o0OOo0Oo.OooO.class
            oOOO0O0O.o0OOo0Oo.Oooo0O0 r7 = new oOOO0O0O.o0OOo0Oo.Oooo0O0
            oOOO0O0O.o0OOoo0O.SJowARcXwM r4 = r1.codecAdapterFactory
            r2 = r7
            r10 = r7
            r7 = r19
            r1 = r8
            r8 = r21
            r0 = r9
            r9 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r13.add(r10)
            if (r14 != 0) goto L_0x00f7
            r0 = r19
            goto L_0x01be
        L_0x00f7:
            int r2 = r13.size()
            r3 = 2
            if (r14 != r3) goto L_0x0100
            int r2 = r2 + -1
        L_0x0100:
            java.lang.String r3 = "com.google.android.exoplayer2.decoder.midi.MidiRenderer"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ ClassNotFoundException -> 0x0128, Exception -> 0x011c }
            r4 = 0
            java.lang.reflect.Constructor r3 = r3.getConstructor(r4)     // Catch:{ ClassNotFoundException -> 0x0128, Exception -> 0x011c }
            java.lang.Object r3 = r3.newInstance(r4)     // Catch:{ ClassNotFoundException -> 0x0128, Exception -> 0x011c }
            oOOO0O0O.o0OOo0O.o0O0O00 r3 = (oOOO0O0O.o0OOo0O.o0O0O00) r3     // Catch:{ ClassNotFoundException -> 0x0128, Exception -> 0x011c }
            int r4 = r2 + 1
            r13.add(r2, r3)     // Catch:{ ClassNotFoundException -> 0x011e, Exception -> 0x011c }
            java.lang.String r2 = "Loaded MidiRenderer."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.BsUTWEAMAI(r0, r2)     // Catch:{ ClassNotFoundException -> 0x011e, Exception -> 0x011c }
            goto L_0x0129
        L_0x011c:
            r0 = move-exception
            goto L_0x0120
        L_0x011e:
            r2 = r4
            goto L_0x0128
        L_0x0120:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating MIDI extension"
            r1.<init>(r2, r0)
            throw r1
        L_0x0128:
            r4 = r2
        L_0x0129:
            java.lang.String r2 = "com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x0155, Exception -> 0x0151 }
            java.lang.Class[] r3 = new java.lang.Class[]{r12, r1, r15}     // Catch:{ ClassNotFoundException -> 0x0155, Exception -> 0x0151 }
            java.lang.reflect.Constructor r2 = r2.getConstructor(r3)     // Catch:{ ClassNotFoundException -> 0x0155, Exception -> 0x0151 }
            r3 = r21
            r5 = r0
            r0 = r19
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r3, r11}     // Catch:{ ClassNotFoundException -> 0x0163, Exception -> 0x0151 }
            java.lang.Object r2 = r2.newInstance(r6)     // Catch:{ ClassNotFoundException -> 0x0163, Exception -> 0x0151 }
            oOOO0O0O.o0OOo0O.o0O0O00 r2 = (oOOO0O0O.o0OOo0O.o0O0O00) r2     // Catch:{ ClassNotFoundException -> 0x0163, Exception -> 0x0151 }
            int r6 = r4 + 1
            r13.add(r4, r2)     // Catch:{ ClassNotFoundException -> 0x0153, Exception -> 0x0151 }
            java.lang.String r2 = "Loaded LibopusAudioRenderer."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.BsUTWEAMAI(r5, r2)     // Catch:{ ClassNotFoundException -> 0x0153, Exception -> 0x0151 }
            goto L_0x0164
        L_0x0151:
            r0 = move-exception
            goto L_0x015b
        L_0x0153:
            r4 = r6
            goto L_0x0163
        L_0x0155:
            r3 = r21
            r5 = r0
            r0 = r19
            goto L_0x0163
        L_0x015b:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating Opus extension"
            r1.<init>(r2, r0)
            throw r1
        L_0x0163:
            r6 = r4
        L_0x0164:
            java.lang.String r2 = "com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x0193, Exception -> 0x0187 }
            java.lang.Class[] r4 = new java.lang.Class[]{r12, r1, r15}     // Catch:{ ClassNotFoundException -> 0x0193, Exception -> 0x0187 }
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch:{ ClassNotFoundException -> 0x0193, Exception -> 0x0187 }
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r3, r11}     // Catch:{ ClassNotFoundException -> 0x0193, Exception -> 0x0187 }
            java.lang.Object r2 = r2.newInstance(r4)     // Catch:{ ClassNotFoundException -> 0x0193, Exception -> 0x0187 }
            oOOO0O0O.o0OOo0O.o0O0O00 r2 = (oOOO0O0O.o0OOo0O.o0O0O00) r2     // Catch:{ ClassNotFoundException -> 0x0193, Exception -> 0x0187 }
            int r4 = r6 + 1
            r13.add(r6, r2)     // Catch:{ ClassNotFoundException -> 0x0189, Exception -> 0x0187 }
            java.lang.String r2 = "Loaded LibflacAudioRenderer."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.BsUTWEAMAI(r5, r2)     // Catch:{ ClassNotFoundException -> 0x0189, Exception -> 0x0187 }
            goto L_0x0194
        L_0x0187:
            r0 = move-exception
            goto L_0x018b
        L_0x0189:
            r6 = r4
            goto L_0x0193
        L_0x018b:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating FLAC extension"
            r1.<init>(r2, r0)
            throw r1
        L_0x0193:
            r4 = r6
        L_0x0194:
            java.lang.String r2 = "com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x01be, Exception -> 0x01b5 }
            java.lang.Class[] r1 = new java.lang.Class[]{r12, r1, r15}     // Catch:{ ClassNotFoundException -> 0x01be, Exception -> 0x01b5 }
            java.lang.reflect.Constructor r1 = r2.getConstructor(r1)     // Catch:{ ClassNotFoundException -> 0x01be, Exception -> 0x01b5 }
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r3, r11}     // Catch:{ ClassNotFoundException -> 0x01be, Exception -> 0x01b5 }
            java.lang.Object r1 = r1.newInstance(r2)     // Catch:{ ClassNotFoundException -> 0x01be, Exception -> 0x01b5 }
            oOOO0O0O.o0OOo0O.o0O0O00 r1 = (oOOO0O0O.o0OOo0O.o0O0O00) r1     // Catch:{ ClassNotFoundException -> 0x01be, Exception -> 0x01b5 }
            r13.add(r4, r1)     // Catch:{ ClassNotFoundException -> 0x01be, Exception -> 0x01b5 }
            java.lang.String r1 = "Loaded FfmpegAudioRenderer."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.BsUTWEAMAI(r5, r1)     // Catch:{ ClassNotFoundException -> 0x01be, Exception -> 0x01b5 }
            goto L_0x01be
        L_0x01b5:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating FFmpeg extension"
            r1.<init>(r2, r0)
            throw r1
        L_0x01be:
            android.os.Looper r1 = r19.getLooper()
            oOOO0O0O.o0Oo0O0.OooO0oo r2 = new oOOO0O0O.o0Oo0O0.OooO0oo
            r3 = r22
            r2.<init>(r3, r1)
            r13.add(r2)
            android.os.Looper r0 = r19.getLooper()
            com.google.android.exoplayer2.metadata.HISPj7KHQ7 r1 = new com.google.android.exoplayer2.metadata.HISPj7KHQ7
            r2 = r23
            r1.<init>(r2, r0)
            r13.add(r1)
            oOOO0O0O.o0Oo0oOo.Wja3o2vx62 r0 = new oOOO0O0O.o0Oo0oOo.Wja3o2vx62
            r0.<init>()
            r13.add(r0)
            r0 = 0
            oOOO0O0O.o0OOo0O.o0O0O00[] r0 = new oOOO0O0O.o0OOo0O.o0O0O00[r0]
            java.lang.Object[] r0 = r13.toArray(r0)
            oOOO0O0O.o0OOo0O.o0O0O00[] r0 = (oOOO0O0O.o0OOo0O.o0O0O00[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0O.C4141OooO.HISPj7KHQ7(android.os.Handler, oOOO0O0O.o0OOo0O.OooOo00, oOOO0O0O.o0OOo0O.OooOo00, oOOO0O0O.o0OOo0O.OooOo00, oOOO0O0O.o0OOo0O.OooOo00):oOOO0O0O.o0OOo0O.o0O0O00[]");
    }
}
