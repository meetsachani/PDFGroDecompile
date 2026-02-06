package oOOO0O0O.o00O0;

import android.graphics.Bitmap;
import android.os.Trace;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.exoplayer.image.ImageDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayDeque;
import oOOO0O0O.o00O00Oo.C1928OooO00o;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o0.Oooo0;
import oOOO0O0O.o00O00o0.SJowARcXwM;
import oOOO0O0O.o00O00o0.o00O0O;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooO0O0 extends SJowARcXwM {
    private static final long IMAGE_PRESENTATION_WINDOW_THRESHOLD_US = 30000;
    private static final int REINITIALIZATION_STATE_NONE = 0;
    private static final int REINITIALIZATION_STATE_SIGNAL_END_OF_STREAM_THEN_WAIT = 2;
    private static final int REINITIALIZATION_STATE_WAIT_END_OF_STREAM = 3;
    private static final String TAG = "ImageRenderer";
    private int currentTileIndex;
    private R7N8DF4OVS decoder;
    private final BsUTWEAMAI decoderFactory;
    private int decoderReinitializationState = 0;
    private int firstFrameState = 1;
    private final C1930R7N8DF4OVS flagsOnlyBuffer = new C1930R7N8DF4OVS(0);
    private SJowARcXwM imageOutput = SJowARcXwM.HISPj7KHQ7;
    private C1930R7N8DF4OVS inputBuffer;
    private Wja3o2vx62 inputFormat;
    private boolean inputStreamEnded;
    private long largestQueuedPresentationTimeUs = C.TIME_UNSET;
    private long lastProcessedOutputBufferTimeUs = C.TIME_UNSET;
    private OooO00o nextTileInfo;
    private Bitmap outputBitmap;
    private boolean outputStreamEnded;
    private OyIbF7L6XB outputStreamInfo = OyIbF7L6XB.eyd3OXAZgV;
    private final ArrayDeque<OyIbF7L6XB> pendingOutputStreamChanges = new ArrayDeque<>();
    private boolean readyToOutputTiles;
    private OooO00o tileInfo;

    public OooO0O0(eyd3OXAZgV eyd3oxazgv) {
        super(4);
        this.decoderFactory = eyd3oxazgv;
    }

    public final int BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        return ((eyd3OXAZgV) this.decoderFactory).Wja3o2vx62(wja3o2vx62);
    }

    public final void OooOo(long j, boolean z) {
        this.firstFrameState = Math.min(this.firstFrameState, 1);
        this.outputStreamEnded = false;
        this.inputStreamEnded = false;
        this.outputBitmap = null;
        this.tileInfo = null;
        this.nextTileInfo = null;
        this.readyToOutputTiles = false;
        this.inputBuffer = null;
        R7N8DF4OVS r7n8df4ovs = this.decoder;
        if (r7n8df4ovs != null) {
            ((C1928OooO00o) r7n8df4ovs).flush();
        }
        this.pendingOutputStreamChanges.clear();
    }

    public final void OooOo0O() {
        this.inputFormat = null;
        this.outputStreamInfo = OyIbF7L6XB.eyd3OXAZgV;
        this.pendingOutputStreamChanges.clear();
        OoooO0O();
        this.imageOutput.getClass();
    }

    public final void OooOo0o(boolean z, boolean z2) {
        this.firstFrameState = z2 ? 1 : 0;
    }

    public final void OooOoO0() {
        OoooO0O();
    }

    public final void OooOoOO() {
        OoooO0O();
        this.firstFrameState = Math.min(this.firstFrameState, 1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0023, code lost:
        if (r2 >= r5) goto L_0x0033;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOooO(androidx.media3.common.Wja3o2vx62[] r5, long r6, long r8) {
        /*
            r4 = this;
            oOOO0O0O.o00O0.OyIbF7L6XB r5 = r4.outputStreamInfo
            long r5 = r5.Wja3o2vx62
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L_0x0033
            java.util.ArrayDeque<oOOO0O0O.o00O0.OyIbF7L6XB> r5 = r4.pendingOutputStreamChanges
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x0026
            long r5 = r4.largestQueuedPresentationTimeUs
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r7 == 0) goto L_0x0033
            long r2 = r4.lastProcessedOutputBufferTimeUs
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 == 0) goto L_0x0026
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x0026
            goto L_0x0033
        L_0x0026:
            java.util.ArrayDeque<oOOO0O0O.o00O0.OyIbF7L6XB> r5 = r4.pendingOutputStreamChanges
            oOOO0O0O.o00O0.OyIbF7L6XB r6 = new oOOO0O0O.o00O0.OyIbF7L6XB
            long r0 = r4.largestQueuedPresentationTimeUs
            r6.<init>(r0, r8)
            r5.add(r6)
            goto L_0x003a
        L_0x0033:
            oOOO0O0O.o00O0.OyIbF7L6XB r5 = new oOOO0O0O.o00O0.OyIbF7L6XB
            r5.<init>(r0, r8)
            r4.outputStreamInfo = r5
        L_0x003a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0.OooO0O0.OooOooO(androidx.media3.common.Wja3o2vx62[], long, long):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:78:0x015d, code lost:
        if (r13 == ((r0.OooOoOO * r1.OooOoO) - 1)) goto L_0x015f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Oooo(long r12) {
        /*
            r11 = this;
            android.graphics.Bitmap r0 = r11.outputBitmap
            r1 = 0
            if (r0 == 0) goto L_0x000a
            oOOO0O0O.o00O0.OooO00o r0 = r11.tileInfo
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            int r0 = r11.firstFrameState
            r2 = 2
            if (r0 != 0) goto L_0x0016
            int r0 = r11.OooOOO0()
            if (r0 == r2) goto L_0x0016
            return r1
        L_0x0016:
            android.graphics.Bitmap r0 = r11.outputBitmap
            r3 = 3
            r4 = 1
            if (r0 != 0) goto L_0x0065
            oOOO0O0O.o00O0.R7N8DF4OVS r0 = r11.decoder
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r0)
            oOOO0O0O.o00O0.R7N8DF4OVS r0 = r11.decoder
            oOOO0O0O.o00O0.DxDJysLV5r r0 = (oOOO0O0O.o00O0.DxDJysLV5r) r0
            oOOO0O0O.o00O00Oo.SJowARcXwM r0 = r0.dequeueOutputBuffer()
            oOOO0O0O.o00O0.HISPj7KHQ7 r0 = (oOOO0O0O.o00O0.HISPj7KHQ7) r0
            if (r0 != 0) goto L_0x002e
            return r1
        L_0x002e:
            r5 = 4
            boolean r5 = r0.eyd3OXAZgV(r5)
            if (r5 == 0) goto L_0x0053
            int r12 = r11.decoderReinitializationState
            if (r12 != r3) goto L_0x0045
            r11.OoooO0O()
            androidx.media3.common.Wja3o2vx62 r12 = r11.inputFormat
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r12)
            r11.OoooO0()
            goto L_0x0052
        L_0x0045:
            r0.BsUTWEAMAI()
            java.util.ArrayDeque<oOOO0O0O.o00O0.OyIbF7L6XB> r12 = r11.pendingOutputStreamChanges
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L_0x0052
            r11.outputStreamEnded = r4
        L_0x0052:
            return r1
        L_0x0053:
            android.graphics.Bitmap r5 = r0.o0000OOO
            if (r5 == 0) goto L_0x005d
            r11.outputBitmap = r5
            r0.BsUTWEAMAI()
            goto L_0x0065
        L_0x005d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Non-EOS buffer came back from the decoder without bitmap."
            r12.<init>(r13)
            throw r12
        L_0x0065:
            boolean r0 = r11.readyToOutputTiles
            if (r0 == 0) goto L_0x0168
            android.graphics.Bitmap r0 = r11.outputBitmap
            if (r0 == 0) goto L_0x0168
            oOOO0O0O.o00O0.OooO00o r0 = r11.tileInfo
            if (r0 == 0) goto L_0x0168
            androidx.media3.common.Wja3o2vx62 r0 = r11.inputFormat
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r0)
            androidx.media3.common.Wja3o2vx62 r0 = r11.inputFormat
            int r5 = r0.OooOoO
            int r0 = r0.OooOoOO
            if (r5 != r4) goto L_0x0080
            if (r0 == r4) goto L_0x0087
        L_0x0080:
            r6 = -1
            if (r5 == r6) goto L_0x0087
            if (r0 == r6) goto L_0x0087
            r0 = r4
            goto L_0x0088
        L_0x0087:
            r0 = r1
        L_0x0088:
            oOOO0O0O.o00O0.OooO00o r5 = r11.tileInfo
            boolean r5 = r5.DxDJysLV5r()
            if (r5 != 0) goto L_0x00d1
            oOOO0O0O.o00O0.OooO00o r5 = r11.tileInfo
            if (r0 == 0) goto L_0x00c9
            int r6 = r5.eyd3OXAZgV()
            android.graphics.Bitmap r7 = r11.outputBitmap
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r7)
            android.graphics.Bitmap r7 = r11.outputBitmap
            int r7 = r7.getWidth()
            androidx.media3.common.Wja3o2vx62 r8 = r11.inputFormat
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r8)
            int r8 = r8.OooOoO
            int r7 = r7 / r8
            android.graphics.Bitmap r8 = r11.outputBitmap
            int r8 = r8.getHeight()
            androidx.media3.common.Wja3o2vx62 r9 = r11.inputFormat
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r9)
            int r9 = r9.OooOoOO
            int r8 = r8 / r9
            androidx.media3.common.Wja3o2vx62 r9 = r11.inputFormat
            int r9 = r9.OooOoO
            int r10 = r6 % r9
            int r10 = r10 * r7
            int r6 = r6 / r9
            int r6 = r6 * r8
            android.graphics.Bitmap r9 = r11.outputBitmap
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r9, r10, r6, r7, r8)
            goto L_0x00ce
        L_0x00c9:
            android.graphics.Bitmap r6 = r11.outputBitmap
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r6)
        L_0x00ce:
            r5.BsUTWEAMAI(r6)
        L_0x00d1:
            oOOO0O0O.o00O0.OooO00o r5 = r11.tileInfo
            android.graphics.Bitmap r5 = r5.Wja3o2vx62()
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r5)
            oOOO0O0O.o00O0.OooO00o r5 = r11.tileInfo
            long r5 = r5.HISPj7KHQ7()
            long r5 = r5 - r12
            int r12 = r11.OooOOO0()
            if (r12 != r2) goto L_0x00e9
            r12 = r4
            goto L_0x00ea
        L_0x00e9:
            r12 = r1
        L_0x00ea:
            int r13 = r11.firstFrameState
            if (r13 == 0) goto L_0x00fb
            if (r13 == r4) goto L_0x00fa
            if (r13 != r3) goto L_0x00f4
            r12 = r1
            goto L_0x00fb
        L_0x00f4:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>()
            throw r12
        L_0x00fa:
            r12 = r4
        L_0x00fb:
            if (r12 != 0) goto L_0x0106
            r12 = 30000(0x7530, double:1.4822E-319)
            int r12 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r12 >= 0) goto L_0x0104
            goto L_0x0106
        L_0x0104:
            r12 = r1
            goto L_0x0110
        L_0x0106:
            oOOO0O0O.o00O0.SJowARcXwM r12 = r11.imageOutput
            oOOO0O0O.o00O0.OyIbF7L6XB r13 = r11.outputStreamInfo
            long r5 = r13.Wja3o2vx62
            r12.getClass()
            r12 = r4
        L_0x0110:
            if (r12 != 0) goto L_0x0113
            return r1
        L_0x0113:
            oOOO0O0O.o00O0.OooO00o r12 = r11.tileInfo
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r12)
            long r12 = r12.HISPj7KHQ7()
            r11.lastProcessedOutputBufferTimeUs = r12
        L_0x011e:
            java.util.ArrayDeque<oOOO0O0O.o00O0.OyIbF7L6XB> r1 = r11.pendingOutputStreamChanges
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x013f
            java.util.ArrayDeque<oOOO0O0O.o00O0.OyIbF7L6XB> r1 = r11.pendingOutputStreamChanges
            java.lang.Object r1 = r1.peek()
            oOOO0O0O.o00O0.OyIbF7L6XB r1 = (oOOO0O0O.o00O0.OyIbF7L6XB) r1
            long r1 = r1.HISPj7KHQ7
            int r1 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r1 < 0) goto L_0x013f
            java.util.ArrayDeque<oOOO0O0O.o00O0.OyIbF7L6XB> r1 = r11.pendingOutputStreamChanges
            java.lang.Object r1 = r1.removeFirst()
            oOOO0O0O.o00O0.OyIbF7L6XB r1 = (oOOO0O0O.o00O0.OyIbF7L6XB) r1
            r11.outputStreamInfo = r1
            goto L_0x011e
        L_0x013f:
            r11.firstFrameState = r3
            r12 = 0
            if (r0 == 0) goto L_0x015f
            oOOO0O0O.o00O0.OooO00o r13 = r11.tileInfo
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r13)
            int r13 = r13.eyd3OXAZgV()
            androidx.media3.common.Wja3o2vx62 r0 = r11.inputFormat
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r0)
            androidx.media3.common.Wja3o2vx62 r1 = r11.inputFormat
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r1)
            int r1 = r1.OooOoO
            int r0 = r0.OooOoOO
            int r0 = r0 * r1
            int r0 = r0 - r4
            if (r13 != r0) goto L_0x0161
        L_0x015f:
            r11.outputBitmap = r12
        L_0x0161:
            oOOO0O0O.o00O0.OooO00o r13 = r11.nextTileInfo
            r11.tileInfo = r13
            r11.nextTileInfo = r12
            return r4
        L_0x0168:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0.OooO0O0.Oooo(long):boolean");
    }

    public final void OoooO0() {
        int Wja3o2vx62 = ((eyd3OXAZgV) this.decoderFactory).Wja3o2vx62(this.inputFormat);
        if (Wja3o2vx62 == o00O0O.SJowARcXwM(4, 0, 0, 0) || Wja3o2vx62 == o00O0O.SJowARcXwM(3, 0, 0, 0)) {
            R7N8DF4OVS r7n8df4ovs = this.decoder;
            if (r7n8df4ovs != null) {
                ((C1928OooO00o) r7n8df4ovs).release();
            }
            this.decoder = ((eyd3OXAZgV) this.decoderFactory).HISPj7KHQ7();
            return;
        }
        throw OooO0Oo(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.inputFormat, false, 4005);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:71:0x011d, code lost:
        if (r4 == false) goto L_0x0126;
     */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0136  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OoooO00(long r13) {
        /*
            r12 = this;
            boolean r0 = r12.readyToOutputTiles
            r1 = 0
            if (r0 == 0) goto L_0x000a
            oOOO0O0O.o00O0.OooO00o r0 = r12.tileInfo
            if (r0 == 0) goto L_0x000a
            return r1
        L_0x000a:
            oOOO0O0O.o00O00o0.Oooo0 r0 = r12.OooO()
            oOOO0O0O.o00O0.R7N8DF4OVS r2 = r12.decoder
            if (r2 == 0) goto L_0x0160
            int r3 = r12.decoderReinitializationState
            r4 = 3
            if (r3 == r4) goto L_0x0160
            boolean r3 = r12.inputStreamEnded
            if (r3 == 0) goto L_0x001d
            goto L_0x0160
        L_0x001d:
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r3 = r12.inputBuffer
            if (r3 != 0) goto L_0x002e
            oOOO0O0O.o00O00Oo.OooO00o r2 = (oOOO0O0O.o00O00Oo.C1928OooO00o) r2
            java.lang.Object r2 = r2.dequeueInputBuffer()
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r2 = (oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS) r2
            r12.inputBuffer = r2
            if (r2 != 0) goto L_0x002e
            return r1
        L_0x002e:
            int r2 = r12.decoderReinitializationState
            r3 = 2
            r5 = 0
            r6 = 4
            if (r2 != r3) goto L_0x0050
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r13 = r12.inputBuffer
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r13)
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r13 = r12.inputBuffer
            r13.DxDJysLV5r(r6)
            oOOO0O0O.o00O0.R7N8DF4OVS r13 = r12.decoder
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r13)
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r14 = r12.inputBuffer
            oOOO0O0O.o00O00Oo.OooO00o r13 = (oOOO0O0O.o00O00Oo.C1928OooO00o) r13
            r13.Wja3o2vx62(r14)
            r12.inputBuffer = r5
            r12.decoderReinitializationState = r4
            return r1
        L_0x0050:
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r2 = r12.inputBuffer
            int r2 = r12.OooOooo(r0, r2, r1)
            r4 = -5
            r7 = 1
            if (r2 == r4) goto L_0x0156
            r0 = -4
            if (r2 == r0) goto L_0x0067
            r13 = -3
            if (r2 != r13) goto L_0x0061
            return r1
        L_0x0061:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>()
            throw r13
        L_0x0067:
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r0 = r12.inputBuffer
            r0.cWbN6pumKk()
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r0 = r12.inputBuffer
            java.nio.ByteBuffer r0 = r0.o0000OOO
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r0)
            int r0 = r0.remaining()
            if (r0 > 0) goto L_0x0087
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r0 = r12.inputBuffer
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r0)
            boolean r0 = r0.eyd3OXAZgV(r6)
            if (r0 == 0) goto L_0x0085
            goto L_0x0087
        L_0x0085:
            r0 = r1
            goto L_0x0088
        L_0x0087:
            r0 = r7
        L_0x0088:
            if (r0 == 0) goto L_0x009b
            oOOO0O0O.o00O0.R7N8DF4OVS r2 = r12.decoder
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r2)
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r3 = r12.inputBuffer
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r3)
            oOOO0O0O.o00O00Oo.OooO00o r2 = (oOOO0O0O.o00O00Oo.C1928OooO00o) r2
            r2.Wja3o2vx62(r3)
            r12.currentTileIndex = r1
        L_0x009b:
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r2 = r12.inputBuffer
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r2)
            boolean r3 = r2.eyd3OXAZgV(r6)
            if (r3 == 0) goto L_0x00aa
            r12.readyToOutputTiles = r7
            goto L_0x0126
        L_0x00aa:
            oOOO0O0O.o00O0.OooO00o r3 = new oOOO0O0O.o00O0.OooO00o
            int r4 = r12.currentTileIndex
            long r8 = r2.o0000Oo0
            r3.<init>(r4, r8)
            r12.nextTileInfo = r3
            int r4 = r4 + r7
            r12.currentTileIndex = r4
            boolean r2 = r12.readyToOutputTiles
            if (r2 != 0) goto L_0x0120
            long r2 = r3.HISPj7KHQ7()
            r8 = 30000(0x7530, double:1.4822E-319)
            long r10 = r2 - r8
            int r4 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r4 > 0) goto L_0x00cf
            long r8 = r8 + r2
            int r4 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r4 > 0) goto L_0x00cf
            r4 = r7
            goto L_0x00d0
        L_0x00cf:
            r4 = r1
        L_0x00d0:
            oOOO0O0O.o00O0.OooO00o r8 = r12.tileInfo
            if (r8 == 0) goto L_0x00e2
            long r8 = r8.HISPj7KHQ7()
            int r8 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r8 > 0) goto L_0x00e2
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 >= 0) goto L_0x00e2
            r13 = r7
            goto L_0x00e3
        L_0x00e2:
            r13 = r1
        L_0x00e3:
            oOOO0O0O.o00O0.OooO00o r14 = r12.nextTileInfo
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r14)
            androidx.media3.common.Wja3o2vx62 r2 = r12.inputFormat
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r2)
            int r2 = r2.OooOoO
            r3 = -1
            if (r2 == r3) goto L_0x010e
            androidx.media3.common.Wja3o2vx62 r2 = r12.inputFormat
            int r2 = r2.OooOoOO
            if (r2 == r3) goto L_0x010e
            int r14 = r14.eyd3OXAZgV()
            androidx.media3.common.Wja3o2vx62 r2 = r12.inputFormat
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r2)
            androidx.media3.common.Wja3o2vx62 r3 = r12.inputFormat
            int r3 = r3.OooOoO
            int r2 = r2.OooOoOO
            int r2 = r2 * r3
            int r2 = r2 - r7
            if (r14 != r2) goto L_0x010c
            goto L_0x010e
        L_0x010c:
            r14 = r1
            goto L_0x010f
        L_0x010e:
            r14 = r7
        L_0x010f:
            if (r4 != 0) goto L_0x0118
            if (r13 != 0) goto L_0x0118
            if (r14 == 0) goto L_0x0116
            goto L_0x0118
        L_0x0116:
            r14 = r1
            goto L_0x0119
        L_0x0118:
            r14 = r7
        L_0x0119:
            r12.readyToOutputTiles = r14
            if (r13 == 0) goto L_0x0120
            if (r4 != 0) goto L_0x0120
            goto L_0x0126
        L_0x0120:
            oOOO0O0O.o00O0.OooO00o r13 = r12.nextTileInfo
            r12.tileInfo = r13
            r12.nextTileInfo = r5
        L_0x0126:
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r13 = r12.inputBuffer
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r13)
            boolean r13 = r13.eyd3OXAZgV(r6)
            if (r13 == 0) goto L_0x0136
            r12.inputStreamEnded = r7
            r12.inputBuffer = r5
            return r1
        L_0x0136:
            long r13 = r12.largestQueuedPresentationTimeUs
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r1 = r12.inputBuffer
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r1)
            long r1 = r1.o0000Oo0
            long r13 = java.lang.Math.max(r13, r1)
            r12.largestQueuedPresentationTimeUs = r13
            if (r0 == 0) goto L_0x014a
            r12.inputBuffer = r5
            goto L_0x0152
        L_0x014a:
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r13 = r12.inputBuffer
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r13)
            r13.Wja3o2vx62()
        L_0x0152:
            boolean r13 = r12.readyToOutputTiles
            r13 = r13 ^ r7
            return r13
        L_0x0156:
            androidx.media3.common.Wja3o2vx62 r13 = r0.Wja3o2vx62
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r13)
            r12.inputFormat = r13
            r12.decoderReinitializationState = r3
            return r7
        L_0x0160:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0.OooO0O0.OoooO00(long):boolean");
    }

    public final void OoooO0O() {
        this.inputBuffer = null;
        this.decoderReinitializationState = 0;
        this.largestQueuedPresentationTimeUs = C.TIME_UNSET;
        R7N8DF4OVS r7n8df4ovs = this.decoder;
        if (r7n8df4ovs != null) {
            ((C1928OooO00o) r7n8df4ovs).release();
            this.decoder = null;
        }
    }

    public final String getName() {
        return TAG;
    }

    public final void handleMessage(int i, Object obj) {
        if (i == 15) {
            SJowARcXwM sJowARcXwM = obj instanceof SJowARcXwM ? (SJowARcXwM) obj : null;
            if (sJowARcXwM == null) {
                sJowARcXwM = SJowARcXwM.HISPj7KHQ7;
            }
            this.imageOutput = sJowARcXwM;
        }
    }

    public final boolean isEnded() {
        return this.outputStreamEnded;
    }

    public final boolean isReady() {
        int i = this.firstFrameState;
        return i == 3 || (i == 0 && this.readyToOutputTiles);
    }

    public final void render(long j, long j2) {
        if (!this.outputStreamEnded) {
            if (this.inputFormat == null) {
                Oooo0 OooO = OooO();
                this.flagsOnlyBuffer.Wja3o2vx62();
                int OooOooo = OooOooo(OooO, this.flagsOnlyBuffer, 2);
                if (OooOooo == -5) {
                    Wja3o2vx62 wja3o2vx62 = OooO.Wja3o2vx62;
                    C8253OooO0Oo.OooOOOO(wja3o2vx62);
                    this.inputFormat = wja3o2vx62;
                    OoooO0();
                } else if (OooOooo == -4) {
                    C8253OooO0Oo.OooOOO0(this.flagsOnlyBuffer.eyd3OXAZgV(4));
                    this.inputStreamEnded = true;
                    this.outputStreamEnded = true;
                    return;
                } else {
                    return;
                }
            }
            try {
                Trace.beginSection("drainAndFeedDecoder");
                while (Oooo(j)) {
                }
                while (OoooO00(j)) {
                }
                Trace.endSection();
            } catch (ImageDecoderException e) {
                throw OooO0Oo(e, (Wja3o2vx62) null, false, 4003);
            }
        }
    }
}
