package oOOO0O0O.oOo0000O;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.grpc.Status$Code;
import io.grpc.internal.ClientStreamListener$RpcProgress;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0Ooo0oO.C5383OooOo0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0Ooooo0.C5542Oooo00O;
import oOOO0O0O.o0Ooooo0.Oooo000;
import oOOO0O0O.oO00ooOo.C7552OooO;
import oOOO0O0O.oO00ooOo.C7560OooO0oo;
import oOOO0O0O.oO00ooOo.C7561OooOO0;
import oOOO0O0O.oO00ooOo.C7562OooOO0O;
import oOOO0O0O.oO00ooOo.C7588Oooo0o;
import oOOO0O0O.oO00ooOo.C7596OoooOO0;
import oOOO0O0O.oO00ooOo.C7605OooooOO;
import oOOO0O0O.oO00ooOo.C7609OoooooO;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7613SJowARcXwM;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o00oO0O;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO00ooOo.o0OOO0o;

public abstract class oo000o {
    public static final o0OOO0o BsUTWEAMAI = C7596OoooOO0.HISPj7KHQ7("accept-encoding", new C9674o000O0oo(8));
    public static final o00oO0O DxDJysLV5r;
    public static final o00oO0O HISPj7KHQ7 = new o00oO0O("grpc-timeout", new C9674o000O0oo(9));
    private static final Set<Status$Code> INAPPROPRIATE_CONTROL_PLANE_STATUS = Collections.unmodifiableSet(EnumSet.of(Status$Code.OK, new Status$Code[]{Status$Code.INVALID_ARGUMENT, Status$Code.NOT_FOUND, Status$Code.ALREADY_EXISTS, Status$Code.FAILED_PRECONDITION, Status$Code.ABORTED, Status$Code.OUT_OF_RANGE, Status$Code.DATA_LOSS}));
    /* access modifiers changed from: private */
    public static final C7562OooOO0O NOOP_TRACER = new Object();
    public static final long OooO00o;
    public static final C9688o000o00 OooO0O0 = new C9688o000o00();
    public static final C7613SJowARcXwM OooO0OO = new C7613SJowARcXwM("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
    public static final o00Ooo OooO0Oo = new Object();
    public static final C9725o00o0O OooO0o = new C9725o00o0O(0);
    public static final C9674o000O0oo OooO0o0 = new C9674o000O0oo(7);
    public static final o00oO0O OyIbF7L6XB;
    public static final o00oO0O R7N8DF4OVS;
    public static final o00oO0O SJowARcXwM;
    public static final o00oO0O Wja3o2vx62;
    public static final o00oO0O cWbN6pumKk;
    public static final o0OOO0o eyd3OXAZgV = C7596OoooOO0.HISPj7KHQ7("grpc-accept-encoding", new C9674o000O0oo(8));
    private static final Logger log = Logger.getLogger(oo000o.class.getName());

    /* JADX WARNING: type inference failed for: r0v14, types: [java.lang.Object, oOOO0O0O.oO00ooOo.OooOO0O] */
    /* JADX WARNING: type inference failed for: r0v15, types: [oOOO0O0O.oOo0000O.o00Ooo, java.lang.Object] */
    static {
        Charset.forName(C.ASCII_NAME);
        C7588Oooo0o oooo0o = o0OO00O.HISPj7KHQ7;
        Wja3o2vx62 = new o00oO0O("grpc-encoding", oooo0o);
        DxDJysLV5r = new o00oO0O("content-encoding", oooo0o);
        R7N8DF4OVS = new o00oO0O("content-length", oooo0o);
        cWbN6pumKk = new o00oO0O("content-type", oooo0o);
        SJowARcXwM = new o00oO0O("te", oooo0o);
        OyIbF7L6XB = new o00oO0O("user-agent", oooo0o);
        C5383OooOo0.DxDJysLV5r(',').R7N8DF4OVS();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OooO00o = timeUnit.toNanos(20);
        TimeUnit.HOURS.toNanos(2);
        timeUnit.toNanos(20);
    }

    public static String BsUTWEAMAI(InetSocketAddress inetSocketAddress) {
        try {
            return (String) InetSocketAddress.class.getMethod("getHostString", (Class[]) null).invoke(inetSocketAddress, (Object[]) null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return inetSocketAddress.getHostName();
        }
    }

    public static C7562OooOO0O[] DxDJysLV5r(C7611OyIbF7L6XB oyIbF7L6XB, o0OO00O o0oo00o, int i, boolean z) {
        List OyIbF7L6XB2 = oyIbF7L6XB.OyIbF7L6XB();
        int size = OyIbF7L6XB2.size();
        C7562OooOO0O[] oooOO0OArr = new C7562OooOO0O[(size + 1)];
        C7552OooO oooO = new C7552OooO();
        oooO.Wja3o2vx62(oyIbF7L6XB);
        oooO.DxDJysLV5r(i);
        oooO.eyd3OXAZgV(z);
        C7561OooOO0 HISPj7KHQ72 = oooO.HISPj7KHQ7();
        for (int i2 = 0; i2 < OyIbF7L6XB2.size(); i2++) {
            oooOO0OArr[i2] = ((C7560OooO0oo) OyIbF7L6XB2.get(i2)).HISPj7KHQ7(HISPj7KHQ72, o0oo00o);
        }
        oooOO0OArr[size] = NOOP_TRACER;
        return oooOO0OArr;
    }

    public static C7622o0000oO OyIbF7L6XB(C7622o0000oO o0000oo) {
        C5505OooOOO0.Oooo0o(o0000oo != null);
        if (!INAPPROPRIATE_CONTROL_PLANE_STATUS.contains(o0000oo.SJowARcXwM())) {
            return o0000oo;
        }
        C7622o0000oO o0000oo2 = C7622o0000oO.OyIbF7L6XB;
        return o0000oo2.OooO0OO("Inappropriate status code from control plane: " + o0000oo.SJowARcXwM() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + o0000oo.OyIbF7L6XB()).OooO0O0(o0000oo.cWbN6pumKk());
    }

    public static Oooo000 R7N8DF4OVS(String str) {
        C5542Oooo00O oooo00O = new C5542Oooo00O();
        oooo00O.Wja3o2vx62();
        oooo00O.eyd3OXAZgV(str);
        return oooo00O.HISPj7KHQ7();
    }

    public static C7622o0000oO SJowARcXwM(int i) {
        Status$Code status$Code;
        if (i < 100 || i >= 200) {
            if (i != 400) {
                if (i == 401) {
                    status$Code = Status$Code.UNAUTHENTICATED;
                } else if (i == 403) {
                    status$Code = Status$Code.PERMISSION_DENIED;
                } else if (i != 404) {
                    if (i != 429) {
                        if (i != 431) {
                            switch (i) {
                                case 502:
                                case PglCryptUtils.COMPRESS_FAILED:
                                case PglCryptUtils.BASE64_FAILED:
                                    break;
                                default:
                                    status$Code = Status$Code.UNKNOWN;
                                    break;
                            }
                        }
                    }
                    status$Code = Status$Code.UNAVAILABLE;
                } else {
                    status$Code = Status$Code.UNIMPLEMENTED;
                }
            }
            status$Code = Status$Code.INTERNAL;
        } else {
            status$Code = Status$Code.INTERNAL;
        }
        C7622o0000oO status = status$Code.toStatus();
        return status.OooO0OO("HTTP status code " + i);
    }

    public static URI Wja3o2vx62(String str) {
        C5505OooOOO0.OoooO0O(str, "authority");
        try {
            return new URI((String) null, str, (String) null, (String) null, (String) null);
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Invalid authority: ".concat(str), e);
        }
    }

    public static Oooo000 cWbN6pumKk(C7605OooooOO oooooOO, boolean z) {
        C7609OoooooO eyd3OXAZgV2 = oooooOO.eyd3OXAZgV();
        o000O0O OooOoo = eyd3OXAZgV2 != null ? ((o00000O) eyd3OXAZgV2.BsUTWEAMAI()).OooOoo() : null;
        if (OooOoo != null) {
            C7560OooO0oo Wja3o2vx622 = oooooOO.Wja3o2vx62();
            return Wja3o2vx622 == null ? OooOoo : new C9728o00ooo(Wja3o2vx622, OooOoo);
        }
        if (!oooooOO.HISPj7KHQ7().OooO00o()) {
            if (oooooOO.DxDJysLV5r()) {
                return new C9647OoooooO(OyIbF7L6XB(oooooOO.HISPj7KHQ7()), ClientStreamListener$RpcProgress.DROPPED);
            }
            if (!z) {
                return new C9647OoooooO(OyIbF7L6XB(oooooOO.HISPj7KHQ7()), ClientStreamListener$RpcProgress.PROCESSED);
            }
        }
        return null;
    }

    public static void eyd3OXAZgV(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            log.log(Level.WARNING, "exception caught in closeQuietly", e);
        }
    }
}
