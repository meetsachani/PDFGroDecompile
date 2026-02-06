package oOOO0O0O.o00O0OO0;

import androidx.media3.common.ParserException;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00OO.BsUTWEAMAI;
import oOOO0O0O.o00O00OO.OooOOO0;
import oOOO0O0O.o00O00OO.OyIbF7L6XB;
import oOOO0O0O.o00O00OO.R7N8DF4OVS;
import oOOO0O0O.o00O00o0.C1986Oooo0oO;
import oOOO0O0O.o00O00o0.o00Ooo;
import oOOO0O0O.o00O0OOo.C2135OooOO0o;
import oOOO0O0O.o00O0Oo0.C2151OooO0OO;
import oOOO0O0O.o00O0Oo0.C2152OooO0Oo;
import oOOO0O0O.o00O0Oo0.C2153OooO0o;
import oOOO0O0O.o00O0Oo0.C2154OooO0o0;
import oOOO0O0O.o00O0Oo0.C2156OooO0oo;
import oOOO0O0O.o00O0Oo0.C2158OooOO0O;

/* renamed from: oOOO0O0O.o00O0OO0.Ooooooo  reason: case insensitive filesystem */
public final class C2124Ooooooo implements C2089OooOo0o, C2154OooO0o0 {
    private static final int INITIAL_SAMPLE_SIZE = 1024;
    private static final String TAG = "SingleSampleMediaPeriod";
    private final BsUTWEAMAI dataSourceFactory;
    private final OyIbF7L6XB dataSpec;
    private final long durationUs;
    /* access modifiers changed from: private */
    public final C2095OooOooO eventDispatcher;
    private final C2152OooO0Oo loadErrorHandlingPolicy;
    public final Wja3o2vx62 o0000OO;
    public final C2158OooOO0O o0000OO0 = new C2158OooOO0O(TAG);
    public final boolean o0000OOO;
    public boolean o0000OOo;
    public int o0000Oo;
    public byte[] o0000Oo0;
    private final ArrayList<C2121Oooooo> sampleStreams = new ArrayList<>();
    private final C2126o00ooo tracks;
    private final OooOOO0 transferListener;

    public C2124Ooooooo(OyIbF7L6XB oyIbF7L6XB, BsUTWEAMAI bsUTWEAMAI, OooOOO0 oooOOO0, Wja3o2vx62 wja3o2vx62, long j, C2152OooO0Oo oooO0Oo, C2095OooOooO oooOooO, boolean z) {
        this.dataSpec = oyIbF7L6XB;
        this.dataSourceFactory = bsUTWEAMAI;
        this.transferListener = oooOOO0;
        this.o0000OO = wja3o2vx62;
        this.durationUs = j;
        this.loadErrorHandlingPolicy = oooO0Oo;
        this.eventDispatcher = oooOooO;
        this.o0000OOO = z;
        this.tracks = new C2126o00ooo(new o000oOoO("", wja3o2vx62));
    }

    public final long BsUTWEAMAI(C2135OooOO0o[] oooOO0oArr, boolean[] zArr, C2117Ooooo0o[] ooooo0oArr, boolean[] zArr2, long j) {
        for (int i = 0; i < oooOO0oArr.length; i++) {
            C2117Ooooo0o ooooo0o = ooooo0oArr[i];
            if (ooooo0o != null && (oooOO0oArr[i] == null || !zArr[i])) {
                this.sampleStreams.remove(ooooo0o);
                ooooo0oArr[i] = null;
            }
            if (ooooo0oArr[i] == null && oooOO0oArr[i] != null) {
                C2121Oooooo oooooo = new C2121Oooooo(this);
                this.sampleStreams.add(oooooo);
                ooooo0oArr[i] = oooooo;
                zArr2[i] = true;
            }
        }
        return j;
    }

    /* JADX WARNING: type inference failed for: r13v1, types: [oOOO0O0O.o00O0OO0.OooOOOO, java.lang.Object] */
    public final void DxDJysLV5r(C2156OooO0oo oooO0oo, boolean z) {
        ((C2123OoooooO) oooO0oo).dataSource.getClass();
        ? obj = new Object();
        this.loadErrorHandlingPolicy.getClass();
        C2095OooOooO oooOooO = this.eventDispatcher;
        long j = this.durationUs;
        oooOooO.getClass();
        oooOooO.eyd3OXAZgV(obj, new C2087OooOo0((Object) null, C1919OooOo0o.Oooo000(0), C1919OooOo0o.Oooo000(j), 1, -1));
    }

    public final boolean HISPj7KHQ7(C1986Oooo0oO oooo0oO) {
        if (this.o0000OOo) {
            return false;
        }
        C2158OooOO0O oooOO0O = this.o0000OO0;
        if (oooOO0O.SJowARcXwM() || oooOO0O.cWbN6pumKk()) {
            return false;
        }
        R7N8DF4OVS createDataSource = this.dataSourceFactory.createDataSource();
        OooOOO0 oooOOO0 = this.transferListener;
        if (oooOOO0 != null) {
            createDataSource.Wja3o2vx62(oooOOO0);
        }
        oooOO0O.OooO0O0(new C2123OoooooO(this.dataSpec, createDataSource), this, ((C2151OooO0OO) this.loadErrorHandlingPolicy).HISPj7KHQ7(1));
        C2095OooOooO oooOooO = this.eventDispatcher;
        OooOOOO oooOOOO = new OooOOOO(this.dataSpec);
        long j = this.durationUs;
        oooOooO.getClass();
        oooOooO.R7N8DF4OVS(oooOOOO, new C2087OooOo0(this.o0000OO, C1919OooOo0o.Oooo000(0), C1919OooOo0o.Oooo000(j), 1, -1));
        return true;
    }

    public final long R7N8DF4OVS(long j, o00Ooo o00ooo) {
        return j;
    }

    public final void Wja3o2vx62(C2088OooOo0O oooOo0O, long j) {
        oooOo0O.eyd3OXAZgV(this);
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [oOOO0O0O.o00O0OO0.OooOOOO, java.lang.Object] */
    public final void cWbN6pumKk(C2156OooO0oo oooO0oo) {
        C2123OoooooO ooooooO = (C2123OoooooO) oooO0oo;
        this.o0000Oo = (int) ooooooO.dataSource.DxDJysLV5r();
        byte[] Wja3o2vx62 = ooooooO.sampleData;
        Wja3o2vx62.getClass();
        this.o0000Oo0 = Wja3o2vx62;
        this.o0000OOo = true;
        ooooooO.dataSource.getClass();
        ? obj = new Object();
        this.loadErrorHandlingPolicy.getClass();
        C2095OooOooO oooOooO = this.eventDispatcher;
        long j = this.durationUs;
        oooOooO.getClass();
        oooOooO.DxDJysLV5r(obj, new C2087OooOo0(this.o0000OO, C1919OooOo0o.Oooo000(0), C1919OooOo0o.Oooo000(j), 1, -1));
    }

    public final void discardBuffer(long j, boolean z) {
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [oOOO0O0O.o00O0OO0.OooOOOO, java.lang.Object] */
    public final C2153OooO0o eyd3OXAZgV(C2156OooO0oo oooO0oo, IOException iOException, int i) {
        C2153OooO0o oooO0o;
        IOException iOException2 = iOException;
        int i2 = i;
        ((C2123OoooooO) oooO0oo).dataSource.getClass();
        ? obj = new Object();
        int i3 = C1919OooOo0o.HISPj7KHQ7;
        ((C2151OooO0OO) this.loadErrorHandlingPolicy).getClass();
        long min = ((iOException2 instanceof ParserException) || (iOException2 instanceof FileNotFoundException) || (iOException2 instanceof HttpDataSource$CleartextNotPermittedException) || (iOException2 instanceof Loader$UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) ? -9223372036854775807L : (long) Math.min((i2 - 1) * 1000, 5000);
        int i4 = (min > C.TIME_UNSET ? 1 : (min == C.TIME_UNSET ? 0 : -1));
        boolean z = i4 == 0 || i2 >= ((C2151OooO0OO) this.loadErrorHandlingPolicy).HISPj7KHQ7(1);
        if (!this.o0000OOO || !z) {
            oooO0o = i4 != 0 ? new C2153OooO0o(0, min) : C2158OooOO0O.Wja3o2vx62;
        } else {
            OooO.cWbN6pumKk(TAG, "Loading failed, treating as end-of-stream.", iOException2);
            this.o0000OOo = true;
            oooO0o = C2158OooOO0O.HISPj7KHQ7;
        }
        boolean eyd3OXAZgV = true ^ oooO0o.eyd3OXAZgV();
        C2095OooOooO oooOooO = this.eventDispatcher;
        long j = this.durationUs;
        oooOooO.getClass();
        C2087OooOo0 oooOo0 = r8;
        C2087OooOo0 oooOo02 = new C2087OooOo0(this.o0000OO, C1919OooOo0o.Oooo000(0), C1919OooOo0o.Oooo000(j), 1, -1);
        oooOooO.BsUTWEAMAI(obj, oooOo0, iOException2, eyd3OXAZgV);
        if (eyd3OXAZgV) {
            this.loadErrorHandlingPolicy.getClass();
        }
        return oooO0o;
    }

    public final long getBufferedPositionUs() {
        return this.o0000OOo ? Long.MIN_VALUE : 0;
    }

    public final long getNextLoadPositionUs() {
        return (this.o0000OOo || this.o0000OO0.SJowARcXwM()) ? Long.MIN_VALUE : 0;
    }

    public final C2126o00ooo getTrackGroups() {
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
