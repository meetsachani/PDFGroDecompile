package oOOO0O0O.o000oo0o;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import oOOO0O0O.o000oo.C1756Wja3o2vx62;
import oOOO0O0O.o000oo.C1757eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000oo0o.OooOoO  reason: case insensitive filesystem */
public abstract class C1782OooOoO {
    private static final int EMJI_TAG = 1164798569;
    private static final int EMJI_TAG_DEPRECATED = 1701669481;
    private static final int META_TABLE_NAME = 1835365473;

    /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.o000oo.eyd3OXAZgV, oOOO0O0O.o000oo.Wja3o2vx62] */
    public static C1756Wja3o2vx62 HISPj7KHQ7(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        OooOo oooOo = new OooOo(duplicate);
        oooOo.BsUTWEAMAI(4);
        int DxDJysLV5r = oooOo.DxDJysLV5r();
        if (DxDJysLV5r <= 100) {
            oooOo.BsUTWEAMAI(6);
            int i = 0;
            while (true) {
                if (i >= DxDJysLV5r) {
                    j = -1;
                    break;
                }
                int Wja3o2vx62 = oooOo.Wja3o2vx62();
                oooOo.BsUTWEAMAI(4);
                j = oooOo.eyd3OXAZgV();
                oooOo.BsUTWEAMAI(4);
                if (META_TABLE_NAME == Wja3o2vx62) {
                    break;
                }
                i++;
            }
            if (j != -1) {
                oooOo.BsUTWEAMAI((int) (j - oooOo.HISPj7KHQ7()));
                oooOo.BsUTWEAMAI(12);
                long eyd3OXAZgV = oooOo.eyd3OXAZgV();
                for (int i2 = 0; ((long) i2) < eyd3OXAZgV; i2++) {
                    int Wja3o2vx622 = oooOo.Wja3o2vx62();
                    long eyd3OXAZgV2 = oooOo.eyd3OXAZgV();
                    long eyd3OXAZgV3 = oooOo.eyd3OXAZgV();
                    if (EMJI_TAG == Wja3o2vx622 || EMJI_TAG_DEPRECATED == Wja3o2vx622) {
                        duplicate.position((int) new C1783OooOoO0(eyd3OXAZgV2 + j, eyd3OXAZgV3).HISPj7KHQ7());
                        ? eyd3oxazgv = new C1757eyd3OXAZgV();
                        duplicate.order(ByteOrder.LITTLE_ENDIAN);
                        eyd3oxazgv.Wja3o2vx62(duplicate.position() + duplicate.getInt(duplicate.position()), duplicate);
                        return eyd3oxazgv;
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }
}
