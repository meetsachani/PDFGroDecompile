package oOOO0O0O.oOo0000O;

import com.ironsource.dc;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00o00.HISPj7KHQ7;
import oOOO0O0O.oO00ooOo.C7566OooOOOO;
import oOOO0O0O.oO00ooOo.C7575OooOo0o;
import oOOO0O0O.oO00ooOo.C7576OooOoO;
import oOOO0O0O.oO00ooOo.C7592OoooO;
import oOOO0O0O.oO00ooOo.C7596OoooOO0;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.C7627o0ooOO0;
import oOOO0O0O.oO00oooo.C7661HISPj7KHQ7;
import oOOO0O0O.oO0OooOO.C8026OyIbF7L6XB;

/* renamed from: oOOO0O0O.oOo0000O.o000O0oo  reason: case insensitive filesystem */
public class C9674o000O0oo implements C9619OooOooO, Oooo0, C9624Oooo0O0, OooOO0O, o00O0O0O, C7592OoooO, C7627o0ooOO0, C9689o000o000, C9717o00O0O0o, oo0oOO0 {
    public static final C9674o000O0oo o0000OO = new C9674o000O0oo(0);
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C9674o000O0oo(int i) {
        this.o0000OO0 = i;
    }

    public void BsUTWEAMAI(C7566OooOOOO oooOOOO) {
    }

    public void DxDJysLV5r(int i) {
    }

    /* renamed from: HISPj7KHQ7  reason: collision with other method in class */
    public byte[] m4431HISPj7KHQ7(Object obj) {
        switch (this.o0000OO0) {
            case 8:
                return (byte[]) obj;
            default:
                Integer num = (Integer) obj;
                throw new UnsupportedOperationException();
        }
    }

    public void OooO(String str) {
    }

    public void OooO00o(o0Oo0oo o0oo0oo) {
        o0oo0oo.HISPj7KHQ7("noop");
    }

    public void OooO0O0() {
    }

    public void OooO0OO(boolean z) {
    }

    public int OooO0Oo(C9690o000o00O o000o00o, int i, Object obj, int i2) {
        switch (this.o0000OO0) {
            case 1:
                Void voidR = (Void) obj;
                return o000o00o.readUnsignedByte();
            case 2:
                Void voidR2 = (Void) obj;
                o000o00o.skipBytes(i);
                return 0;
            case 3:
                o000o00o.o00oO0O((byte[]) obj, i2, i);
                return i2 + i;
            case 4:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                int limit = byteBuffer.limit();
                byteBuffer.limit(byteBuffer.position() + i);
                o000o00o.OoooO0O(byteBuffer);
                byteBuffer.limit(limit);
                return 0;
            default:
                o000o00o.o000000o((OutputStream) obj, i);
                return 0;
        }
    }

    public long OooO0o() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    public Object OooO0o0(byte[] bArr) {
        switch (this.o0000OO0) {
            case 8:
                return bArr;
            default:
                if (bArr.length >= 3) {
                    int i = (bArr[1] - 48) * 10;
                    return Integer.valueOf((bArr[2] - 48) + i + ((bArr[0] - 48) * 100));
                }
                throw new NumberFormatException("Malformed status code ".concat(new String(bArr, C7596OoooOO0.HISPj7KHQ7)));
        }
    }

    public void OooOO0(C7575OooOo0o oooOo0o) {
    }

    public void OooOO0O() {
    }

    public void OooOO0o(C7576OooOoO oooOoO) {
    }

    public void OooOOO(C7661HISPj7KHQ7 hISPj7KHQ7) {
    }

    public Object OyIbF7L6XB(String str) {
        C5505OooOOO0.Oooo0oO(str.length() > 0, "empty timeout");
        C5505OooOOO0.Oooo0oO(str.length() <= 9, "bad timeout format");
        long parseLong = Long.parseLong(str.substring(0, str.length() - 1));
        char charAt = str.charAt(str.length() - 1);
        if (charAt == 'H') {
            return Long.valueOf(TimeUnit.HOURS.toNanos(parseLong));
        }
        if (charAt == 'M') {
            return Long.valueOf(TimeUnit.MINUTES.toNanos(parseLong));
        }
        if (charAt == 'S') {
            return Long.valueOf(TimeUnit.SECONDS.toNanos(parseLong));
        }
        if (charAt == 'u') {
            return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(parseLong));
        }
        if (charAt == 'm') {
            return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(parseLong));
        }
        if (charAt == 'n') {
            return Long.valueOf(parseLong);
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0OO("Invalid timeout unit: ", charAt));
    }

    public void R7N8DF4OVS(int i) {
    }

    public void SJowARcXwM(C7622o0000oO o0000oo) {
    }

    public Object Wja3o2vx62() {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, oo000o.R7N8DF4OVS("grpc-timer-%d"));
        try {
            newScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", new Class[]{Boolean.TYPE}).invoke(newScheduledThreadPool, new Object[]{Boolean.TRUE});
        } catch (NoSuchMethodException unused) {
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
        return Executors.unconfigurableScheduledExecutorService(newScheduledThreadPool);
    }

    public void cWbN6pumKk(C9620OooOooo oooOooo) {
    }

    public void eyd3OXAZgV(Object obj) {
        ((ScheduledExecutorService) obj).shutdown();
    }

    public void flush() {
    }

    public boolean isReady() {
        return false;
    }

    public void request() {
    }

    public String HISPj7KHQ7(Object obj) {
        Long l = (Long) obj;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (l.longValue() < 0) {
            throw new IllegalArgumentException("Timeout too small");
        } else if (l.longValue() < 100000000) {
            return l + dc.q;
        } else if (l.longValue() < 100000000000L) {
            return timeUnit.toMicros(l.longValue()) + "u";
        } else if (l.longValue() < 100000000000000L) {
            return timeUnit.toMillis(l.longValue()) + "m";
        } else if (l.longValue() < 100000000000000000L) {
            return timeUnit.toSeconds(l.longValue()) + HISPj7KHQ7.o0000OO0;
        } else if (l.longValue() < 6000000000000000000L) {
            return timeUnit.toMinutes(l.longValue()) + "M";
        } else {
            return timeUnit.toHours(l.longValue()) + C8026OyIbF7L6XB.OooO0o0;
        }
    }
}
