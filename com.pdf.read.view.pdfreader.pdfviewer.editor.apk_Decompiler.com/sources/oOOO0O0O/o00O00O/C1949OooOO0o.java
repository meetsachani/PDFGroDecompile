package oOOO0O0O.o00O00o;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.HashMap;
import oOOO0O0O.o00O000.C1877OooOo0o;
import oOOO0O0O.o00O000.C1894OoooO;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O000.C1907OooooOO;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o0.OyIbF7L6XB;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;

/* renamed from: oOOO0O0O.o00O00o.OooOO0o  reason: case insensitive filesystem */
public final class C1949OooOO0o implements C1936DxDJysLV5r, C1951OooOOO0 {
    private String activeSessionId;
    private int audioUnderruns;
    private final HashMap<String, Long> bandwidthBytes = new HashMap<>();
    private final HashMap<String, Long> bandwidthTimeMs = new HashMap<>();
    private final Context context;
    private Wja3o2vx62 currentAudioFormat;
    private int currentNetworkType = 0;
    private int currentPlaybackState = 0;
    private Wja3o2vx62 currentTextFormat;
    private Wja3o2vx62 currentVideoFormat;
    private int discontinuityReason;
    private int droppedFrames;
    private boolean hasFatalError;
    private int ioErrorType;
    private boolean isSeeking;
    private PlaybackMetrics.Builder metricsBuilder;
    private C1948OooOO0O pendingAudioFormat;
    private PlaybackException pendingPlayerError;
    private C1948OooOO0O pendingTextFormat;
    private C1948OooOO0O pendingVideoFormat;
    private final C1897OoooO0O period = new C1897OoooO0O();
    private final PlaybackSession playbackSession;
    private int playedFrames;
    private boolean reportedEventsForCurrentSession;
    private final C1950OooOOO sessionManager;
    private final long startTimeMs = SystemClock.elapsedRealtime();
    private final C1894OoooO window = new C1894OoooO();

    public C1949OooOO0o(Context context2, PlaybackSession playbackSession2) {
        this.context = context2.getApplicationContext();
        this.playbackSession = playbackSession2;
        C1945OooO0oO oooO0oO = new C1945OooO0oO();
        this.sessionManager = oooO0oO;
        oooO0oO.OooO00o(this);
    }

    public final void BsUTWEAMAI(C1957Wja3o2vx62 wja3o2vx62, int i, long j) {
        C2091OooOoO0 oooOoO0 = wja3o2vx62.DxDJysLV5r;
        if (oooOoO0 != null) {
            String OyIbF7L6XB = ((C1945OooO0oO) this.sessionManager).OyIbF7L6XB(wja3o2vx62.Wja3o2vx62, oooOoO0);
            Long l = this.bandwidthBytes.get(OyIbF7L6XB);
            Long l2 = this.bandwidthTimeMs.get(OyIbF7L6XB);
            long j2 = 0;
            this.bandwidthBytes.put(OyIbF7L6XB, Long.valueOf((l == null ? 0 : l.longValue()) + j));
            HashMap<String, Long> hashMap = this.bandwidthTimeMs;
            if (l2 != null) {
                j2 = l2.longValue();
            }
            hashMap.put(OyIbF7L6XB, Long.valueOf(j2 + ((long) i)));
        }
    }

    public final void DxDJysLV5r(C1898OoooOO0 ooooOO0, C2091OooOoO0 oooOoO0) {
        int Wja3o2vx62;
        PlaybackMetrics.Builder builder = this.metricsBuilder;
        if (oooOoO0 != null && (Wja3o2vx62 = ooooOO0.Wja3o2vx62(oooOoO0.HISPj7KHQ7)) != -1) {
            int i = 0;
            ooooOO0.cWbN6pumKk(Wja3o2vx62, this.period, false);
            ooooOO0.OooO0o(this.period.eyd3OXAZgV, this.window);
            C1877OooOo0o oooOo0o = this.window.eyd3OXAZgV.Wja3o2vx62;
            int i2 = 2;
            if (oooOo0o != null) {
                int OooOOo0 = C1919OooOo0o.OooOOo0(oooOo0o.HISPj7KHQ7, oooOo0o.Wja3o2vx62);
                i = OooOOo0 != 0 ? OooOOo0 != 1 ? OooOOo0 != 2 ? 1 : 4 : 5 : 3;
            }
            builder.setStreamType(i);
            C1894OoooO ooooO = this.window;
            if (ooooO.OooO0Oo != C.TIME_UNSET && !ooooO.OooO0O0 && !ooooO.OyIbF7L6XB && !ooooO.HISPj7KHQ7()) {
                builder.setMediaDurationMillis(C1919OooOo0o.Oooo000(this.window.OooO0Oo));
            }
            if (!this.window.HISPj7KHQ7()) {
                i2 = 1;
            }
            builder.setPlaybackType(i2);
            this.reportedEventsForCurrentSession = true;
        }
    }

    public final boolean HISPj7KHQ7(C1948OooOO0O oooOO0O) {
        if (oooOO0O != null) {
            if (oooOO0O.Wja3o2vx62.equals(((C1945OooO0oO) this.sessionManager).R7N8DF4OVS())) {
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

    public final void OooO0O0(C1957Wja3o2vx62 wja3o2vx62, String str) {
        C2091OooOoO0 oooOoO0 = wja3o2vx62.DxDJysLV5r;
        if (oooOoO0 == null || !oooOoO0.Wja3o2vx62()) {
            Wja3o2vx62();
            this.activeSessionId = str;
            this.metricsBuilder = C1938OooO.OyIbF7L6XB().setPlayerName("AndroidXMedia3").setPlayerVersion("1.4.1");
            DxDJysLV5r(wja3o2vx62.Wja3o2vx62, oooOoO0);
        }
    }

    public final void OooO0OO(C1957Wja3o2vx62 wja3o2vx62, String str) {
        C2091OooOoO0 oooOoO0 = wja3o2vx62.DxDJysLV5r;
        if ((oooOoO0 == null || !oooOoO0.Wja3o2vx62()) && str.equals(this.activeSessionId)) {
            Wja3o2vx62();
        }
        this.bandwidthTimeMs.remove(str);
        this.bandwidthBytes.remove(str);
    }

    public final void OooO0Oo(OyIbF7L6XB oyIbF7L6XB) {
        this.droppedFrames += oyIbF7L6XB.cWbN6pumKk;
        this.playedFrames += oyIbF7L6XB.BsUTWEAMAI;
    }

    public final void OooO0o(int i, long j, Wja3o2vx62 wja3o2vx62, int i2) {
        int i3;
        TrackChangeEvent.Builder OooO0o = C1946OooO0oo.OooO0Oo(i).setTimeSinceCreatedMillis(j - this.startTimeMs);
        if (wja3o2vx62 != null) {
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
            String str = wja3o2vx62.OooO0Oo;
            if (str != null) {
                OooO0o.setContainerMimeType(str);
            }
            String str2 = wja3o2vx62.OooO0o0;
            if (str2 != null) {
                OooO0o.setSampleMimeType(str2);
            }
            String str3 = wja3o2vx62.OooO00o;
            if (str3 != null) {
                OooO0o.setCodecName(str3);
            }
            int i4 = wja3o2vx62.OyIbF7L6XB;
            if (i4 != -1) {
                OooO0o.setBitrate(i4);
            }
            int i5 = wja3o2vx62.OooOO0O;
            if (i5 != -1) {
                OooO0o.setWidth(i5);
            }
            int i6 = wja3o2vx62.OooOO0o;
            if (i6 != -1) {
                OooO0o.setHeight(i6);
            }
            int i7 = wja3o2vx62.OooOOoo;
            if (i7 != -1) {
                OooO0o.setChannelCount(i7);
            }
            int i8 = wja3o2vx62.OooOo00;
            if (i8 != -1) {
                OooO0o.setAudioSampleRate(i8);
            }
            String str4 = wja3o2vx62.DxDJysLV5r;
            if (str4 != null) {
                int i9 = C1919OooOo0o.HISPj7KHQ7;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                OooO0o.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    OooO0o.setLanguageRegion((String) obj);
                }
            }
            float f = wja3o2vx62.OooOOO0;
            if (f != -1.0f) {
                OooO0o.setVideoFrameRate(f);
            }
        } else {
            OooO0o.setTrackState(0);
        }
        this.reportedEventsForCurrentSession = true;
        this.playbackSession.reportTrackChangeEvent(OooO0o.build());
    }

    public final void OooO0o0(C1907OooooOO oooooOO) {
        C1948OooOO0O oooOO0O = this.pendingVideoFormat;
        if (oooOO0O != null) {
            Wja3o2vx62 wja3o2vx62 = oooOO0O.HISPj7KHQ7;
            if (wja3o2vx62.OooOO0o == -1) {
                OooOO0O oooOO0O2 = new OooOO0O(wja3o2vx62);
                oooOO0O2.o00O0O(oooooOO.HISPj7KHQ7);
                oooOO0O2.Oooo(oooooOO.Wja3o2vx62);
                this.pendingVideoFormat = new C1948OooOO0O(oooOO0O.Wja3o2vx62, new Wja3o2vx62(oooOO0O2));
            }
        }
    }

    public final void OyIbF7L6XB(PlaybackException playbackException) {
        this.pendingPlayerError = playbackException;
    }

    public final void R7N8DF4OVS(C1957Wja3o2vx62 wja3o2vx62, C2087OooOo0 oooOo0) {
        C2091OooOoO0 oooOoO0 = wja3o2vx62.DxDJysLV5r;
        if (oooOoO0 != null) {
            Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) oooOo0.R7N8DF4OVS;
            wja3o2vx622.getClass();
            C1950OooOOO oooOOO = this.sessionManager;
            oooOoO0.getClass();
            C1948OooOO0O oooOO0O = new C1948OooOO0O(((C1945OooO0oO) oooOOO).OyIbF7L6XB(wja3o2vx62.Wja3o2vx62, oooOoO0), wja3o2vx622);
            int i = oooOo0.Wja3o2vx62;
            if (i != 0) {
                if (i == 1) {
                    this.pendingAudioFormat = oooOO0O;
                    return;
                } else if (i != 2) {
                    if (i == 3) {
                        this.pendingTextFormat = oooOO0O;
                        return;
                    }
                    return;
                }
            }
            this.pendingVideoFormat = oooOO0O;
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

    /* JADX WARNING: Removed duplicated region for block: B:222:0x03df  */
    /* JADX WARNING: Removed duplicated region for block: B:223:0x03e1  */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x03fb  */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x03fd  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x0410  */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x043e  */
    /* JADX WARNING: Removed duplicated region for block: B:259:0x0467  */
    /* JADX WARNING: Removed duplicated region for block: B:270:0x0495  */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x0497  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x049a  */
    /* JADX WARNING: Removed duplicated region for block: B:273:0x049d  */
    /* JADX WARNING: Removed duplicated region for block: B:274:0x049f  */
    /* JADX WARNING: Removed duplicated region for block: B:275:0x04a2  */
    /* JADX WARNING: Removed duplicated region for block: B:276:0x04a4  */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x04a6  */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x04a8  */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x04ab  */
    /* JADX WARNING: Removed duplicated region for block: B:282:0x04b0  */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x04d6  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x04de  */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x04e1  */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x04f2  */
    /* JADX WARNING: Removed duplicated region for block: B:295:0x04f5  */
    /* JADX WARNING: Removed duplicated region for block: B:330:0x0549  */
    /* JADX WARNING: Removed duplicated region for block: B:333:0x056f  */
    /* JADX WARNING: Removed duplicated region for block: B:348:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk(oOOO0O0O.o00O000.C1890Oooo0o r25, oOOO0O0O.o00O00o.C1959eyd3OXAZgV r26) {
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
            oOOO0O0O.o00O00o.Wja3o2vx62 r2 = r7.eyd3OXAZgV(r1)
            if (r1 != 0) goto L_0x0028
            oOOO0O0O.o00O00o.OooOOO r1 = r6.sessionManager
            oOOO0O0O.o00O00o.OooO0oO r1 = (oOOO0O0O.o00O00o.C1945OooO0oO) r1
            r1.OooO0o0(r2)
            goto L_0x003b
        L_0x0028:
            if (r1 != r10) goto L_0x0034
            oOOO0O0O.o00O00o.OooOOO r1 = r6.sessionManager
            int r3 = r6.discontinuityReason
            oOOO0O0O.o00O00o.OooO0oO r1 = (oOOO0O0O.o00O00o.C1945OooO0oO) r1
            r1.OooO0Oo(r2, r3)
            goto L_0x003b
        L_0x0034:
            oOOO0O0O.o00O00o.OooOOO r1 = r6.sessionManager
            oOOO0O0O.o00O00o.OooO0oO r1 = (oOOO0O0O.o00O00o.C1945OooO0oO) r1
            r1.OooO0OO(r2)
        L_0x003b:
            int r0 = r0 + r8
            goto L_0x000e
        L_0x003d:
            long r11 = android.os.SystemClock.elapsedRealtime()
            boolean r0 = r7.HISPj7KHQ7(r9)
            if (r0 == 0) goto L_0x0056
            oOOO0O0O.o00O00o.Wja3o2vx62 r0 = r7.eyd3OXAZgV(r9)
            android.media.metrics.PlaybackMetrics$Builder r1 = r6.metricsBuilder
            if (r1 == 0) goto L_0x0056
            oOOO0O0O.o00O000.OoooOO0 r1 = r0.Wja3o2vx62
            oOOO0O0O.o00O0OO0.OooOoO0 r0 = r0.DxDJysLV5r
            r6.DxDJysLV5r(r1, r0)
        L_0x0056:
            r13 = 2
            boolean r0 = r7.HISPj7KHQ7(r13)
            if (r0 == 0) goto L_0x00cd
            android.media.metrics.PlaybackMetrics$Builder r0 = r6.metricsBuilder
            if (r0 == 0) goto L_0x00cd
            r0 = r25
            oOOO0O0O.o00O00o0.OooOoOO r0 = (oOOO0O0O.o00O00o0.C1974OooOoOO) r0
            oOOO0O0O.o00O000.Ooooo00 r0 = r0.OoooOo0()
            com.google.common.collect.ImmutableList r0 = r0.HISPj7KHQ7()
            oOOO0O0O.o0Ooo.oOO00O r0 = r0.iterator()
        L_0x0071:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0093
            java.lang.Object r1 = r0.next()
            oOOO0O0O.o00O000.OoooOoo r1 = (oOOO0O0O.o00O000.C1903OoooOoo) r1
            r2 = r9
        L_0x007e:
            int r3 = r1.HISPj7KHQ7
            if (r2 >= r3) goto L_0x0071
            boolean r3 = r1.DxDJysLV5r(r2)
            if (r3 == 0) goto L_0x0091
            androidx.media3.common.Wja3o2vx62 r3 = r1.HISPj7KHQ7(r2)
            androidx.media3.common.DrmInitData r3 = r3.OooO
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
            int r1 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            android.media.metrics.PlaybackMetrics$Builder r0 = oOOO0O0O.o00O00o.C1946OooO0oo.OooO00o(r0)
            r1 = r9
        L_0x009f:
            int r2 = r3.o0000OO
            if (r1 >= r2) goto L_0x00c9
            androidx.media3.common.DrmInitData$SchemeData r2 = r3.eyd3OXAZgV(r1)
            java.util.UUID r2 = r2.o0000OO0
            java.util.UUID r4 = oOOO0O0O.o00O000.OooO00o.DxDJysLV5r
            boolean r4 = r2.equals(r4)
            if (r4 == 0) goto L_0x00b3
            r1 = 3
            goto L_0x00ca
        L_0x00b3:
            java.util.UUID r4 = oOOO0O0O.o00O000.OooO00o.BsUTWEAMAI
            boolean r4 = r2.equals(r4)
            if (r4 == 0) goto L_0x00bd
            r1 = r13
            goto L_0x00ca
        L_0x00bd:
            java.util.UUID r4 = oOOO0O0O.o00O000.OooO00o.eyd3OXAZgV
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
            androidx.media3.common.PlaybackException r0 = r6.pendingPlayerError
            r14 = 5
            r4 = 4
            if (r0 != 0) goto L_0x00ec
            r21 = r4
            r0 = r8
            r1 = r13
            r15 = 9
            r19 = 6
            r20 = 7
            goto L_0x036e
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
            r15 = 9
        L_0x0106:
            r19 = 6
        L_0x0108:
            r20 = 7
        L_0x010a:
            r21 = 4
            goto L_0x0342
        L_0x010e:
            boolean r3 = r0 instanceof androidx.media3.exoplayer.ExoPlaybackException
            if (r3 == 0) goto L_0x011f
            r3 = r0
            androidx.media3.exoplayer.ExoPlaybackException r3 = (androidx.media3.exoplayer.ExoPlaybackException) r3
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
            r5 = 24
            r10 = 27
            r8 = 23
            if (r15 == 0) goto L_0x0297
            boolean r3 = r1 instanceof androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException
            if (r3 == 0) goto L_0x0144
            androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException r1 = (androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException) r1
            int r1 = r1.responseCode
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r14, r1)
            goto L_0x0102
        L_0x0144:
            boolean r3 = r1 instanceof androidx.media3.datasource.HttpDataSource$InvalidContentTypeException
            if (r3 != 0) goto L_0x014c
            boolean r3 = r1 instanceof androidx.media3.common.ParserException
            if (r3 == 0) goto L_0x0155
        L_0x014c:
            r1 = 4
            r3 = 8
            r4 = 6
            r5 = 7
            r15 = 9
            goto L_0x028a
        L_0x0155:
            boolean r3 = r1 instanceof androidx.media3.datasource.HttpDataSource$HttpDataSourceException
            if (r3 != 0) goto L_0x015d
            boolean r4 = r1 instanceof androidx.media3.datasource.UdpDataSource$UdpDataSourceException
            if (r4 == 0) goto L_0x0161
        L_0x015d:
            r15 = 9
            goto L_0x022e
        L_0x0161:
            int r2 = r0.errorCode
            r3 = 1002(0x3ea, float:1.404E-42)
            r4 = 21
            if (r2 != r3) goto L_0x016f
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r4, r9)
            goto L_0x0102
        L_0x016f:
            boolean r2 = r1 instanceof androidx.media3.exoplayer.drm.DrmSession$DrmSessionException
            if (r2 == 0) goto L_0x01ea
            java.lang.Throwable r1 = r1.getCause()
            r1.getClass()
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r2 < r4) goto L_0x01a4
            boolean r3 = r1 instanceof android.media.MediaDrm.MediaDrmStateException
            if (r3 == 0) goto L_0x01a4
            android.media.MediaDrm$MediaDrmStateException r1 = (android.media.MediaDrm.MediaDrmStateException) r1
            java.lang.String r1 = r1.getDiagnosticInfo()
            int r1 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOO0(r1)
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.OooO(r1)
            switch(r2) {
                case 6002: goto L_0x019d;
                case 6003: goto L_0x019b;
                case 6004: goto L_0x0198;
                case 6005: goto L_0x0195;
                default: goto L_0x0193;
            }
        L_0x0193:
            r5 = r10
            goto L_0x019d
        L_0x0195:
            r5 = r23
            goto L_0x019d
        L_0x0198:
            r5 = r22
            goto L_0x019d
        L_0x019b:
            r5 = 28
        L_0x019d:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r5, r1)
            goto L_0x0102
        L_0x01a4:
            if (r2 < r8) goto L_0x01b1
            boolean r2 = r1 instanceof android.media.MediaDrmResetException
            if (r2 == 0) goto L_0x01b1
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r10, r9)
            goto L_0x0102
        L_0x01b1:
            boolean r2 = r1 instanceof android.media.NotProvisionedException
            if (r2 == 0) goto L_0x01bc
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r5, r9)
            goto L_0x0102
        L_0x01bc:
            boolean r2 = r1 instanceof android.media.DeniedByServerException
            if (r2 == 0) goto L_0x01c9
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 29
            r2.<init>(r1, r9)
            goto L_0x0102
        L_0x01c9:
            boolean r2 = r1 instanceof androidx.media3.exoplayer.drm.UnsupportedDrmException
            if (r2 == 0) goto L_0x01d4
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r8, r9)
            goto L_0x0102
        L_0x01d4:
            boolean r1 = r1 instanceof androidx.media3.exoplayer.drm.DefaultDrmSessionManager$MissingSchemeDataException
            if (r1 == 0) goto L_0x01e1
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r13 = 28
            r2.<init>(r13, r9)
            goto L_0x0102
        L_0x01e1:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 30
            r2.<init>(r1, r9)
            goto L_0x0102
        L_0x01ea:
            boolean r2 = r1 instanceof androidx.media3.datasource.FileDataSource$FileDataSourceException
            if (r2 == 0) goto L_0x0223
            java.lang.Throwable r2 = r1.getCause()
            boolean r2 = r2 instanceof java.io.FileNotFoundException
            if (r2 == 0) goto L_0x0223
            java.lang.Throwable r1 = r1.getCause()
            r1.getClass()
            java.lang.Throwable r1 = r1.getCause()
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r2 < r4) goto L_0x021a
            boolean r2 = r1 instanceof android.system.ErrnoException
            if (r2 == 0) goto L_0x021a
            android.system.ErrnoException r1 = (android.system.ErrnoException) r1
            int r1 = r1.errno
            int r2 = android.system.OsConstants.EACCES
            if (r1 != r2) goto L_0x021a
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 32
            r2.<init>(r1, r9)
            goto L_0x0102
        L_0x021a:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 31
            r2.<init>(r1, r9)
            goto L_0x0102
        L_0x0223:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r15 = 9
            r2.<init>(r15, r9)
        L_0x022a:
            r4 = 13
            goto L_0x0106
        L_0x022e:
            oOOO0O0O.o00O00O.OooOOO r2 = oOOO0O0O.o00O00O.OooOOO.Wja3o2vx62(r2)
            int r2 = r2.eyd3OXAZgV()
            r4 = 1
            if (r2 != r4) goto L_0x0240
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 3
            r2.<init>(r1, r9)
            goto L_0x022a
        L_0x0240:
            java.lang.Throwable r2 = r1.getCause()
            boolean r4 = r2 instanceof java.net.UnknownHostException
            if (r4 == 0) goto L_0x0254
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r4 = 6
            r2.<init>(r4, r9)
            r19 = r4
            r4 = 13
            goto L_0x0108
        L_0x0254:
            r4 = 6
            boolean r2 = r2 instanceof java.net.SocketTimeoutException
            if (r2 == 0) goto L_0x0267
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r5 = 7
            r2.<init>(r5, r9)
            r19 = r4
            r20 = r5
            r4 = 13
            goto L_0x010a
        L_0x0267:
            r5 = 7
            if (r3 == 0) goto L_0x0281
            androidx.media3.datasource.HttpDataSource$HttpDataSourceException r1 = (androidx.media3.datasource.HttpDataSource$HttpDataSourceException) r1
            int r1 = r1.type
            r2 = 1
            if (r1 != r2) goto L_0x0281
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 4
            r2.<init>(r1, r9)
        L_0x0277:
            r21 = r1
            r19 = r4
            r20 = r5
        L_0x027d:
            r4 = 13
            goto L_0x0342
        L_0x0281:
            r1 = 4
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r3 = 8
            r2.<init>(r3, r9)
            goto L_0x0277
        L_0x028a:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            if (r13 == 0) goto L_0x0291
            r8 = 10
            goto L_0x0293
        L_0x0291:
            r8 = 11
        L_0x0293:
            r2.<init>(r8, r9)
            goto L_0x0277
        L_0x0297:
            r2 = 8
            r13 = 28
            r15 = 9
            r19 = 6
            r20 = 7
            r21 = 4
            if (r4 == 0) goto L_0x02b2
            if (r3 == 0) goto L_0x02aa
            r2 = 1
            if (r3 != r2) goto L_0x02b2
        L_0x02aa:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 35
            r2.<init>(r1, r9)
            goto L_0x027d
        L_0x02b2:
            if (r4 == 0) goto L_0x02bf
            r2 = 3
            if (r3 != r2) goto L_0x02bf
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 15
            r2.<init>(r1, r9)
            goto L_0x027d
        L_0x02bf:
            if (r4 == 0) goto L_0x02ca
            r2 = 2
            if (r3 != r2) goto L_0x02ca
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r8, r9)
            goto L_0x027d
        L_0x02ca:
            boolean r2 = r1 instanceof androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException
            if (r2 == 0) goto L_0x02df
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException r1 = (androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException) r1
            java.lang.String r1 = r1.diagnosticInfo
            int r1 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOO0(r1)
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r4 = 13
            r2.<init>(r4, r1)
            goto L_0x0342
        L_0x02df:
            r4 = 13
            boolean r2 = r1 instanceof androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException
            r3 = 14
            if (r2 == 0) goto L_0x02f1
            androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException r1 = (androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException) r1
            int r1 = r1.errorCode
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r3, r1)
            goto L_0x0342
        L_0x02f1:
            boolean r2 = r1 instanceof java.lang.OutOfMemoryError
            if (r2 == 0) goto L_0x02fb
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r3, r9)
            goto L_0x0342
        L_0x02fb:
            boolean r2 = r1 instanceof androidx.media3.exoplayer.audio.AudioSink$InitializationException
            if (r2 == 0) goto L_0x030b
            androidx.media3.exoplayer.audio.AudioSink$InitializationException r1 = (androidx.media3.exoplayer.audio.AudioSink$InitializationException) r1
            int r1 = r1.audioTrackState
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r3 = 17
            r2.<init>(r3, r1)
            goto L_0x0342
        L_0x030b:
            boolean r2 = r1 instanceof androidx.media3.exoplayer.audio.AudioSink$WriteException
            if (r2 == 0) goto L_0x031b
            androidx.media3.exoplayer.audio.AudioSink$WriteException r1 = (androidx.media3.exoplayer.audio.AudioSink$WriteException) r1
            int r1 = r1.errorCode
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r3 = 18
            r2.<init>(r3, r1)
            goto L_0x0342
        L_0x031b:
            boolean r2 = r1 instanceof android.media.MediaCodec.CryptoException
            if (r2 == 0) goto L_0x033b
            android.media.MediaCodec$CryptoException r1 = (android.media.MediaCodec.CryptoException) r1
            int r1 = r1.getErrorCode()
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.OooO(r1)
            switch(r2) {
                case 6002: goto L_0x0334;
                case 6003: goto L_0x0335;
                case 6004: goto L_0x0331;
                case 6005: goto L_0x032e;
                default: goto L_0x032c;
            }
        L_0x032c:
            r13 = r10
            goto L_0x0335
        L_0x032e:
            r13 = r23
            goto L_0x0335
        L_0x0331:
            r13 = r22
            goto L_0x0335
        L_0x0334:
            r13 = r5
        L_0x0335:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r2.<init>(r13, r1)
            goto L_0x0342
        L_0x033b:
            oOOO0O0O.o00O00o.OooOO0 r2 = new oOOO0O0O.o00O00o.OooOO0
            r1 = 22
            r2.<init>(r1, r9)
        L_0x0342:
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
        L_0x036e:
            boolean r2 = r7.HISPj7KHQ7(r1)
            if (r2 == 0) goto L_0x0390
            r2 = r25
            oOOO0O0O.o00O00o0.OooOoOO r2 = (oOOO0O0O.o00O00o0.C1974OooOoOO) r2
            oOOO0O0O.o00O000.Ooooo00 r2 = r2.OoooOo0()
            boolean r3 = r2.Wja3o2vx62(r1)
            boolean r8 = r2.Wja3o2vx62(r0)
            r5 = 3
            boolean r10 = r2.Wja3o2vx62(r5)
            if (r3 != 0) goto L_0x039a
            if (r8 != 0) goto L_0x039a
            if (r10 == 0) goto L_0x0390
            goto L_0x039a
        L_0x0390:
            r15 = r21
            r14 = 10
            r17 = 13
            r18 = 8
            goto L_0x0408
        L_0x039a:
            if (r3 != 0) goto L_0x03c7
            androidx.media3.common.Wja3o2vx62 r0 = r6.currentVideoFormat
            r13 = 0
            boolean r0 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7(r0, r13)
            if (r0 == 0) goto L_0x03a8
            r15 = r21
            goto L_0x03ca
        L_0x03a8:
            androidx.media3.common.Wja3o2vx62 r0 = r6.currentVideoFormat
            if (r0 != 0) goto L_0x03af
            r16 = 1
            goto L_0x03b1
        L_0x03af:
            r16 = r9
        L_0x03b1:
            r6.currentVideoFormat = r13
            r1 = 1
            r0 = r24
            r4 = 10
            r18 = 8
            r2 = r11
            r14 = r4
            r15 = r21
            r17 = 13
            r4 = r13
            r5 = r16
            r0.OooO0o(r1, r2, r4, r5)
            goto L_0x03d0
        L_0x03c7:
            r15 = r21
            r13 = 0
        L_0x03ca:
            r14 = 10
            r17 = 13
            r18 = 8
        L_0x03d0:
            if (r8 != 0) goto L_0x03ec
            androidx.media3.common.Wja3o2vx62 r0 = r6.currentAudioFormat
            boolean r0 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7(r0, r13)
            if (r0 == 0) goto L_0x03db
            goto L_0x03ec
        L_0x03db:
            androidx.media3.common.Wja3o2vx62 r0 = r6.currentAudioFormat
            if (r0 != 0) goto L_0x03e1
            r5 = 1
            goto L_0x03e2
        L_0x03e1:
            r5 = r9
        L_0x03e2:
            r6.currentAudioFormat = r13
            r1 = 0
            r0 = r24
            r2 = r11
            r4 = r13
            r0.OooO0o(r1, r2, r4, r5)
        L_0x03ec:
            if (r10 != 0) goto L_0x0408
            androidx.media3.common.Wja3o2vx62 r0 = r6.currentTextFormat
            boolean r0 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7(r0, r13)
            if (r0 == 0) goto L_0x03f7
            goto L_0x0408
        L_0x03f7:
            androidx.media3.common.Wja3o2vx62 r0 = r6.currentTextFormat
            if (r0 != 0) goto L_0x03fd
            r5 = 1
            goto L_0x03fe
        L_0x03fd:
            r5 = r9
        L_0x03fe:
            r6.currentTextFormat = r13
            r1 = 2
            r0 = r24
            r2 = r11
            r4 = r13
            r0.OooO0o(r1, r2, r4, r5)
        L_0x0408:
            oOOO0O0O.o00O00o.OooOO0O r0 = r6.pendingVideoFormat
            boolean r0 = r6.HISPj7KHQ7(r0)
            if (r0 == 0) goto L_0x0436
            oOOO0O0O.o00O00o.OooOO0O r0 = r6.pendingVideoFormat
            androidx.media3.common.Wja3o2vx62 r4 = r0.HISPj7KHQ7
            int r0 = r4.OooOO0o
            r1 = -1
            if (r0 == r1) goto L_0x0436
            androidx.media3.common.Wja3o2vx62 r0 = r6.currentVideoFormat
            boolean r0 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7(r0, r4)
            if (r0 == 0) goto L_0x0423
        L_0x0421:
            r0 = 0
            goto L_0x0434
        L_0x0423:
            androidx.media3.common.Wja3o2vx62 r0 = r6.currentVideoFormat
            if (r0 != 0) goto L_0x0429
            r5 = 1
            goto L_0x042a
        L_0x0429:
            r5 = r9
        L_0x042a:
            r6.currentVideoFormat = r4
            r1 = 1
            r0 = r24
            r2 = r11
            r0.OooO0o(r1, r2, r4, r5)
            goto L_0x0421
        L_0x0434:
            r6.pendingVideoFormat = r0
        L_0x0436:
            oOOO0O0O.o00O00o.OooOO0O r0 = r6.pendingAudioFormat
            boolean r0 = r6.HISPj7KHQ7(r0)
            if (r0 == 0) goto L_0x045f
            oOOO0O0O.o00O00o.OooOO0O r0 = r6.pendingAudioFormat
            androidx.media3.common.Wja3o2vx62 r4 = r0.HISPj7KHQ7
            androidx.media3.common.Wja3o2vx62 r0 = r6.currentAudioFormat
            boolean r0 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7(r0, r4)
            if (r0 == 0) goto L_0x044c
        L_0x044a:
            r0 = 0
            goto L_0x045d
        L_0x044c:
            androidx.media3.common.Wja3o2vx62 r0 = r6.currentAudioFormat
            if (r0 != 0) goto L_0x0452
            r5 = 1
            goto L_0x0453
        L_0x0452:
            r5 = r9
        L_0x0453:
            r6.currentAudioFormat = r4
            r1 = 0
            r0 = r24
            r2 = r11
            r0.OooO0o(r1, r2, r4, r5)
            goto L_0x044a
        L_0x045d:
            r6.pendingAudioFormat = r0
        L_0x045f:
            oOOO0O0O.o00O00o.OooOO0O r0 = r6.pendingTextFormat
            boolean r0 = r6.HISPj7KHQ7(r0)
            if (r0 == 0) goto L_0x0488
            oOOO0O0O.o00O00o.OooOO0O r0 = r6.pendingTextFormat
            androidx.media3.common.Wja3o2vx62 r4 = r0.HISPj7KHQ7
            androidx.media3.common.Wja3o2vx62 r0 = r6.currentTextFormat
            boolean r0 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7(r0, r4)
            if (r0 == 0) goto L_0x0475
        L_0x0473:
            r0 = 0
            goto L_0x0486
        L_0x0475:
            androidx.media3.common.Wja3o2vx62 r0 = r6.currentTextFormat
            if (r0 != 0) goto L_0x047b
            r5 = 1
            goto L_0x047c
        L_0x047b:
            r5 = r9
        L_0x047c:
            r6.currentTextFormat = r4
            r1 = 2
            r0 = r24
            r2 = r11
            r0.OooO0o(r1, r2, r4, r5)
            goto L_0x0473
        L_0x0486:
            r6.pendingTextFormat = r0
        L_0x0488:
            android.content.Context r0 = r6.context
            oOOO0O0O.o00O00O.OooOOO r0 = oOOO0O0O.o00O00O.OooOOO.Wja3o2vx62(r0)
            int r0 = r0.eyd3OXAZgV()
            switch(r0) {
                case 0: goto L_0x04ab;
                case 1: goto L_0x04a8;
                case 2: goto L_0x04a6;
                case 3: goto L_0x04a4;
                case 4: goto L_0x04a2;
                case 5: goto L_0x049f;
                case 6: goto L_0x0495;
                case 7: goto L_0x049d;
                case 8: goto L_0x0495;
                case 9: goto L_0x049a;
                case 10: goto L_0x0497;
                default: goto L_0x0495;
            }
        L_0x0495:
            r5 = 1
            goto L_0x04ac
        L_0x0497:
            r5 = r20
            goto L_0x04ac
        L_0x049a:
            r5 = r18
            goto L_0x04ac
        L_0x049d:
            r5 = 3
            goto L_0x04ac
        L_0x049f:
            r5 = r19
            goto L_0x04ac
        L_0x04a2:
            r5 = 5
            goto L_0x04ac
        L_0x04a4:
            r5 = r15
            goto L_0x04ac
        L_0x04a6:
            r5 = 2
            goto L_0x04ac
        L_0x04a8:
            r5 = 9
            goto L_0x04ac
        L_0x04ab:
            r5 = r9
        L_0x04ac:
            int r0 = r6.currentNetworkType
            if (r5 == r0) goto L_0x04cb
            r6.currentNetworkType = r5
            android.media.metrics.PlaybackSession r0 = r6.playbackSession
            android.media.metrics.NetworkEvent$Builder r1 = oOOO0O0O.o00000Oo.C1110Oooo00o.OooO00o()
            android.media.metrics.NetworkEvent$Builder r1 = r1.setNetworkType(r5)
            long r2 = r6.startTimeMs
            long r2 = r11 - r2
            android.media.metrics.NetworkEvent$Builder r1 = r1.setTimeSinceCreatedMillis(r2)
            android.media.metrics.NetworkEvent r1 = r1.build()
            r0.reportNetworkEvent(r1)
        L_0x04cb:
            r0 = r25
            oOOO0O0O.o00O00o0.OooOoOO r0 = (oOOO0O0O.o00O00o0.C1974OooOoOO) r0
            int r1 = r0.Ooooo00()
            r2 = 2
            if (r1 == r2) goto L_0x04d8
            r6.isSeeking = r9
        L_0x04d8:
            androidx.media3.exoplayer.ExoPlaybackException r1 = r0.OooooO0()
            if (r1 != 0) goto L_0x04e1
            r6.hasFatalError = r9
            goto L_0x04ea
        L_0x04e1:
            boolean r1 = r7.HISPj7KHQ7(r14)
            if (r1 == 0) goto L_0x04ea
            r1 = 1
            r6.hasFatalError = r1
        L_0x04ea:
            int r1 = r0.Ooooo00()
            boolean r2 = r6.isSeeking
            if (r2 == 0) goto L_0x04f5
            r0 = 1
            r10 = 5
            goto L_0x0545
        L_0x04f5:
            boolean r2 = r6.hasFatalError
            if (r2 == 0) goto L_0x04fd
            r10 = r17
        L_0x04fb:
            r0 = 1
            goto L_0x0545
        L_0x04fd:
            if (r1 != r15) goto L_0x0503
            r0 = 1
            r10 = 11
            goto L_0x0545
        L_0x0503:
            r10 = 12
            r2 = 2
            if (r1 != r2) goto L_0x0527
            int r1 = r6.currentPlaybackState
            if (r1 == 0) goto L_0x0525
            if (r1 == r2) goto L_0x0525
            if (r1 != r10) goto L_0x0511
            goto L_0x0525
        L_0x0511:
            boolean r1 = r0.OoooOoo()
            if (r1 != 0) goto L_0x051a
            r10 = r20
            goto L_0x04fb
        L_0x051a:
            int r0 = r0.Ooooo0o()
            if (r0 == 0) goto L_0x0522
            r10 = r14
            goto L_0x04fb
        L_0x0522:
            r10 = r19
            goto L_0x04fb
        L_0x0525:
            r10 = r2
            goto L_0x04fb
        L_0x0527:
            r2 = 3
            if (r1 != r2) goto L_0x053b
            boolean r1 = r0.OoooOoo()
            if (r1 != 0) goto L_0x0532
            r10 = r15
            goto L_0x04fb
        L_0x0532:
            int r0 = r0.Ooooo0o()
            if (r0 == 0) goto L_0x0525
            r10 = 9
            goto L_0x04fb
        L_0x053b:
            r0 = 1
            if (r1 != r0) goto L_0x0543
            int r1 = r6.currentPlaybackState
            if (r1 == 0) goto L_0x0543
            goto L_0x0545
        L_0x0543:
            int r10 = r6.currentPlaybackState
        L_0x0545:
            int r1 = r6.currentPlaybackState
            if (r1 == r10) goto L_0x0567
            r6.currentPlaybackState = r10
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
        L_0x0567:
            r0 = 1028(0x404, float:1.44E-42)
            boolean r1 = r7.HISPj7KHQ7(r0)
            if (r1 == 0) goto L_0x057a
            oOOO0O0O.o00O00o.OooOOO r1 = r6.sessionManager
            oOOO0O0O.o00O00o.Wja3o2vx62 r0 = r7.eyd3OXAZgV(r0)
            oOOO0O0O.o00O00o.OooO0oO r1 = (oOOO0O0O.o00O00o.C1945OooO0oO) r1
            r1.BsUTWEAMAI(r0)
        L_0x057a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o.C1949OooOO0o.cWbN6pumKk(oOOO0O0O.o00O000.Oooo0o, oOOO0O0O.o00O00o.eyd3OXAZgV):void");
    }

    public final LogSessionId eyd3OXAZgV() {
        return this.playbackSession.getSessionId();
    }
}
