package oOOO0O0O.oOo0000O;

import com.google.common.util.concurrent.cWbN6pumKk;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.grpc.MethodDescriptor$MethodType;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7556OooO0Oo;
import oOOO0O0O.oO00ooOo.C7558OooO0o0;
import oOOO0O0O.oO00ooOo.C7562OooOO0O;
import oOOO0O0O.oO00ooOo.C7563OooOO0o;
import oOOO0O0O.oO00ooOo.C7566OooOOOO;
import oOOO0O0O.oO00ooOo.C7567OooOOOo;
import oOOO0O0O.oO00ooOo.C7573OooOo00;
import oOOO0O0O.oO00ooOo.C7575OooOo0o;
import oOOO0O0O.oO00ooOo.C7576OooOoO;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7613SJowARcXwM;
import oOOO0O0O.oO00ooOo.C7615cWbN6pumKk;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o000OOo;
import oOOO0O0O.oO00ooOo.o00oO0O;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO00ooOo.o0OOO0o;
import oOOO0O0O.oO0OO0Oo.C7766HISPj7KHQ7;
import oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62;
import oOOO0O0O.oO0OO0Oo.eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOo0000O.OooOoo  reason: case insensitive filesystem */
public final class C9617OooOoo extends C7558OooO0o0 {
    private static final byte[] FULL_STREAM_DECOMPRESSION_ENCODINGS = "gzip".getBytes(Charset.forName(C.ASCII_NAME));
    /* access modifiers changed from: private */
    public static final double NANO_TO_SECS = (((double) TimeUnit.SECONDS.toNanos(1)) * 1.0d);
    private static final Logger log = Logger.getLogger(C9617OooOoo.class.getName());
    /* access modifiers changed from: private */
    public final Executor callExecutor;
    private final boolean callExecutorIsDirect;
    /* access modifiers changed from: private */
    public C7611OyIbF7L6XB callOptions;
    private boolean cancelCalled;
    /* access modifiers changed from: private */
    public volatile boolean cancelListenersShouldBeRemoved;
    private final C9616OooOoOO cancellationListener = new Object();
    /* access modifiers changed from: private */
    public final C9608OooOOo channelCallsTracer;
    private final C9614OooOoO clientStreamProvider;
    private C7567OooOOOo compressorRegistry = C7567OooOOOo.HISPj7KHQ7();
    /* access modifiers changed from: private */
    public final C7573OooOo00 context;
    private final ScheduledExecutorService deadlineCancellationExecutor;
    private volatile ScheduledFuture<?> deadlineCancellationFuture;
    private C7576OooOoO decompressorRegistry = C7576OooOoO.HISPj7KHQ7();
    private boolean fullStreamDecompression;
    private boolean halfCloseCalled;
    /* access modifiers changed from: private */
    public final o000OOo method;
    /* access modifiers changed from: private */
    public C9619OooOooO stream;
    /* access modifiers changed from: private */
    public final eyd3OXAZgV tag;
    private final boolean unaryRequest;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oOo0000O.OooOoOO] */
    /* JADX WARNING: type inference failed for: r5v4, types: [java.util.concurrent.Executor, java.lang.Object] */
    public C9617OooOoo(o000OOo o000ooo, Executor executor, C7611OyIbF7L6XB oyIbF7L6XB, o0000OO0 o0000oo0, ScheduledExecutorService scheduledExecutorService, C9608OooOOo oooOOo) {
        this.method = o000ooo;
        o000ooo.getClass();
        System.identityHashCode(this);
        C7767Wja3o2vx62.eyd3OXAZgV();
        this.tag = C7766HISPj7KHQ7.HISPj7KHQ7;
        boolean z = false;
        if (executor == cWbN6pumKk.HISPj7KHQ7()) {
            this.callExecutor = new Object();
            this.callExecutorIsDirect = true;
        } else {
            this.callExecutor = new C9716o00O00oO(executor);
            this.callExecutorIsDirect = false;
        }
        this.channelCallsTracer = oooOOo;
        this.context = C7573OooOo00.Wja3o2vx62();
        this.unaryRequest = (o000ooo.DxDJysLV5r() == MethodDescriptor$MethodType.UNARY || o000ooo.DxDJysLV5r() == MethodDescriptor$MethodType.SERVER_STREAMING) ? true : z;
        this.callOptions = oyIbF7L6XB;
        this.clientStreamProvider = o0000oo0;
        this.deadlineCancellationExecutor = scheduledExecutorService;
        C7767Wja3o2vx62.DxDJysLV5r();
    }

    public final void BsUTWEAMAI(C7556OooO0Oo oooO0Oo, o0OO00O o0oo00o) {
        C7767Wja3o2vx62.SJowARcXwM();
        try {
            C7767Wja3o2vx62.HISPj7KHQ7();
            OooOOO0(oooO0Oo, o0oo00o);
            C7767Wja3o2vx62.cWbN6pumKk();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void DxDJysLV5r(Object obj) {
        C7767Wja3o2vx62.SJowARcXwM();
        try {
            C7767Wja3o2vx62.HISPj7KHQ7();
            OooO(obj);
            C7767Wja3o2vx62.cWbN6pumKk();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void HISPj7KHQ7(String str, Throwable th) {
        C7767Wja3o2vx62.SJowARcXwM();
        try {
            C7767Wja3o2vx62.HISPj7KHQ7();
            OooO0o(str, th);
            C7767Wja3o2vx62.cWbN6pumKk();
            return;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    public final void OooO(Object obj) {
        C5505OooOOO0.OoooOoO(this.stream != null, "Not started");
        C5505OooOOO0.OoooOoO(!this.cancelCalled, "call was cancelled");
        C5505OooOOO0.OoooOoO(!this.halfCloseCalled, "call was half-closed");
        try {
            C9619OooOooO oooOooO = this.stream;
            if (oooOooO instanceof o0O0ooO) {
                ((o0O0ooO) oooOooO).OoooO0(obj);
            } else {
                oooOooO.OooOOO(this.method.cWbN6pumKk(obj));
            }
            if (!this.unaryRequest) {
                this.stream.flush();
            }
        } catch (RuntimeException e) {
            this.stream.SJowARcXwM(C7622o0000oO.Wja3o2vx62.OooO0O0(e).OooO0OO("Failed to stream message"));
        } catch (Error e2) {
            this.stream.SJowARcXwM(C7622o0000oO.Wja3o2vx62.OooO0OO("Client sendMessage() failed with Error"));
            throw e2;
        }
    }

    public final void OooO0o(String str, Throwable th) {
        if (str == null && th == null) {
            th = new CancellationException("Cancelled without a message or cause");
            log.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th);
        }
        if (!this.cancelCalled) {
            this.cancelCalled = true;
            try {
                if (this.stream != null) {
                    C7622o0000oO o0000oo = C7622o0000oO.Wja3o2vx62;
                    C7622o0000oO OooO0OO = str != null ? o0000oo.OooO0OO(str) : o0000oo.OooO0OO("Call cancelled without message");
                    if (th != null) {
                        OooO0OO = OooO0OO.OooO0O0(th);
                    }
                    this.stream.SJowARcXwM(OooO0OO);
                }
                OooO0oo();
            } catch (Throwable th2) {
                OooO0oo();
                throw th2;
            }
        }
    }

    public final C7575OooOo0o OooO0oO() {
        C7575OooOo0o DxDJysLV5r = this.callOptions.DxDJysLV5r();
        this.context.getClass();
        if (DxDJysLV5r == null) {
            return null;
        }
        return DxDJysLV5r;
    }

    public final void OooO0oo() {
        this.context.getClass();
        ScheduledFuture<?> scheduledFuture = this.deadlineCancellationFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    public final void OooOO0(C7567OooOOOo oooOOOo) {
        this.compressorRegistry = oooOOOo;
    }

    public final void OooOO0O(C7576OooOoO oooOoO) {
        this.decompressorRegistry = oooOoO;
    }

    public final void OooOO0o(boolean z) {
        this.fullStreamDecompression = z;
    }

    public final void OooOOO0(C7556OooO0Oo oooO0Oo, o0OO00O o0oo00o) {
        C7566OooOOOO oooOOOO;
        C9619OooOooO oooOooO;
        C7611OyIbF7L6XB oyIbF7L6XB;
        C7556OooO0Oo oooO0Oo2 = oooO0Oo;
        o0OO00O o0oo00o2 = o0oo00o;
        boolean z = true;
        C5505OooOOO0.OoooOoO(this.stream == null, "Already started");
        C5505OooOOO0.OoooOoO(!this.cancelCalled, "call was cancelled");
        this.context.getClass();
        C7611OyIbF7L6XB oyIbF7L6XB2 = this.callOptions;
        C7613SJowARcXwM sJowARcXwM = o000O000.cWbN6pumKk;
        o000O000 o000o000 = (o000O000) oyIbF7L6XB2.SJowARcXwM(sJowARcXwM);
        if (o000o000 != null) {
            Long l = o000o000.HISPj7KHQ7;
            if (l != null) {
                C7575OooOo0o HISPj7KHQ7 = C7575OooOo0o.HISPj7KHQ7(l.longValue(), TimeUnit.NANOSECONDS);
                C7575OooOo0o DxDJysLV5r = this.callOptions.DxDJysLV5r();
                if (DxDJysLV5r == null || HISPj7KHQ7.compareTo(DxDJysLV5r) < 0) {
                    C7611OyIbF7L6XB oyIbF7L6XB3 = this.callOptions;
                    oyIbF7L6XB3.getClass();
                    C7615cWbN6pumKk OooO0O0 = C7611OyIbF7L6XB.OooO0O0(oyIbF7L6XB3);
                    OooO0O0.HISPj7KHQ7 = HISPj7KHQ7;
                    this.callOptions = new C7611OyIbF7L6XB(OooO0O0);
                }
            }
            Boolean bool = o000o000.Wja3o2vx62;
            if (bool != null) {
                if (bool.booleanValue()) {
                    C7611OyIbF7L6XB oyIbF7L6XB4 = this.callOptions;
                    oyIbF7L6XB4.getClass();
                    C7615cWbN6pumKk OooO0O02 = C7611OyIbF7L6XB.OooO0O0(oyIbF7L6XB4);
                    OooO0O02.SJowARcXwM = Boolean.TRUE;
                    oyIbF7L6XB = new C7611OyIbF7L6XB(OooO0O02);
                } else {
                    C7611OyIbF7L6XB oyIbF7L6XB5 = this.callOptions;
                    oyIbF7L6XB5.getClass();
                    C7615cWbN6pumKk OooO0O03 = C7611OyIbF7L6XB.OooO0O0(oyIbF7L6XB5);
                    OooO0O03.SJowARcXwM = Boolean.FALSE;
                    oyIbF7L6XB = new C7611OyIbF7L6XB(OooO0O03);
                }
                this.callOptions = oyIbF7L6XB;
            }
            Integer num = o000o000.eyd3OXAZgV;
            if (num != null) {
                Integer R7N8DF4OVS = this.callOptions.R7N8DF4OVS();
                if (R7N8DF4OVS != null) {
                    C7611OyIbF7L6XB oyIbF7L6XB6 = this.callOptions;
                    int min = Math.min(R7N8DF4OVS.intValue(), num.intValue());
                    oyIbF7L6XB6.getClass();
                    C5505OooOOO0.Oooo0OO(min, "invalid maxsize %s", min >= 0);
                    C7615cWbN6pumKk OooO0O04 = C7611OyIbF7L6XB.OooO0O0(oyIbF7L6XB6);
                    OooO0O04.OyIbF7L6XB = Integer.valueOf(min);
                    this.callOptions = new C7611OyIbF7L6XB(OooO0O04);
                } else {
                    C7611OyIbF7L6XB oyIbF7L6XB7 = this.callOptions;
                    int intValue = num.intValue();
                    oyIbF7L6XB7.getClass();
                    C5505OooOOO0.Oooo0OO(intValue, "invalid maxsize %s", intValue >= 0);
                    C7615cWbN6pumKk OooO0O05 = C7611OyIbF7L6XB.OooO0O0(oyIbF7L6XB7);
                    OooO0O05.OyIbF7L6XB = num;
                    this.callOptions = new C7611OyIbF7L6XB(OooO0O05);
                }
            }
            Integer num2 = o000o000.DxDJysLV5r;
            if (num2 != null) {
                Integer cWbN6pumKk = this.callOptions.cWbN6pumKk();
                if (cWbN6pumKk != null) {
                    C7611OyIbF7L6XB oyIbF7L6XB8 = this.callOptions;
                    int min2 = Math.min(cWbN6pumKk.intValue(), num2.intValue());
                    oyIbF7L6XB8.getClass();
                    if (min2 < 0) {
                        z = false;
                    }
                    C5505OooOOO0.Oooo0OO(min2, "invalid maxsize %s", z);
                    C7615cWbN6pumKk OooO0O06 = C7611OyIbF7L6XB.OooO0O0(oyIbF7L6XB8);
                    OooO0O06.OooO00o = Integer.valueOf(min2);
                    this.callOptions = new C7611OyIbF7L6XB(OooO0O06);
                } else {
                    C7611OyIbF7L6XB oyIbF7L6XB9 = this.callOptions;
                    int intValue2 = num2.intValue();
                    oyIbF7L6XB9.getClass();
                    if (intValue2 < 0) {
                        z = false;
                    }
                    C5505OooOOO0.Oooo0OO(intValue2, "invalid maxsize %s", z);
                    C7615cWbN6pumKk OooO0O07 = C7611OyIbF7L6XB.OooO0O0(oyIbF7L6XB9);
                    OooO0O07.OooO00o = num2;
                    this.callOptions = new C7611OyIbF7L6XB(OooO0O07);
                }
            }
        }
        String Wja3o2vx62 = this.callOptions.Wja3o2vx62();
        C7566OooOOOO oooOOOO2 = C7563OooOO0o.Wja3o2vx62;
        if (Wja3o2vx62 != null) {
            C7566OooOOOO Wja3o2vx622 = this.compressorRegistry.Wja3o2vx62(Wja3o2vx62);
            if (Wja3o2vx622 == null) {
                this.stream = C9674o000O0oo.o0000OO;
                this.callExecutor.execute(new C9612OooOo0O(this, oooO0Oo2, Wja3o2vx62));
                return;
            }
            oooOOOO = Wja3o2vx622;
        } else {
            oooOOOO = oooOOOO2;
        }
        C7576OooOoO oooOoO = this.decompressorRegistry;
        boolean z2 = this.fullStreamDecompression;
        o0oo00o2.Wja3o2vx62(oo000o.R7N8DF4OVS);
        o00oO0O o00oo0o = oo000o.Wja3o2vx62;
        o0oo00o2.Wja3o2vx62(o00oo0o);
        if (oooOOOO != oooOOOO2) {
            o0oo00o2.cWbN6pumKk(o00oo0o, oooOOOO.HISPj7KHQ7());
        }
        o0OOO0o o0ooo0o = oo000o.eyd3OXAZgV;
        o0oo00o2.Wja3o2vx62(o0ooo0o);
        byte[] Wja3o2vx623 = oooOoO.Wja3o2vx62();
        if (Wja3o2vx623.length != 0) {
            o0oo00o2.cWbN6pumKk(o0ooo0o, Wja3o2vx623);
        }
        o0oo00o2.Wja3o2vx62(oo000o.DxDJysLV5r);
        o0OOO0o o0ooo0o2 = oo000o.BsUTWEAMAI;
        o0oo00o2.Wja3o2vx62(o0ooo0o2);
        if (z2) {
            o0oo00o2.cWbN6pumKk(o0ooo0o2, FULL_STREAM_DECOMPRESSION_ENCODINGS);
        }
        C7575OooOo0o OooO0oO = OooO0oO();
        if (OooO0oO == null || !OooO0oO.BsUTWEAMAI()) {
            this.context.getClass();
            C7575OooOo0o DxDJysLV5r2 = this.callOptions.DxDJysLV5r();
            Logger logger = log;
            if (logger.isLoggable(Level.FINE) && OooO0oO != null && OooO0oO.equals((Object) null)) {
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long max = Math.max(0, OooO0oO.R7N8DF4OVS(timeUnit));
                Locale locale = Locale.US;
                StringBuilder sb = new StringBuilder(C0810OooO0o.OooO0oO("Call timeout set to '", "' ns, due to context deadline.", max));
                if (DxDJysLV5r2 == null) {
                    sb.append(" Explicit call timeout was not set.");
                } else {
                    sb.append(" Explicit call timeout was '" + DxDJysLV5r2.R7N8DF4OVS(timeUnit) + "' ns.");
                }
                logger.fine(sb.toString());
            }
            C9614OooOoO oooOoO2 = this.clientStreamProvider;
            o000OOo o000ooo = this.method;
            C7611OyIbF7L6XB oyIbF7L6XB10 = this.callOptions;
            C7573OooOo00 oooOo00 = this.context;
            o0000OO0 o0000oo0 = (o0000OO0) oooOoO2;
            if (!o0000oo0.Wja3o2vx62.retryEnabled) {
                Oooo000 HISPj7KHQ72 = o0000oo0.HISPj7KHQ7(new C9687o000Oooo(o000ooo, o0oo00o2, oyIbF7L6XB10));
                C7573OooOo00 HISPj7KHQ73 = oooOo00.HISPj7KHQ7();
                try {
                    oooOooO = HISPj7KHQ72.R7N8DF4OVS(o000ooo, o0oo00o2, oyIbF7L6XB10, oo000o.DxDJysLV5r(oyIbF7L6XB10, o0oo00o2, 0, false));
                    oooOo00.eyd3OXAZgV(HISPj7KHQ73);
                } catch (Throwable th) {
                    Throwable th2 = th;
                    oooOo00.eyd3OXAZgV(HISPj7KHQ73);
                    throw th2;
                }
            } else {
                o000O000 o000o0002 = (o000O000) oyIbF7L6XB10.SJowARcXwM(sJowARcXwM);
                oooOooO = new o0000O(o0000oo0, o000ooo, o0oo00o, oyIbF7L6XB10, o000o0002 == null ? null : o000o0002.BsUTWEAMAI, o000o0002 == null ? null : o000o0002.R7N8DF4OVS, oooOo00);
            }
            this.stream = oooOooO;
        } else {
            C7562OooOO0O[] DxDJysLV5r3 = oo000o.DxDJysLV5r(this.callOptions, o0oo00o2, 0, false);
            C7575OooOo0o DxDJysLV5r4 = this.callOptions.DxDJysLV5r();
            this.context.getClass();
            String str = DxDJysLV5r4 == null ? "Context" : "CallOptions";
            Long l2 = (Long) this.callOptions.SJowARcXwM(C7562OooOO0O.HISPj7KHQ7);
            double d = NANO_TO_SECS;
            this.stream = new C9645Oooooo(C7622o0000oO.DxDJysLV5r.OooO0OO(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", new Object[]{str, Double.valueOf(((double) OooO0oO.R7N8DF4OVS(TimeUnit.NANOSECONDS)) / d), Double.valueOf(l2 == null ? 0.0d : ((double) l2.longValue()) / d)})), DxDJysLV5r3);
        }
        if (this.callExecutorIsDirect) {
            this.stream.OooO0O0();
        }
        if (this.callOptions.HISPj7KHQ7() != null) {
            this.stream.OooO(this.callOptions.HISPj7KHQ7());
        }
        if (this.callOptions.R7N8DF4OVS() != null) {
            this.stream.DxDJysLV5r(this.callOptions.R7N8DF4OVS().intValue());
        }
        if (this.callOptions.cWbN6pumKk() != null) {
            this.stream.R7N8DF4OVS(this.callOptions.cWbN6pumKk().intValue());
        }
        if (OooO0oO != null) {
            this.stream.OooOO0(OooO0oO);
        }
        this.stream.BsUTWEAMAI(oooOOOO);
        boolean z3 = this.fullStreamDecompression;
        if (z3) {
            this.stream.OooO0OO(z3);
        }
        this.stream.OooOO0o(this.decompressorRegistry);
        this.channelCallsTracer.Wja3o2vx62();
        this.stream.cWbN6pumKk(new C9615OooOoO0(this, oooO0Oo2));
        C7573OooOo00 oooOo002 = this.context;
        C9616OooOoOO oooOoOO = this.cancellationListener;
        Executor HISPj7KHQ74 = cWbN6pumKk.HISPj7KHQ7();
        oooOo002.getClass();
        if (oooOoOO == null) {
            throw new NullPointerException("cancellationListener");
        } else if (HISPj7KHQ74 != null) {
            if (OooO0oO != null) {
                this.context.getClass();
                if (!OooO0oO.equals((Object) null) && this.deadlineCancellationExecutor != null) {
                    TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                    long R7N8DF4OVS2 = OooO0oO.R7N8DF4OVS(timeUnit2);
                    this.deadlineCancellationFuture = this.deadlineCancellationExecutor.schedule(new o0000O00(new C9618OooOoo0(this, R7N8DF4OVS2)), R7N8DF4OVS2, timeUnit2);
                }
            }
            if (this.cancelListenersShouldBeRemoved) {
                OooO0oo();
            }
        } else {
            throw new NullPointerException("executor");
        }
    }

    public final void Wja3o2vx62() {
        C7767Wja3o2vx62.SJowARcXwM();
        try {
            C7767Wja3o2vx62.HISPj7KHQ7();
            C5505OooOOO0.OoooOoO(this.stream != null, "Not started");
            C5505OooOOO0.OoooOoO(!this.cancelCalled, "call was cancelled");
            C5505OooOOO0.OoooOoO(!this.halfCloseCalled, "call already half-closed");
            this.halfCloseCalled = true;
            this.stream.OooOO0O();
            C7767Wja3o2vx62.cWbN6pumKk();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void eyd3OXAZgV() {
        C7767Wja3o2vx62.SJowARcXwM();
        try {
            C7767Wja3o2vx62.HISPj7KHQ7();
            C5505OooOOO0.OoooOoO(this.stream != null, "Not started");
            this.stream.request();
            C7767Wja3o2vx62.cWbN6pumKk();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.method, "method");
        return o000oOoO.toString();
    }
}
