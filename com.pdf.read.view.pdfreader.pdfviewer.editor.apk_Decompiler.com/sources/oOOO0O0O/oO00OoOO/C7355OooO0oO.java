package oOOO0O0O.oO00OoOO;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* renamed from: oOOO0O0O.oO00OoOO.OooO0oO  reason: case insensitive filesystem */
public final class C7355OooO0oO extends FilterOutputStream {
    private final int bitsPerComponent;
    private final int colors;
    private final int columns;
    private byte[] currentRow;
    private int currentRowData = 0;
    private byte[] lastRow;
    private int predictor;
    private final boolean predictorPerRow;
    private boolean predictorRead = false;
    private final int rowLength;

    public C7355OooO0oO(OutputStream outputStream, int i, int i2, int i3, int i4) {
        super(outputStream);
        boolean z = false;
        this.predictor = i;
        this.colors = i2;
        this.bitsPerComponent = i3;
        this.columns = i4;
        int i5 = (((i2 * i3) * i4) + 7) / 8;
        this.rowLength = i5;
        this.predictorPerRow = i >= 10 ? true : z;
        this.currentRow = new byte[i5];
        this.lastRow = new byte[i5];
    }

    /* JADX WARNING: type inference failed for: r5v13, types: [byte] */
    public final void Wja3o2vx62() {
        int i = this.predictor;
        int i2 = this.colors;
        int i3 = this.bitsPerComponent;
        int i4 = this.columns;
        byte[] bArr = this.currentRow;
        byte[] bArr2 = this.lastRow;
        if (i != 1) {
            int i5 = ((i2 * i3) + 7) / 8;
            int length = bArr.length;
            if (i != 2) {
                switch (i) {
                    case 11:
                        for (int i6 = i5; i6 < length; i6++) {
                            bArr[i6] = (byte) (bArr[i6] + bArr[i6 - i5]);
                        }
                        break;
                    case 12:
                        for (int i7 = 0; i7 < length; i7++) {
                            bArr[i7] = (byte) (((bArr[i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (bArr2[i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) & 255);
                        }
                        break;
                    case 13:
                        for (int i8 = 0; i8 < length; i8++) {
                            int i9 = i8 - i5;
                            bArr[i8] = (byte) (((((i9 >= 0 ? bArr[i9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED : 0) + (bArr2[i8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) / 2) + (bArr[i8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) & 255);
                        }
                        break;
                    case 14:
                        for (int i10 = 0; i10 < length; i10++) {
                            byte b2 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                            int i11 = i10 - i5;
                            byte b3 = i11 >= 0 ? bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED : 0;
                            byte b4 = bArr2[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                            byte b5 = i11 >= 0 ? bArr2[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED : 0;
                            int i12 = (b3 + b4) - b5;
                            int abs = Math.abs(i12 - b3);
                            int abs2 = Math.abs(i12 - b4);
                            int abs3 = Math.abs(i12 - b5);
                            if (abs <= abs2 && abs <= abs3) {
                                bArr[i10] = (byte) ((b2 + b3) & 255);
                            } else if (abs2 <= abs3) {
                                bArr[i10] = (byte) ((b2 + b4) & 255);
                            } else {
                                bArr[i10] = (byte) ((b2 + b5) & 255);
                            }
                        }
                        break;
                }
            } else if (i3 == 8) {
                for (int i13 = i5; i13 < length; i13++) {
                    bArr[i13] = (byte) ((bArr[i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (bArr[i13 - i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                }
            } else if (i3 == 16) {
                for (int i14 = i5; i14 < length - 1; i14 += 2) {
                    int i15 = i14 + 1;
                    int i16 = i14 - i5;
                    int i17 = ((bArr[i16] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) + (bArr[i16 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + ((bArr[i14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) + (bArr[i15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    bArr[i14] = (byte) ((i17 >> 8) & 255);
                    bArr[i15] = (byte) (i17 & 255);
                }
            } else if (i3 == 1 && i2 == 1) {
                for (int i18 = 0; i18 < length; i18++) {
                    int i19 = 7;
                    while (i19 >= 0) {
                        byte b6 = bArr[i18];
                        int i20 = (b6 >> i19) & 1;
                        if (i18 != 0 || i19 != 7) {
                            if (((i20 + ((i19 == 7 ? bArr[i18 - 1] : b6 >> (i19 + 1)) & 1)) & 1) == 0) {
                                bArr[i18] = (byte) (b6 & (~(1 << i19)));
                            } else {
                                bArr[i18] = (byte) (b6 | (1 << i19));
                            }
                        }
                        i19--;
                    }
                }
            } else {
                int i21 = i4 * i2;
                for (int i22 = i2; i22 < i21; i22++) {
                    int i23 = i22 * i3;
                    int i24 = i23 / 8;
                    int i25 = (8 - (i23 % 8)) - i3;
                    int i26 = (i22 - i2) * i3;
                    byte b7 = bArr[i24];
                    int i27 = (1 << i3) - 1;
                    bArr[i24] = (byte) ((((((b7 >>> i25) & i27) + ((bArr[i26 / 8] >>> ((8 - (i26 % 8)) - i3)) & i27)) & i27) << i25) | ((~(i27 << i25)) & b7));
                }
            }
        }
        this.out.write(this.currentRow);
        byte[] bArr3 = this.lastRow;
        this.lastRow = this.currentRow;
        this.currentRow = bArr3;
        this.currentRowData = 0;
        this.predictorRead = false;
    }

    public final void flush() {
        int i = this.currentRowData;
        if (i > 0) {
            Arrays.fill(this.currentRow, i, this.rowLength, (byte) 0);
            Wja3o2vx62();
        }
        super.flush();
    }

    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public final void write(byte[] bArr, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            if (!this.predictorPerRow || this.currentRowData != 0 || this.predictorRead) {
                int min = Math.min(this.rowLength - this.currentRowData, i3 - i);
                System.arraycopy(bArr, i, this.currentRow, this.currentRowData, min);
                int i4 = this.currentRowData + min;
                this.currentRowData = i4;
                i += min;
                if (i4 == this.currentRow.length) {
                    Wja3o2vx62();
                }
            } else {
                this.predictor = bArr[i] + 10;
                i++;
                this.predictorRead = true;
            }
        }
    }

    public final void write(int i) {
        throw new UnsupportedOperationException("Not supported");
    }
}
