package com.mbridge.msdk.playercommon.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor;
import com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSessionManager;
import com.mbridge.msdk.playercommon.exoplayer2.drm.FrameworkMediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecSelector;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataOutput;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataRenderer;
import com.mbridge.msdk.playercommon.exoplayer2.text.TextOutput;
import com.mbridge.msdk.playercommon.exoplayer2.text.TextRenderer;
import com.mbridge.msdk.playercommon.exoplayer2.video.MediaCodecVideoRenderer;
import com.mbridge.msdk.playercommon.exoplayer2.video.VideoRendererEventListener;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

public class DefaultRenderersFactory implements RenderersFactory {
    public static final long DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS = 5000;
    public static final int EXTENSION_RENDERER_MODE_OFF = 0;
    public static final int EXTENSION_RENDERER_MODE_ON = 1;
    public static final int EXTENSION_RENDERER_MODE_PREFER = 2;
    protected static final int MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY = 50;
    private static final String TAG = "DefaultRenderersFactory";
    private final long allowedVideoJoiningTimeMs;
    private final Context context;
    @Nullable
    private final DrmSessionManager<FrameworkMediaCrypto> drmSessionManager;
    private final int extensionRendererMode;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ExtensionRendererMode {
    }

    public DefaultRenderersFactory(Context context2) {
        this(context2, 0);
    }

    public AudioProcessor[] buildAudioProcessors() {
        return new AudioProcessor[0];
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0070, code lost:
        r2 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0073, code lost:
        r2 = r16;
        r3 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x007f, code lost:
        throw new java.lang.RuntimeException("Error instantiating Opus extension", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a4, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a6, code lost:
        r4 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00af, code lost:
        throw new java.lang.RuntimeException("Error instantiating FLAC extension", r0);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006a A[ExcHandler: Exception (r0v7 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:7:0x0045] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a4 A[ExcHandler: Exception (r0v6 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:31:0x0083] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void buildAudioRenderers(android.content.Context r20, @androidx.annotation.Nullable com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSessionManager<com.mbridge.msdk.playercommon.exoplayer2.drm.FrameworkMediaCrypto> r21, com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor[] r22, android.os.Handler r23, com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener r24, int r25, java.util.ArrayList<com.mbridge.msdk.playercommon.exoplayer2.Renderer> r26) {
        /*
            r19 = this;
            r0 = r22
            r10 = r23
            r11 = r24
            r12 = r25
            r13 = r26
            java.lang.String r14 = "DefaultRenderersFactory"
            java.lang.Class<com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor[]> r15 = com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor[].class
            java.lang.Class<com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener> r9 = com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener.class
            java.lang.Class<android.os.Handler> r8 = android.os.Handler.class
            com.mbridge.msdk.playercommon.exoplayer2.audio.MediaCodecAudioRenderer r7 = new com.mbridge.msdk.playercommon.exoplayer2.audio.MediaCodecAudioRenderer
            com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecSelector r3 = com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecSelector.DEFAULT
            com.mbridge.msdk.playercommon.exoplayer2.audio.AudioCapabilities r16 = com.mbridge.msdk.playercommon.exoplayer2.audio.AudioCapabilities.getCapabilities((android.content.Context) r20)
            r5 = 0
            r1 = r7
            r2 = r20
            r4 = r21
            r6 = r23
            r17 = r7
            r7 = r24
            r18 = r8
            r8 = r16
            r16 = r14
            r14 = r9
            r9 = r22
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1 = r17
            r13.add(r1)
            if (r12 != 0) goto L_0x003a
            return
        L_0x003a:
            int r1 = r26.size()
            r2 = 2
            if (r12 != r2) goto L_0x0043
            int r1 = r1 + -1
        L_0x0043:
            java.lang.String r2 = "com.mbridge.msdk.playercommon.exoplayer2.ext.opus.LibopusAudioRenderer"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x0073, Exception -> 0x006a }
            r3 = r18
            java.lang.Class[] r4 = new java.lang.Class[]{r3, r14, r15}     // Catch:{ ClassNotFoundException -> 0x0070, Exception -> 0x006a }
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch:{ ClassNotFoundException -> 0x0070, Exception -> 0x006a }
            java.lang.Object[] r4 = new java.lang.Object[]{r10, r11, r0}     // Catch:{ ClassNotFoundException -> 0x0070, Exception -> 0x006a }
            java.lang.Object r2 = r2.newInstance(r4)     // Catch:{ ClassNotFoundException -> 0x0070, Exception -> 0x006a }
            com.mbridge.msdk.playercommon.exoplayer2.Renderer r2 = (com.mbridge.msdk.playercommon.exoplayer2.Renderer) r2     // Catch:{ ClassNotFoundException -> 0x0070, Exception -> 0x006a }
            int r4 = r1 + 1
            r13.add(r1, r2)     // Catch:{ ClassNotFoundException -> 0x006c, Exception -> 0x006a }
            java.lang.String r1 = "Loaded LibopusAudioRenderer."
            r2 = r16
            android.util.Log.i(r2, r1)     // Catch:{ ClassNotFoundException -> 0x006e, Exception -> 0x006a }
            goto L_0x0081
        L_0x006a:
            r0 = move-exception
            goto L_0x0078
        L_0x006c:
            r2 = r16
        L_0x006e:
            r1 = r4
            goto L_0x0080
        L_0x0070:
            r2 = r16
            goto L_0x0080
        L_0x0073:
            r2 = r16
            r3 = r18
            goto L_0x0080
        L_0x0078:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating Opus extension"
            r1.<init>(r2, r0)
            throw r1
        L_0x0080:
            r4 = r1
        L_0x0081:
            java.lang.String r1 = "com.mbridge.msdk.playercommon.exoplayer2.ext.flac.LibflacAudioRenderer"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ ClassNotFoundException -> 0x00b0, Exception -> 0x00a4 }
            java.lang.Class[] r5 = new java.lang.Class[]{r3, r14, r15}     // Catch:{ ClassNotFoundException -> 0x00b0, Exception -> 0x00a4 }
            java.lang.reflect.Constructor r1 = r1.getConstructor(r5)     // Catch:{ ClassNotFoundException -> 0x00b0, Exception -> 0x00a4 }
            java.lang.Object[] r5 = new java.lang.Object[]{r10, r11, r0}     // Catch:{ ClassNotFoundException -> 0x00b0, Exception -> 0x00a4 }
            java.lang.Object r1 = r1.newInstance(r5)     // Catch:{ ClassNotFoundException -> 0x00b0, Exception -> 0x00a4 }
            com.mbridge.msdk.playercommon.exoplayer2.Renderer r1 = (com.mbridge.msdk.playercommon.exoplayer2.Renderer) r1     // Catch:{ ClassNotFoundException -> 0x00b0, Exception -> 0x00a4 }
            int r5 = r4 + 1
            r13.add(r4, r1)     // Catch:{ ClassNotFoundException -> 0x00a6, Exception -> 0x00a4 }
            java.lang.String r1 = "Loaded LibflacAudioRenderer."
            android.util.Log.i(r2, r1)     // Catch:{ ClassNotFoundException -> 0x00a6, Exception -> 0x00a4 }
            goto L_0x00b1
        L_0x00a4:
            r0 = move-exception
            goto L_0x00a8
        L_0x00a6:
            r4 = r5
            goto L_0x00b0
        L_0x00a8:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating FLAC extension"
            r1.<init>(r2, r0)
            throw r1
        L_0x00b0:
            r5 = r4
        L_0x00b1:
            java.lang.String r1 = "com.mbridge.msdk.playercommon.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ ClassNotFoundException -> 0x00db, Exception -> 0x00d2 }
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r14, r15}     // Catch:{ ClassNotFoundException -> 0x00db, Exception -> 0x00d2 }
            java.lang.reflect.Constructor r1 = r1.getConstructor(r3)     // Catch:{ ClassNotFoundException -> 0x00db, Exception -> 0x00d2 }
            java.lang.Object[] r0 = new java.lang.Object[]{r10, r11, r0}     // Catch:{ ClassNotFoundException -> 0x00db, Exception -> 0x00d2 }
            java.lang.Object r0 = r1.newInstance(r0)     // Catch:{ ClassNotFoundException -> 0x00db, Exception -> 0x00d2 }
            com.mbridge.msdk.playercommon.exoplayer2.Renderer r0 = (com.mbridge.msdk.playercommon.exoplayer2.Renderer) r0     // Catch:{ ClassNotFoundException -> 0x00db, Exception -> 0x00d2 }
            r13.add(r5, r0)     // Catch:{ ClassNotFoundException -> 0x00db, Exception -> 0x00d2 }
            java.lang.String r0 = "Loaded FfmpegAudioRenderer."
            android.util.Log.i(r2, r0)     // Catch:{ ClassNotFoundException -> 0x00db, Exception -> 0x00d2 }
            goto L_0x00db
        L_0x00d2:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating FFmpeg extension"
            r1.<init>(r2, r0)
            throw r1
        L_0x00db:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory.buildAudioRenderers(android.content.Context, com.mbridge.msdk.playercommon.exoplayer2.drm.DrmSessionManager, com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor[], android.os.Handler, com.mbridge.msdk.playercommon.exoplayer2.audio.AudioRendererEventListener, int, java.util.ArrayList):void");
    }

    public void buildMetadataRenderers(Context context2, MetadataOutput metadataOutput, Looper looper, int i, ArrayList<Renderer> arrayList) {
        arrayList.add(new MetadataRenderer(metadataOutput, looper));
    }

    public void buildMiscellaneousRenderers(Context context2, Handler handler, int i, ArrayList<Renderer> arrayList) {
    }

    public void buildTextRenderers(Context context2, TextOutput textOutput, Looper looper, int i, ArrayList<Renderer> arrayList) {
        arrayList.add(new TextRenderer(textOutput, looper));
    }

    public void buildVideoRenderers(Context context2, @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager2, long j, Handler handler, VideoRendererEventListener videoRendererEventListener, int i, ArrayList<Renderer> arrayList) {
        int i2 = i;
        ArrayList<Renderer> arrayList2 = arrayList;
        arrayList2.add(new MediaCodecVideoRenderer(context2, MediaCodecSelector.DEFAULT, j, drmSessionManager2, false, handler, videoRendererEventListener, 50));
        if (i2 != 0) {
            int size = arrayList.size();
            if (i2 == 2) {
                size--;
            }
            try {
                arrayList2.add(size, (Renderer) Class.forName("com.mbridge.msdk.playercommon.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(new Class[]{Boolean.TYPE, Long.TYPE, Handler.class, VideoRendererEventListener.class, Integer.TYPE}).newInstance(new Object[]{Boolean.TRUE, Long.valueOf(j), handler, videoRendererEventListener, 50}));
                Log.i(TAG, "Loaded LibvpxVideoRenderer.");
            } catch (ClassNotFoundException unused) {
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating VP9 extension", e);
            }
        }
    }

    public Renderer[] createRenderers(Handler handler, VideoRendererEventListener videoRendererEventListener, AudioRendererEventListener audioRendererEventListener, TextOutput textOutput, MetadataOutput metadataOutput, @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager2) {
        DrmSessionManager<FrameworkMediaCrypto> drmSessionManager3 = drmSessionManager2 == null ? this.drmSessionManager : drmSessionManager2;
        ArrayList arrayList = new ArrayList();
        DrmSessionManager<FrameworkMediaCrypto> drmSessionManager4 = drmSessionManager3;
        buildVideoRenderers(this.context, drmSessionManager4, this.allowedVideoJoiningTimeMs, handler, videoRendererEventListener, this.extensionRendererMode, arrayList);
        buildAudioRenderers(this.context, drmSessionManager4, buildAudioProcessors(), handler, audioRendererEventListener, this.extensionRendererMode, arrayList);
        ArrayList arrayList2 = arrayList;
        buildTextRenderers(this.context, textOutput, handler.getLooper(), this.extensionRendererMode, arrayList2);
        buildMetadataRenderers(this.context, metadataOutput, handler.getLooper(), this.extensionRendererMode, arrayList2);
        Handler handler2 = handler;
        buildMiscellaneousRenderers(this.context, handler, this.extensionRendererMode, arrayList);
        return (Renderer[]) arrayList.toArray(new Renderer[arrayList.size()]);
    }

    @Deprecated
    public DefaultRenderersFactory(Context context2, @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager2) {
        this(context2, drmSessionManager2, 0);
    }

    public DefaultRenderersFactory(Context context2, int i) {
        this(context2, (DrmSessionManager<FrameworkMediaCrypto>) null, i, 5000);
    }

    @Deprecated
    public DefaultRenderersFactory(Context context2, @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager2, int i) {
        this(context2, drmSessionManager2, i, 5000);
    }

    public DefaultRenderersFactory(Context context2, int i, long j) {
        this(context2, (DrmSessionManager<FrameworkMediaCrypto>) null, i, j);
    }

    @Deprecated
    public DefaultRenderersFactory(Context context2, @Nullable DrmSessionManager<FrameworkMediaCrypto> drmSessionManager2, int i, long j) {
        this.context = context2;
        this.extensionRendererMode = i;
        this.allowedVideoJoiningTimeMs = j;
        this.drmSessionManager = drmSessionManager2;
    }
}
