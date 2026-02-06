package oOOO0O0O.o00O00oO;

import android.media.AudioAttributes;
import android.media.AudioTrack;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.exoplayer.audio.AudioSink$InitializationException;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O000o.HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00O00oO.OooOooo  reason: case insensitive filesystem */
public final class C2040OooOooo {
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final Wja3o2vx62 HISPj7KHQ7;
    public final boolean OooO00o;
    public final boolean OooO0O0;
    public final boolean OooO0OO;
    public final HISPj7KHQ7 OyIbF7L6XB;
    public final int R7N8DF4OVS;
    public final int SJowARcXwM;
    public final int Wja3o2vx62;
    public final int cWbN6pumKk;
    public final int eyd3OXAZgV;

    public C2040OooOooo(Wja3o2vx62 wja3o2vx62, int i, int i2, int i3, int i4, int i5, int i6, int i7, HISPj7KHQ7 hISPj7KHQ7, boolean z, boolean z2, boolean z3) {
        this.HISPj7KHQ7 = wja3o2vx62;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = i3;
        this.BsUTWEAMAI = i4;
        this.R7N8DF4OVS = i5;
        this.cWbN6pumKk = i6;
        this.SJowARcXwM = i7;
        this.OyIbF7L6XB = hISPj7KHQ7;
        this.OooO00o = z;
        this.OooO0O0 = z2;
        this.OooO0OO = z3;
    }

    public static AudioAttributes eyd3OXAZgV(SJowARcXwM sJowARcXwM, boolean z) {
        return z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : sJowARcXwM.HISPj7KHQ7().HISPj7KHQ7;
    }

    public final AudioTrack HISPj7KHQ7(int i, SJowARcXwM sJowARcXwM) {
        int i2 = this.eyd3OXAZgV;
        try {
            AudioTrack Wja3o2vx622 = Wja3o2vx62(i, sJowARcXwM);
            int state = Wja3o2vx622.getState();
            if (state == 1) {
                return Wja3o2vx622;
            }
            try {
                Wja3o2vx622.release();
            } catch (Exception unused) {
            }
            throw new AudioSink$InitializationException(state, this.BsUTWEAMAI, this.R7N8DF4OVS, this.SJowARcXwM, this.HISPj7KHQ7, i2 == 1, (Exception) null);
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new AudioSink$InitializationException(0, this.BsUTWEAMAI, this.R7N8DF4OVS, this.SJowARcXwM, this.HISPj7KHQ7, i2 == 1, e);
        }
    }

    /* JADX WARNING: type inference failed for: r0v3 */
    /* JADX WARNING: type inference failed for: r0v4 */
    /* JADX WARNING: type inference failed for: r0v5 */
    /* JADX WARNING: type inference failed for: r0v6 */
    /* JADX WARNING: type inference failed for: r0v7 */
    /* JADX WARNING: type inference failed for: r0v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.media.AudioTrack Wja3o2vx62(int r12, oOOO0O0O.o00O000.SJowARcXwM r13) {
        /*
            r11 = this;
            int r1 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r2 = 0
            r3 = 1
            r4 = 29
            boolean r5 = r11.OooO0OO
            int r6 = r11.BsUTWEAMAI
            int r8 = r11.cWbN6pumKk
            int r9 = r11.R7N8DF4OVS
            if (r1 < r4) goto L_0x0041
            android.media.AudioFormat r1 = oOOO0O0O.o00O00O.C1919OooOo0o.OooO0oO(r6, r9, r8)
            android.media.AudioAttributes r0 = eyd3OXAZgV(r13, r5)
            android.media.AudioTrack$Builder r4 = new android.media.AudioTrack$Builder
            r4.<init>()
            android.media.AudioTrack$Builder r0 = r4.setAudioAttributes(r0)
            android.media.AudioTrack$Builder r0 = r0.setAudioFormat(r1)
            android.media.AudioTrack$Builder r0 = r0.setTransferMode(r3)
            int r1 = r11.SJowARcXwM
            android.media.AudioTrack$Builder r0 = r0.setBufferSizeInBytes(r1)
            android.media.AudioTrack$Builder r0 = r0.setSessionId(r12)
            int r1 = r11.eyd3OXAZgV
            if (r1 != r3) goto L_0x0038
            r2 = r3
        L_0x0038:
            android.media.AudioTrack$Builder r0 = r0.setOffloadedPlayback(r2)
            android.media.AudioTrack r0 = r0.build()
            return r0
        L_0x0041:
            r4 = 21
            if (r1 < r4) goto L_0x0058
            android.media.AudioTrack r10 = new android.media.AudioTrack
            android.media.AudioAttributes r1 = eyd3OXAZgV(r13, r5)
            android.media.AudioFormat r2 = oOOO0O0O.o00O00O.C1919OooOo0o.OooO0oO(r6, r9, r8)
            int r3 = r11.SJowARcXwM
            r4 = 1
            r0 = r10
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            return r10
        L_0x0058:
            int r0 = r13.eyd3OXAZgV
            r1 = 13
            if (r0 == r1) goto L_0x006d
            switch(r0) {
                case 2: goto L_0x006e;
                case 3: goto L_0x006a;
                case 4: goto L_0x0068;
                case 5: goto L_0x0066;
                case 6: goto L_0x0064;
                case 7: goto L_0x0066;
                case 8: goto L_0x0066;
                case 9: goto L_0x0066;
                case 10: goto L_0x0066;
                default: goto L_0x0061;
            }
        L_0x0061:
            r0 = 3
        L_0x0062:
            r2 = r0
            goto L_0x006e
        L_0x0064:
            r0 = 2
            goto L_0x0062
        L_0x0066:
            r0 = 5
            goto L_0x0062
        L_0x0068:
            r0 = 4
            goto L_0x0062
        L_0x006a:
            r0 = 8
            goto L_0x0062
        L_0x006d:
            r2 = r3
        L_0x006e:
            if (r12 != 0) goto L_0x0080
            android.media.AudioTrack r0 = new android.media.AudioTrack
            int r6 = r11.SJowARcXwM
            r7 = 1
            int r3 = r11.BsUTWEAMAI
            int r4 = r11.R7N8DF4OVS
            int r5 = r11.cWbN6pumKk
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            goto L_0x0094
        L_0x0080:
            android.media.AudioTrack r8 = new android.media.AudioTrack
            int r5 = r11.SJowARcXwM
            r6 = 1
            int r3 = r11.BsUTWEAMAI
            int r4 = r11.R7N8DF4OVS
            int r9 = r11.cWbN6pumKk
            r0 = r8
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r9
            r7 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
        L_0x0094:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00oO.C2040OooOooo.Wja3o2vx62(int, oOOO0O0O.o00O000.SJowARcXwM):android.media.AudioTrack");
    }
}
