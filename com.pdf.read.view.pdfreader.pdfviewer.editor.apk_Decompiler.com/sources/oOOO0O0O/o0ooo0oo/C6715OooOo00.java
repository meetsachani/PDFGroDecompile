package oOOO0O0O.o0ooO0OO;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.exceptions.UnsupportedPdfException;
import com.itextpdf.text.pdf.PdfBoolean;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import java.io.IOException;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0Oo.C6774BsUTWEAMAI;
import oOOO0O0O.o0ooO0Oo.C6778R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0ooO0OO.OooOo00  reason: case insensitive filesystem */
public final class C6715OooOo00 implements C6712OooOOoo {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C6715OooOo00(int i) {
        this.HISPj7KHQ7 = i;
    }

    /* JADX WARNING: type inference failed for: r3v21, types: [oOOO0O0O.o0ooO0OO.Oooo000, java.lang.Object] */
    public final byte[] HISPj7KHQ7(byte[] bArr, PdfName pdfName, PdfDictionary pdfDictionary, PdfDictionary pdfDictionary2) {
        int i;
        byte b2;
        boolean z;
        int i2;
        boolean z2;
        byte b3;
        int i3;
        byte[] bArr2 = bArr;
        PdfDictionary pdfDictionary3 = pdfDictionary;
        PdfDictionary pdfDictionary4 = pdfDictionary2;
        int i4 = 4;
        switch (this.HISPj7KHQ7) {
            case 0:
                C6731Oooo0OO HISPj7KHQ72 = C6714OooOo0.HISPj7KHQ7(pdfDictionary2);
                boolean z3 = o000000O.OooOO0O;
                int[] iArr = new int[5];
                int i5 = 0;
                int i6 = 0;
                while (i5 < bArr2.length && (i = bArr2[i5] & 255) != 126) {
                    if (!C6735Oooo0oo.OyIbF7L6XB(i, true)) {
                        if (i == 122 && i6 == 0) {
                            HISPj7KHQ72.write(0);
                            HISPj7KHQ72.write(0);
                            HISPj7KHQ72.write(0);
                            HISPj7KHQ72.write(0);
                        } else if (i < 33 || i > 117) {
                            throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("illegal.character.in.ascii85decode", new Object[0]));
                        } else {
                            iArr[i6] = i - 33;
                            i6++;
                            if (i6 == 5) {
                                int i7 = 0;
                                for (int i8 = 0; i8 < 5; i8++) {
                                    i7 = (i7 * 85) + iArr[i8];
                                }
                                HISPj7KHQ72.write((byte) (i7 >> 24));
                                HISPj7KHQ72.write((byte) (i7 >> 16));
                                HISPj7KHQ72.write((byte) (i7 >> 8));
                                HISPj7KHQ72.write((byte) i7);
                                i6 = 0;
                            }
                        }
                    }
                    i5++;
                }
                if (i6 == 2) {
                    HISPj7KHQ72.write((byte) ((((iArr[1] * 614125) + (iArr[0] * 52200625)) + 621435) >> 24));
                } else if (i6 == 3) {
                    int i9 = (iArr[2] * 7225) + (iArr[1] * 614125) + (iArr[0] * 52200625) + 7310;
                    HISPj7KHQ72.write((byte) (i9 >> 24));
                    HISPj7KHQ72.write((byte) (i9 >> 16));
                } else if (i6 == 4) {
                    int i10 = (iArr[3] * 85) + (iArr[2] * 7225) + (iArr[1] * 614125) + (iArr[0] * 52200625) + 85;
                    HISPj7KHQ72.write((byte) (i10 >> 24));
                    HISPj7KHQ72.write((byte) (i10 >> 16));
                    HISPj7KHQ72.write((byte) (i10 >> 8));
                }
                return HISPj7KHQ72.toByteArray();
            case 1:
                C6731Oooo0OO HISPj7KHQ73 = C6714OooOo0.HISPj7KHQ7(pdfDictionary2);
                boolean z4 = o000000O.OooOO0O;
                int i11 = 0;
                int i12 = 0;
                boolean z5 = true;
                while (i11 < bArr2.length && (b2 = bArr2[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 62) {
                    if (!C6735Oooo0oo.OyIbF7L6XB(b2, true)) {
                        int R7N8DF4OVS = C6735Oooo0oo.R7N8DF4OVS(b2);
                        if (R7N8DF4OVS != -1) {
                            if (z5) {
                                i12 = R7N8DF4OVS;
                            } else {
                                HISPj7KHQ73.write((byte) ((i12 << 4) + R7N8DF4OVS));
                            }
                            z5 = !z5;
                        } else {
                            throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("illegal.character.in.asciihexdecode", new Object[0]));
                        }
                    }
                    i11++;
                }
                if (!z5) {
                    HISPj7KHQ73.write((byte) (i12 << 4));
                }
                return HISPj7KHQ73.toByteArray();
            case 2:
                PdfNumber pdfNumber = (PdfNumber) o000000O.OooO0oO(pdfDictionary4.get(PdfName.WIDTH));
                PdfNumber pdfNumber2 = (PdfNumber) o000000O.OooO0oO(pdfDictionary4.get(PdfName.HEIGHT));
                if (pdfNumber == null || pdfNumber2 == null) {
                    throw new UnsupportedPdfException(C6665HISPj7KHQ7.Wja3o2vx62("filter.ccittfaxdecode.is.only.supported.for.images", new Object[0]));
                }
                int intValue = pdfNumber.intValue();
                int intValue2 = pdfNumber2.intValue();
                if (!(pdfDictionary3 instanceof PdfDictionary)) {
                    pdfDictionary3 = null;
                }
                if (pdfDictionary3 != null) {
                    PdfNumber asNumber = pdfDictionary3.getAsNumber(PdfName.K);
                    i2 = asNumber != null ? asNumber.intValue() : 0;
                    PdfBoolean asBoolean = pdfDictionary3.getAsBoolean(PdfName.BLACKIS1);
                    boolean booleanValue = asBoolean != null ? asBoolean.booleanValue() : false;
                    PdfBoolean asBoolean2 = pdfDictionary3.getAsBoolean(PdfName.ENCODEDBYTEALIGN);
                    if (asBoolean2 != null) {
                        z2 = asBoolean2.booleanValue();
                        z = booleanValue;
                    } else {
                        z = booleanValue;
                        z2 = false;
                    }
                } else {
                    z2 = false;
                    i2 = 0;
                    z = false;
                }
                int i13 = ((intValue + 7) / 8) * intValue2;
                byte[] bArr3 = new byte[i13];
                C6778R7N8DF4OVS r7n8df4ovs = new C6778R7N8DF4OVS();
                if (i2 == 0 || i2 > 0) {
                    int i14 = i2 > 0 ? 1 : 0;
                    if (!z2) {
                        i4 = 0;
                    }
                    int i15 = i14 | i4;
                    r7n8df4ovs.HISPj7KHQ7(3, i15);
                    r7n8df4ovs.DxDJysLV5r(bArr3, intValue, intValue2, bArr2);
                    int i16 = r7n8df4ovs.eyd3OXAZgV;
                    if (i16 > 0) {
                        byte[] bArr4 = new byte[i13];
                        r7n8df4ovs.HISPj7KHQ7(2, i15);
                        r7n8df4ovs.DxDJysLV5r(bArr4, intValue, intValue2, bArr2);
                        if (r7n8df4ovs.eyd3OXAZgV < i16) {
                            bArr3 = bArr4;
                        }
                    }
                } else {
                    new C6774BsUTWEAMAI(intValue, intValue2, 1).Wja3o2vx62(bArr3, bArr, intValue2, 0);
                }
                if (!z) {
                    int length = bArr3.length;
                    for (int i17 = 0; i17 < length; i17++) {
                        bArr3[i17] = (byte) (bArr3[i17] ^ AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    }
                }
                return bArr3;
            case 3:
                return bArr2;
            case 4:
                C6731Oooo0OO HISPj7KHQ74 = C6714OooOo0.HISPj7KHQ7(pdfDictionary2);
                byte[] HISPj7KHQ75 = o000000O.HISPj7KHQ7(bArr2, true, HISPj7KHQ74);
                if (HISPj7KHQ75 == null) {
                    HISPj7KHQ75 = o000000O.HISPj7KHQ7(bArr2, false, HISPj7KHQ74);
                }
                return o000000O.SJowARcXwM(pdfDictionary3, HISPj7KHQ75);
            case 5:
                C6731Oooo0OO HISPj7KHQ76 = C6714OooOo0.HISPj7KHQ7(pdfDictionary2);
                boolean z6 = o000000O.OooOO0O;
                ? obj = new Object();
                obj.Wja3o2vx62 = null;
                obj.BsUTWEAMAI = 9;
                obj.cWbN6pumKk = 0;
                obj.SJowARcXwM = 0;
                obj.OyIbF7L6XB = new int[]{511, IronSourceError.ERROR_RV_SHOW_CALLED_WRONG_STATE, 2047, 4095};
                if (bArr2[0] == 0 && bArr2[1] == 1) {
                    throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("lzw.flavour.not.supported", new Object[0]));
                }
                obj.Wja3o2vx62();
                obj.Wja3o2vx62 = bArr2;
                obj.eyd3OXAZgV = HISPj7KHQ76;
                obj.R7N8DF4OVS = 0;
                obj.cWbN6pumKk = 0;
                obj.SJowARcXwM = 0;
                int i18 = 0;
                while (true) {
                    int HISPj7KHQ77 = obj.HISPj7KHQ7();
                    if (HISPj7KHQ77 != 257) {
                        if (HISPj7KHQ77 == 256) {
                            obj.Wja3o2vx62();
                            i18 = obj.HISPj7KHQ7();
                            if (i18 != 257) {
                                try {
                                    obj.eyd3OXAZgV.write(obj.HISPj7KHQ7[i18]);
                                } catch (IOException e) {
                                    throw new ExceptionConverter(e);
                                }
                            }
                        } else {
                            if (HISPj7KHQ77 < obj.DxDJysLV5r) {
                                byte[] bArr5 = obj.HISPj7KHQ7[HISPj7KHQ77];
                                try {
                                    obj.eyd3OXAZgV.write(bArr5);
                                    byte[] bArr6 = obj.HISPj7KHQ7[i18];
                                    byte b4 = bArr5[0];
                                    int length2 = bArr6.length;
                                    byte[] bArr7 = new byte[(length2 + 1)];
                                    System.arraycopy(bArr6, 0, bArr7, 0, length2);
                                    bArr7[length2] = b4;
                                    byte[][] bArr8 = obj.HISPj7KHQ7;
                                    int i19 = obj.DxDJysLV5r;
                                    int i20 = i19 + 1;
                                    obj.DxDJysLV5r = i20;
                                    bArr8[i19] = bArr7;
                                    if (i20 == 511) {
                                        obj.BsUTWEAMAI = 10;
                                    } else if (i20 == 1023) {
                                        obj.BsUTWEAMAI = 11;
                                    } else if (i20 == 2047) {
                                        obj.BsUTWEAMAI = 12;
                                    }
                                } catch (IOException e2) {
                                    throw new ExceptionConverter(e2);
                                }
                            } else {
                                byte[] bArr9 = obj.HISPj7KHQ7[i18];
                                byte b5 = bArr9[0];
                                int length3 = bArr9.length;
                                byte[] bArr10 = new byte[(length3 + 1)];
                                System.arraycopy(bArr9, 0, bArr10, 0, length3);
                                bArr10[length3] = b5;
                                try {
                                    obj.eyd3OXAZgV.write(bArr10);
                                    byte[][] bArr11 = obj.HISPj7KHQ7;
                                    int i21 = obj.DxDJysLV5r;
                                    int i22 = i21 + 1;
                                    obj.DxDJysLV5r = i22;
                                    bArr11[i21] = bArr10;
                                    if (i22 == 511) {
                                        obj.BsUTWEAMAI = 10;
                                    } else if (i22 == 1023) {
                                        obj.BsUTWEAMAI = 11;
                                    } else if (i22 == 2047) {
                                        obj.BsUTWEAMAI = 12;
                                    }
                                } catch (IOException e3) {
                                    throw new ExceptionConverter(e3);
                                }
                            }
                            i18 = HISPj7KHQ77;
                        }
                    }
                }
                return o000000O.SJowARcXwM(pdfDictionary3, HISPj7KHQ76.toByteArray());
            default:
                C6731Oooo0OO HISPj7KHQ78 = C6714OooOo0.HISPj7KHQ7(pdfDictionary2);
                int i23 = 0;
                while (i23 < bArr2.length && (b3 = bArr2[i23]) != Byte.MIN_VALUE) {
                    if (b3 < 0 || b3 > Byte.MAX_VALUE) {
                        int i24 = i23 + 1;
                        for (int i25 = 0; i25 < 1 - b3; i25++) {
                            HISPj7KHQ78.write(bArr2[i24]);
                        }
                        i3 = i24;
                    } else {
                        int i26 = b3 + 1;
                        HISPj7KHQ78.write(bArr2, i23, i26);
                        i3 = i26 + i23;
                    }
                    i23 = i3 + 1;
                }
                return HISPj7KHQ78.toByteArray();
        }
    }
}
