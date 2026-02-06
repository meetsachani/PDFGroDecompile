package oOOO0O0O.o0Oo0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o000000O;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo0.C4656OooO0Oo;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;
import oOOO0O0O.o0Oo0Oo0.C4663OooOOo0;
import oOOO0O0O.o0Oo0Oo0.C4666OooOo0O;
import oOOO0O0O.o0Oo0Oo0.C4667OooOo0o;
import oOOO0O0O.o0Oo0Oo0.C4668OooOoO;
import oOOO0O0O.o0Oo0Oo0.C4671OooOoo;
import oOOO0O0O.o0Oo0Oo0.C4676Oooo00o;
import oOOO0O0O.o0Oo0Oo0.OooO0OO;
import oOOO0O0O.o0Oo0Oo0.OooOo;
import oOOO0O0O.o0oOoo00.OooO;

/* renamed from: oOOO0O0O.o0Oo0.OooooOo  reason: case insensitive filesystem */
public final class C4548OooooOo implements C4513OooOOo0, C4667OooOo0o {
    private static final int INITIAL_SAMPLE_SIZE = 1024;
    private static final String TAG = "SingleSampleMediaPeriod";
    private final OooO0OO dataSourceFactory;
    private final C4658OooO0oO dataSpec;
    private final long durationUs;
    /* access modifiers changed from: private */
    public final C4519OooOoO0 eventDispatcher;
    private final C4666OooOo0O loadErrorHandlingPolicy;
    public final Oooo000 o0000OO;
    public final C4671OooOoo o0000OO0 = new C4671OooOoo(TAG);
    public final boolean o0000OOO;
    public boolean o0000OOo;
    public int o0000Oo;
    public byte[] o0000Oo0;
    private final ArrayList<C4546OooooO0> sampleStreams = new ArrayList<>();
    private final o0OoOo0 tracks;
    @Nullable
    private final C4676Oooo00o transferListener;

    public C4548OooooOo(C4658OooO0oO oooO0oO, OooO0OO oooO0OO, C4676Oooo00o oooo00o, Oooo000 oooo000, long j, C4666OooOo0O oooOo0O, C4519OooOoO0 oooOoO0, boolean z) {
        this.dataSpec = oooO0oO;
        this.dataSourceFactory = oooO0OO;
        this.transferListener = oooo00o;
        this.o0000OO = oooo000;
        this.durationUs = j;
        this.loadErrorHandlingPolicy = oooOo0O;
        this.eventDispatcher = oooOoO0;
        this.o0000OOO = z;
        this.tracks = new o0OoOo0(new C4552Ooooooo("", oooo000));
    }

    public final void DxDJysLV5r(C4511OooOOOo oooOOOo, long j) {
        oooOOOo.Wja3o2vx62(this);
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, oOOO0O0O.o0Oo0.OooOO0] */
    public final OooOo HISPj7KHQ7(C4668OooOoO oooOoO, IOException iOException, int i) {
        OooOo oooOo;
        IOException iOException2 = iOException;
        int i2 = i;
        ((C4547OooooOO) oooOoO).dataSource.getClass();
        ? obj = new Object();
        int i3 = C4650Oooo0o0.HISPj7KHQ7;
        ((C4663OooOOo0) this.loadErrorHandlingPolicy).getClass();
        long min = ((iOException2 instanceof ParserException) || (iOException2 instanceof FileNotFoundException) || (iOException2 instanceof HttpDataSource$CleartextNotPermittedException) || (iOException2 instanceof Loader$UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) ? -9223372036854775807L : (long) Math.min((i2 - 1) * 1000, 5000);
        int i4 = (min > C.TIME_UNSET ? 1 : (min == C.TIME_UNSET ? 0 : -1));
        boolean z = i4 == 0 || i2 >= ((C4663OooOOo0) this.loadErrorHandlingPolicy).HISPj7KHQ7(1);
        if (!this.o0000OOO || !z) {
            oooOo = i4 != 0 ? new OooOo(0, min) : C4671OooOoo.Wja3o2vx62;
        } else {
            C4632OooOOOo.cWbN6pumKk(TAG, "Loading failed, treating as end-of-stream.", iOException2);
            this.o0000OOo = true;
            oooOo = C4671OooOoo.HISPj7KHQ7;
        }
        boolean eyd3OXAZgV = true ^ oooOo.eyd3OXAZgV();
        C4519OooOoO0 oooOoO0 = this.eventDispatcher;
        C2087OooOo0 oooOo0 = r8;
        C2087OooOo0 oooOo02 = new C2087OooOo0(this.o0000OO, oooOoO0.Wja3o2vx62(0), oooOoO0.Wja3o2vx62(this.durationUs), 1, -1);
        oooOoO0.R7N8DF4OVS(obj, oooOo0, iOException2, eyd3OXAZgV);
        if (eyd3OXAZgV) {
            this.loadErrorHandlingPolicy.getClass();
        }
        return oooOo;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, oOOO0O0O.o0Oo0.OooOO0] */
    public final void R7N8DF4OVS(C4668OooOoO oooOoO) {
        C4547OooooOO oooooOO = (C4547OooooOO) oooOoO;
        this.o0000Oo = (int) oooooOO.dataSource.DxDJysLV5r();
        byte[] Wja3o2vx62 = oooooOO.sampleData;
        Wja3o2vx62.getClass();
        this.o0000Oo0 = Wja3o2vx62;
        this.o0000OOo = true;
        oooooOO.dataSource.getClass();
        ? obj = new Object();
        this.loadErrorHandlingPolicy.getClass();
        C4519OooOoO0 oooOoO0 = this.eventDispatcher;
        long j = this.durationUs;
        oooOoO0.BsUTWEAMAI(obj, new C2087OooOo0(this.o0000OO, oooOoO0.Wja3o2vx62(0), oooOoO0.Wja3o2vx62(j), 1, -1));
    }

    /* JADX WARNING: type inference failed for: r13v1, types: [java.lang.Object, oOOO0O0O.o0Oo0.OooOO0] */
    public final void Wja3o2vx62(C4668OooOoO oooOoO, boolean z) {
        ((C4547OooooOO) oooOoO).dataSource.getClass();
        ? obj = new Object();
        this.loadErrorHandlingPolicy.getClass();
        C4519OooOoO0 oooOoO0 = this.eventDispatcher;
        oooOoO0.DxDJysLV5r(obj, new C2087OooOo0((Object) null, oooOoO0.Wja3o2vx62(0), oooOoO0.Wja3o2vx62(this.durationUs), 1, -1));
    }

    public final long cWbN6pumKk(long j, o000000O o000000o) {
        return j;
    }

    public final boolean continueLoading(long j) {
        if (this.o0000OOo) {
            return false;
        }
        C4671OooOoo oooOoo = this.o0000OO0;
        if (oooOoo.SJowARcXwM() || oooOoo.cWbN6pumKk()) {
            return false;
        }
        C4656OooO0Oo createDataSource = this.dataSourceFactory.createDataSource();
        C4676Oooo00o oooo00o = this.transferListener;
        if (oooo00o != null) {
            createDataSource.Wja3o2vx62(oooo00o);
        }
        oooOoo.OooO0O0(new C4547OooooOO(this.dataSpec, createDataSource), this, ((C4663OooOOo0) this.loadErrorHandlingPolicy).HISPj7KHQ7(1));
        C4519OooOoO0 oooOoO0 = this.eventDispatcher;
        OooOO0 oooOO0 = new OooOO0(this.dataSpec);
        long j2 = this.durationUs;
        oooOoO0.cWbN6pumKk(oooOO0, new C2087OooOo0(this.o0000OO, oooOoO0.Wja3o2vx62(0), oooOoO0.Wja3o2vx62(j2), 1, -1));
        return true;
    }

    public final void discardBuffer(long j, boolean z) {
    }

    public final long eyd3OXAZgV(OooO[] oooOArr, boolean[] zArr, C4541OoooOo0[] ooooOo0Arr, boolean[] zArr2, long j) {
        for (int i = 0; i < oooOArr.length; i++) {
            C4541OoooOo0 ooooOo0 = ooooOo0Arr[i];
            if (ooooOo0 != null && (oooOArr[i] == null || !zArr[i])) {
                this.sampleStreams.remove(ooooOo0);
                ooooOo0Arr[i] = null;
            }
            if (ooooOo0Arr[i] == null && oooOArr[i] != null) {
                C4546OooooO0 oooooO0 = new C4546OooooO0(this);
                this.sampleStreams.add(oooooO0);
                ooooOo0Arr[i] = oooooO0;
                zArr2[i] = true;
            }
        }
        return j;
    }

    public final long getBufferedPositionUs() {
        return this.o0000OOo ? Long.MIN_VALUE : 0;
    }

    public final long getNextLoadPositionUs() {
        return (this.o0000OOo || this.o0000OO0.SJowARcXwM()) ? Long.MIN_VALUE : 0;
    }

    public final o0OoOo0 getTrackGroups() {
        return this.tracks;
    }

    public final boolean isLoading() {
        return this.o0000OO0.SJowARcXwM();
    }

    public final void maybeThrowPrepareError() {
    }

    public final long readDiscontinuity() {
        return C.TIME_UNSET;
    }

    public final void reevaluateBuffer(long j) {
    }

    public final long seekToUs(long j) {
        for (int i = 0; i < this.sampleStreams.size(); i++) {
            this.sampleStreams.get(i).Wja3o2vx62();
        }
        return j;
    }
}
