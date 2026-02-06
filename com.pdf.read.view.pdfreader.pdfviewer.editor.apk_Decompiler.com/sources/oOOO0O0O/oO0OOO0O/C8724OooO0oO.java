package oOOO0O0O.oO0ooO0O;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oO00o.C8209OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooO0oO  reason: case insensitive filesystem */
public final class C8724OooO0oO extends C5505OooOOO0 {
    @NotNull
    private final C8716HISPj7KHQ7 lexer;
    @NotNull
    private final C8752eyd3OXAZgV serializersModule;

    public C8724OooO0oO(C8716HISPj7KHQ7 hISPj7KHQ7, C8639Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "lexer");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        this.lexer = hISPj7KHQ7;
        this.serializersModule = wja3o2vx62.DxDJysLV5r();
    }

    public final C8752eyd3OXAZgV HISPj7KHQ7() {
        return this.serializersModule;
    }

    public final long OooO0O0() {
        C8716HISPj7KHQ7 hISPj7KHQ7 = this.lexer;
        String OooO0O0 = hISPj7KHQ7.OooO0O0();
        try {
            C8255OooO0o0.OooOOO0(OooO0O0, "<this>");
            C8209OooOO0 OooOooo = C8258OooOO0.OooOooo(OooO0O0);
            if (OooOooo != null) {
                return OooOooo.HISPj7KHQ7();
            }
            C8337OooOOo0.o00o0O(OooO0O0);
            throw null;
        } catch (IllegalArgumentException unused) {
            C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, OooOOO0.eyd3OXAZgV('\'', "Failed to parse type 'ULong' for input '", OooO0O0), 0, (String) null, 6);
            throw null;
        }
    }

    public final int OooO0Oo(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        throw new IllegalStateException("unsupported".toString());
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x002e A[Catch:{ IllegalArgumentException -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0029 A[Catch:{ IllegalArgumentException -> 0x0032 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final short OooO0oO() {
        /*
            r5 = this;
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r0 = r5.lexer
            java.lang.String r1 = r0.OooO0O0()
            r2 = 0
            java.lang.String r3 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)     // Catch:{ IllegalArgumentException -> 0x0032 }
            oOOO0O0O.oO0oO00o.OooO0oO r3 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooOooO(r1)     // Catch:{ IllegalArgumentException -> 0x0032 }
            if (r3 == 0) goto L_0x001f
            int r3 = r3.HISPj7KHQ7()     // Catch:{ IllegalArgumentException -> 0x0032 }
            r4 = 65535(0xffff, float:9.1834E-41)
            int r4 = java.lang.Integer.compareUnsigned(r3, r4)     // Catch:{ IllegalArgumentException -> 0x0032 }
            if (r4 <= 0) goto L_0x0021
        L_0x001f:
            r4 = r2
            goto L_0x0027
        L_0x0021:
            short r3 = (short) r3     // Catch:{ IllegalArgumentException -> 0x0032 }
            oOOO0O0O.oO0oO00o.OooOOO r4 = new oOOO0O0O.oO0oO00o.OooOOO     // Catch:{ IllegalArgumentException -> 0x0032 }
            r4.<init>(r3)     // Catch:{ IllegalArgumentException -> 0x0032 }
        L_0x0027:
            if (r4 == 0) goto L_0x002e
            short r0 = r4.HISPj7KHQ7()     // Catch:{ IllegalArgumentException -> 0x0032 }
            return r0
        L_0x002e:
            oOOO0O0O.oO0oOo00.C8337OooOOo0.o00o0O(r1)     // Catch:{ IllegalArgumentException -> 0x0032 }
            throw r2     // Catch:{ IllegalArgumentException -> 0x0032 }
        L_0x0032:
            java.lang.String r3 = "Failed to parse type 'UShort' for input '"
            r4 = 39
            java.lang.String r1 = oOOO0O0O.o000ooo0.OooOOO0.eyd3OXAZgV(r4, r3, r1)
            r3 = 6
            r4 = 0
            oOOO0O0O.oO0ooO0O.C8716HISPj7KHQ7.OooO0oO(r0, r1, r4, r2, r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO0O.C8724OooO0oO.OooO0oO():short");
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x002d A[Catch:{ IllegalArgumentException -> 0x0031 }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0028 A[Catch:{ IllegalArgumentException -> 0x0031 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte OooOo0o() {
        /*
            r5 = this;
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r0 = r5.lexer
            java.lang.String r1 = r0.OooO0O0()
            r2 = 0
            java.lang.String r3 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)     // Catch:{ IllegalArgumentException -> 0x0031 }
            oOOO0O0O.oO0oO00o.OooO0oO r3 = oOOO0O0O.oO0oOO0O.C8258OooOO0.OooOooO(r1)     // Catch:{ IllegalArgumentException -> 0x0031 }
            if (r3 == 0) goto L_0x001e
            int r3 = r3.HISPj7KHQ7()     // Catch:{ IllegalArgumentException -> 0x0031 }
            r4 = 255(0xff, float:3.57E-43)
            int r4 = java.lang.Integer.compareUnsigned(r3, r4)     // Catch:{ IllegalArgumentException -> 0x0031 }
            if (r4 <= 0) goto L_0x0020
        L_0x001e:
            r4 = r2
            goto L_0x0026
        L_0x0020:
            byte r3 = (byte) r3     // Catch:{ IllegalArgumentException -> 0x0031 }
            oOOO0O0O.oO0oO00o.OooO0Oo r4 = new oOOO0O0O.oO0oO00o.OooO0Oo     // Catch:{ IllegalArgumentException -> 0x0031 }
            r4.<init>(r3)     // Catch:{ IllegalArgumentException -> 0x0031 }
        L_0x0026:
            if (r4 == 0) goto L_0x002d
            byte r0 = r4.HISPj7KHQ7()     // Catch:{ IllegalArgumentException -> 0x0031 }
            return r0
        L_0x002d:
            oOOO0O0O.oO0oOo00.C8337OooOOo0.o00o0O(r1)     // Catch:{ IllegalArgumentException -> 0x0031 }
            throw r2     // Catch:{ IllegalArgumentException -> 0x0031 }
        L_0x0031:
            java.lang.String r3 = "Failed to parse type 'UByte' for input '"
            r4 = 39
            java.lang.String r1 = oOOO0O0O.o000ooo0.OooOOO0.eyd3OXAZgV(r4, r3, r1)
            r3 = 6
            r4 = 0
            oOOO0O0O.oO0ooO0O.C8716HISPj7KHQ7.OooO0oO(r0, r1, r4, r2, r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO0O.C8724OooO0oO.OooOo0o():byte");
    }

    public final int SJowARcXwM() {
        C8716HISPj7KHQ7 hISPj7KHQ7 = this.lexer;
        String OooO0O0 = hISPj7KHQ7.OooO0O0();
        try {
            C8255OooO0o0.OooOOO0(OooO0O0, "<this>");
            C8207OooO0oO OooOooO = C8258OooOO0.OooOooO(OooO0O0);
            if (OooOooO != null) {
                return OooOooO.HISPj7KHQ7();
            }
            C8337OooOOo0.o00o0O(OooO0O0);
            throw null;
        } catch (IllegalArgumentException unused) {
            C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, OooOOO0.eyd3OXAZgV('\'', "Failed to parse type 'UInt' for input '", OooO0O0), 0, (String) null, 6);
            throw null;
        }
    }
}
