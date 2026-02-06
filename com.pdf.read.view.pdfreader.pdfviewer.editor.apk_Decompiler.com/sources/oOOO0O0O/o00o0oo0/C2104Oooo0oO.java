package oOOO0O0O.o00O0OO0;

import android.net.Uri;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import oOOO0O0O.o00O00O.BsUTWEAMAI;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00OO.C1924OooOO0o;
import oOOO0O0O.o00O00OO.OyIbF7L6XB;
import oOOO0O0O.o00O00OO.R7N8DF4OVS;
import oOOO0O0O.o00O00OO.SJowARcXwM;
import oOOO0O0O.o00O0Oo0.C2156OooO0oo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;
import oOOO0O0O.o00O0OoO.C2210OoooO00;

/* renamed from: oOOO0O0O.o00O0OO0.Oooo0oO  reason: case insensitive filesystem */
public final class C2104Oooo0oO implements C2156OooO0oo, OooOOO0 {
    public final /* synthetic */ C2109OoooO0O HISPj7KHQ7;
    /* access modifiers changed from: private */
    public final C1924OooOO0o dataSource;
    /* access modifiers changed from: private */
    public OyIbF7L6XB dataSpec = R7N8DF4OVS(0);
    private final C2186OooOOo extractorOutput;
    private C2210OoooO00 icyTrackOutput;
    private volatile boolean loadCanceled;
    private final BsUTWEAMAI loadCondition;
    /* access modifiers changed from: private */
    public final long loadTaskId = OooOOOO.HISPj7KHQ7();
    private boolean pendingExtractorSeek = true;
    private final C2201Oooo00o positionHolder = new Object();
    private final C2101Oooo0OO progressiveMediaExtractor;
    /* access modifiers changed from: private */
    public long seekTimeUs;
    private boolean seenIcyMetadata;
    private final Uri uri;

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o00O0OoO.Oooo00o, java.lang.Object] */
    public C2104Oooo0oO(C2109OoooO0O ooooO0O, Uri uri2, R7N8DF4OVS r7n8df4ovs, C2101Oooo0OO oooo0OO, C2186OooOOo oooOOo, BsUTWEAMAI bsUTWEAMAI) {
        this.HISPj7KHQ7 = ooooO0O;
        this.uri = uri2;
        this.dataSource = new C1924OooOO0o(r7n8df4ovs);
        this.progressiveMediaExtractor = oooo0OO;
        this.extractorOutput = oooOOo;
        this.loadCondition = bsUTWEAMAI;
    }

    public static void BsUTWEAMAI(C2104Oooo0oO oooo0oO, long j, long j2) {
        oooo0oO.positionHolder.HISPj7KHQ7 = j;
        oooo0oO.seekTimeUs = j2;
        oooo0oO.pendingExtractorSeek = true;
        oooo0oO.seenIcyMetadata = false;
    }

    public final OyIbF7L6XB R7N8DF4OVS(long j) {
        SJowARcXwM sJowARcXwM = new SJowARcXwM();
        sJowARcXwM.SJowARcXwM(this.uri);
        sJowARcXwM.cWbN6pumKk(j);
        sJowARcXwM.R7N8DF4OVS(this.HISPj7KHQ7.customCacheKey);
        sJowARcXwM.Wja3o2vx62(6);
        sJowARcXwM.BsUTWEAMAI(C2109OoooO0O.ICY_METADATA_HEADERS);
        return sJowARcXwM.HISPj7KHQ7();
    }

    public final void cWbN6pumKk(C1913OooOOOo oooOOOo) {
        long max = !this.seenIcyMetadata ? this.seekTimeUs : Math.max(this.HISPj7KHQ7.OooOOOO(true), this.seekTimeUs);
        int HISPj7KHQ72 = oooOOOo.HISPj7KHQ7();
        C2210OoooO00 ooooO00 = this.icyTrackOutput;
        ooooO00.getClass();
        ooooO00.eyd3OXAZgV(oooOOOo, HISPj7KHQ72, 0);
        ooooO00.HISPj7KHQ7(max, 1, HISPj7KHQ72, 0, (C2199Oooo) null);
        this.seenIcyMetadata = true;
    }

    public final void cancelLoad() {
        this.loadCanceled = true;
    }

    public final void load() {
        int i = 0;
        while (i == 0 && !this.loadCanceled) {
            try {
                long j = this.positionHolder.HISPj7KHQ7;
                OyIbF7L6XB R7N8DF4OVS = R7N8DF4OVS(j);
                this.dataSpec = R7N8DF4OVS;
                long eyd3OXAZgV = this.dataSource.eyd3OXAZgV(R7N8DF4OVS);
                if (this.loadCanceled) {
                    if (!(i == 1 || ((Wja3o2vx62) this.progressiveMediaExtractor).Wja3o2vx62() == -1)) {
                        this.positionHolder.HISPj7KHQ7 = ((Wja3o2vx62) this.progressiveMediaExtractor).Wja3o2vx62();
                    }
                    C1924OooOO0o oooOO0o = this.dataSource;
                    if (oooOO0o != null) {
                        try {
                            oooOO0o.close();
                            return;
                        } catch (IOException unused) {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    if (eyd3OXAZgV != -1) {
                        eyd3OXAZgV += j;
                        C2109OoooO0O.OooO(this.HISPj7KHQ7);
                    }
                    long j2 = eyd3OXAZgV;
                    this.HISPj7KHQ7.icyHeaders = IcyHeaders.HISPj7KHQ7(this.dataSource.getResponseHeaders());
                    R7N8DF4OVS r7n8df4ovs = this.dataSource;
                    if (!(this.HISPj7KHQ7.icyHeaders == null || this.HISPj7KHQ7.icyHeaders.o0000Oo == -1)) {
                        r7n8df4ovs = new OooOOO(this.dataSource, this.HISPj7KHQ7.icyHeaders.o0000Oo, this);
                        C2109OoooO0O ooooO0O = this.HISPj7KHQ7;
                        ooooO0O.getClass();
                        C2210OoooO00 OooOo = ooooO0O.OooOo(new C2108OoooO00(0, true));
                        this.icyTrackOutput = OooOo;
                        OooOo.Wja3o2vx62(C2109OoooO0O.ICY_FORMAT);
                    }
                    long j3 = j;
                    ((Wja3o2vx62) this.progressiveMediaExtractor).eyd3OXAZgV(r7n8df4ovs, this.uri, this.dataSource.getResponseHeaders(), j, j2, this.extractorOutput);
                    if (this.HISPj7KHQ7.icyHeaders != null) {
                        ((Wja3o2vx62) this.progressiveMediaExtractor).HISPj7KHQ7();
                    }
                    if (this.pendingExtractorSeek) {
                        ((Wja3o2vx62) this.progressiveMediaExtractor).R7N8DF4OVS(j3, this.seekTimeUs);
                        this.pendingExtractorSeek = false;
                    }
                    while (true) {
                        long j4 = j3;
                        while (i == 0 && !this.loadCanceled) {
                            this.loadCondition.HISPj7KHQ7();
                            i = ((Wja3o2vx62) this.progressiveMediaExtractor).DxDJysLV5r(this.positionHolder);
                            j3 = ((Wja3o2vx62) this.progressiveMediaExtractor).Wja3o2vx62();
                            if (j3 > this.HISPj7KHQ7.continueLoadingCheckIntervalBytes + j4) {
                                this.loadCondition.eyd3OXAZgV();
                                this.HISPj7KHQ7.handler.post(this.HISPj7KHQ7.onContinueLoadingRequestedRunnable);
                            }
                        }
                    }
                    if (i == 1) {
                        i = 0;
                    } else if (((Wja3o2vx62) this.progressiveMediaExtractor).Wja3o2vx62() != -1) {
                        this.positionHolder.HISPj7KHQ7 = ((Wja3o2vx62) this.progressiveMediaExtractor).Wja3o2vx62();
                    }
                    C1924OooOO0o oooOO0o2 = this.dataSource;
                    if (oooOO0o2 != null) {
                        try {
                            oooOO0o2.close();
                        } catch (IOException unused2) {
                        }
                    }
                }
            } catch (InterruptedException unused3) {
                throw new InterruptedIOException();
            } catch (Throwable th) {
                if (!(i == 1 || ((Wja3o2vx62) this.progressiveMediaExtractor).Wja3o2vx62() == -1)) {
                    this.positionHolder.HISPj7KHQ7 = ((Wja3o2vx62) this.progressiveMediaExtractor).Wja3o2vx62();
                }
                C1924OooOO0o oooOO0o3 = this.dataSource;
                if (oooOO0o3 != null) {
                    try {
                        oooOO0o3.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        }
    }
}
