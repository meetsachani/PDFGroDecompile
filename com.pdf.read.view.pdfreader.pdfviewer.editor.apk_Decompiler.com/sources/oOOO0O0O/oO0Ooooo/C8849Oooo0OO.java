package oOOO0O0O.oO0oooOo;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: oOOO0O0O.oO0oooOo.Oooo0OO  reason: case insensitive filesystem */
public final class C8849Oooo0OO extends InputStream {
    private InputStream _currentStream;
    private boolean _first = true;
    private final C8828OooOOo _parser;

    public C8849Oooo0OO(C8828OooOOo oooOOo) {
        this._parser = oooOOo;
    }

    public final C8822OooOO0O Wja3o2vx62() {
        C8877cWbN6pumKk DxDJysLV5r = this._parser.DxDJysLV5r();
        if (DxDJysLV5r == null) {
            return null;
        }
        if (DxDJysLV5r instanceof C8822OooOO0O) {
            return (C8822OooOO0O) DxDJysLV5r;
        }
        throw new IOException("unknown object encountered: " + DxDJysLV5r.getClass());
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int read() {
        /*
            r3 = this;
            java.io.InputStream r0 = r3._currentStream
            r1 = -1
            if (r0 != 0) goto L_0x001a
            boolean r0 = r3._first
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            oOOO0O0O.oO0oooOo.OooOO0O r0 = r3.Wja3o2vx62()
            if (r0 != 0) goto L_0x0011
            return r1
        L_0x0011:
            r2 = 0
            r3._first = r2
        L_0x0014:
            java.io.InputStream r0 = r0.HISPj7KHQ7()
            r3._currentStream = r0
        L_0x001a:
            java.io.InputStream r0 = r3._currentStream
            int r0 = r0.read()
            if (r0 < 0) goto L_0x0023
            return r0
        L_0x0023:
            oOOO0O0O.oO0oooOo.OooOO0O r0 = r3.Wja3o2vx62()
            if (r0 != 0) goto L_0x0014
            r0 = 0
            r3._currentStream = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOo.C8849Oooo0OO.read():int");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x002a A[EDGE_INSN: B:20:0x002a->B:15:0x002a ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0029 A[SYNTHETIC] */
    public final int read(byte[] r6, int r7, int r8) {
        /*
            r5 = this;
            java.io.InputStream r0 = r5._currentStream
            r1 = 0
            r2 = -1
            if (r0 != 0) goto L_0x001a
            boolean r0 = r5._first
            if (r0 != 0) goto L_0x000b
            return r2
        L_0x000b:
            oOOO0O0O.oO0oooOo.OooOO0O r0 = r5.Wja3o2vx62()
            if (r0 != 0) goto L_0x0012
            return r2
        L_0x0012:
            r5._first = r1
        L_0x0014:
            java.io.InputStream r0 = r0.HISPj7KHQ7()
            r5._currentStream = r0
        L_0x001a:
            java.io.InputStream r0 = r5._currentStream
            int r3 = r7 + r1
            int r4 = r8 - r1
            int r0 = r0.read(r6, r3, r4)
            if (r0 < 0) goto L_0x002a
            int r1 = r1 + r0
            if (r1 != r8) goto L_0x001a
            return r1
        L_0x002a:
            oOOO0O0O.oO0oooOo.OooOO0O r0 = r5.Wja3o2vx62()
            if (r0 != 0) goto L_0x0014
            r6 = 0
            r5._currentStream = r6
            r6 = 1
            if (r1 >= r6) goto L_0x0037
            goto L_0x0038
        L_0x0037:
            r2 = r1
        L_0x0038:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOo.C8849Oooo0OO.read(byte[], int, int):int");
    }
}
