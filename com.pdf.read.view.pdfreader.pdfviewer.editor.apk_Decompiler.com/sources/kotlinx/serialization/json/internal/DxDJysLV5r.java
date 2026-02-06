package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.BsUTWEAMAI;
import kotlinx.serialization.json.HISPj7KHQ7;
import kotlinx.serialization.json.JsonNull;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0oO00o.C8198DxDJysLV5r;
import oOOO0O0O.oO0oO00o.C8199HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8219Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8628OooO0o0;
import oOOO0O0O.oO0ooO0.C8640cWbN6pumKk;
import oOOO0O0O.oO0ooO0O.C8716HISPj7KHQ7;
import oOOO0O0O.oO0ooO0O.C8746Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class DxDJysLV5r {
    private final boolean isLenient;
    /* access modifiers changed from: private */
    @NotNull
    public final C8716HISPj7KHQ7 lexer;
    private int stackDepth;
    private final boolean trailingCommaAllowed;

    public DxDJysLV5r(C8640cWbN6pumKk cwbn6pumkk, C8716HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "configuration");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "lexer");
        this.lexer = hISPj7KHQ7;
        this.isLenient = cwbn6pumkk.OooO0o();
        this.trailingCommaAllowed = cwbn6pumkk.eyd3OXAZgV();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(kotlinx.serialization.json.internal.DxDJysLV5r r12, oOOO0O0O.oO0oO00o.C8221eyd3OXAZgV r13, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            r12.getClass()
            boolean r0 = r14 instanceof kotlinx.serialization.json.internal.JsonTreeReader$readObject$2
            if (r0 == 0) goto L_0x0016
            r0 = r14
            kotlinx.serialization.json.internal.JsonTreeReader$readObject$2 r0 = (kotlinx.serialization.json.internal.JsonTreeReader$readObject$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            kotlinx.serialization.json.internal.JsonTreeReader$readObject$2 r0 = new kotlinx.serialization.json.internal.JsonTreeReader$readObject$2
            r0.<init>(r12, r14)
        L_0x001b:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 6
            r5 = 0
            r6 = 7
            r7 = 4
            r8 = 1
            if (r2 == 0) goto L_0x004a
            if (r2 != r8) goto L_0x0042
            java.lang.Object r12 = r0.L$3
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r0.L$2
            java.util.LinkedHashMap r13 = (java.util.LinkedHashMap) r13
            java.lang.Object r2 = r0.L$1
            kotlinx.serialization.json.internal.DxDJysLV5r r2 = (kotlinx.serialization.json.internal.DxDJysLV5r) r2
            java.lang.Object r9 = r0.L$0
            oOOO0O0O.oO0oO00o.eyd3OXAZgV r9 = (oOOO0O0O.oO0oO00o.C8221eyd3OXAZgV) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            r11 = r9
            r9 = r13
            r13 = r11
            goto L_0x0097
        L_0x0042:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x004a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r14 = r12.lexer
            byte r14 = r14.R7N8DF4OVS(r4)
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r2 = r12.lexer
            byte r2 = r2.OooOO0o()
            if (r2 == r7) goto L_0x00d4
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
        L_0x0060:
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r9 = r12.lexer
            boolean r9 = r9.Wja3o2vx62()
            if (r9 == 0) goto L_0x00b4
            boolean r14 = r12.isLenient
            if (r14 == 0) goto L_0x0073
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r14 = r12.lexer
            java.lang.String r14 = r14.OooO0O0()
            goto L_0x0079
        L_0x0073:
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r14 = r12.lexer
            java.lang.String r14 = r14.OyIbF7L6XB()
        L_0x0079:
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r9 = r12.lexer
            r10 = 5
            r9.R7N8DF4OVS(r10)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            r0.L$0 = r13
            r0.L$1 = r12
            r0.L$2 = r2
            r0.L$3 = r14
            r0.label = r8
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = r13.HISPj7KHQ7(r9, r0)
            if (r9 != r1) goto L_0x0092
            goto L_0x00d3
        L_0x0092:
            r11 = r2
            r2 = r12
            r12 = r14
            r14 = r9
            r9 = r11
        L_0x0097:
            kotlinx.serialization.json.Wja3o2vx62 r14 = (kotlinx.serialization.json.Wja3o2vx62) r14
            r9.put(r12, r14)
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r12 = r2.lexer
            byte r14 = r12.BsUTWEAMAI()
            if (r14 == r7) goto L_0x00b1
            if (r14 != r6) goto L_0x00a9
            r12 = r2
            r2 = r9
            goto L_0x00b4
        L_0x00a9:
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r12 = r2.lexer
            java.lang.String r13 = "Expected end of the object or comma"
            oOOO0O0O.oO0ooO0O.C8716HISPj7KHQ7.OooO0oO(r12, r13, r3, r5, r4)
            throw r5
        L_0x00b1:
            r12 = r2
            r2 = r9
            goto L_0x0060
        L_0x00b4:
            if (r14 != r4) goto L_0x00bc
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r12 = r12.lexer
            r12.R7N8DF4OVS(r6)
            goto L_0x00ce
        L_0x00bc:
            if (r14 != r7) goto L_0x00ce
            boolean r13 = r12.trailingCommaAllowed
            if (r13 == 0) goto L_0x00c8
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r12 = r12.lexer
            r12.R7N8DF4OVS(r6)
            goto L_0x00ce
        L_0x00c8:
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r12 = r12.lexer
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo00o(r12)
            throw r5
        L_0x00ce:
            kotlinx.serialization.json.DxDJysLV5r r1 = new kotlinx.serialization.json.DxDJysLV5r
            r1.<init>(r2)
        L_0x00d3:
            return r1
        L_0x00d4:
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r12 = r12.lexer
            java.lang.String r13 = "Unexpected leading comma"
            oOOO0O0O.oO0ooO0O.C8716HISPj7KHQ7.OooO0oO(r12, r13, r3, r5, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.DxDJysLV5r.Wja3o2vx62(kotlinx.serialization.json.internal.DxDJysLV5r, oOOO0O0O.oO0oO00o.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final BsUTWEAMAI BsUTWEAMAI(boolean z) {
        String OooO0O0 = (this.isLenient || !z) ? this.lexer.OooO0O0() : this.lexer.OyIbF7L6XB();
        return (z || !C8255OooO0o0.OooO0o(OooO0O0, "null")) ? new C8628OooO0o0(OooO0O0, z, (SerialDescriptor) null) : JsonNull.INSTANCE;
    }

    public final HISPj7KHQ7 DxDJysLV5r() {
        byte BsUTWEAMAI = this.lexer.BsUTWEAMAI();
        if (this.lexer.OooOO0o() != 4) {
            ArrayList arrayList = new ArrayList();
            while (this.lexer.Wja3o2vx62()) {
                arrayList.add(eyd3OXAZgV());
                BsUTWEAMAI = this.lexer.BsUTWEAMAI();
                if (BsUTWEAMAI != 4) {
                    C8716HISPj7KHQ7 hISPj7KHQ7 = this.lexer;
                    boolean z = BsUTWEAMAI == 9;
                    int i = hISPj7KHQ7.HISPj7KHQ7;
                    if (!z) {
                        C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, "Expected end of the array or comma", i, (String) null, 4);
                        throw null;
                    }
                }
            }
            if (BsUTWEAMAI == 8) {
                this.lexer.R7N8DF4OVS((byte) 9);
            } else if (BsUTWEAMAI == 4) {
                if (this.trailingCommaAllowed) {
                    this.lexer.R7N8DF4OVS((byte) 9);
                } else {
                    Wja3o2vx62.Oooo00O(this.lexer, "array");
                    throw null;
                }
            }
            return new HISPj7KHQ7(arrayList);
        }
        C8716HISPj7KHQ7.OooO0oO(this.lexer, "Unexpected leading comma", 0, (String) null, 6);
        throw null;
    }

    public final kotlinx.serialization.json.Wja3o2vx62 eyd3OXAZgV() {
        kotlinx.serialization.json.Wja3o2vx62 wja3o2vx62;
        byte OooOO0o = this.lexer.OooOO0o();
        if (OooOO0o == 1) {
            return BsUTWEAMAI(true);
        }
        if (OooOO0o == 0) {
            return BsUTWEAMAI(false);
        }
        if (OooOO0o == 6) {
            int i = this.stackDepth + 1;
            this.stackDepth = i;
            if (i == 200) {
                C8199HISPj7KHQ7 hISPj7KHQ7 = new C8199HISPj7KHQ7(new JsonTreeReader$readDeepRecursive$1(this, (C9872eyd3OXAZgV<? super JsonTreeReader$readDeepRecursive$1>) null));
                Unit unit = Unit.INSTANCE;
                int i2 = C8219Wja3o2vx62.HISPj7KHQ7;
                wja3o2vx62 = (kotlinx.serialization.json.Wja3o2vx62) new C8198DxDJysLV5r(hISPj7KHQ7.HISPj7KHQ7(), unit).Wja3o2vx62();
            } else {
                byte R7N8DF4OVS = this.lexer.R7N8DF4OVS((byte) 6);
                if (this.lexer.OooOO0o() != 4) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (true) {
                        if (!this.lexer.Wja3o2vx62()) {
                            break;
                        }
                        String OooO0O0 = this.isLenient ? this.lexer.OooO0O0() : this.lexer.OyIbF7L6XB();
                        this.lexer.R7N8DF4OVS((byte) 5);
                        linkedHashMap.put(OooO0O0, eyd3OXAZgV());
                        R7N8DF4OVS = this.lexer.BsUTWEAMAI();
                        if (R7N8DF4OVS != 4) {
                            if (R7N8DF4OVS != 7) {
                                C8716HISPj7KHQ7.OooO0oO(this.lexer, "Expected end of the object or comma", 0, (String) null, 6);
                                throw null;
                            }
                        }
                    }
                    if (R7N8DF4OVS == 6) {
                        this.lexer.R7N8DF4OVS((byte) 7);
                    } else if (R7N8DF4OVS == 4) {
                        if (this.trailingCommaAllowed) {
                            this.lexer.R7N8DF4OVS((byte) 7);
                        } else {
                            Wja3o2vx62.Oooo00o(this.lexer);
                            throw null;
                        }
                    }
                    wja3o2vx62 = new kotlinx.serialization.json.DxDJysLV5r(linkedHashMap);
                } else {
                    C8716HISPj7KHQ7.OooO0oO(this.lexer, "Unexpected leading comma", 0, (String) null, 6);
                    throw null;
                }
            }
            this.stackDepth--;
            return wja3o2vx62;
        } else if (OooOO0o == 8) {
            return DxDJysLV5r();
        } else {
            C8716HISPj7KHQ7.OooO0oO(this.lexer, "Cannot read Json element because of unexpected ".concat(C8746Wja3o2vx62.Wja3o2vx62(OooOO0o)), 0, (String) null, 6);
            throw null;
        }
    }
}
