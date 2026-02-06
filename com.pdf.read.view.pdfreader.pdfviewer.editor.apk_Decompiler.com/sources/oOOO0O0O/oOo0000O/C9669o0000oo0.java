package oOOO0O0O.oOo0000O;

import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7557OooO0o;
import oOOO0O0O.oO00ooOo.C7567OooOOOo;
import oOOO0O0O.oO00ooOo.C7576OooOoO;
import oOOO0O0O.oO00ooOo.C7590Oooo0oO;
import oOOO0O0O.oO00ooOo.C7621o00000oo;
import oOOO0O0O.oO00ooOo.C7624o00o0O;
import oOOO0O0O.oO00ooo0.C7659cWbN6pumKk;

/* renamed from: oOOO0O0O.oOo0000O.o0000oo0  reason: case insensitive filesystem */
public final class C9669o0000oo0 extends C7624o00o0O {
    private static final C7567OooOOOo DEFAULT_COMPRESSOR_REGISTRY = C7567OooOOOo.HISPj7KHQ7();
    private static final C7576OooOoO DEFAULT_DECOMPRESSOR_REGISTRY = C7576OooOoO.HISPj7KHQ7();
    private static final o000O DEFAULT_EXECUTOR_POOL = new oo0o0O0(oo000o.OooO0Oo);
    private static final long DEFAULT_PER_RPC_BUFFER_LIMIT_IN_BYTES = 1048576;
    private static final long DEFAULT_RETRY_BUFFER_SIZE_IN_BYTES = 16777216;
    private static final String DIRECT_ADDRESS_SCHEME = "directaddress";
    private static final Method GET_CLIENT_INTERCEPTOR_METHOD;
    public static final long OooO = TimeUnit.SECONDS.toMillis(1);
    public static final long OooO0oo = TimeUnit.MINUTES.toMillis(30);
    private static final Logger log = Logger.getLogger(C9669o0000oo0.class.getName());
    public final String BsUTWEAMAI;
    public final ArrayList DxDJysLV5r = new ArrayList();
    public final o000O HISPj7KHQ7;
    public final int OooO00o = 5;
    public final int OooO0O0 = 5;
    public final long OooO0OO = DEFAULT_RETRY_BUFFER_SIZE_IN_BYTES;
    public final long OooO0Oo = DEFAULT_PER_RPC_BUFFER_LIMIT_IN_BYTES;
    public final C7590Oooo0oO OooO0o = C7590Oooo0oO.BsUTWEAMAI();
    public final boolean OooO0o0 = true;
    public final boolean OooO0oO = true;
    public final long OyIbF7L6XB = OooO0oo;
    public final String R7N8DF4OVS = "pick_first";
    public final C7567OooOOOo SJowARcXwM = DEFAULT_COMPRESSOR_REGISTRY;
    public final o000O Wja3o2vx62;
    private boolean authorityCheckerDisabled;
    public final C7576OooOoO cWbN6pumKk = DEFAULT_DECOMPRESSOR_REGISTRY;
    private final C9666o0000oOO channelBuilderDefaultPortProvider;
    private final C9667o0000oOo clientTransportFactoryBuilder;
    private final SocketAddress directServerAddress;
    public final C7621o00000oo eyd3OXAZgV = C7621o00000oo.HISPj7KHQ7();
    private final List<C7557OooO0o> interceptors = new ArrayList();
    private boolean recordFinishedRpcs = true;
    private boolean recordRealTimeMetrics = false;
    private boolean recordRetryMetrics = true;
    private boolean recordStartedRpcs = true;
    private boolean statsEnabled = true;
    private boolean tracingEnabled = true;

    static {
        Method method;
        try {
            Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
            Class cls2 = Boolean.TYPE;
            method = cls.getDeclaredMethod("getClientInterceptor", new Class[]{cls2, cls2, cls2, cls2});
        } catch (ClassNotFoundException e) {
            log.log(Level.FINE, "Unable to apply census stats", e);
            method = null;
            GET_CLIENT_INTERCEPTOR_METHOD = method;
        } catch (NoSuchMethodException e2) {
            log.log(Level.FINE, "Unable to apply census stats", e2);
            method = null;
            GET_CLIENT_INTERCEPTOR_METHOD = method;
        }
        GET_CLIENT_INTERCEPTOR_METHOD = method;
    }

    public C9669o0000oo0(String str, C7659cWbN6pumKk cwbn6pumkk, C7659cWbN6pumKk cwbn6pumkk2) {
        o000O o000o = DEFAULT_EXECUTOR_POOL;
        this.HISPj7KHQ7 = o000o;
        this.Wja3o2vx62 = o000o;
        C5505OooOOO0.OoooO0O(str, "target");
        this.BsUTWEAMAI = str;
        this.clientTransportFactoryBuilder = cwbn6pumkk;
        this.directServerAddress = null;
        this.channelBuilderDefaultPortProvider = cwbn6pumkk2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0079  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO00ooOo.o00Ooo HISPj7KHQ7() {
        /*
            r16 = this;
            r8 = r16
            oOOO0O0O.oOo0000O.o000 r9 = new oOOO0O0O.oOo0000O.o000
            io.grpc.internal.OooO00o r10 = new io.grpc.internal.OooO00o
            oOOO0O0O.oOo0000O.o0000oOo r0 = r8.clientTransportFactoryBuilder
            oOOO0O0O.oO00ooo0.cWbN6pumKk r0 = (oOOO0O0O.oO00ooo0.C7659cWbN6pumKk) r0
            io.grpc.okhttp.eyd3OXAZgV r0 = r0.HISPj7KHQ7
            oOOO0O0O.oO00ooo0.SJowARcXwM r3 = r0.eyd3OXAZgV()
            oOOO0O0O.oOo0000O.o000O0oo r4 = new oOOO0O0O.oOo0000O.o000O0oo
            r0 = 6
            r4.<init>(r0)
            oOOO0O0O.oOo0000O.o00Ooo r0 = oOOO0O0O.oOo0000O.oo000o.OooO0Oo
            oOOO0O0O.oOo0000O.oo0o0O0 r5 = new oOOO0O0O.oOo0000O.oo0o0O0
            r5.<init>(r0)
            oOOO0O0O.oOo0000O.o00o0O r6 = oOOO0O0O.oOo0000O.oo000o.OooO0o
            java.util.ArrayList r7 = new java.util.ArrayList
            java.util.List<oOOO0O0O.oO00ooOo.OooO0o> r0 = r8.interceptors
            r7.<init>(r0)
            java.util.List r0 = oOOO0O0O.oO00ooOo.C7582OooOooo.HISPj7KHQ7()
            if (r0 == 0) goto L_0x0032
            r7.addAll(r0)
            r0 = 1
            r2 = r0
            goto L_0x0033
        L_0x0032:
            r2 = 0
        L_0x0033:
            java.lang.String r11 = "Unable to apply census stats"
            r12 = 0
            if (r2 != 0) goto L_0x007d
            boolean r0 = r8.statsEnabled
            if (r0 == 0) goto L_0x007d
            java.lang.reflect.Method r0 = GET_CLIENT_INTERCEPTOR_METHOD
            if (r0 == 0) goto L_0x0076
            boolean r13 = r8.recordStartedRpcs     // Catch:{ IllegalAccessException -> 0x0065, InvocationTargetException -> 0x0063 }
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)     // Catch:{ IllegalAccessException -> 0x0065, InvocationTargetException -> 0x0063 }
            boolean r14 = r8.recordFinishedRpcs     // Catch:{ IllegalAccessException -> 0x0065, InvocationTargetException -> 0x0063 }
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)     // Catch:{ IllegalAccessException -> 0x0065, InvocationTargetException -> 0x0063 }
            boolean r15 = r8.recordRealTimeMetrics     // Catch:{ IllegalAccessException -> 0x0065, InvocationTargetException -> 0x0063 }
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r15)     // Catch:{ IllegalAccessException -> 0x0065, InvocationTargetException -> 0x0063 }
            boolean r1 = r8.recordRetryMetrics     // Catch:{ IllegalAccessException -> 0x0065, InvocationTargetException -> 0x0063 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ IllegalAccessException -> 0x0065, InvocationTargetException -> 0x0063 }
            java.lang.Object[] r1 = new java.lang.Object[]{r13, r14, r15, r1}     // Catch:{ IllegalAccessException -> 0x0065, InvocationTargetException -> 0x0063 }
            java.lang.Object r0 = r0.invoke(r12, r1)     // Catch:{ IllegalAccessException -> 0x0065, InvocationTargetException -> 0x0063 }
            oOOO0O0O.oO00ooOo.OooO0o r0 = (oOOO0O0O.oO00ooOo.C7557OooO0o) r0     // Catch:{ IllegalAccessException -> 0x0065, InvocationTargetException -> 0x0063 }
            goto L_0x0077
        L_0x0063:
            r0 = move-exception
            goto L_0x0067
        L_0x0065:
            r0 = move-exception
            goto L_0x006f
        L_0x0067:
            java.util.logging.Logger r1 = log
            java.util.logging.Level r13 = java.util.logging.Level.FINE
            r1.log(r13, r11, r0)
            goto L_0x0076
        L_0x006f:
            java.util.logging.Logger r1 = log
            java.util.logging.Level r13 = java.util.logging.Level.FINE
            r1.log(r13, r11, r0)
        L_0x0076:
            r0 = r12
        L_0x0077:
            if (r0 == 0) goto L_0x007d
            r1 = 0
            r7.add(r1, r0)
        L_0x007d:
            if (r2 != 0) goto L_0x00c4
            boolean r0 = r8.tracingEnabled
            if (r0 == 0) goto L_0x00c4
            java.lang.String r0 = "io.grpc.census.InternalCensusTracingAccessor"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ ClassNotFoundException -> 0x009d, NoSuchMethodException -> 0x009b, IllegalAccessException -> 0x0099, InvocationTargetException -> 0x0097 }
            java.lang.String r1 = "getClientInterceptor"
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r12)     // Catch:{ ClassNotFoundException -> 0x009d, NoSuchMethodException -> 0x009b, IllegalAccessException -> 0x0099, InvocationTargetException -> 0x0097 }
            java.lang.Object r0 = r0.invoke(r12, r12)     // Catch:{ ClassNotFoundException -> 0x009d, NoSuchMethodException -> 0x009b, IllegalAccessException -> 0x0099, InvocationTargetException -> 0x0097 }
            oOOO0O0O.oO00ooOo.OooO0o r0 = (oOOO0O0O.oO00ooOo.C7557OooO0o) r0     // Catch:{ ClassNotFoundException -> 0x009d, NoSuchMethodException -> 0x009b, IllegalAccessException -> 0x0099, InvocationTargetException -> 0x0097 }
            r12 = r0
            goto L_0x00be
        L_0x0097:
            r0 = move-exception
            goto L_0x009f
        L_0x0099:
            r0 = move-exception
            goto L_0x00a7
        L_0x009b:
            r0 = move-exception
            goto L_0x00af
        L_0x009d:
            r0 = move-exception
            goto L_0x00b7
        L_0x009f:
            java.util.logging.Logger r1 = log
            java.util.logging.Level r2 = java.util.logging.Level.FINE
            r1.log(r2, r11, r0)
            goto L_0x00be
        L_0x00a7:
            java.util.logging.Logger r1 = log
            java.util.logging.Level r2 = java.util.logging.Level.FINE
            r1.log(r2, r11, r0)
            goto L_0x00be
        L_0x00af:
            java.util.logging.Logger r1 = log
            java.util.logging.Level r2 = java.util.logging.Level.FINE
            r1.log(r2, r11, r0)
            goto L_0x00be
        L_0x00b7:
            java.util.logging.Logger r1 = log
            java.util.logging.Level r2 = java.util.logging.Level.FINE
            r1.log(r2, r11, r0)
        L_0x00be:
            if (r12 == 0) goto L_0x00c4
            r1 = 0
            r7.add(r1, r12)
        L_0x00c4:
            r1 = r10
            r2 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r9.<init>(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9669o0000oo0.HISPj7KHQ7():oOOO0O0O.oO00ooOo.o00Ooo");
    }

    public final int Wja3o2vx62() {
        return this.channelBuilderDefaultPortProvider.HISPj7KHQ7();
    }
}
