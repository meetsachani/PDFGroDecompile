package oOOO0O0O.o0Oo0;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4329OooOOoo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.R7N8DF4OVS;
import oOOO0O0O.o0Oo0Oo0.C4656OooO0Oo;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;
import oOOO0O0O.o0Oo0Oo0.C4668OooOoO;
import oOOO0O0O.o0Oo0Oo0.C4675Oooo00O;
import oOOO0O0O.o0Oo0Oo0.OooO0o;

/* renamed from: oOOO0O0O.o0Oo0.Oooo0O0  reason: case insensitive filesystem */
public final class C4528Oooo0O0 implements C4668OooOoO, C4509OooO0oo {
    public final /* synthetic */ C4533Oooo0oo HISPj7KHQ7;
    /* access modifiers changed from: private */
    public final C4675Oooo00O dataSource;
    /* access modifiers changed from: private */
    public C4658OooO0oO dataSpec = R7N8DF4OVS(0);
    private final C4319OooO0oo extractorOutput;
    @Nullable
    private C4336OooOoO0 icyTrackOutput;
    private volatile boolean loadCanceled;
    private final R7N8DF4OVS loadCondition;
    /* access modifiers changed from: private */
    public final long loadTaskId = OooOO0.HISPj7KHQ7();
    private boolean pendingExtractorSeek = true;
    private final C4329OooOOoo positionHolder = new Object();
    private final C4527Oooo00o progressiveMediaExtractor;
    /* access modifiers changed from: private */
    public long seekTimeUs;
    private boolean seenIcyMetadata;
    private final Uri uri;

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o0OOo0oO.OooOOoo, java.lang.Object] */
    public C4528Oooo0O0(C4533Oooo0oo oooo0oo, Uri uri2, C4656OooO0Oo oooO0Oo, C4527Oooo00o oooo00o, C4319OooO0oo oooO0oo, R7N8DF4OVS r7n8df4ovs) {
        this.HISPj7KHQ7 = oooo0oo;
        this.uri = uri2;
        this.dataSource = new C4675Oooo00O(oooO0Oo);
        this.progressiveMediaExtractor = oooo00o;
        this.extractorOutput = oooO0oo;
        this.loadCondition = r7n8df4ovs;
    }

    public static void BsUTWEAMAI(C4528Oooo0O0 oooo0O0, long j, long j2) {
        oooo0O0.positionHolder.HISPj7KHQ7 = j;
        oooo0O0.seekTimeUs = j2;
        oooo0O0.pendingExtractorSeek = true;
        oooo0O0.seenIcyMetadata = false;
    }

    public final C4658OooO0oO R7N8DF4OVS(long j) {
        OooO0o oooO0o = new OooO0o();
        oooO0o.SJowARcXwM(this.uri);
        oooO0o.cWbN6pumKk(j);
        oooO0o.R7N8DF4OVS(this.HISPj7KHQ7.customCacheKey);
        oooO0o.Wja3o2vx62(6);
        oooO0o.BsUTWEAMAI(C4533Oooo0oo.ICY_METADATA_HEADERS);
        return oooO0o.HISPj7KHQ7();
    }

    public final void cWbN6pumKk(C4643OooOoo0 oooOoo0) {
        long max = !this.seenIcyMetadata ? this.seekTimeUs : Math.max(this.HISPj7KHQ7.OooOOO0(true), this.seekTimeUs);
        int HISPj7KHQ72 = oooOoo0.HISPj7KHQ7();
        C4336OooOoO0 oooOoO0 = this.icyTrackOutput;
        oooOoO0.getClass();
        oooOoO0.DxDJysLV5r(HISPj7KHQ72, oooOoo0);
        oooOoO0.HISPj7KHQ7(max, 1, HISPj7KHQ72, 0, (C4330OooOo) null);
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
                C4658OooO0oO R7N8DF4OVS = R7N8DF4OVS(j);
                this.dataSpec = R7N8DF4OVS;
                long eyd3OXAZgV = this.dataSource.eyd3OXAZgV(R7N8DF4OVS);
                if (eyd3OXAZgV != -1) {
                    eyd3OXAZgV += j;
                    C4533Oooo0oo.OooO0o(this.HISPj7KHQ7);
                }
                long j2 = eyd3OXAZgV;
                this.HISPj7KHQ7.icyHeaders = IcyHeaders.HISPj7KHQ7(this.dataSource.getResponseHeaders());
                C4656OooO0Oo oooO0Oo = this.dataSource;
                if (!(this.HISPj7KHQ7.icyHeaders == null || this.HISPj7KHQ7.icyHeaders.o0000Oo == -1)) {
                    oooO0Oo = new OooO(this.dataSource, this.HISPj7KHQ7.icyHeaders.o0000Oo, this);
                    C4533Oooo0oo oooo0oo = this.HISPj7KHQ7;
                    oooo0oo.getClass();
                    C4540OoooOOo OooOo0O = oooo0oo.OooOo0O(new C4530Oooo0o(0, true));
                    this.icyTrackOutput = OooOo0O;
                    OooOo0O.Wja3o2vx62(C4533Oooo0oo.ICY_FORMAT);
                }
                long j3 = j;
                ((Wja3o2vx62) this.progressiveMediaExtractor).eyd3OXAZgV(oooO0Oo, this.uri, this.dataSource.getResponseHeaders(), j, j2, this.extractorOutput);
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
                C4675Oooo00O oooo00O = this.dataSource;
                if (oooo00O != null) {
                    try {
                        oooo00O.close();
                    } catch (IOException unused) {
                    }
                }
            } catch (InterruptedException unused2) {
                throw new InterruptedIOException();
            } catch (Throwable th) {
                if (!(i == 1 || ((Wja3o2vx62) this.progressiveMediaExtractor).Wja3o2vx62() == -1)) {
                    this.positionHolder.HISPj7KHQ7 = ((Wja3o2vx62) this.progressiveMediaExtractor).Wja3o2vx62();
                }
                C4675Oooo00O oooo00O2 = this.dataSource;
                if (oooo00O2 != null) {
                    try {
                        oooo00O2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        }
    }
}
