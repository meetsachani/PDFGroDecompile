package oOOO0O0O.oO00ooOo;

import io.grpc.Status$Code;
import io.grpc.StatusException;
import io.grpc.StatusRuntimeException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0Ooo0oO.C5387OooOoO;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO00ooOo.o0000oO  reason: case insensitive filesystem */
public final class C7622o0000oO {
    public static final C7622o0000oO BsUTWEAMAI = Status$Code.PERMISSION_DENIED.toStatus();
    public static final C7622o0000oO DxDJysLV5r = Status$Code.DEADLINE_EXCEEDED.toStatus();
    public static final C7622o0000oO HISPj7KHQ7 = Status$Code.OK.toStatus();
    public static final C7622o0000oO OooO00o = Status$Code.UNAVAILABLE.toStatus();
    public static final o0OOO0o OooO0O0 = new o0OOO0o("grpc-status", false, new C7588Oooo0o(6));
    public static final o0OOO0o OooO0OO;
    public static final C7622o0000oO OyIbF7L6XB = Status$Code.INTERNAL.toStatus();
    public static final C7622o0000oO R7N8DF4OVS = Status$Code.UNAUTHENTICATED.toStatus();
    public static final C7622o0000oO SJowARcXwM = Status$Code.FAILED_PRECONDITION.toStatus();
    /* access modifiers changed from: private */
    public static final List<C7622o0000oO> STATUS_LIST;
    private static final o0Oo0oo STATUS_MESSAGE_MARSHALLER;
    public static final C7622o0000oO Wja3o2vx62 = Status$Code.CANCELLED.toStatus();
    public static final C7622o0000oO cWbN6pumKk = Status$Code.RESOURCE_EXHAUSTED.toStatus();
    public static final C7622o0000oO eyd3OXAZgV = Status$Code.UNKNOWN.toStatus();
    private final Throwable cause;
    private final Status$Code code;
    private final String description;

    /* JADX WARNING: type inference failed for: r0v31, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0Oo0oo] */
    static {
        TreeMap treeMap = new TreeMap();
        Status$Code[] values = Status$Code.values();
        int length = values.length;
        int i = 0;
        while (i < length) {
            Status$Code status$Code = values[i];
            C7622o0000oO o0000oo = (C7622o0000oO) treeMap.put(Integer.valueOf(status$Code.value()), new C7622o0000oO(status$Code, (String) null, (Throwable) null));
            if (o0000oo == null) {
                i++;
            } else {
                throw new IllegalStateException("Code value duplication between " + o0000oo.code.name() + " & " + status$Code.name());
            }
        }
        STATUS_LIST = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        Status$Code.INVALID_ARGUMENT.toStatus();
        Status$Code.NOT_FOUND.toStatus();
        Status$Code.ALREADY_EXISTS.toStatus();
        Status$Code.ABORTED.toStatus();
        Status$Code.OUT_OF_RANGE.toStatus();
        Status$Code.UNIMPLEMENTED.toStatus();
        Status$Code.DATA_LOSS.toStatus();
        ? obj = new Object();
        STATUS_MESSAGE_MARSHALLER = obj;
        OooO0OO = new o0OOO0o("grpc-message", false, obj);
    }

    public C7622o0000oO(Status$Code status$Code, String str, Throwable th) {
        C5505OooOOO0.OoooO0O(status$Code, "code");
        this.code = status$Code;
        this.description = str;
        this.cause = th;
    }

    public static C7622o0000oO BsUTWEAMAI(int i) {
        if (i >= 0) {
            List<C7622o0000oO> list = STATUS_LIST;
            if (i < list.size()) {
                return list.get(i);
            }
        }
        return eyd3OXAZgV.OooO0OO("Unknown code " + i);
    }

    public static String DxDJysLV5r(C7622o0000oO o0000oo) {
        if (o0000oo.description == null) {
            return o0000oo.code.toString();
        }
        return o0000oo.code + ": " + o0000oo.description;
    }

    public static C7622o0000oO R7N8DF4OVS(Throwable th) {
        C5505OooOOO0.OoooO0O(th, "t");
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            if (th2 instanceof StatusException) {
                return ((StatusException) th2).getStatus();
            }
            if (th2 instanceof StatusRuntimeException) {
                return ((StatusRuntimeException) th2).getStatus();
            }
        }
        return eyd3OXAZgV.OooO0O0(th);
    }

    public static C7622o0000oO Wja3o2vx62(byte[] bArr) {
        int i;
        byte b2;
        char c = 0;
        if (bArr.length == 1 && bArr[0] == 48) {
            return HISPj7KHQ7;
        }
        int length = bArr.length;
        if (length != 1) {
            if (length == 2 && (b2 = bArr[0]) >= 48 && b2 <= 57) {
                i = (b2 - 48) * 10;
                c = 1;
            }
            return eyd3OXAZgV.OooO0OO("Unknown code ".concat(new String(bArr, C5391OyIbF7L6XB.HISPj7KHQ7)));
        }
        i = 0;
        byte b3 = bArr[c];
        if (b3 >= 48 && b3 <= 57) {
            int i2 = (b3 - 48) + i;
            List<C7622o0000oO> list = STATUS_LIST;
            if (i2 < list.size()) {
                return list.get(i2);
            }
        }
        return eyd3OXAZgV.OooO0OO("Unknown code ".concat(new String(bArr, C5391OyIbF7L6XB.HISPj7KHQ7)));
    }

    public final boolean OooO00o() {
        return Status$Code.OK == this.code;
    }

    public final C7622o0000oO OooO0O0(Throwable th) {
        return C4651Wja3o2vx62.OooOo00(this.cause, th) ? this : new C7622o0000oO(this.code, this.description, th);
    }

    public final C7622o0000oO OooO0OO(String str) {
        return C4651Wja3o2vx62.OooOo00(this.description, str) ? this : new C7622o0000oO(this.code, str, this.cause);
    }

    public final String OyIbF7L6XB() {
        return this.description;
    }

    public final Status$Code SJowARcXwM() {
        return this.code;
    }

    public final Throwable cWbN6pumKk() {
        return this.cause;
    }

    public final C7622o0000oO eyd3OXAZgV(String str) {
        return str == null ? this : this.description == null ? new C7622o0000oO(this.code, str, this.cause) : new C7622o0000oO(this.code, C0810OooO0o.OooOO0O(new StringBuilder(), this.description, "\n", str), this.cause);
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.code.name(), "code");
        o000oOoO.eyd3OXAZgV(this.description, "description");
        Throwable th = this.cause;
        Object obj = th;
        if (th != null) {
            int i = C5387OooOoO.HISPj7KHQ7;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            obj = stringWriter.toString();
        }
        o000oOoO.eyd3OXAZgV(obj, "cause");
        return o000oOoO.toString();
    }
}
