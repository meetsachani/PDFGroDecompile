package oOOO0O0O.o0O00O0;

import android.util.Log;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class BsUTWEAMAI {
    private static final int DESCRIPTOR_MASK_INTERLACE_FLAG = 64;
    private static final int DESCRIPTOR_MASK_LCT_FLAG = 128;
    private static final int DESCRIPTOR_MASK_LCT_SIZE = 7;
    private static final int EXTENSION_INTRODUCER = 33;
    private static final int GCE_DISPOSAL_METHOD_SHIFT = 2;
    private static final int GCE_MASK_DISPOSAL_METHOD = 28;
    private static final int GCE_MASK_TRANSPARENT_COLOR_FLAG = 1;
    private static final int IMAGE_SEPARATOR = 44;
    private static final int LABEL_APPLICATION_EXTENSION = 255;
    private static final int LABEL_COMMENT_EXTENSION = 254;
    private static final int LABEL_GRAPHIC_CONTROL_EXTENSION = 249;
    private static final int LABEL_PLAIN_TEXT_EXTENSION = 1;
    private static final int LSD_MASK_GCT_FLAG = 128;
    private static final int LSD_MASK_GCT_SIZE = 7;
    private static final int MASK_INT_LOWEST_BYTE = 255;
    private static final int MAX_BLOCK_SIZE = 256;
    private static final String TAG = "GifHeaderParser";
    private static final int TRAILER = 59;
    private final byte[] block = new byte[256];
    private int blockSize = 0;
    private DxDJysLV5r header;
    private ByteBuffer rawData;

    public final void BsUTWEAMAI() {
        int DxDJysLV5r = DxDJysLV5r();
        this.blockSize = DxDJysLV5r;
        if (DxDJysLV5r > 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                try {
                    int i3 = this.blockSize;
                    if (i < i3) {
                        i2 = i3 - i;
                        this.rawData.get(this.block, i, i2);
                        i += i2;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    if (Log.isLoggable(TAG, 3)) {
                        StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "Error Reading Block n: ", " count: ", " blockSize: ");
                        BsUTWEAMAI.append(this.blockSize);
                        Log.d(TAG, BsUTWEAMAI.toString(), e);
                    }
                    this.header.Wja3o2vx62 = 1;
                    return;
                }
            }
        }
    }

    public final int DxDJysLV5r() {
        try {
            return this.rawData.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        } catch (Exception unused) {
            this.header.Wja3o2vx62 = 1;
            return 0;
        }
    }

    public final void HISPj7KHQ7() {
        this.rawData = null;
        this.header = null;
    }

    public final int[] R7N8DF4OVS(int i) {
        byte[] bArr = new byte[(i * 3)];
        int[] iArr = null;
        try {
            this.rawData.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                byte b2 = bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                int i4 = i3 + 2;
                byte b3 = bArr[i3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                i3 += 3;
                int i5 = i2 + 1;
                iArr[i2] = (b3 << 8) | (b2 << 16) | PublisherCallbacks.NORMAL_FLOW | (bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                i2 = i5;
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Format Error Reading Color Table", e);
            }
            this.header.Wja3o2vx62 = 1;
        }
        return iArr;
    }

    public final void SJowARcXwM() {
        int DxDJysLV5r;
        do {
            DxDJysLV5r = DxDJysLV5r();
            this.rawData.position(Math.min(this.rawData.position() + DxDJysLV5r, this.rawData.limit()));
        } while (DxDJysLV5r > 0);
    }

    public final boolean Wja3o2vx62() {
        return this.header.Wja3o2vx62 != 0;
    }

    public final void cWbN6pumKk(ByteBuffer byteBuffer) {
        this.rawData = null;
        Arrays.fill(this.block, (byte) 0);
        this.header = new DxDJysLV5r();
        this.blockSize = 0;
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.rawData = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.rawData.order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX WARNING: type inference failed for: r6v3, types: [oOOO0O0O.o0O00O0.eyd3OXAZgV, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v34, types: [oOOO0O0O.o0O00O0.eyd3OXAZgV, java.lang.Object] */
    public final DxDJysLV5r eyd3OXAZgV() {
        if (this.rawData == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (Wja3o2vx62()) {
            return this.header;
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append((char) DxDJysLV5r());
            }
            if (!sb.toString().startsWith("GIF")) {
                this.header.Wja3o2vx62 = 1;
            } else {
                this.header.R7N8DF4OVS = this.rawData.getShort();
                this.header.cWbN6pumKk = this.rawData.getShort();
                int DxDJysLV5r = DxDJysLV5r();
                DxDJysLV5r dxDJysLV5r = this.header;
                dxDJysLV5r.SJowARcXwM = (DxDJysLV5r & 128) != 0;
                dxDJysLV5r.OyIbF7L6XB = (int) Math.pow(2.0d, (double) ((DxDJysLV5r & 7) + 1));
                this.header.OooO00o = DxDJysLV5r();
                DxDJysLV5r dxDJysLV5r2 = this.header;
                DxDJysLV5r();
                dxDJysLV5r2.getClass();
                if (this.header.SJowARcXwM && !Wja3o2vx62()) {
                    DxDJysLV5r dxDJysLV5r3 = this.header;
                    dxDJysLV5r3.HISPj7KHQ7 = R7N8DF4OVS(dxDJysLV5r3.OyIbF7L6XB);
                    DxDJysLV5r dxDJysLV5r4 = this.header;
                    dxDJysLV5r4.OooO0O0 = dxDJysLV5r4.HISPj7KHQ7[dxDJysLV5r4.OooO00o];
                }
            }
            if (!Wja3o2vx62()) {
                boolean z = false;
                while (!z && !Wja3o2vx62() && this.header.eyd3OXAZgV <= Integer.MAX_VALUE) {
                    int DxDJysLV5r2 = DxDJysLV5r();
                    if (DxDJysLV5r2 == 33) {
                        int DxDJysLV5r3 = DxDJysLV5r();
                        if (DxDJysLV5r3 == 1) {
                            SJowARcXwM();
                        } else if (DxDJysLV5r3 == LABEL_GRAPHIC_CONTROL_EXTENSION) {
                            this.header.DxDJysLV5r = new Object();
                            DxDJysLV5r();
                            int DxDJysLV5r4 = DxDJysLV5r();
                            eyd3OXAZgV eyd3oxazgv = this.header.DxDJysLV5r;
                            int i2 = (DxDJysLV5r4 & 28) >> 2;
                            eyd3oxazgv.cWbN6pumKk = i2;
                            if (i2 == 0) {
                                eyd3oxazgv.cWbN6pumKk = 1;
                            }
                            eyd3oxazgv.R7N8DF4OVS = (DxDJysLV5r4 & 1) != 0;
                            short s = this.rawData.getShort();
                            if (s < 2) {
                                s = 10;
                            }
                            eyd3OXAZgV eyd3oxazgv2 = this.header.DxDJysLV5r;
                            eyd3oxazgv2.OyIbF7L6XB = s * 10;
                            eyd3oxazgv2.SJowARcXwM = DxDJysLV5r();
                            DxDJysLV5r();
                        } else if (DxDJysLV5r3 == LABEL_COMMENT_EXTENSION) {
                            SJowARcXwM();
                        } else if (DxDJysLV5r3 != 255) {
                            SJowARcXwM();
                        } else {
                            BsUTWEAMAI();
                            StringBuilder sb2 = new StringBuilder();
                            for (int i3 = 0; i3 < 11; i3++) {
                                sb2.append((char) this.block[i3]);
                            }
                            if (sb2.toString().equals("NETSCAPE2.0")) {
                                do {
                                    BsUTWEAMAI();
                                    byte[] bArr = this.block;
                                    if (bArr[0] == 1) {
                                        byte b2 = bArr[1];
                                        byte b3 = bArr[2];
                                        this.header.getClass();
                                    }
                                    if (this.blockSize <= 0) {
                                        break;
                                    }
                                } while (Wja3o2vx62());
                            } else {
                                SJowARcXwM();
                            }
                        }
                    } else if (DxDJysLV5r2 == 44) {
                        DxDJysLV5r dxDJysLV5r5 = this.header;
                        if (dxDJysLV5r5.DxDJysLV5r == null) {
                            dxDJysLV5r5.DxDJysLV5r = new Object();
                        }
                        dxDJysLV5r5.DxDJysLV5r.HISPj7KHQ7 = this.rawData.getShort();
                        this.header.DxDJysLV5r.Wja3o2vx62 = this.rawData.getShort();
                        this.header.DxDJysLV5r.eyd3OXAZgV = this.rawData.getShort();
                        this.header.DxDJysLV5r.DxDJysLV5r = this.rawData.getShort();
                        int DxDJysLV5r5 = DxDJysLV5r();
                        boolean z2 = (DxDJysLV5r5 & 128) != 0;
                        int pow = (int) Math.pow(2.0d, (double) ((DxDJysLV5r5 & 7) + 1));
                        eyd3OXAZgV eyd3oxazgv3 = this.header.DxDJysLV5r;
                        eyd3oxazgv3.BsUTWEAMAI = (DxDJysLV5r5 & 64) != 0;
                        if (z2) {
                            eyd3oxazgv3.OooO0O0 = R7N8DF4OVS(pow);
                        } else {
                            eyd3oxazgv3.OooO0O0 = null;
                        }
                        this.header.DxDJysLV5r.OooO00o = this.rawData.position();
                        DxDJysLV5r();
                        SJowARcXwM();
                        if (!Wja3o2vx62()) {
                            DxDJysLV5r dxDJysLV5r6 = this.header;
                            dxDJysLV5r6.eyd3OXAZgV++;
                            dxDJysLV5r6.BsUTWEAMAI.add(dxDJysLV5r6.DxDJysLV5r);
                        }
                    } else if (DxDJysLV5r2 != 59) {
                        this.header.Wja3o2vx62 = 1;
                    } else {
                        z = true;
                    }
                }
                DxDJysLV5r dxDJysLV5r7 = this.header;
                if (dxDJysLV5r7.eyd3OXAZgV < 0) {
                    dxDJysLV5r7.Wja3o2vx62 = 1;
                }
            }
            return this.header;
        }
    }
}
