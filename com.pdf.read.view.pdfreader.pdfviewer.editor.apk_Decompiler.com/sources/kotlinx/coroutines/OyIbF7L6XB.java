package kotlinx.coroutines;

import com.facebook.internal.AnalyticsEvents;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.HISPj7KHQ7;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8350OooO0o;
import oOOO0O0O.oO0oOoO0.C8352OooO0oO;
import oOOO0O0O.oO0oOoO0.C8353OooO0oo;
import oOOO0O0O.oO0oOoO0.C8354OooOO0;
import oOOO0O0O.oO0oOoO0.C8358OooOOO0;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oOoO0.C8377Oooo0;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oOoO0.C8379Oooo00O;
import oOOO0O0O.oO0oOoO0.C8387OoooO;
import oOOO0O0O.oO0oOoO0.C8391OoooOO0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8396OoooOoo;
import oOOO0O0O.oO0oOoO0.C8398Ooooo0o;
import oOOO0O0O.oO0oOoO0.C8399OooooO0;
import oOOO0O0O.oO0oOoO0.C8401OooooOo;
import oOOO0O0O.oO0oOoO0.C8405Ooooooo;
import oOOO0O0O.oO0oOoO0.C8407R7N8DF4OVS;
import oOOO0O0O.oO0oOoO0.C8413o00o0O;
import oOOO0O0O.oO0oOoO0.C8414o00oO0o;
import oOOO0O0O.oO0oOoO0.o00Oo0;
import oOOO0O0O.oO0oOoO0.o00oO0O;
import oOOO0O0O.oO0oOoO0.oo000o;
import oOOO0O0O.oO0oo00O.C8563OooOO0;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public class OyIbF7L6XB implements C8395OoooOoO, C8353OooO0oo, oo000o {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _parentHandle$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _state$volatile$FU;
    public static final /* synthetic */ int o0000OO0 = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Class<OyIbF7L6XB> cls = OyIbF7L6XB.class;
        Class<Object> cls2 = Object.class;
        _state$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_state$volatile");
        _parentHandle$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_parentHandle$volatile");
    }

    public OyIbF7L6XB(boolean z) {
        this._state$volatile = z ? C8405Ooooooo.EMPTY_ACTIVE : C8405Ooooooo.EMPTY_NEW;
    }

    public static C8352OooO0oO OoooOoo(HISPj7KHQ7 hISPj7KHQ7) {
        while (hISPj7KHQ7.OooO00o()) {
            hISPj7KHQ7 = hISPj7KHQ7.OyIbF7L6XB();
        }
        while (true) {
            hISPj7KHQ7 = hISPj7KHQ7.SJowARcXwM();
            if (!hISPj7KHQ7.OooO00o()) {
                if (hISPj7KHQ7 instanceof C8352OooO0oO) {
                    return (C8352OooO0oO) hISPj7KHQ7;
                }
                if (hISPj7KHQ7 instanceof o00Oo0) {
                    return null;
                }
            }
        }
    }

    public static String Oooooo0(Object obj) {
        if (!(obj instanceof C8401OooooOo)) {
            return obj instanceof C8391OoooOO0 ? ((C8391OoooOO0) obj).isActive() ? "Active" : "New" : obj instanceof C8358OooOOO0 ? AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_COMPLETED;
        }
        C8401OooooOo oooooOo = (C8401OooooOo) obj;
        return oooooOo.DxDJysLV5r() ? "Cancelling" : oooooOo.BsUTWEAMAI() ? "Completing" : "Active";
    }

    public void OooOOO0(Object obj) {
    }

    public void OooOOOO(Object obj) {
        OooOOO0(obj);
    }

    /* JADX WARNING: type inference failed for: r2v7, types: [oOOO0O0O.oO0oOoO0.o00Oo0, kotlinx.coroutines.internal.HISPj7KHQ7] */
    /* JADX WARNING: type inference failed for: r2v10, types: [oOOO0O0O.oO0oOoO0.o00Oo0, kotlinx.coroutines.internal.HISPj7KHQ7] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x005c A[LOOP:2: B:30:0x005c->B:33:0x0067, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x008d A[LOOP:3: B:39:0x008d->B:42:0x0098, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0oOoO0.C8378Oooo000 OooOOOo(boolean r10, boolean r11, kotlin.jvm.functions.Function1 r12) {
        /*
            r9 = this;
            r0 = 0
            if (r10 == 0) goto L_0x0014
            boolean r1 = r12 instanceof oOOO0O0O.oO0oOoO0.C8396OoooOoo
            if (r1 == 0) goto L_0x000b
            r1 = r12
            oOOO0O0O.oO0oOoO0.OoooOoo r1 = (oOOO0O0O.oO0oOoO0.C8396OoooOoo) r1
            goto L_0x000c
        L_0x000b:
            r1 = r0
        L_0x000c:
            if (r1 != 0) goto L_0x0025
            oOOO0O0O.oO0oOoO0.OoooOOo r1 = new oOOO0O0O.oO0oOoO0.OoooOOo
            r1.<init>(r12)
            goto L_0x0025
        L_0x0014:
            boolean r1 = r12 instanceof oOOO0O0O.oO0oOoO0.C8398Ooooo0o
            if (r1 == 0) goto L_0x001c
            r1 = r12
            oOOO0O0O.oO0oOoO0.Ooooo0o r1 = (oOOO0O0O.oO0oOoO0.C8398Ooooo0o) r1
            goto L_0x001d
        L_0x001c:
            r1 = r0
        L_0x001d:
            if (r1 == 0) goto L_0x0020
            goto L_0x0025
        L_0x0020:
            oOOO0O0O.oO0oOoO0.OoooOo0 r1 = new oOOO0O0O.oO0oOoO0.OoooOo0
            r1.<init>(r12)
        L_0x0025:
            r1.o0000OO0 = r9
        L_0x0027:
            java.lang.Object r2 = r9.Oooo0oo()
            boolean r3 = r2 instanceof oOOO0O0O.oO0oOoO0.C8377Oooo0
            if (r3 == 0) goto L_0x006a
            r3 = r2
            oOOO0O0O.oO0oOoO0.Oooo0 r3 = (oOOO0O0O.oO0oOoO0.C8377Oooo0) r3
            boolean r4 = r3.isActive()
            if (r4 == 0) goto L_0x0048
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = _state$volatile$FU
        L_0x003a:
            boolean r3 = r4.compareAndSet(r9, r2, r1)
            if (r3 == 0) goto L_0x0041
            return r1
        L_0x0041:
            java.lang.Object r3 = r4.get(r9)
            if (r3 == r2) goto L_0x003a
            goto L_0x0027
        L_0x0048:
            oOOO0O0O.oO0oOoO0.o00Oo0 r2 = new oOOO0O0O.oO0oOoO0.o00Oo0
            r2.<init>()
            boolean r4 = r3.isActive()
            if (r4 == 0) goto L_0x0055
            r4 = r2
            goto L_0x005a
        L_0x0055:
            oOOO0O0O.oO0oOoO0.OoooO r4 = new oOOO0O0O.oO0oOoO0.OoooO
            r4.<init>(r2)
        L_0x005a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = _state$volatile$FU
        L_0x005c:
            boolean r2 = r5.compareAndSet(r9, r3, r4)
            if (r2 == 0) goto L_0x0063
            goto L_0x0027
        L_0x0063:
            java.lang.Object r2 = r5.get(r9)
            if (r2 == r3) goto L_0x005c
            goto L_0x0027
        L_0x006a:
            boolean r3 = r2 instanceof oOOO0O0O.oO0oOoO0.C8391OoooOO0
            if (r3 == 0) goto L_0x0100
            r3 = r2
            oOOO0O0O.oO0oOoO0.OoooOO0 r3 = (oOOO0O0O.oO0oOoO0.C8391OoooOO0) r3
            oOOO0O0O.oO0oOoO0.o00Oo0 r3 = r3.Wja3o2vx62()
            if (r3 != 0) goto L_0x009b
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.JobNode"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r2, r3)
            r4 = r2
            oOOO0O0O.oO0oOoO0.Ooooo0o r4 = (oOOO0O0O.oO0oOoO0.C8398Ooooo0o) r4
            oOOO0O0O.oO0oOoO0.o00Oo0 r2 = new oOOO0O0O.oO0oOoO0.o00Oo0
            r2.<init>()
            r4.DxDJysLV5r(r2)
            kotlinx.coroutines.internal.HISPj7KHQ7 r5 = r4.SJowARcXwM()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = _state$volatile$FU
        L_0x008d:
            boolean r2 = r6.compareAndSet(r9, r4, r5)
            if (r2 == 0) goto L_0x0094
            goto L_0x0027
        L_0x0094:
            java.lang.Object r2 = r6.get(r9)
            if (r2 == r4) goto L_0x008d
            goto L_0x0027
        L_0x009b:
            oOOO0O0O.oO0oOoO0.o00o0O r4 = oOOO0O0O.oO0oOoO0.C8413o00o0O.o0000OO0
            r5 = 2
            r6 = 1
            if (r10 == 0) goto L_0x00e2
            boolean r7 = r2 instanceof oOOO0O0O.oO0oOoO0.C8401OooooOo
            if (r7 == 0) goto L_0x00e2
            monitor-enter(r2)
            r7 = r2
            oOOO0O0O.oO0oOoO0.OooooOo r7 = (oOOO0O0O.oO0oOoO0.C8401OooooOo) r7     // Catch:{ all -> 0x00bd }
            java.lang.Throwable r7 = r7.eyd3OXAZgV()     // Catch:{ all -> 0x00bd }
            if (r7 == 0) goto L_0x00bf
            boolean r8 = r12 instanceof oOOO0O0O.oO0oOoO0.C8352OooO0oO     // Catch:{ all -> 0x00bd }
            if (r8 == 0) goto L_0x00dc
            r8 = r2
            oOOO0O0O.oO0oOoO0.OooooOo r8 = (oOOO0O0O.oO0oOoO0.C8401OooooOo) r8     // Catch:{ all -> 0x00bd }
            boolean r8 = r8.BsUTWEAMAI()     // Catch:{ all -> 0x00bd }
            if (r8 != 0) goto L_0x00dc
            goto L_0x00bf
        L_0x00bd:
            r10 = move-exception
            goto L_0x00e0
        L_0x00bf:
            r4 = r2
            oOOO0O0O.oO0oOoO0.OoooOO0 r4 = (oOOO0O0O.oO0oOoO0.C8391OoooOO0) r4     // Catch:{ all -> 0x00bd }
            oOOO0O0O.oO0oOoO0.OoooooO r8 = new oOOO0O0O.oO0oOoO0.OoooooO     // Catch:{ all -> 0x00bd }
            r8.<init>(r1, r9, r4)     // Catch:{ all -> 0x00bd }
        L_0x00c7:
            kotlinx.coroutines.internal.HISPj7KHQ7 r4 = r3.OyIbF7L6XB()     // Catch:{ all -> 0x00bd }
            int r4 = r4.OooO0OO(r1, r3, r8)     // Catch:{ all -> 0x00bd }
            if (r4 == r6) goto L_0x00d7
            if (r4 == r5) goto L_0x00d4
            goto L_0x00c7
        L_0x00d4:
            monitor-exit(r2)
            goto L_0x0027
        L_0x00d7:
            if (r7 != 0) goto L_0x00db
            monitor-exit(r2)
            return r1
        L_0x00db:
            r4 = r1
        L_0x00dc:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00bd }
            monitor-exit(r2)
            goto L_0x00e3
        L_0x00e0:
            monitor-exit(r2)
            throw r10
        L_0x00e2:
            r7 = r0
        L_0x00e3:
            if (r7 == 0) goto L_0x00eb
            if (r11 == 0) goto L_0x00ea
            r12.invoke(r7)
        L_0x00ea:
            return r4
        L_0x00eb:
            oOOO0O0O.oO0oOoO0.OoooOO0 r2 = (oOOO0O0O.oO0oOoO0.C8391OoooOO0) r2
            oOOO0O0O.oO0oOoO0.OoooooO r4 = new oOOO0O0O.oO0oOoO0.OoooooO
            r4.<init>(r1, r9, r2)
        L_0x00f2:
            kotlinx.coroutines.internal.HISPj7KHQ7 r2 = r3.OyIbF7L6XB()
            int r2 = r2.OooO0OO(r1, r3, r4)
            if (r2 == r6) goto L_0x00ff
            if (r2 == r5) goto L_0x0027
            goto L_0x00f2
        L_0x00ff:
            return r1
        L_0x0100:
            if (r11 == 0) goto L_0x0111
            boolean r10 = r2 instanceof oOOO0O0O.oO0oOoO0.C8358OooOOO0
            if (r10 == 0) goto L_0x0109
            oOOO0O0O.oO0oOoO0.OooOOO0 r2 = (oOOO0O0O.oO0oOoO0.C8358OooOOO0) r2
            goto L_0x010a
        L_0x0109:
            r2 = r0
        L_0x010a:
            if (r2 == 0) goto L_0x010e
            java.lang.Throwable r0 = r2.HISPj7KHQ7
        L_0x010e:
            r12.invoke(r0)
        L_0x0111:
            oOOO0O0O.oO0oOoO0.o00o0O r10 = oOOO0O0O.oO0oOoO0.C8413o00o0O.o0000OO0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.OyIbF7L6XB.OooOOOo(boolean, boolean, kotlin.jvm.functions.Function1):oOOO0O0O.oO0oOoO0.Oooo000");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005e, code lost:
        r0 = r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOOo(java.lang.Object r10) {
        /*
            r9 = this;
            oOOO0O0O.oO0oo00O.OooOOOo r0 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_ALREADY
            boolean r1 = r9.Oooo0O0()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x003f
        L_0x000c:
            java.lang.Object r0 = r9.Oooo0oo()
            boolean r1 = r0 instanceof oOOO0O0O.oO0oOoO0.C8391OoooOO0
            if (r1 == 0) goto L_0x0036
            boolean r1 = r0 instanceof oOOO0O0O.oO0oOoO0.C8401OooooOo
            if (r1 == 0) goto L_0x0022
            r1 = r0
            oOOO0O0O.oO0oOoO0.OooooOo r1 = (oOOO0O0O.oO0oOoO0.C8401OooooOo) r1
            boolean r1 = r1.BsUTWEAMAI()
            if (r1 == 0) goto L_0x0022
            goto L_0x0036
        L_0x0022:
            oOOO0O0O.oO0oOoO0.OooOOO0 r1 = new oOOO0O0O.oO0oOoO0.OooOOO0
            java.lang.Throwable r4 = r9.OooOoO(r10)
            r1.<init>(r2, r4)
            java.lang.Object r0 = r9.Oooooo(r0, r1)
            oOOO0O0O.oO0oo00O.OooOOOo r1 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_RETRY
            if (r0 == r1) goto L_0x000c
            goto L_0x003a
        L_0x0036:
            oOOO0O0O.oO0oo00O.OooOOOo r0 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_ALREADY
        L_0x003a:
            oOOO0O0O.oO0oo00O.OooOOOo r1 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.HISPj7KHQ7
            if (r0 != r1) goto L_0x003f
            return r3
        L_0x003f:
            oOOO0O0O.oO0oo00O.OooOOOo r1 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_ALREADY
            if (r0 != r1) goto L_0x0101
            r0 = 0
            r1 = r0
        L_0x0047:
            java.lang.Object r4 = r9.Oooo0oo()
            boolean r5 = r4 instanceof oOOO0O0O.oO0oOoO0.C8401OooooOo
            if (r5 == 0) goto L_0x0095
            monitor-enter(r4)
            r5 = r4
            oOOO0O0O.oO0oOoO0.OooooOo r5 = (oOOO0O0O.oO0oOoO0.C8401OooooOo) r5     // Catch:{ all -> 0x0061 }
            boolean r5 = r5.R7N8DF4OVS()     // Catch:{ all -> 0x0061 }
            if (r5 == 0) goto L_0x0063
            oOOO0O0O.oO0oo00O.OooOOOo r10 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.TOO_LATE_TO_CANCEL     // Catch:{ all -> 0x0061 }
            monitor-exit(r4)
        L_0x005e:
            r0 = r10
            goto L_0x0101
        L_0x0061:
            r10 = move-exception
            goto L_0x0093
        L_0x0063:
            r5 = r4
            oOOO0O0O.oO0oOoO0.OooooOo r5 = (oOOO0O0O.oO0oOoO0.C8401OooooOo) r5     // Catch:{ all -> 0x0061 }
            boolean r5 = r5.DxDJysLV5r()     // Catch:{ all -> 0x0061 }
            if (r1 != 0) goto L_0x0070
            java.lang.Throwable r1 = r9.OooOoO(r10)     // Catch:{ all -> 0x0061 }
        L_0x0070:
            r10 = r4
            oOOO0O0O.oO0oOoO0.OooooOo r10 = (oOOO0O0O.oO0oOoO0.C8401OooooOo) r10     // Catch:{ all -> 0x0061 }
            r10.HISPj7KHQ7(r1)     // Catch:{ all -> 0x0061 }
            r10 = r4
            oOOO0O0O.oO0oOoO0.OooooOo r10 = (oOOO0O0O.oO0oOoO0.C8401OooooOo) r10     // Catch:{ all -> 0x0061 }
            java.lang.Throwable r10 = r10.eyd3OXAZgV()     // Catch:{ all -> 0x0061 }
            r1 = r5 ^ 1
            if (r1 == 0) goto L_0x0082
            r0 = r10
        L_0x0082:
            monitor-exit(r4)
            if (r0 == 0) goto L_0x008e
            oOOO0O0O.oO0oOoO0.OooooOo r4 = (oOOO0O0O.oO0oOoO0.C8401OooooOo) r4
            oOOO0O0O.oO0oOoO0.o00Oo0 r10 = r4.Wja3o2vx62()
            r9.Ooooo00(r10, r0)
        L_0x008e:
            oOOO0O0O.oO0oo00O.OooOOOo r10 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_ALREADY
            goto L_0x005e
        L_0x0093:
            monitor-exit(r4)
            throw r10
        L_0x0095:
            boolean r5 = r4 instanceof oOOO0O0O.oO0oOoO0.C8391OoooOO0
            if (r5 == 0) goto L_0x00fb
            if (r1 != 0) goto L_0x009f
            java.lang.Throwable r1 = r9.OooOoO(r10)
        L_0x009f:
            r5 = r4
            oOOO0O0O.oO0oOoO0.OoooOO0 r5 = (oOOO0O0O.oO0oOoO0.C8391OoooOO0) r5
            boolean r6 = r5.isActive()
            if (r6 == 0) goto L_0x00cc
            oOOO0O0O.oO0oOoO0.o00Oo0 r6 = r9.Oooo0OO(r5)
            if (r6 != 0) goto L_0x00af
            goto L_0x0047
        L_0x00af:
            oOOO0O0O.oO0oOoO0.OooooOo r7 = new oOOO0O0O.oO0oOoO0.OooooOo
            r7.<init>(r6, r1)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = _state$volatile$FU
        L_0x00b6:
            boolean r4 = r8.compareAndSet(r9, r5, r7)
            if (r4 == 0) goto L_0x00c4
            r9.Ooooo00(r6, r1)
            oOOO0O0O.oO0oo00O.OooOOOo r10 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_ALREADY
            goto L_0x005e
        L_0x00c4:
            java.lang.Object r4 = r8.get(r9)
            if (r4 == r5) goto L_0x00b6
            goto L_0x0047
        L_0x00cc:
            oOOO0O0O.oO0oOoO0.OooOOO0 r5 = new oOOO0O0O.oO0oOoO0.OooOOO0
            r5.<init>(r2, r1)
            java.lang.Object r5 = r9.Oooooo(r4, r5)
            oOOO0O0O.oO0oo00O.OooOOOo r6 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_ALREADY
            if (r5 == r6) goto L_0x00e3
            oOOO0O0O.oO0oo00O.OooOOOo r4 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_RETRY
            if (r5 == r4) goto L_0x0047
            r0 = r5
            goto L_0x0101
        L_0x00e3:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot happen in "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        L_0x00fb:
            oOOO0O0O.oO0oo00O.OooOOOo r10 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.TOO_LATE_TO_CANCEL
            goto L_0x005e
        L_0x0101:
            oOOO0O0O.oO0oo00O.OooOOOo r10 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_ALREADY
            if (r0 != r10) goto L_0x0109
        L_0x0107:
            r2 = r3
            goto L_0x0119
        L_0x0109:
            oOOO0O0O.oO0oo00O.OooOOOo r10 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.HISPj7KHQ7
            if (r0 != r10) goto L_0x010e
            goto L_0x0107
        L_0x010e:
            oOOO0O0O.oO0oo00O.OooOOOo r10 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.TOO_LATE_TO_CANCEL
            if (r0 != r10) goto L_0x0115
            goto L_0x0119
        L_0x0115:
            r9.OooOOO0(r0)
            goto L_0x0107
        L_0x0119:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.OyIbF7L6XB.OooOOo(java.lang.Object):boolean");
    }

    public final Object OooOOo0(C9872eyd3OXAZgV eyd3oxazgv) {
        Object Oooo0oo;
        do {
            Oooo0oo = Oooo0oo();
            if (!(Oooo0oo instanceof C8391OoooOO0)) {
                if (!(Oooo0oo instanceof C8358OooOOO0)) {
                    return C8405Ooooooo.cWbN6pumKk(Oooo0oo);
                }
                throw ((C8358OooOOO0) Oooo0oo).HISPj7KHQ7;
            }
        } while (OooooOo(Oooo0oo) < 0);
        C8399OooooO0 oooooO0 = new C8399OooooO0(this, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooooO0.OooOO0();
        oooooO0.cWbN6pumKk(new C8379Oooo00O(OooOOOo(false, true, new C8414o00oO0o(oooooO0))));
        Object OooO = oooooO0.OooO();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return OooO;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.util.concurrent.CancellationException} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.concurrent.CancellationException OooOOoo() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.Oooo0oo()
            boolean r1 = r0 instanceof oOOO0O0O.oO0oOoO0.C8401OooooOo
            r2 = 0
            java.lang.String r3 = "Job is still new or active: "
            if (r1 == 0) goto L_0x004c
            oOOO0O0O.oO0oOoO0.OooooOo r0 = (oOOO0O0O.oO0oOoO0.C8401OooooOo) r0
            java.lang.Throwable r0 = r0.eyd3OXAZgV()
            if (r0 == 0) goto L_0x0036
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = " is cancelling"
            java.lang.String r1 = r1.concat(r3)
            boolean r3 = r0 instanceof java.util.concurrent.CancellationException
            if (r3 == 0) goto L_0x0028
            r2 = r0
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L_0x0028:
            if (r2 != 0) goto L_0x0080
            kotlinx.coroutines.JobCancellationException r2 = new kotlinx.coroutines.JobCancellationException
            if (r1 != 0) goto L_0x0032
            java.lang.String r1 = r4.OooOo0O()
        L_0x0032:
            r2.<init>(r1, r0, r4)
            goto L_0x0080
        L_0x0036:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x004c:
            boolean r1 = r0 instanceof oOOO0O0O.oO0oOoO0.C8391OoooOO0
            if (r1 != 0) goto L_0x0081
            boolean r1 = r0 instanceof oOOO0O0O.oO0oOoO0.C8358OooOOO0
            if (r1 == 0) goto L_0x006c
            oOOO0O0O.oO0oOoO0.OooOOO0 r0 = (oOOO0O0O.oO0oOoO0.C8358OooOOO0) r0
            java.lang.Throwable r0 = r0.HISPj7KHQ7
            boolean r1 = r0 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto L_0x005f
            r2 = r0
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L_0x005f:
            if (r2 != 0) goto L_0x0080
            kotlinx.coroutines.JobCancellationException r1 = new kotlinx.coroutines.JobCancellationException
            java.lang.String r2 = r4.OooOo0O()
            r1.<init>(r2, r0, r4)
            r2 = r1
            goto L_0x0080
        L_0x006c:
            kotlinx.coroutines.JobCancellationException r0 = new kotlinx.coroutines.JobCancellationException
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = " has completed normally"
            java.lang.String r1 = r1.concat(r3)
            r0.<init>(r1, r2, r4)
            r2 = r0
        L_0x0080:
            return r2
        L_0x0081:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.OyIbF7L6XB.OooOOoo():java.util.concurrent.CancellationException");
    }

    public boolean OooOo(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return OooOOo(th) && Oooo0();
    }

    public final boolean OooOo0(Throwable th) {
        if (OoooOO0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        C8350OooO0o Oooo0oO = Oooo0oO();
        return (Oooo0oO == null || Oooo0oO == C8413o00o0O.o0000OO0) ? z : Oooo0oO.HISPj7KHQ7(th) || z;
    }

    public void OooOo00(CancellationException cancellationException) {
        OooOOo(cancellationException);
    }

    public String OooOo0O() {
        return "Job was cancelled";
    }

    public final C8350OooO0o OooOo0o(OyIbF7L6XB oyIbF7L6XB) {
        C8378Oooo000 OooOo00 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo00(this, true, new C8352OooO0oO(oyIbF7L6XB), 2);
        C8255OooO0o0.OooOO0O(OooOo00, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (C8350OooO0o) OooOo00;
    }

    public final Throwable OooOoO(Object obj) {
        Throwable th;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) ((oo000o) obj);
        Object Oooo0oo = oyIbF7L6XB.Oooo0oo();
        CancellationException cancellationException = null;
        if (Oooo0oo instanceof C8401OooooOo) {
            th = ((C8401OooooOo) Oooo0oo).eyd3OXAZgV();
        } else if (Oooo0oo instanceof C8358OooOOO0) {
            th = ((C8358OooOOO0) Oooo0oo).HISPj7KHQ7;
        } else if (!(Oooo0oo instanceof C8391OoooOO0)) {
            th = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + Oooo0oo).toString());
        }
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException("Parent job is ".concat(Oooooo0(Oooo0oo)), th, oyIbF7L6XB);
        }
        return cancellationException;
    }

    public final void OooOoO0(C8391OoooOO0 ooooOO0, Object obj) {
        C8350OooO0o Oooo0oO = Oooo0oO();
        if (Oooo0oO != null) {
            Oooo0oO.dispose();
            _parentHandle$volatile$FU.set(this, C8413o00o0O.o0000OO0);
        }
        CompletionHandlerException completionHandlerException = null;
        C8358OooOOO0 oooOOO0 = obj instanceof C8358OooOOO0 ? (C8358OooOOO0) obj : null;
        Throwable th = oooOOO0 != null ? oooOOO0.HISPj7KHQ7 : null;
        if (ooooOO0 instanceof C8398Ooooo0o) {
            try {
                ((C8398Ooooo0o) ooooOO0).OooO0o0(th);
            } catch (Throwable th2) {
                OoooO0(new CompletionHandlerException("Exception in completion handler " + ooooOO0 + " for " + this, th2));
            }
        } else {
            o00Oo0 Wja3o2vx62 = ooooOO0.Wja3o2vx62();
            if (Wja3o2vx62 != null) {
                Object cWbN6pumKk = Wja3o2vx62.cWbN6pumKk();
                C8255OooO0o0.OooOO0O(cWbN6pumKk, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                for (HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) cWbN6pumKk; !hISPj7KHQ7.equals(Wja3o2vx62); hISPj7KHQ7 = hISPj7KHQ7.SJowARcXwM()) {
                    if (hISPj7KHQ7 instanceof C8398Ooooo0o) {
                        C8398Ooooo0o ooooo0o = (C8398Ooooo0o) hISPj7KHQ7;
                        try {
                            ooooo0o.OooO0o0(th);
                        } catch (Throwable th3) {
                            if (completionHandlerException != null) {
                                C6887OooO0oo.OooO0O0(completionHandlerException, th3);
                            } else {
                                completionHandlerException = new CompletionHandlerException("Exception in completion handler " + ooooo0o + " for " + this, th3);
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                    }
                }
                if (completionHandlerException != null) {
                    OoooO0(completionHandlerException);
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x008c A[LOOP:1: B:38:0x008c->B:41:0x0097, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOoo(oOOO0O0O.oO0oOoO0.C8401OooooOo r7, java.lang.Object r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof oOOO0O0O.oO0oOoO0.C8358OooOOO0
            r1 = 0
            if (r0 == 0) goto L_0x0009
            r0 = r8
            oOOO0O0O.oO0oOoO0.OooOOO0 r0 = (oOOO0O0O.oO0oOoO0.C8358OooOOO0) r0
            goto L_0x000a
        L_0x0009:
            r0 = r1
        L_0x000a:
            if (r0 == 0) goto L_0x000e
            java.lang.Throwable r1 = r0.HISPj7KHQ7
        L_0x000e:
            monitor-enter(r7)
            r7.DxDJysLV5r()     // Catch:{ all -> 0x009d }
            java.util.ArrayList r0 = r7.cWbN6pumKk(r1)     // Catch:{ all -> 0x009d }
            java.lang.Throwable r2 = r6.Oooo00o(r7, r0)     // Catch:{ all -> 0x009d }
            if (r2 == 0) goto L_0x0053
            int r3 = r0.size()     // Catch:{ all -> 0x009d }
            r4 = 1
            if (r3 > r4) goto L_0x0024
            goto L_0x0053
        L_0x0024:
            int r3 = r0.size()     // Catch:{ all -> 0x009d }
            java.util.IdentityHashMap r4 = new java.util.IdentityHashMap     // Catch:{ all -> 0x009d }
            r4.<init>(r3)     // Catch:{ all -> 0x009d }
            java.util.Set r3 = java.util.Collections.newSetFromMap(r4)     // Catch:{ all -> 0x009d }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x009d }
        L_0x0035:
            boolean r4 = r0.hasNext()     // Catch:{ all -> 0x009d }
            if (r4 == 0) goto L_0x0053
            java.lang.Object r4 = r0.next()     // Catch:{ all -> 0x009d }
            java.lang.Throwable r4 = (java.lang.Throwable) r4     // Catch:{ all -> 0x009d }
            if (r4 == r2) goto L_0x0035
            if (r4 == r2) goto L_0x0035
            boolean r5 = r4 instanceof java.util.concurrent.CancellationException     // Catch:{ all -> 0x009d }
            if (r5 != 0) goto L_0x0035
            boolean r5 = r3.add(r4)     // Catch:{ all -> 0x009d }
            if (r5 == 0) goto L_0x0035
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r2, r4)     // Catch:{ all -> 0x009d }
            goto L_0x0035
        L_0x0053:
            monitor-exit(r7)
            if (r2 != 0) goto L_0x0057
            goto L_0x0060
        L_0x0057:
            if (r2 != r1) goto L_0x005a
            goto L_0x0060
        L_0x005a:
            oOOO0O0O.oO0oOoO0.OooOOO0 r8 = new oOOO0O0O.oO0oOoO0.OooOOO0
            r0 = 0
            r8.<init>(r0, r2)
        L_0x0060:
            if (r2 == 0) goto L_0x0079
            boolean r0 = r6.OooOo0(r2)
            if (r0 != 0) goto L_0x006e
            boolean r0 = r6.Oooo(r2)
            if (r0 == 0) goto L_0x0079
        L_0x006e:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r8, r0)
            r0 = r8
            oOOO0O0O.oO0oOoO0.OooOOO0 r0 = (oOOO0O0O.oO0oOoO0.C8358OooOOO0) r0
            r0.Wja3o2vx62()
        L_0x0079:
            r6.Ooooo0o(r8)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = _state$volatile$FU
            boolean r1 = r8 instanceof oOOO0O0O.oO0oOoO0.C8391OoooOO0
            if (r1 == 0) goto L_0x008b
            oOOO0O0O.oO0oOoO0.o000oOoO r1 = new oOOO0O0O.oO0oOoO0.o000oOoO
            r2 = r8
            oOOO0O0O.oO0oOoO0.OoooOO0 r2 = (oOOO0O0O.oO0oOoO0.C8391OoooOO0) r2
            r1.<init>(r2)
            goto L_0x008c
        L_0x008b:
            r1 = r8
        L_0x008c:
            boolean r2 = r0.compareAndSet(r6, r7, r1)
            if (r2 == 0) goto L_0x0093
            goto L_0x0099
        L_0x0093:
            java.lang.Object r2 = r0.get(r6)
            if (r2 == r7) goto L_0x008c
        L_0x0099:
            r6.OooOoO0(r7, r8)
            return r8
        L_0x009d:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.OyIbF7L6XB.OooOoo(oOOO0O0O.oO0oOoO0.OooooOo, java.lang.Object):java.lang.Object");
    }

    public final OooO OooOooO() {
        return new OooO(new JobSupport$children$1(this, (C9872eyd3OXAZgV<? super JobSupport$children$1>) null), 2);
    }

    public final Object OooOooo() {
        Object Oooo0oo = Oooo0oo();
        if (!(!(Oooo0oo instanceof C8391OoooOO0))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        } else if (!(Oooo0oo instanceof C8358OooOOO0)) {
            return C8405Ooooooo.cWbN6pumKk(Oooo0oo);
        } else {
            throw ((C8358OooOOO0) Oooo0oo).HISPj7KHQ7;
        }
    }

    public boolean Oooo(Throwable th) {
        return false;
    }

    public boolean Oooo0() {
        return true;
    }

    public final C8378Oooo000 Oooo000(Function1 function1) {
        return OooOOOo(false, true, function1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.Throwable} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Throwable Oooo00o(oOOO0O0O.oO0oOoO0.C8401OooooOo r4, java.util.ArrayList r5) {
        /*
            r3 = this;
            boolean r0 = r5.isEmpty()
            r1 = 0
            if (r0 == 0) goto L_0x0018
            boolean r4 = r4.DxDJysLV5r()
            if (r4 == 0) goto L_0x0017
            kotlinx.coroutines.JobCancellationException r4 = new kotlinx.coroutines.JobCancellationException
            java.lang.String r5 = r3.OooOo0O()
            r4.<init>(r5, r1, r3)
            return r4
        L_0x0017:
            return r1
        L_0x0018:
            java.util.Iterator r4 = r5.iterator()
        L_0x001c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x0030
            java.lang.Object r0 = r4.next()
            r2 = r0
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            boolean r2 = r2 instanceof java.util.concurrent.CancellationException
            r2 = r2 ^ 1
            if (r2 == 0) goto L_0x001c
            goto L_0x0031
        L_0x0030:
            r0 = r1
        L_0x0031:
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            if (r0 == 0) goto L_0x0036
            return r0
        L_0x0036:
            r4 = 0
            java.lang.Object r4 = r5.get(r4)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r0 = r4 instanceof kotlinx.coroutines.TimeoutCancellationException
            if (r0 == 0) goto L_0x005e
            java.util.Iterator r5 = r5.iterator()
        L_0x0045:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0059
            java.lang.Object r0 = r5.next()
            r2 = r0
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            if (r2 == r4) goto L_0x0045
            boolean r2 = r2 instanceof kotlinx.coroutines.TimeoutCancellationException
            if (r2 == 0) goto L_0x0045
            r1 = r0
        L_0x0059:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            if (r1 == 0) goto L_0x005e
            return r1
        L_0x005e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.OyIbF7L6XB.Oooo00o(oOOO0O0O.oO0oOoO0.OooooOo, java.util.ArrayList):java.lang.Throwable");
    }

    public boolean Oooo0O0() {
        return this instanceof C8354OooOO0;
    }

    /* JADX WARNING: type inference failed for: r4v3, types: [oOOO0O0O.oO0oOoO0.o00Oo0, kotlinx.coroutines.internal.HISPj7KHQ7] */
    /* JADX WARNING: type inference failed for: r0v7, types: [oOOO0O0O.oO0oOoO0.o00Oo0, kotlinx.coroutines.internal.HISPj7KHQ7] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025 A[LOOP:0: B:8:0x0025->B:11:0x0030, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0oOoO0.o00Oo0 Oooo0OO(oOOO0O0O.oO0oOoO0.C8391OoooOO0 r4) {
        /*
            r3 = this;
            oOOO0O0O.oO0oOoO0.o00Oo0 r0 = r4.Wja3o2vx62()
            if (r0 != 0) goto L_0x004c
            boolean r0 = r4 instanceof oOOO0O0O.oO0oOoO0.C8377Oooo0
            if (r0 == 0) goto L_0x0010
            oOOO0O0O.oO0oOoO0.o00Oo0 r0 = new oOOO0O0O.oO0oOoO0.o00Oo0
            r0.<init>()
            goto L_0x004c
        L_0x0010:
            boolean r0 = r4 instanceof oOOO0O0O.oO0oOoO0.C8398Ooooo0o
            if (r0 == 0) goto L_0x0034
            r0 = r4
            oOOO0O0O.oO0oOoO0.Ooooo0o r0 = (oOOO0O0O.oO0oOoO0.C8398Ooooo0o) r0
            oOOO0O0O.oO0oOoO0.o00Oo0 r4 = new oOOO0O0O.oO0oOoO0.o00Oo0
            r4.<init>()
            r0.DxDJysLV5r(r4)
            kotlinx.coroutines.internal.HISPj7KHQ7 r1 = r0.SJowARcXwM()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = _state$volatile$FU
        L_0x0025:
            boolean r4 = r2.compareAndSet(r3, r0, r1)
            if (r4 == 0) goto L_0x002c
            goto L_0x0032
        L_0x002c:
            java.lang.Object r4 = r2.get(r3)
            if (r4 == r0) goto L_0x0025
        L_0x0032:
            r0 = 0
            goto L_0x004c
        L_0x0034:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "State should have list: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L_0x004c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.OyIbF7L6XB.Oooo0OO(oOOO0O0O.oO0oOoO0.OoooOO0):oOOO0O0O.oO0oOoO0.o00Oo0");
    }

    public final C8350OooO0o Oooo0oO() {
        return (C8350OooO0o) _parentHandle$volatile$FU.get(this);
    }

    public final Object Oooo0oo() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof C8563OooOO0)) {
                return obj;
            }
            ((C8563OooOO0) obj).HISPj7KHQ7(this);
        }
    }

    public final boolean OoooO() {
        return !(Oooo0oo() instanceof C8391OoooOO0);
    }

    public void OoooO0(CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }

    public final void OoooO0O(C8395OoooOoO ooooOoO) {
        C8413o00o0O o00o0o = C8413o00o0O.o0000OO0;
        if (ooooOoO == null) {
            _parentHandle$volatile$FU.set(this, o00o0o);
            return;
        }
        ooooOoO.start();
        C8350OooO0o OooOo0o = ooooOoO.OooOo0o(this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _parentHandle$volatile$FU;
        atomicReferenceFieldUpdater.set(this, OooOo0o);
        if (OoooO()) {
            OooOo0o.dispose();
            atomicReferenceFieldUpdater.set(this, o00o0o);
        }
    }

    public boolean OoooOO0() {
        return this instanceof C8407R7N8DF4OVS;
    }

    public final boolean OoooOOO(Object obj) {
        Object Oooooo;
        do {
            Oooooo = Oooooo(Oooo0oo(), obj);
            if (Oooooo == C8405Ooooooo.COMPLETING_ALREADY) {
                return false;
            }
            if (Oooooo == C8405Ooooooo.HISPj7KHQ7) {
                return true;
            }
        } while (Oooooo == C8405Ooooooo.COMPLETING_RETRY);
        OooOOO0(Oooooo);
        return true;
    }

    public final Object OoooOOo(Object obj) {
        Object Oooooo;
        do {
            Oooooo = Oooooo(Oooo0oo(), obj);
            if (Oooooo == C8405Ooooooo.COMPLETING_ALREADY) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                C8358OooOOO0 oooOOO0 = obj instanceof C8358OooOOO0 ? (C8358OooOOO0) obj : null;
                if (oooOOO0 != null) {
                    th = oooOOO0.HISPj7KHQ7;
                }
                throw new IllegalStateException(str, th);
            }
        } while (Oooooo == C8405Ooooooo.COMPLETING_RETRY);
        return Oooooo;
    }

    public String OoooOo0() {
        return getClass().getSimpleName();
    }

    public final Object OoooOoO(C9872eyd3OXAZgV eyd3oxazgv) {
        Object Oooo0oo;
        do {
            Oooo0oo = Oooo0oo();
            if (!(Oooo0oo instanceof C8391OoooOO0)) {
                SJowARcXwM.OooOOO0(eyd3oxazgv.getContext());
                return Unit.INSTANCE;
            }
        } while (OooooOo(Oooo0oo) < 0);
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        oooO0O0.cWbN6pumKk(new C8379Oooo00O(OooOOOo(false, true, new o00oO0O(oooO0O0))));
        Object OooO = oooO0O0.OooO();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (OooO != coroutineSingletons) {
            OooO = Unit.INSTANCE;
        }
        return OooO == coroutineSingletons ? OooO : Unit.INSTANCE;
    }

    public final void Ooooo00(o00Oo0 o00oo0, Throwable th) {
        Object cWbN6pumKk = o00oo0.cWbN6pumKk();
        C8255OooO0o0.OooOO0O(cWbN6pumKk, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        CompletionHandlerException completionHandlerException = null;
        for (HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) cWbN6pumKk; !hISPj7KHQ7.equals(o00oo0); hISPj7KHQ7 = hISPj7KHQ7.SJowARcXwM()) {
            if (hISPj7KHQ7 instanceof C8396OoooOoo) {
                C8398Ooooo0o ooooo0o = (C8398Ooooo0o) hISPj7KHQ7;
                try {
                    ooooo0o.OooO0o0(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        C6887OooO0oo.OooO0O0(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + ooooo0o + " for " + this, th2);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            OoooO0(completionHandlerException);
        }
        OooOo0(th);
    }

    public void Ooooo0o(Object obj) {
    }

    public void OooooO0() {
    }

    public final void OooooOO(C8398Ooooo0o ooooo0o) {
        while (true) {
            Object Oooo0oo = Oooo0oo();
            if (Oooo0oo instanceof C8398Ooooo0o) {
                if (Oooo0oo == ooooo0o) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
                    C8377Oooo0 eyd3OXAZgV = C8405Ooooooo.EMPTY_ACTIVE;
                    while (true) {
                        if (!atomicReferenceFieldUpdater.compareAndSet(this, Oooo0oo, eyd3OXAZgV)) {
                            if (atomicReferenceFieldUpdater.get(this) != Oooo0oo) {
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else if ((Oooo0oo instanceof C8391OoooOO0) && ((C8391OoooOO0) Oooo0oo).Wja3o2vx62() != null) {
                ooooo0o.OooO0O0();
                return;
            } else {
                return;
            }
        }
    }

    public final int OooooOo(Object obj) {
        if (obj instanceof C8377Oooo0) {
            if (((C8377Oooo0) obj).isActive()) {
                return 0;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
            C8377Oooo0 eyd3OXAZgV = C8405Ooooooo.EMPTY_ACTIVE;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, eyd3OXAZgV)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            OooooO0();
            return 1;
        } else if (!(obj instanceof C8387OoooO)) {
            return 0;
        } else {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _state$volatile$FU;
            o00Oo0 Wja3o2vx62 = ((C8387OoooO) obj).Wja3o2vx62();
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, Wja3o2vx62)) {
                if (atomicReferenceFieldUpdater2.get(this) != obj) {
                    return -1;
                }
            }
            OooooO0();
            return 1;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00b7, code lost:
        if (r5 == null) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00b9, code lost:
        Ooooo00(r0, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00be, code lost:
        if ((r8 instanceof oOOO0O0O.oO0oOoO0.C8352OooO0oO) == false) goto L_0x00c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00c0, code lost:
        r0 = (oOOO0O0O.oO0oOoO0.C8352OooO0oO) r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00c4, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00c5, code lost:
        if (r0 != null) goto L_0x00d2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00c7, code lost:
        r8 = r8.Wja3o2vx62();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00cb, code lost:
        if (r8 == null) goto L_0x00d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x00cd, code lost:
        r2 = OoooOoo(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00d2, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00d3, code lost:
        if (r2 == null) goto L_0x00ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00e3, code lost:
        if (oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo00(r2.o0000OO, false, new oOOO0O0O.oO0oOoO0.C8400OooooOO(r7, r1, r2, r9), 1) == oOOO0O0O.oO0oOoO0.C8413o00o0O.o0000OO0) goto L_0x00e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x00e8, code lost:
        r2 = OoooOoo(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x00ec, code lost:
        if (r2 != null) goto L_0x00d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:?, code lost:
        return OooOoo(r1, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:?, code lost:
        return oOOO0O0O.oO0oOoO0.C8405Ooooooo.HISPj7KHQ7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Oooooo(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof oOOO0O0O.oO0oOoO0.C8391OoooOO0
            if (r0 != 0) goto L_0x0009
            oOOO0O0O.oO0oo00O.OooOOOo r8 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_ALREADY
            return r8
        L_0x0009:
            boolean r0 = r8 instanceof oOOO0O0O.oO0oOoO0.C8377Oooo0
            if (r0 != 0) goto L_0x0011
            boolean r0 = r8 instanceof oOOO0O0O.oO0oOoO0.C8398Ooooo0o
            if (r0 == 0) goto L_0x0045
        L_0x0011:
            boolean r0 = r8 instanceof oOOO0O0O.oO0oOoO0.C8352OooO0oO
            if (r0 != 0) goto L_0x0045
            boolean r0 = r9 instanceof oOOO0O0O.oO0oOoO0.C8358OooOOO0
            if (r0 != 0) goto L_0x0045
            r0 = r8
            oOOO0O0O.oO0oOoO0.OoooOO0 r0 = (oOOO0O0O.oO0oOoO0.C8391OoooOO0) r0
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = _state$volatile$FU
            boolean r8 = r9 instanceof oOOO0O0O.oO0oOoO0.C8391OoooOO0
            if (r8 == 0) goto L_0x002c
            oOOO0O0O.oO0oOoO0.o000oOoO r8 = new oOOO0O0O.oO0oOoO0.o000oOoO
            r2 = r9
            oOOO0O0O.oO0oOoO0.OoooOO0 r2 = (oOOO0O0O.oO0oOoO0.C8391OoooOO0) r2
            r8.<init>(r2)
            r2 = r8
            goto L_0x002d
        L_0x002c:
            r2 = r9
        L_0x002d:
            boolean r8 = r1.compareAndSet(r7, r0, r2)
            if (r8 == 0) goto L_0x003a
            r7.Ooooo0o(r9)
            r7.OooOoO0(r0, r9)
            return r9
        L_0x003a:
            java.lang.Object r8 = r1.get(r7)
            if (r8 == r0) goto L_0x002d
            oOOO0O0O.oO0oo00O.OooOOOo r8 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_RETRY
            return r8
        L_0x0045:
            oOOO0O0O.oO0oOoO0.OoooOO0 r8 = (oOOO0O0O.oO0oOoO0.C8391OoooOO0) r8
            oOOO0O0O.oO0oOoO0.o00Oo0 r0 = r7.Oooo0OO(r8)
            if (r0 != 0) goto L_0x0053
            oOOO0O0O.oO0oo00O.OooOOOo r8 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_RETRY
            goto L_0x00f2
        L_0x0053:
            boolean r1 = r8 instanceof oOOO0O0O.oO0oOoO0.C8401OooooOo
            r2 = 0
            if (r1 == 0) goto L_0x005c
            r1 = r8
            oOOO0O0O.oO0oOoO0.OooooOo r1 = (oOOO0O0O.oO0oOoO0.C8401OooooOo) r1
            goto L_0x005d
        L_0x005c:
            r1 = r2
        L_0x005d:
            if (r1 != 0) goto L_0x0064
            oOOO0O0O.oO0oOoO0.OooooOo r1 = new oOOO0O0O.oO0oOoO0.OooooOo
            r1.<init>(r0, r2)
        L_0x0064:
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            monitor-enter(r1)
            boolean r4 = r1.BsUTWEAMAI()     // Catch:{ all -> 0x0077 }
            if (r4 == 0) goto L_0x007a
            oOOO0O0O.oO0oo00O.OooOOOo r8 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_ALREADY     // Catch:{ all -> 0x0077 }
            monitor-exit(r1)
            goto L_0x00f2
        L_0x0077:
            r8 = move-exception
            goto L_0x00f3
        L_0x007a:
            r1.SJowARcXwM()     // Catch:{ all -> 0x0077 }
            if (r1 == r8) goto L_0x0094
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = _state$volatile$FU     // Catch:{ all -> 0x0077 }
        L_0x0081:
            boolean r5 = r4.compareAndSet(r7, r8, r1)     // Catch:{ all -> 0x0077 }
            if (r5 == 0) goto L_0x0088
            goto L_0x0094
        L_0x0088:
            java.lang.Object r5 = r4.get(r7)     // Catch:{ all -> 0x0077 }
            if (r5 == r8) goto L_0x0081
            oOOO0O0O.oO0oo00O.OooOOOo r8 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.COMPLETING_RETRY     // Catch:{ all -> 0x0077 }
            monitor-exit(r1)
            goto L_0x00f2
        L_0x0094:
            boolean r4 = r1.DxDJysLV5r()     // Catch:{ all -> 0x0077 }
            boolean r5 = r9 instanceof oOOO0O0O.oO0oOoO0.C8358OooOOO0     // Catch:{ all -> 0x0077 }
            if (r5 == 0) goto L_0x00a0
            r5 = r9
            oOOO0O0O.oO0oOoO0.OooOOO0 r5 = (oOOO0O0O.oO0oOoO0.C8358OooOOO0) r5     // Catch:{ all -> 0x0077 }
            goto L_0x00a1
        L_0x00a0:
            r5 = r2
        L_0x00a1:
            if (r5 == 0) goto L_0x00a8
            java.lang.Throwable r5 = r5.HISPj7KHQ7     // Catch:{ all -> 0x0077 }
            r1.HISPj7KHQ7(r5)     // Catch:{ all -> 0x0077 }
        L_0x00a8:
            java.lang.Throwable r5 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x0077 }
            r6 = 1
            r4 = r4 ^ r6
            if (r4 == 0) goto L_0x00b1
            goto L_0x00b2
        L_0x00b1:
            r5 = r2
        L_0x00b2:
            r3.element = r5     // Catch:{ all -> 0x0077 }
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0077 }
            monitor-exit(r1)
            if (r5 == 0) goto L_0x00bc
            r7.Ooooo00(r0, r5)
        L_0x00bc:
            boolean r0 = r8 instanceof oOOO0O0O.oO0oOoO0.C8352OooO0oO
            if (r0 == 0) goto L_0x00c4
            r0 = r8
            oOOO0O0O.oO0oOoO0.OooO0oO r0 = (oOOO0O0O.oO0oOoO0.C8352OooO0oO) r0
            goto L_0x00c5
        L_0x00c4:
            r0 = r2
        L_0x00c5:
            if (r0 != 0) goto L_0x00d2
            oOOO0O0O.oO0oOoO0.o00Oo0 r8 = r8.Wja3o2vx62()
            if (r8 == 0) goto L_0x00d3
            oOOO0O0O.oO0oOoO0.OooO0oO r2 = OoooOoo(r8)
            goto L_0x00d3
        L_0x00d2:
            r2 = r0
        L_0x00d3:
            if (r2 == 0) goto L_0x00ee
        L_0x00d5:
            oOOO0O0O.oO0oOoO0.OooooOO r8 = new oOOO0O0O.oO0oOoO0.OooooOO
            r8.<init>(r7, r1, r2, r9)
            oOOO0O0O.oO0oOoO0.OooO0oo r0 = r2.o0000OO
            r3 = 0
            oOOO0O0O.oO0oOoO0.Oooo000 r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo00(r0, r3, r8, r6)
            oOOO0O0O.oO0oOoO0.o00o0O r0 = oOOO0O0O.oO0oOoO0.C8413o00o0O.o0000OO0
            if (r8 == r0) goto L_0x00e8
            oOOO0O0O.oO0oo00O.OooOOOo r8 = oOOO0O0O.oO0oOoO0.C8405Ooooooo.HISPj7KHQ7
            goto L_0x00f2
        L_0x00e8:
            oOOO0O0O.oO0oOoO0.OooO0oO r2 = OoooOoo(r2)
            if (r2 != 0) goto L_0x00d5
        L_0x00ee:
            java.lang.Object r8 = r7.OooOoo(r1, r9)
        L_0x00f2:
            return r8
        L_0x00f3:
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.OyIbF7L6XB.Oooooo(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public Object OyIbF7L6XB() {
        return OooOooo();
    }

    public void Wja3o2vx62(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(OooOo0O(), (Throwable) null, this);
        }
        OooOo00(cancellationException);
    }

    public final Object fold(Object obj, Function2 function2) {
        return oOOO0O0O.o00O00O.HISPj7KHQ7.OooOOO0(this, obj, function2);
    }

    public final C9868R7N8DF4OVS get(C9871cWbN6pumKk cwbn6pumkk) {
        return oOOO0O0O.o00O00O.HISPj7KHQ7.OooOOO(this, cwbn6pumkk);
    }

    public final C9871cWbN6pumKk getKey() {
        return C8362OooOOo0.o0000OO;
    }

    public final C8395OoooOoO getParent() {
        C8350OooO0o Oooo0oO = Oooo0oO();
        if (Oooo0oO != null) {
            return Oooo0oO.getParent();
        }
        return null;
    }

    public boolean isActive() {
        Object Oooo0oo = Oooo0oo();
        return (Oooo0oo instanceof C8391OoooOO0) && ((C8391OoooOO0) Oooo0oo).isActive();
    }

    public final C9869SJowARcXwM minusKey(C9871cWbN6pumKk cwbn6pumkk) {
        return oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo0O(this, cwbn6pumkk);
    }

    public final boolean o00000o0() {
        Object Oooo0oo = Oooo0oo();
        return (Oooo0oo instanceof C8358OooOOO0) || ((Oooo0oo instanceof C8401OooooOo) && ((C8401OooooOo) Oooo0oo).DxDJysLV5r());
    }

    public final C9869SJowARcXwM plus(C9869SJowARcXwM sJowARcXwM) {
        return oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo0o(sJowARcXwM, this);
    }

    public final boolean start() {
        int OooooOo;
        do {
            OooooOo = OooooOo(Oooo0oo());
            if (OooooOo == 0) {
                return false;
            }
        } while (OooooOo != 1);
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(OoooOo0() + '{' + Oooooo0(Oooo0oo()) + '}');
        sb.append('@');
        sb.append(C8368OooOo0o.OooOooo(this));
        return sb.toString();
    }
}
