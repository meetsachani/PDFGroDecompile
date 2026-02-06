package oOOO0O0O.oO00ooOo;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOo0000O.C9703o000oo0;

/* renamed from: oOOO0O0O.oO00ooOo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C7611OyIbF7L6XB {
    public static final C7611OyIbF7L6XB HISPj7KHQ7;
    private final String authority;
    private final String compressorName;
    private final C7612R7N8DF4OVS credentials;
    private final Object[][] customOptions;
    private final C7575OooOo0o deadline;
    private final Executor executor;
    private final Integer maxInboundMessageSize;
    private final Integer maxOutboundMessageSize;
    private final List<C7560OooO0oo> streamTracerFactories;
    private final Boolean waitForReady;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oO00ooOo.cWbN6pumKk] */
    static {
        ? obj = new Object();
        int[] iArr = new int[2];
        iArr[1] = 2;
        iArr[0] = 0;
        obj.R7N8DF4OVS = (Object[][]) Array.newInstance(Object.class, iArr);
        obj.cWbN6pumKk = Collections.emptyList();
        HISPj7KHQ7 = new C7611OyIbF7L6XB(obj);
    }

    public C7611OyIbF7L6XB(C7615cWbN6pumKk cwbn6pumkk) {
        this.deadline = cwbn6pumkk.HISPj7KHQ7;
        this.executor = cwbn6pumkk.Wja3o2vx62;
        this.authority = cwbn6pumkk.eyd3OXAZgV;
        this.credentials = cwbn6pumkk.DxDJysLV5r;
        this.compressorName = cwbn6pumkk.BsUTWEAMAI;
        this.customOptions = cwbn6pumkk.R7N8DF4OVS;
        this.streamTracerFactories = cwbn6pumkk.cWbN6pumKk;
        this.waitForReady = cwbn6pumkk.SJowARcXwM;
        this.maxInboundMessageSize = cwbn6pumkk.OyIbF7L6XB;
        this.maxOutboundMessageSize = cwbn6pumkk.OooO00o;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oO00ooOo.cWbN6pumKk] */
    public static C7615cWbN6pumKk OooO0O0(C7611OyIbF7L6XB oyIbF7L6XB) {
        ? obj = new Object();
        obj.HISPj7KHQ7 = oyIbF7L6XB.deadline;
        obj.Wja3o2vx62 = oyIbF7L6XB.executor;
        obj.eyd3OXAZgV = oyIbF7L6XB.authority;
        obj.DxDJysLV5r = oyIbF7L6XB.credentials;
        obj.BsUTWEAMAI = oyIbF7L6XB.compressorName;
        obj.R7N8DF4OVS = oyIbF7L6XB.customOptions;
        obj.cWbN6pumKk = oyIbF7L6XB.streamTracerFactories;
        obj.SJowARcXwM = oyIbF7L6XB.waitForReady;
        obj.OyIbF7L6XB = oyIbF7L6XB.maxInboundMessageSize;
        obj.OooO00o = oyIbF7L6XB.maxOutboundMessageSize;
        return obj;
    }

    public final Executor BsUTWEAMAI() {
        return this.executor;
    }

    public final C7575OooOo0o DxDJysLV5r() {
        return this.deadline;
    }

    public final String HISPj7KHQ7() {
        return this.authority;
    }

    public final boolean OooO00o() {
        return Boolean.TRUE.equals(this.waitForReady);
    }

    public final C7611OyIbF7L6XB OooO0OO(C7613SJowARcXwM sJowARcXwM, Object obj) {
        C5505OooOOO0.OoooO0O(sJowARcXwM, "key");
        C5505OooOOO0.OoooO0O(obj, "value");
        C7615cWbN6pumKk OooO0O0 = OooO0O0(this);
        int i = 0;
        while (true) {
            Object[][] objArr = this.customOptions;
            if (i >= objArr.length) {
                i = -1;
                break;
            } else if (sJowARcXwM.equals(objArr[i][0])) {
                break;
            } else {
                i++;
            }
        }
        int length = this.customOptions.length;
        int i2 = i == -1 ? 1 : 0;
        int[] iArr = new int[2];
        iArr[1] = 2;
        iArr[0] = length + i2;
        Object[][] objArr2 = (Object[][]) Array.newInstance(Object.class, iArr);
        OooO0O0.R7N8DF4OVS = objArr2;
        Object[][] objArr3 = this.customOptions;
        System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
        if (i == -1) {
            OooO0O0.R7N8DF4OVS[this.customOptions.length] = new Object[]{sJowARcXwM, obj};
        } else {
            OooO0O0.R7N8DF4OVS[i] = new Object[]{sJowARcXwM, obj};
        }
        return new C7611OyIbF7L6XB(OooO0O0);
    }

    public final C7611OyIbF7L6XB OooO0Oo(C9703o000oo0 o000oo0) {
        ArrayList arrayList = new ArrayList(this.streamTracerFactories.size() + 1);
        arrayList.addAll(this.streamTracerFactories);
        arrayList.add(o000oo0);
        C7615cWbN6pumKk OooO0O0 = OooO0O0(this);
        OooO0O0.cWbN6pumKk = Collections.unmodifiableList(arrayList);
        return new C7611OyIbF7L6XB(OooO0O0);
    }

    public final List OyIbF7L6XB() {
        return this.streamTracerFactories;
    }

    public final Integer R7N8DF4OVS() {
        return this.maxInboundMessageSize;
    }

    public final Object SJowARcXwM(C7613SJowARcXwM sJowARcXwM) {
        C5505OooOOO0.OoooO0O(sJowARcXwM, "key");
        int i = 0;
        while (true) {
            Object[][] objArr = this.customOptions;
            if (i >= objArr.length) {
                return sJowARcXwM.defaultValue;
            }
            if (sJowARcXwM.equals(objArr[i][0])) {
                return this.customOptions[i][1];
            }
            i++;
        }
    }

    public final String Wja3o2vx62() {
        return this.compressorName;
    }

    public final Integer cWbN6pumKk() {
        return this.maxOutboundMessageSize;
    }

    public final C7612R7N8DF4OVS eyd3OXAZgV() {
        return this.credentials;
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.deadline, "deadline");
        o000oOoO.eyd3OXAZgV(this.authority, "authority");
        o000oOoO.eyd3OXAZgV(this.credentials, "callCredentials");
        Executor executor2 = this.executor;
        o000oOoO.eyd3OXAZgV(executor2 != null ? executor2.getClass() : null, "executor");
        o000oOoO.eyd3OXAZgV(this.compressorName, "compressorName");
        o000oOoO.eyd3OXAZgV(Arrays.deepToString(this.customOptions), "customOptions");
        o000oOoO.BsUTWEAMAI("waitForReady", OooO00o());
        o000oOoO.eyd3OXAZgV(this.maxInboundMessageSize, "maxInboundMessageSize");
        o000oOoO.eyd3OXAZgV(this.maxOutboundMessageSize, "maxOutboundMessageSize");
        o000oOoO.eyd3OXAZgV(this.streamTracerFactories, "streamTracerFactories");
        return o000oOoO.toString();
    }
}
