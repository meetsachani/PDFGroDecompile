package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;

final class Sniffer {
    private static final int[] COMPATIBLE_BRANDS = {Util.getIntegerCodeForString("isom"), Util.getIntegerCodeForString("iso2"), Util.getIntegerCodeForString("iso3"), Util.getIntegerCodeForString("iso4"), Util.getIntegerCodeForString("iso5"), Util.getIntegerCodeForString("iso6"), Util.getIntegerCodeForString("avc1"), Util.getIntegerCodeForString("hvc1"), Util.getIntegerCodeForString("hev1"), Util.getIntegerCodeForString("mp41"), Util.getIntegerCodeForString("mp42"), Util.getIntegerCodeForString("3g2a"), Util.getIntegerCodeForString("3g2b"), Util.getIntegerCodeForString("3gr6"), Util.getIntegerCodeForString("3gs6"), Util.getIntegerCodeForString("3ge6"), Util.getIntegerCodeForString("3gg6"), Util.getIntegerCodeForString("M4V "), Util.getIntegerCodeForString("M4A "), Util.getIntegerCodeForString("f4v "), Util.getIntegerCodeForString("kddi"), Util.getIntegerCodeForString("M4VP"), Util.getIntegerCodeForString("qt  "), Util.getIntegerCodeForString("MSNV")};
    private static final int SEARCH_LENGTH = 4096;

    private Sniffer() {
    }

    private static boolean isCompatibleBrand(int i) {
        if ((i >>> 8) == Util.getIntegerCodeForString("3gp")) {
            return true;
        }
        for (int i2 : COMPATIBLE_BRANDS) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean sniffFragmented(ExtractorInput extractorInput) throws IOException, InterruptedException {
        return sniffInternal(extractorInput, true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00be, code lost:
        r0 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean sniffInternal(com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput r19, boolean r20) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r0 = r19
            long r1 = r19.getLength()
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r6 = 4096(0x1000, double:2.0237E-320)
            if (r5 == 0) goto L_0x0012
            int r5 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r5 <= 0) goto L_0x0013
        L_0x0012:
            r1 = r6
        L_0x0013:
            int r1 = (int) r1
            com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray r2 = new com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray
            r5 = 64
            r2.<init>((int) r5)
            r5 = 0
            r6 = r5
            r7 = r6
        L_0x001e:
            if (r6 >= r1) goto L_0x0080
            r9 = 8
            r2.reset(r9)
            byte[] r10 = r2.data
            r0.peekFully(r10, r5, r9)
            long r10 = r2.readUnsignedInt()
            int r12 = r2.readInt()
            r13 = 1
            int r13 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r13 != 0) goto L_0x004c
            byte[] r10 = r2.data
            r0.peekFully(r10, r9, r9)
            r10 = 16
            r2.setLimit(r10)
            long r13 = r2.readUnsignedLongToLong()
            r17 = r13
            r13 = r10
            r10 = r17
            goto L_0x0062
        L_0x004c:
            r13 = 0
            int r13 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r13 != 0) goto L_0x0061
            long r13 = r19.getLength()
            int r15 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r15 == 0) goto L_0x0061
            long r10 = r19.getPosition()
            long r13 = r13 - r10
            long r10 = (long) r9
            long r10 = r10 + r13
        L_0x0061:
            r13 = r9
        L_0x0062:
            long r14 = (long) r13
            int r16 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r16 >= 0) goto L_0x0068
            return r5
        L_0x0068:
            int r6 = r6 + r13
            int r13 = com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom.TYPE_moov
            if (r12 != r13) goto L_0x006e
            goto L_0x001e
        L_0x006e:
            int r13 = com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom.TYPE_moof
            if (r12 == r13) goto L_0x0076
            int r13 = com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom.TYPE_mvex
            if (r12 != r13) goto L_0x0078
        L_0x0076:
            r8 = 1
            goto L_0x00be
        L_0x0078:
            long r3 = (long) r6
            long r3 = r3 + r10
            long r3 = r3 - r14
            long r8 = (long) r1
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x0082
        L_0x0080:
            r8 = 1
            goto L_0x00c0
        L_0x0082:
            long r10 = r10 - r14
            int r3 = (int) r10
            int r6 = r6 + r3
            int r4 = com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Atom.TYPE_ftyp
            if (r12 != r4) goto L_0x00b5
            r4 = 8
            if (r3 >= r4) goto L_0x008e
            return r5
        L_0x008e:
            r2.reset(r3)
            byte[] r4 = r2.data
            r0.peekFully(r4, r5, r3)
            int r3 = r3 / 4
            r4 = r5
        L_0x0099:
            if (r4 >= r3) goto L_0x00b2
            r8 = 1
            if (r4 != r8) goto L_0x00a3
            r9 = 4
            r2.skipBytes(r9)
            goto L_0x00af
        L_0x00a3:
            int r9 = r2.readInt()
            boolean r9 = isCompatibleBrand(r9)
            if (r9 == 0) goto L_0x00af
            r7 = r8
            goto L_0x00b2
        L_0x00af:
            int r4 = r4 + 1
            goto L_0x0099
        L_0x00b2:
            if (r7 != 0) goto L_0x00ba
            return r5
        L_0x00b5:
            if (r3 == 0) goto L_0x00ba
            r0.advancePeekPosition(r3)
        L_0x00ba:
            r3 = -1
            goto L_0x001e
        L_0x00be:
            r0 = r8
            goto L_0x00c1
        L_0x00c0:
            r0 = r5
        L_0x00c1:
            if (r7 == 0) goto L_0x00c8
            r1 = r20
            if (r1 != r0) goto L_0x00c8
            r5 = r8
        L_0x00c8:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.Sniffer.sniffInternal(com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput, boolean):boolean");
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput) throws IOException, InterruptedException {
        return sniffInternal(extractorInput, false);
    }
}
