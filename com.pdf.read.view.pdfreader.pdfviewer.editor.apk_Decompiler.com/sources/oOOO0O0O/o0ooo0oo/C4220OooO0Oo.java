package oOOO0O0O.o0OOo0OO;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.HashMap;
import oOOO0O0O.o00O00o.C1938OooO;
import oOOO0O0O.o00O00o.C1946OooO0oo;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.C4180OoooOO0;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o0000Ooo;
import oOOO0O0O.o0OOo0o0.C4304R7N8DF4OVS;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0OoO.C4697OooOOOO;

/* renamed from: oOOO0O0O.o0OOo0OO.OooO0Oo  reason: case insensitive filesystem */
public final class C4220OooO0Oo implements C4218DxDJysLV5r, C4221OooO0o0 {
    @Nullable
    private String activeSessionId;
    private int audioUnderruns;
    private final HashMap<String, Long> bandwidthBytes = new HashMap<>();
    private final HashMap<String, Long> bandwidthTimeMs = new HashMap<>();
    private final Context context;
    @Nullable
    private Oooo000 currentAudioFormat;
    private int currentNetworkType = 0;
    private int currentPlaybackState = 0;
    @Nullable
    private Oooo000 currentTextFormat;
    @Nullable
    private Oooo000 currentVideoFormat;
    private int discontinuityReason;
    private int droppedFrames;
    private boolean hasFatalError;
    private int ioErrorType;
    private boolean isSeeking;
    @Nullable
    private PlaybackMetrics.Builder metricsBuilder;
    @Nullable
    private OooO0OO pendingAudioFormat;
    @Nullable
    private PlaybackException pendingPlayerError;
    @Nullable
    private OooO0OO pendingTextFormat;
    @Nullable
    private OooO0OO pendingVideoFormat;
    private final C4203o00000o0 period = new C4203o00000o0();
    private final PlaybackSession playbackSession;
    private int playedFrames;
    private boolean reportedEventsForCurrentSession;
    private final OooO0o sessionManager;
    private final long startTimeMs = SystemClock.elapsedRealtime();
    private final o0000Ooo window = new o0000Ooo();

    public C4220OooO0Oo(Context context2, PlaybackSession playbackSession2) {
        this.context = context2.getApplicationContext();
        this.playbackSession = playbackSession2;
        OooO00o oooO00o = new OooO00o();
        this.sessionManager = oooO00o;
        oooO00o.SJowARcXwM(this);
    }

    public final void BsUTWEAMAI(C4224Wja3o2vx62 wja3o2vx62, int i, long j) {
        OooOo00 oooOo00 = wja3o2vx62.DxDJysLV5r;
        if (oooOo00 != null) {
            String cWbN6pumKk = ((OooO00o) this.sessionManager).cWbN6pumKk(wja3o2vx62.Wja3o2vx62, oooOo00);
            Long l = this.bandwidthBytes.get(cWbN6pumKk);
            Long l2 = this.bandwidthTimeMs.get(cWbN6pumKk);
            long j2 = 0;
            this.bandwidthBytes.put(cWbN6pumKk, Long.valueOf((l == null ? 0 : l.longValue()) + j));
            HashMap<String, Long> hashMap = this.bandwidthTimeMs;
            if (l2 != null) {
                j2 = l2.longValue();
            }
            hashMap.put(cWbN6pumKk, Long.valueOf(j2 + ((long) i)));
        }
    }

    public final void DxDJysLV5r(C4204o00000oO o00000oo, OooOo00 oooOo00) {
        int Wja3o2vx62;
        PlaybackMetrics.Builder builder = this.metricsBuilder;
        if (oooOo00 != null && (Wja3o2vx62 = o00000oo.Wja3o2vx62(oooOo00.HISPj7KHQ7)) != -1) {
            int i = 0;
            o00000oo.cWbN6pumKk(Wja3o2vx62, this.period, false);
            o00000oo.OooO0o(this.period.o0000OOO, this.window);
            C4180OoooOO0 ooooOO0 = this.window.o0000OOO.o0000OO;
            int i2 = 2;
            if (ooooOO0 != null) {
                int OooOOOo = C4650Oooo0o0.OooOOOo(ooooOO0.HISPj7KHQ7, ooooOO0.Wja3o2vx62);
                i = OooOOOo != 0 ? OooOOOo != 1 ? OooOOOo != 2 ? 1 : 4 : 5 : 3;
            }
            builder.setStreamType(i);
            o0000Ooo o0000ooo = this.window;
            if (o0000ooo.o0000oOo != C.TIME_UNSET && !o0000ooo.o0000oO0 && !o0000ooo.o0000o0O && !o0000ooo.Wja3o2vx62()) {
                builder.setMediaDurationMillis(C4650Oooo0o0.OooOoOO(this.window.o0000oOo));
            }
            if (!this.window.Wja3o2vx62()) {
                i2 = 1;
            }
            builder.setPlaybackType(i2);
            this.reportedEventsForCurrentSession = true;
        }
    }

    public final boolean HISPj7KHQ7(OooO0OO oooO0OO) {
        if (oooO0OO != null) {
            if (oooO0OO.Wja3o2vx62.equals(((OooO00o) this.sessionManager).BsUTWEAMAI())) {
                return true;
            }
        }
        return false;
    }

    public final void OooO00o(int i) {
        if (i == 1) {
            this.isSeeking = true;
        }
        this.discontinuityReason = i;
    }

    public final void OooO0O0(C4224Wja3o2vx62 wja3o2vx62, String str) {
        OooOo00 oooOo00 = wja3o2vx62.DxDJysLV5r;
        if (oooOo00 == null || !oooOo00.HISPj7KHQ7()) {
            Wja3o2vx62();
            this.activeSessionId = str;
            this.metricsBuilder = C1938OooO.OyIbF7L6XB().setPlayerName("ExoPlayerLib").setPlayerVersion("2.18.2");
            DxDJysLV5r(wja3o2vx62.Wja3o2vx62, oooOo00);
        }
    }

    public final void OooO0OO(C4224Wja3o2vx62 wja3o2vx62, String str) {
        OooOo00 oooOo00 = wja3o2vx62.DxDJysLV5r;
        if ((oooOo00 == null || !oooOo00.HISPj7KHQ7()) && str.equals(this.activeSessionId)) {
            Wja3o2vx62();
        }
        this.bandwidthTimeMs.remove(str);
        this.bandwidthBytes.remove(str);
    }

    public final void OooO0Oo(C4304R7N8DF4OVS r7n8df4ovs) {
        this.droppedFrames += r7n8df4ovs.cWbN6pumKk;
        this.playedFrames += r7n8df4ovs.BsUTWEAMAI;
    }

    public final void OooO0o(int i, long j, Oooo000 oooo000, int i2) {
        int i3;
        TrackChangeEvent.Builder OooO0o = C1946OooO0oo.OooO0Oo(i).setTimeSinceCreatedMillis(j - this.startTimeMs);
        if (oooo000 != null) {
            OooO0o.setTrackState(1);
            if (i2 != 1) {
                i3 = 3;
                if (i2 != 2) {
                    i3 = i2 != 3 ? 1 : 4;
                }
            } else {
                i3 = 2;
            }
            OooO0o.setTrackChangeReason(i3);
            String str = oooo000.o0000o;
            if (str != null) {
                OooO0o.setContainerMimeType(str);
            }
            String str2 = oooo000.o0000oO0;
            if (str2 != null) {
                OooO0o.setSampleMimeType(str2);
            }
            String str3 = oooo000.o0000o0O;
            if (str3 != null) {
                OooO0o.setCodecName(str3);
            }
            int i4 = oooo000.o0000o0;
            if (i4 != -1) {
                OooO0o.setBitrate(i4);
            }
            int i5 = oooo000.o000;
            if (i5 != -1) {
                OooO0o.setWidth(i5);
            }
            int i6 = oooo000.o000O000;
            if (i6 != -1) {
                OooO0o.setHeight(i6);
            }
            int i7 = oooo000.o000O00O;
            if (i7 != -1) {
                OooO0o.setChannelCount(i7);
            }
            int i8 = oooo000.o000O0;
            if (i8 != -1) {
                OooO0o.setAudioSampleRate(i8);
            }
            String str4 = oooo000.o0000OOO;
            if (str4 != null) {
                int i9 = C4650Oooo0o0.HISPj7KHQ7;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                OooO0o.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    OooO0o.setLanguageRegion((String) obj);
                }
            }
            float f = oooo000.o000OoO;
            if (f != -1.0f) {
                OooO0o.setVideoFrameRate(f);
            }
        } else {
            OooO0o.setTrackState(0);
        }
        this.reportedEventsForCurrentSession = true;
        this.playbackSession.reportTrackChangeEvent(OooO0o.build());
    }

    public final void OooO0o0(C4697OooOOOO oooOOOO) {
        OooO0OO oooO0OO = this.pendingVideoFormat;
        if (oooO0OO != null) {
            Oooo000 oooo000 = oooO0OO.HISPj7KHQ7;
            if (oooo000.o000O000 == -1) {
                C4166OooOooo oooOooo = new C4166OooOooo(oooo000);
                oooOooo.OoooOoO(oooOOOO.o0000OO0);
                oooOooo.Oooo00O(oooOOOO.o0000OO);
                this.pendingVideoFormat = new OooO0OO(oooO0OO.Wja3o2vx62, new Oooo000(oooOooo));
            }
        }
    }

    public final void OyIbF7L6XB(PlaybackException playbackException) {
        this.pendingPlayerError = playbackException;
    }

    public final void R7N8DF4OVS(C4224Wja3o2vx62 wja3o2vx62, C2087OooOo0 oooOo0) {
        OooOo00 oooOo00 = wja3o2vx62.DxDJysLV5r;
        if (oooOo00 != null) {
            Oooo000 oooo000 = (Oooo000) oooOo0.R7N8DF4OVS;
            oooo000.getClass();
            OooO0o oooO0o = this.sessionManager;
            oooOo00.getClass();
            OooO0OO oooO0OO = new OooO0OO(((OooO00o) oooO0o).cWbN6pumKk(wja3o2vx62.Wja3o2vx62, oooOo00), oooo000);
            int i = oooOo0.Wja3o2vx62;
            if (i != 0) {
                if (i == 1) {
                    this.pendingAudioFormat = oooO0OO;
                    return;
                } else if (i != 2) {
                    if (i == 3) {
                        this.pendingTextFormat = oooO0OO;
                        return;
                    }
                    return;
                }
            }
            this.pendingVideoFormat = oooO0OO;
        }
    }

    public final void SJowARcXwM(C2087OooOo0 oooOo0) {
        this.ioErrorType = oooOo0.HISPj7KHQ7;
    }

    public final void Wja3o2vx62() {
        PlaybackMetrics.Builder builder = this.metricsBuilder;
        if (builder != null && this.reportedEventsForCurrentSession) {
            builder.setAudioUnderrunCount(this.audioUnderruns);
            this.metricsBuilder.setVideoFramesDropped(this.droppedFrames);
            this.metricsBuilder.setVideoFramesPlayed(this.playedFrames);
            Long l = this.bandwidthTimeMs.get(this.activeSessionId);
            this.metricsBuilder.setNetworkTransferDurationMillis(l == null ? 0 : l.longValue());
            Long l2 = this.bandwidthBytes.get(this.activeSessionId);
            this.metricsBuilder.setNetworkBytesRead(l2 == null ? 0 : l2.longValue());
            this.metricsBuilder.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.playbackSession.reportPlaybackMetrics(this.metricsBuilder.build());
        }
        this.metricsBuilder = null;
        this.activeSessionId = null;
        this.audioUnderruns = 0;
        this.droppedFrames = 0;
        this.playedFrames = 0;
        this.currentVideoFormat = null;
        this.currentAudioFormat = null;
        this.currentTextFormat = null;
        this.reportedEventsForCurrentSession = false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:224:0x03f1  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x03f3  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x040d  */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x040f  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x0422  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x0450  */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x0479  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x04a7  */
    /* JADX WARNING: Removed duplicated region for block: B:273:0x04a9  */
    /* JADX WARNING: Removed duplicated region for block: B:274:0x04ac  */
    /* JADX WARNING: Removed duplicated region for block: B:275:0x04af  */
    /* JADX WARNING: Removed duplicated region for block: B:276:0x04b1  */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x04b4  */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x04b6  */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x04b8  */
    /* JADX WARNING: Removed duplicated region for block: B:280:0x04ba  */
    /* JADX WARNING: Removed duplicated region for block: B:281:0x04bd  */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x04c2  */
    /* JADX WARNING: Removed duplicated region for block: B:287:0x04e8  */
    /* JADX WARNING: Removed duplicated region for block: B:290:0x04f0  */
    /* JADX WARNING: Removed duplicated region for block: B:291:0x04f3  */
    /* JADX WARNING: Removed duplicated region for block: B:296:0x0504  */
    /* JADX WARNING: Removed duplicated region for block: B:297:0x0506  */
    /* JADX WARNING: Removed duplicated region for block: B:332:0x0557  */
    /* JADX WARNING: Removed duplicated region for block: B:335:0x057e  */
    /* JADX WARNING: Removed duplicated region for block: B:350:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk(oOOO0O0O.o0OOo0O.C4209o0ooOO0 r25, oOOO0O0O.o0OOo0OO.C4225eyd3OXAZgV r26) {
        /*
            r24 = this;
            r6 = r24
            r7 = r26
            r8 = 1
            int r0 = r26.DxDJysLV5r()
            if (r0 != 0) goto L_0x000c
            return
        L_0x000c:
            r9 = 0
            r0 = r9
        L_0x000e:
            int r1 = r26.DxDJysLV5r()
            r10 = 11
            if (r0 >= r1) goto L_0x003d
            int r1 = r7.Wja3o2vx62(r0)
            oOOO0O0O.o0OOo0OO.Wja3o2vx62 r2 = r7.eyd3OXAZgV(r1)
            if (r1 != 0) goto L_0x0028
            oOOO0O0O.o0OOo0OO.OooO0o r1 = r6.sessionManager
            oOOO0O0O.o0OOo0OO.OooO00o r1 = (oOOO0O0O.o0OOo0OO.OooO00o) r1
            r1.OooO0OO(r2)
            goto L_0x003b
        L_0x0028:
            if (r1 != r10) goto L_0x0034
            oOOO0O0O.o0OOo0OO.OooO0o r1 = r6.sessionManager
            int r3 = r6.discontinuityReason
            oOOO0O0O.o0OOo0OO.OooO00o r1 = (oOOO0O0O.o0OOo0OO.OooO00o) r1
            r1.OooO0O0(r2, r3)
            goto L_0x003b
        L_0x0034:
            oOOO0O0O.o0OOo0OO.OooO0o r1 = r6.sessionManager
            oOOO0O0O.o0OOo0OO.OooO00o r1 = (oOOO0O0O.o0OOo0OO.OooO00o) r1
            r1.OooO00o(r2)
        L_0x003b:
            int r0 = r0 + r8
            goto L_0x000e
        L_0x003d:
            long r11 = android.os.SystemClock.elapsedRealtime()
            boolean r0 = r7.HISPj7KHQ7(r9)
            if (r0 == 0) goto L_0x0056
            oOOO0O0O.o0OOo0OO.Wja3o2vx62 r0 = r7.eyd3OXAZgV(r9)
            android.media.metrics.PlaybackMetrics$Builder r1 = r6.metricsBuilder
            if (r1 == 0) goto L_0x0056
            oOOO0O0O.o0OOo0O.o00000oO r1 = r0.Wja3o2vx62
            oOOO0O0O.o0Oo0.OooOo00 r0 = r0.DxDJysLV5r
            r6.DxDJysLV5r(r1, r0)
        L_0x0056:
            r13 = 2
            boolean r0 = r7.HISPj7KHQ7(r13)
            if (r0 == 0) goto L_0x00cd
            android.media.metrics.PlaybackMetrics$Builder r0 = r6.metricsBuilder
            if (r0 == 0) goto L_0x00cd
            r0 = r25
            oOOO0O0O.o0OOo0O.OooOo0o r0 = (oOOO0O0O.o0OOo0O.C4159OooOo0o) r0
            oOOO0O0O.o0OOo0O.o0000 r0 = r0.OoooooO()
            com.google.common.collect.ImmutableList r0 = r0.HISPj7KHQ7()
            oOOO0O0O.o0Ooo.oOO00O r0 = r0.iterator()
        L_0x0071:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0093
            java.lang.Object r1 = r0.next()
            oOOO0O0O.o0OOo0O.o00000oo r1 = (oOOO0O0O.o0OOo0O.C4205o00000oo) r1
            r2 = r9
        L_0x007e:
            int r3 = r1.o0000OO0
            if (r2 >= r3) goto L_0x0071
            boolean r3 = r1.R7N8DF4OVS(r2)
            if (r3 == 0) goto L_0x0091
            oOOO0O0O.o0OOo0O.Oooo000 r3 = r1.Wja3o2vx62(r2)
            com.google.android.exoplayer2.drm.DrmInitData r3 = r3.o0000oo0
            if (r3 == 0) goto L_0x0091
            goto L_0x0094
        L_0x0091:
            int r2 = r2 + r8
            goto L_0x007e
        L_0x0093:
            r3 = 0
        L_0x0094:
            if (r3 == 0) goto L_0x00cd
            android.media.metrics.PlaybackMetrics$Builder r0 = r6.metricsBuilder
            int r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            android.media.metrics.PlaybackMetrics$Builder r0 = oOOO0O0O.o00O00o.C1946OooO0oo.OooO00o(r0)
            r1 = r9
        L_0x009f:
            int r2 = r3.o0000OO
            if (r1 >= r2) goto L_0x00c9
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r2 = r3.eyd3OXAZgV(r1)
            java.util.UUID r2 = r2.o0000OO0
            java.util.UUID r4 = oOOO0O0O.o0OOo0O.C4144OooO0OO.DxDJysLV5r
            boolean r4 = r2.equals(r4)
            if (r4 == 0) goto L_0x00b3
            r1 = 3
            goto L_0x00ca
        L_0x00b3:
            java.util.UUID r4 = oOOO0O0O.o0OOo0O.C4144OooO0OO.BsUTWEAMAI
            boolean r4 = r2.equals(r4)
            if (r4 == 0) goto L_0x00bd
            r1 = r13
            goto L_0x00ca
        L_0x00bd:
            java.util.UUID r4 = oOOO0O0O.o0OOo0O.C4144OooO0OO.eyd3OXAZgV
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L_0x00c7
            r1 = 6
            goto L_0x00ca
        L_0x00c7:
            int r1 = r1 + r8
            goto L_0x009f
        L_0x00c9:
            r1 = r8
        L_0x00ca:
            r0.setDrmType(r1)
        L_0x00cd:
            r0 = 1011(0x3f3, float:1.417E-42)
            boolean r0 = r7.HISPj7KHQ7(r0)
            if (r0 == 0) goto L_0x00da
            int r0 = r6.audioUnderruns
            int r0 = r0 + r8
            r6.audioUnderruns = r0
        L_0x00da:
            com.google.android.exoplayer2.PlaybackException r0 = r6.pendingPlayerError
            r14 = 5
            r4 = 4
            if (r0 != 0) goto L_0x00ec
            r21 = r4
            r0 = r8
            r1 = r13
            r18 = 6
            r19 = 7
            r20 = 9
            goto L_0x038b
        L_0x00ec:
            android.content.Context r2 = r6.context
            int r13 = r6.ioErrorType
            if (r13 != r4) goto L_0x00f4
            r13 = r8
            goto L_0x00f5
        L_0x00f4:
            r13 = r9
        L_0x00f5:
            int r3 = r0.errorCode
            r4 = 1001(0x3e9, float:1.403E-42)
            if (r3 != r4) goto L_0x010e
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r3 = 20
            r2.<init>(r3, r9)
        L_0x0102:
            r4 = 13
            r18 = 6
            r19 = 7
            r20 = 9
        L_0x010a:
            r21 = 4
            goto L_0x035f
        L_0x010e:
            boolean r3 = r0 instanceof com.google.android.exoplayer2.ExoPlaybackException
            if (r3 == 0) goto L_0x011f
            r3 = r0
            com.google.android.exoplayer2.ExoPlaybackException r3 = (com.google.android.exoplayer2.ExoPlaybackException) r3
            int r4 = r3.type
            if (r4 != r8) goto L_0x011b
            r4 = r8
            goto L_0x011c
        L_0x011b:
            r4 = r9
        L_0x011c:
            int r3 = r3.rendererFormatSupport
            goto L_0x0121
        L_0x011f:
            r3 = r9
            r4 = r3
        L_0x0121:
            java.lang.Throwable r1 = r0.getCause()
            r1.getClass()
            boolean r15 = r1 instanceof java.io.IOException
            r22 = 25
            r23 = 26
            r10 = 27
            r8 = 18
            r5 = 23
            if (r15 == 0) goto L_0x02aa
            boolean r3 = r1 instanceof com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException
            if (r3 == 0) goto L_0x0144
            com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException r1 = (com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException) r1
            int r1 = r1.responseCode
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r14, r1)
            goto L_0x0102
        L_0x0144:
            boolean r3 = r1 instanceof com.google.android.exoplayer2.upstream.HttpDataSource$InvalidContentTypeException
            if (r3 != 0) goto L_0x014c
            boolean r3 = r1 instanceof com.google.android.exoplayer2.ParserException
            if (r3 == 0) goto L_0x0155
        L_0x014c:
            r1 = 4
            r3 = 8
            r4 = 9
            r5 = 6
            r8 = 7
            goto L_0x029d
        L_0x0155:
            boolean r3 = r1 instanceof com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException
            if (r3 != 0) goto L_0x015d
            boolean r4 = r1 instanceof com.google.android.exoplayer2.upstream.UdpDataSource$UdpDataSourceException
            if (r4 == 0) goto L_0x0161
        L_0x015d:
            r4 = 9
            goto L_0x023c
        L_0x0161:
            int r2 = r0.errorCode
            r3 = 1002(0x3ea, float:1.404E-42)
            r4 = 21
            if (r2 != r3) goto L_0x016f
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r4, r9)
            goto L_0x0102
        L_0x016f:
            boolean r2 = r1 instanceof com.google.android.exoplayer2.drm.DrmSession$DrmSessionException
            if (r2 == 0) goto L_0x01f2
            java.lang.Throwable r1 = r1.getCause()
            r1.getClass()
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r2 < r4) goto L_0x01a6
            boolean r3 = r1 instanceof android.media.MediaDrm.MediaDrmStateException
            if (r3 == 0) goto L_0x01a6
            android.media.MediaDrm$MediaDrmStateException r1 = (android.media.MediaDrm.MediaDrmStateException) r1
            java.lang.String r1 = r1.getDiagnosticInfo()
            int r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooO0oO(r1)
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooO0o(r1)
            switch(r2) {
                case 6002: goto L_0x019d;
                case 6003: goto L_0x019a;
                case 6004: goto L_0x0197;
                case 6005: goto L_0x0194;
                default: goto L_0x0193;
            }
        L_0x0193:
            goto L_0x019f
        L_0x0194:
            r10 = r23
            goto L_0x019f
        L_0x0197:
            r10 = r22
            goto L_0x019f
        L_0x019a:
            r10 = 28
            goto L_0x019f
        L_0x019d:
            r10 = 24
        L_0x019f:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r10, r1)
            goto L_0x0102
        L_0x01a6:
            if (r2 < r5) goto L_0x01b3
            boolean r3 = r1 instanceof android.media.MediaDrmResetException
            if (r3 == 0) goto L_0x01b3
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r10, r9)
            goto L_0x0102
        L_0x01b3:
            if (r2 < r8) goto L_0x01c2
            boolean r3 = r1 instanceof android.media.NotProvisionedException
            if (r3 == 0) goto L_0x01c2
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r13 = 24
            r2.<init>(r13, r9)
            goto L_0x0102
        L_0x01c2:
            if (r2 < r8) goto L_0x01d1
            boolean r2 = r1 instanceof android.media.DeniedByServerException
            if (r2 == 0) goto L_0x01d1
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 29
            r2.<init>(r1, r9)
            goto L_0x0102
        L_0x01d1:
            boolean r2 = r1 instanceof com.google.android.exoplayer2.drm.UnsupportedDrmException
            if (r2 == 0) goto L_0x01dc
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r5, r9)
            goto L_0x0102
        L_0x01dc:
            boolean r1 = r1 instanceof com.google.android.exoplayer2.drm.DefaultDrmSessionManager$MissingSchemeDataException
            if (r1 == 0) goto L_0x01e9
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r15 = 28
            r2.<init>(r15, r9)
            goto L_0x0102
        L_0x01e9:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 30
            r2.<init>(r1, r9)
            goto L_0x0102
        L_0x01f2:
            boolean r2 = r1 instanceof com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException
            if (r2 == 0) goto L_0x022b
            java.lang.Throwable r2 = r1.getCause()
            boolean r2 = r2 instanceof java.io.FileNotFoundException
            if (r2 == 0) goto L_0x022b
            java.lang.Throwable r1 = r1.getCause()
            r1.getClass()
            java.lang.Throwable r1 = r1.getCause()
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r2 < r4) goto L_0x0222
            boolean r2 = r1 instanceof android.system.ErrnoException
            if (r2 == 0) goto L_0x0222
            android.system.ErrnoException r1 = (android.system.ErrnoException) r1
            int r1 = r1.errno
            int r2 = android.system.OsConstants.EACCES
            if (r1 != r2) goto L_0x0222
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 32
            r2.<init>(r1, r9)
            goto L_0x0102
        L_0x0222:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 31
            r2.<init>(r1, r9)
            goto L_0x0102
        L_0x022b:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r4 = 9
            r2.<init>(r4, r9)
        L_0x0232:
            r20 = r4
            r4 = 13
            r18 = 6
        L_0x0238:
            r19 = 7
            goto L_0x010a
        L_0x023c:
            oOOO0O0O.o0Oo0Oo.OooOoO r2 = oOOO0O0O.o0Oo0Oo.C4639OooOoO.Wja3o2vx62(r2)
            int r2 = r2.eyd3OXAZgV()
            r5 = 1
            if (r2 != r5) goto L_0x024e
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 3
            r2.<init>(r1, r9)
            goto L_0x0232
        L_0x024e:
            java.lang.Throwable r2 = r1.getCause()
            boolean r5 = r2 instanceof java.net.UnknownHostException
            if (r5 == 0) goto L_0x0263
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r5 = 6
            r2.<init>(r5, r9)
            r20 = r4
            r18 = r5
            r4 = 13
            goto L_0x0238
        L_0x0263:
            r5 = 6
            boolean r2 = r2 instanceof java.net.SocketTimeoutException
            if (r2 == 0) goto L_0x0278
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r8 = 7
            r2.<init>(r8, r9)
            r20 = r4
            r18 = r5
            r19 = r8
            r4 = 13
            goto L_0x010a
        L_0x0278:
            r8 = 7
            if (r3 == 0) goto L_0x0294
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r1 = (com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException) r1
            int r1 = r1.type
            r2 = 1
            if (r1 != r2) goto L_0x0294
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 4
            r2.<init>(r1, r9)
        L_0x0288:
            r21 = r1
            r20 = r4
            r18 = r5
            r19 = r8
        L_0x0290:
            r4 = 13
            goto L_0x035f
        L_0x0294:
            r1 = 4
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r3 = 8
            r2.<init>(r3, r9)
            goto L_0x0288
        L_0x029d:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            if (r13 == 0) goto L_0x02a4
            r10 = 10
            goto L_0x02a6
        L_0x02a4:
            r10 = 11
        L_0x02a6:
            r2.<init>(r10, r9)
            goto L_0x0288
        L_0x02aa:
            r2 = 8
            r13 = 24
            r15 = 28
            r18 = 6
            r19 = 7
            r20 = 9
            r21 = 4
            if (r4 == 0) goto L_0x02c7
            if (r3 == 0) goto L_0x02bf
            r2 = 1
            if (r3 != r2) goto L_0x02c7
        L_0x02bf:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 35
            r2.<init>(r1, r9)
            goto L_0x0290
        L_0x02c7:
            if (r4 == 0) goto L_0x02d4
            r2 = 3
            if (r3 != r2) goto L_0x02d4
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 15
            r2.<init>(r1, r9)
            goto L_0x0290
        L_0x02d4:
            if (r4 == 0) goto L_0x02df
            r2 = 2
            if (r3 != r2) goto L_0x02df
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r5, r9)
            goto L_0x0290
        L_0x02df:
            boolean r2 = r1 instanceof com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            if (r2 == 0) goto L_0x02f4
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r1 = (com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException) r1
            java.lang.String r1 = r1.diagnosticInfo
            int r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooO0oO(r1)
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r4 = 13
            r2.<init>(r4, r1)
            goto L_0x035f
        L_0x02f4:
            r4 = 13
            boolean r2 = r1 instanceof com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException
            r3 = 14
            if (r2 == 0) goto L_0x030a
            com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException r1 = (com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException) r1
            java.lang.String r1 = r1.diagnosticInfo
            int r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooO0oO(r1)
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r3, r1)
            goto L_0x035f
        L_0x030a:
            boolean r2 = r1 instanceof java.lang.OutOfMemoryError
            if (r2 == 0) goto L_0x0314
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r3, r9)
            goto L_0x035f
        L_0x0314:
            boolean r2 = r1 instanceof com.google.android.exoplayer2.audio.AudioSink$InitializationException
            if (r2 == 0) goto L_0x0324
            com.google.android.exoplayer2.audio.AudioSink$InitializationException r1 = (com.google.android.exoplayer2.audio.AudioSink$InitializationException) r1
            int r1 = r1.audioTrackState
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r3 = 17
            r2.<init>(r3, r1)
            goto L_0x035f
        L_0x0324:
            boolean r2 = r1 instanceof com.google.android.exoplayer2.audio.AudioSink$WriteException
            if (r2 == 0) goto L_0x0332
            com.google.android.exoplayer2.audio.AudioSink$WriteException r1 = (com.google.android.exoplayer2.audio.AudioSink$WriteException) r1
            int r1 = r1.errorCode
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r8, r1)
            goto L_0x035f
        L_0x0332:
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r3 = 16
            if (r2 < r3) goto L_0x0358
            boolean r2 = r1 instanceof android.media.MediaCodec.CryptoException
            if (r2 == 0) goto L_0x0358
            android.media.MediaCodec$CryptoException r1 = (android.media.MediaCodec.CryptoException) r1
            int r1 = r1.getErrorCode()
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooO0o(r1)
            switch(r2) {
                case 6002: goto L_0x0352;
                case 6003: goto L_0x0351;
                case 6004: goto L_0x034e;
                case 6005: goto L_0x034b;
                default: goto L_0x0349;
            }
        L_0x0349:
            r13 = r10
            goto L_0x0352
        L_0x034b:
            r13 = r23
            goto L_0x0352
        L_0x034e:
            r13 = r22
            goto L_0x0352
        L_0x0351:
            r13 = r15
        L_0x0352:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r13, r1)
            goto L_0x035f
        L_0x0358:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 22
            r2.<init>(r1, r9)
        L_0x035f:
            android.media.metrics.PlaybackSession r1 = r6.playbackSession
            android.media.metrics.PlaybackErrorEvent$Builder r3 = oOOO0O0O.o00O00o.C1946OooO0oo.DxDJysLV5r()
            long r4 = r6.startTimeMs
            long r4 = r11 - r4
            android.media.metrics.PlaybackErrorEvent$Builder r3 = r3.setTimeSinceCreatedMillis(r4)
            int r4 = r2.HISPj7KHQ7
            android.media.metrics.PlaybackErrorEvent$Builder r3 = r3.setErrorCode(r4)
            int r2 = r2.Wja3o2vx62
            android.media.metrics.PlaybackErrorEvent$Builder r2 = r3.setSubErrorCode(r2)
            android.media.metrics.PlaybackErrorEvent$Builder r0 = r2.setException(r0)
            android.media.metrics.PlaybackErrorEvent r0 = r0.build()
            r1.reportPlaybackErrorEvent(r0)
            r0 = 1
            r6.reportedEventsForCurrentSession = r0
            r1 = 0
            r6.pendingPlayerError = r1
            r1 = 2
        L_0x038b:
            boolean r2 = r7.HISPj7KHQ7(r1)
            if (r2 == 0) goto L_0x03ad
            r2 = r25
            oOOO0O0O.o0OOo0O.OooOo0o r2 = (oOOO0O0O.o0OOo0O.C4159OooOo0o) r2
            oOOO0O0O.o0OOo0O.o0000 r2 = r2.OoooooO()
            boolean r3 = r2.eyd3OXAZgV(r1)
            boolean r8 = r2.eyd3OXAZgV(r0)
            r5 = 3
            boolean r10 = r2.eyd3OXAZgV(r5)
            if (r3 != 0) goto L_0x03b5
            if (r8 != 0) goto L_0x03b5
            if (r10 == 0) goto L_0x03ad
            goto L_0x03b5
        L_0x03ad:
            r14 = 10
            r16 = 13
            r17 = 8
            goto L_0x041a
        L_0x03b5:
            if (r3 != 0) goto L_0x03db
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r6.currentVideoFormat
            r13 = 0
            boolean r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7(r0, r13)
            if (r0 == 0) goto L_0x03c1
            goto L_0x03dc
        L_0x03c1:
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r6.currentVideoFormat
            if (r0 != 0) goto L_0x03c7
            r15 = 1
            goto L_0x03c8
        L_0x03c7:
            r15 = r9
        L_0x03c8:
            r6.currentVideoFormat = r13
            r1 = 1
            r0 = r24
            r4 = 10
            r17 = 8
            r2 = r11
            r14 = r4
            r16 = 13
            r4 = r13
            r5 = r15
            r0.OooO0o(r1, r2, r4, r5)
            goto L_0x03e2
        L_0x03db:
            r13 = 0
        L_0x03dc:
            r14 = 10
            r16 = 13
            r17 = 8
        L_0x03e2:
            if (r8 != 0) goto L_0x03fe
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r6.currentAudioFormat
            boolean r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7(r0, r13)
            if (r0 == 0) goto L_0x03ed
            goto L_0x03fe
        L_0x03ed:
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r6.currentAudioFormat
            if (r0 != 0) goto L_0x03f3
            r5 = 1
            goto L_0x03f4
        L_0x03f3:
            r5 = r9
        L_0x03f4:
            r6.currentAudioFormat = r13
            r1 = 0
            r0 = r24
            r2 = r11
            r4 = r13
            r0.OooO0o(r1, r2, r4, r5)
        L_0x03fe:
            if (r10 != 0) goto L_0x041a
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r6.currentTextFormat
            boolean r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7(r0, r13)
            if (r0 == 0) goto L_0x0409
            goto L_0x041a
        L_0x0409:
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r6.currentTextFormat
            if (r0 != 0) goto L_0x040f
            r5 = 1
            goto L_0x0410
        L_0x040f:
            r5 = r9
        L_0x0410:
            r6.currentTextFormat = r13
            r1 = 2
            r0 = r24
            r2 = r11
            r4 = r13
            r0.OooO0o(r1, r2, r4, r5)
        L_0x041a:
            oOOO0O0O.o0OOo0OO.OooO0OO r0 = r6.pendingVideoFormat
            boolean r0 = r6.HISPj7KHQ7(r0)
            if (r0 == 0) goto L_0x0448
            oOOO0O0O.o0OOo0OO.OooO0OO r0 = r6.pendingVideoFormat
            oOOO0O0O.o0OOo0O.Oooo000 r4 = r0.HISPj7KHQ7
            int r0 = r4.o000O000
            r1 = -1
            if (r0 == r1) goto L_0x0448
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r6.currentVideoFormat
            boolean r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7(r0, r4)
            if (r0 == 0) goto L_0x0435
        L_0x0433:
            r0 = 0
            goto L_0x0446
        L_0x0435:
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r6.currentVideoFormat
            if (r0 != 0) goto L_0x043b
            r5 = 1
            goto L_0x043c
        L_0x043b:
            r5 = r9
        L_0x043c:
            r6.currentVideoFormat = r4
            r1 = 1
            r0 = r24
            r2 = r11
            r0.OooO0o(r1, r2, r4, r5)
            goto L_0x0433
        L_0x0446:
            r6.pendingVideoFormat = r0
        L_0x0448:
            oOOO0O0O.o0OOo0OO.OooO0OO r0 = r6.pendingAudioFormat
            boolean r0 = r6.HISPj7KHQ7(r0)
            if (r0 == 0) goto L_0x0471
            oOOO0O0O.o0OOo0OO.OooO0OO r0 = r6.pendingAudioFormat
            oOOO0O0O.o0OOo0O.Oooo000 r4 = r0.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r6.currentAudioFormat
            boolean r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7(r0, r4)
            if (r0 == 0) goto L_0x045e
        L_0x045c:
            r0 = 0
            goto L_0x046f
        L_0x045e:
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r6.currentAudioFormat
            if (r0 != 0) goto L_0x0464
            r5 = 1
            goto L_0x0465
        L_0x0464:
            r5 = r9
        L_0x0465:
            r6.currentAudioFormat = r4
            r1 = 0
            r0 = r24
            r2 = r11
            r0.OooO0o(r1, r2, r4, r5)
            goto L_0x045c
        L_0x046f:
            r6.pendingAudioFormat = r0
        L_0x0471:
            oOOO0O0O.o0OOo0OO.OooO0OO r0 = r6.pendingTextFormat
            boolean r0 = r6.HISPj7KHQ7(r0)
            if (r0 == 0) goto L_0x049a
            oOOO0O0O.o0OOo0OO.OooO0OO r0 = r6.pendingTextFormat
            oOOO0O0O.o0OOo0O.Oooo000 r4 = r0.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r6.currentTextFormat
            boolean r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7(r0, r4)
            if (r0 == 0) goto L_0x0487
        L_0x0485:
            r0 = 0
            goto L_0x0498
        L_0x0487:
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r6.currentTextFormat
            if (r0 != 0) goto L_0x048d
            r5 = 1
            goto L_0x048e
        L_0x048d:
            r5 = r9
        L_0x048e:
            r6.currentTextFormat = r4
            r1 = 2
            r0 = r24
            r2 = r11
            r0.OooO0o(r1, r2, r4, r5)
            goto L_0x0485
        L_0x0498:
            r6.pendingTextFormat = r0
        L_0x049a:
            android.content.Context r0 = r6.context
            oOOO0O0O.o0Oo0Oo.OooOoO r0 = oOOO0O0O.o0Oo0Oo.C4639OooOoO.Wja3o2vx62(r0)
            int r0 = r0.eyd3OXAZgV()
            switch(r0) {
                case 0: goto L_0x04bd;
                case 1: goto L_0x04ba;
                case 2: goto L_0x04b8;
                case 3: goto L_0x04b6;
                case 4: goto L_0x04b4;
                case 5: goto L_0x04b1;
                case 6: goto L_0x04a7;
                case 7: goto L_0x04af;
                case 8: goto L_0x04a7;
                case 9: goto L_0x04ac;
                case 10: goto L_0x04a9;
                default: goto L_0x04a7;
            }
        L_0x04a7:
            r5 = 1
            goto L_0x04be
        L_0x04a9:
            r5 = r19
            goto L_0x04be
        L_0x04ac:
            r5 = r17
            goto L_0x04be
        L_0x04af:
            r5 = 3
            goto L_0x04be
        L_0x04b1:
            r5 = r18
            goto L_0x04be
        L_0x04b4:
            r5 = 5
            goto L_0x04be
        L_0x04b6:
            r5 = 4
            goto L_0x04be
        L_0x04b8:
            r5 = 2
            goto L_0x04be
        L_0x04ba:
            r5 = r20
            goto L_0x04be
        L_0x04bd:
            r5 = r9
        L_0x04be:
            int r0 = r6.currentNetworkType
            if (r5 == r0) goto L_0x04dd
            r6.currentNetworkType = r5
            android.media.metrics.PlaybackSession r0 = r6.playbackSession
            android.media.metrics.NetworkEvent$Builder r1 = oOOO0O0O.o00000Oo.C1110Oooo00o.OooO00o()
            android.media.metrics.NetworkEvent$Builder r1 = r1.setNetworkType(r5)
            long r2 = r6.startTimeMs
            long r2 = r11 - r2
            android.media.metrics.NetworkEvent$Builder r1 = r1.setTimeSinceCreatedMillis(r2)
            android.media.metrics.NetworkEvent r1 = r1.build()
            r0.reportNetworkEvent(r1)
        L_0x04dd:
            r0 = r25
            oOOO0O0O.o0OOo0O.OooOo0o r0 = (oOOO0O0O.o0OOo0O.C4159OooOo0o) r0
            int r1 = r0.o00Ooo()
            r2 = 2
            if (r1 == r2) goto L_0x04ea
            r6.isSeeking = r9
        L_0x04ea:
            com.google.android.exoplayer2.ExoPlaybackException r1 = r0.o00ooo()
            if (r1 != 0) goto L_0x04f3
            r6.hasFatalError = r9
            goto L_0x04fc
        L_0x04f3:
            boolean r1 = r7.HISPj7KHQ7(r14)
            if (r1 == 0) goto L_0x04fc
            r1 = 1
            r6.hasFatalError = r1
        L_0x04fc:
            int r1 = r0.o00Ooo()
            boolean r2 = r6.isSeeking
            if (r2 == 0) goto L_0x0506
            r10 = 5
            goto L_0x0553
        L_0x0506:
            boolean r2 = r6.hasFatalError
            if (r2 == 0) goto L_0x050d
            r10 = r16
            goto L_0x0553
        L_0x050d:
            r2 = 4
            if (r1 != r2) goto L_0x0513
            r10 = 11
            goto L_0x0553
        L_0x0513:
            r3 = 2
            if (r1 != r3) goto L_0x0533
            int r1 = r6.currentPlaybackState
            if (r1 == 0) goto L_0x0531
            if (r1 != r3) goto L_0x051d
            goto L_0x0531
        L_0x051d:
            boolean r1 = r0.o00O0O()
            if (r1 != 0) goto L_0x0526
            r10 = r19
            goto L_0x0553
        L_0x0526:
            int r0 = r0.o00o0O()
            if (r0 == 0) goto L_0x052e
            r10 = r14
            goto L_0x0553
        L_0x052e:
            r10 = r18
            goto L_0x0553
        L_0x0531:
            r10 = r3
            goto L_0x0553
        L_0x0533:
            r3 = 3
            if (r1 != r3) goto L_0x0547
            boolean r1 = r0.o00O0O()
            if (r1 != 0) goto L_0x053e
            r10 = r2
            goto L_0x0553
        L_0x053e:
            int r0 = r0.o00o0O()
            if (r0 == 0) goto L_0x0531
            r10 = r20
            goto L_0x0553
        L_0x0547:
            r0 = 1
            if (r1 != r0) goto L_0x0551
            int r0 = r6.currentPlaybackState
            if (r0 == 0) goto L_0x0551
            r10 = 12
            goto L_0x0553
        L_0x0551:
            int r10 = r6.currentPlaybackState
        L_0x0553:
            int r0 = r6.currentPlaybackState
            if (r0 == r10) goto L_0x0576
            r6.currentPlaybackState = r10
            r0 = 1
            r6.reportedEventsForCurrentSession = r0
            android.media.metrics.PlaybackSession r0 = r6.playbackSession
            android.media.metrics.PlaybackStateEvent$Builder r1 = oOOO0O0O.o00O00o.C1946OooO0oo.OooO0OO()
            int r2 = r6.currentPlaybackState
            android.media.metrics.PlaybackStateEvent$Builder r1 = r1.setState(r2)
            long r2 = r6.startTimeMs
            long r11 = r11 - r2
            android.media.metrics.PlaybackStateEvent$Builder r1 = r1.setTimeSinceCreatedMillis(r11)
            android.media.metrics.PlaybackStateEvent r1 = r1.build()
            r0.reportPlaybackStateEvent(r1)
        L_0x0576:
            r0 = 1028(0x404, float:1.44E-42)
            boolean r1 = r7.HISPj7KHQ7(r0)
            if (r1 == 0) goto L_0x0589
            oOOO0O0O.o0OOo0OO.OooO0o r1 = r6.sessionManager
            oOOO0O0O.o0OOo0OO.Wja3o2vx62 r0 = r7.eyd3OXAZgV(r0)
            oOOO0O0O.o0OOo0OO.OooO00o r1 = (oOOO0O0O.o0OOo0OO.OooO00o) r1
            r1.DxDJysLV5r(r0)
        L_0x0589:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0OO.C4220OooO0Oo.cWbN6pumKk(oOOO0O0O.o0OOo0O.o0ooOO0, oOOO0O0O.o0OOo0OO.eyd3OXAZgV):void");
    }

    public final LogSessionId eyd3OXAZgV() {
        return this.playbackSession.getSessionId();
    }
}
