package oOOO0O0O.o00oO0O;

import androidx.compose.runtime.DxDJysLV5r;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oO0o.C3000OooO0O0;
import oOOO0O0O.o00oO0o.C3001OooO0OO;
import oOOO0O0O.o00oO0o.C3002OooO0Oo;
import oOOO0O0O.o00oO0o.C3025OooOoo;
import oOOO0O0O.o00oO0o.C3033Oooo0OO;
import oOOO0O0O.o00oO0o.C3035Oooo0o0;
import oOOO0O0O.o00oO0o.C3055OoooooO;
import oOOO0O0O.o00oO0o.C3060Wja3o2vx62;
import oOOO0O0O.o00oO0o.o00000O0;
import oOOO0O0O.o0O0O00.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oO0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2987Wja3o2vx62 {
    private static final int invalidGroupLocation = -2;
    private C2960HISPj7KHQ7 changeList;
    private final DxDJysLV5r composer;
    private boolean implicitRootStart = true;
    private int moveCount;
    private int moveFrom = -1;
    private int moveTo = -1;
    private o00000O0 pendingDownNodes = new o00000O0();
    private int pendingUps;
    private int removeFrom = -1;
    private boolean startedGroup;
    private final C3025OooOoo startedGroups = new C3025OooOoo();
    private int writersReaderDelta;

    public C2987Wja3o2vx62(DxDJysLV5r dxDJysLV5r, C2960HISPj7KHQ7 hISPj7KHQ7) {
        this.composer = dxDJysLV5r;
        this.changeList = hISPj7KHQ7;
    }

    public final void BsUTWEAMAI(eyd3OXAZgV eyd3oxazgv, C3060Wja3o2vx62 wja3o2vx62) {
        OooOOO();
        this.changeList.OooO0O0(eyd3oxazgv, wja3o2vx62);
    }

    public final void DxDJysLV5r() {
        OooOOOo(false);
        this.changeList.OooO00o();
    }

    public final void HISPj7KHQ7(C3060Wja3o2vx62 wja3o2vx62, Object obj) {
        this.changeList.cWbN6pumKk(wja3o2vx62, obj);
    }

    public final void OooO(Object obj) {
        OooOOOO();
        this.pendingDownNodes.SJowARcXwM(obj);
    }

    public final void OooO00o() {
        OooOOO();
        if (!this.startedGroups.DxDJysLV5r()) {
            C3000OooO0O0.DxDJysLV5r("Missed recording an endGroup()");
            throw null;
        }
    }

    public final C2960HISPj7KHQ7 OooO0O0() {
        return this.changeList;
    }

    public final boolean OooO0OO() {
        return this.implicitRootStart;
    }

    public final boolean OooO0Oo() {
        return this.composer.OoooO00().OooOO0o() - this.writersReaderDelta < 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0013, code lost:
        r1 = r5.composer.OoooO00();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0o(oOOO0O0O.o00oO0o.C3060Wja3o2vx62 r6, oOOO0O0O.o00oO0o.o00O0O r7) {
        /*
            r5 = this;
            r5.OooOOO()
            r0 = 0
            r5.OooOOOo(r0)
            androidx.compose.runtime.DxDJysLV5r r1 = r5.composer
            oOOO0O0O.o00oO0o.ooOO r1 = r1.OoooO00()
            int r1 = r1.OooOOOO()
            if (r1 <= 0) goto L_0x004e
            androidx.compose.runtime.DxDJysLV5r r1 = r5.composer
            oOOO0O0O.o00oO0o.ooOO r1 = r1.OoooO00()
            int r2 = r1.OooOO0o()
            oOOO0O0O.o00oO0o.OooOoo r3 = r5.startedGroups
            r4 = -2
            int r3 = r3.SJowARcXwM(r4)
            if (r3 == r2) goto L_0x004e
            boolean r3 = r5.startedGroup
            r4 = 1
            if (r3 != 0) goto L_0x0039
            boolean r3 = r5.implicitRootStart
            if (r3 == 0) goto L_0x0039
            r5.OooOOOo(r0)
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r3 = r5.changeList
            r3.OooO0oo()
            r5.startedGroup = r4
        L_0x0039:
            if (r2 <= 0) goto L_0x004e
            oOOO0O0O.o00oO0o.Wja3o2vx62 r1 = r1.HISPj7KHQ7(r2)
            oOOO0O0O.o00oO0o.OooOoo r3 = r5.startedGroups
            r3.OooO00o(r2)
            r5.OooOOOo(r0)
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r0 = r5.changeList
            r0.OooO0oO(r1)
            r5.startedGroup = r4
        L_0x004e:
            r5.OooOOOO()
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r0 = r5.changeList
            r0.OooOO0(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0O.C2987Wja3o2vx62.OooO0o(oOOO0O0O.o00oO0o.Wja3o2vx62, oOOO0O0O.o00oO0o.o00O0O):void");
    }

    public final void OooO0o0(C2960HISPj7KHQ7 hISPj7KHQ7, eyd3OXAZgV eyd3oxazgv) {
        this.changeList.OooO(hISPj7KHQ7, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0013, code lost:
        r1 = r5.composer.OoooO00();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oO(oOOO0O0O.o00oO0o.C3060Wja3o2vx62 r6, oOOO0O0O.o00oO0o.o00O0O r7, oOOO0O0O.o00oO0O.C2989eyd3OXAZgV r8) {
        /*
            r5 = this;
            r5.OooOOO()
            r0 = 0
            r5.OooOOOo(r0)
            androidx.compose.runtime.DxDJysLV5r r1 = r5.composer
            oOOO0O0O.o00oO0o.ooOO r1 = r1.OoooO00()
            int r1 = r1.OooOOOO()
            if (r1 <= 0) goto L_0x004e
            androidx.compose.runtime.DxDJysLV5r r1 = r5.composer
            oOOO0O0O.o00oO0o.ooOO r1 = r1.OoooO00()
            int r2 = r1.OooOO0o()
            oOOO0O0O.o00oO0o.OooOoo r3 = r5.startedGroups
            r4 = -2
            int r3 = r3.SJowARcXwM(r4)
            if (r3 == r2) goto L_0x004e
            boolean r3 = r5.startedGroup
            r4 = 1
            if (r3 != 0) goto L_0x0039
            boolean r3 = r5.implicitRootStart
            if (r3 == 0) goto L_0x0039
            r5.OooOOOo(r0)
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r3 = r5.changeList
            r3.OooO0oo()
            r5.startedGroup = r4
        L_0x0039:
            if (r2 <= 0) goto L_0x004e
            oOOO0O0O.o00oO0o.Wja3o2vx62 r1 = r1.HISPj7KHQ7(r2)
            oOOO0O0O.o00oO0o.OooOoo r3 = r5.startedGroups
            r3.OooO00o(r2)
            r5.OooOOOo(r0)
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r0 = r5.changeList
            r0.OooO0oO(r1)
            r5.startedGroup = r4
        L_0x004e:
            r5.OooOOOO()
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r0 = r5.changeList
            r0.OooOO0O(r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0O.C2987Wja3o2vx62.OooO0oO(oOOO0O0O.o00oO0o.Wja3o2vx62, oOOO0O0O.o00oO0o.o00O0O, oOOO0O0O.o00oO0O.eyd3OXAZgV):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0010, code lost:
        r1 = r5.composer.OoooO00();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oo(int r6) {
        /*
            r5 = this;
            r0 = 0
            r5.OooOOOo(r0)
            androidx.compose.runtime.DxDJysLV5r r1 = r5.composer
            oOOO0O0O.o00oO0o.ooOO r1 = r1.OoooO00()
            int r1 = r1.OooOOOO()
            if (r1 <= 0) goto L_0x004b
            androidx.compose.runtime.DxDJysLV5r r1 = r5.composer
            oOOO0O0O.o00oO0o.ooOO r1 = r1.OoooO00()
            int r2 = r1.OooOO0o()
            oOOO0O0O.o00oO0o.OooOoo r3 = r5.startedGroups
            r4 = -2
            int r3 = r3.SJowARcXwM(r4)
            if (r3 == r2) goto L_0x004b
            boolean r3 = r5.startedGroup
            r4 = 1
            if (r3 != 0) goto L_0x0036
            boolean r3 = r5.implicitRootStart
            if (r3 == 0) goto L_0x0036
            r5.OooOOOo(r0)
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r3 = r5.changeList
            r3.OooO0oo()
            r5.startedGroup = r4
        L_0x0036:
            if (r2 <= 0) goto L_0x004b
            oOOO0O0O.o00oO0o.Wja3o2vx62 r1 = r1.HISPj7KHQ7(r2)
            oOOO0O0O.o00oO0o.OooOoo r3 = r5.startedGroups
            r3.OooO00o(r2)
            r5.OooOOOo(r0)
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r0 = r5.changeList
            r0.OooO0oO(r1)
            r5.startedGroup = r4
        L_0x004b:
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r0 = r5.changeList
            r0.OooOO0o(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0O.C2987Wja3o2vx62.OooO0oo(int):void");
    }

    public final void OooOO0(int i, int i2, int i3) {
        if (i3 > 0) {
            int i4 = this.moveCount;
            if (i4 > 0 && this.moveFrom == i - i4 && this.moveTo == i2 - i4) {
                this.moveCount = i4 + i3;
                return;
            }
            OooOOOO();
            this.moveFrom = i;
            this.moveTo = i2;
            this.moveCount = i3;
        }
    }

    public final void OooOO0O(int i) {
        this.writersReaderDelta = (i - this.composer.OoooO00().OooO0O0()) + this.writersReaderDelta;
    }

    public final void OooOO0o(int i) {
        this.writersReaderDelta = i;
    }

    public final void OooOOO() {
        int i = this.pendingUps;
        if (i > 0) {
            this.changeList.OooOoO0(i);
            this.pendingUps = 0;
        }
        if (this.pendingDownNodes.DxDJysLV5r()) {
            this.changeList.OooO0OO(this.pendingDownNodes.OyIbF7L6XB());
            this.pendingDownNodes.HISPj7KHQ7();
        }
    }

    public final void OooOOO0() {
        OooOOOO();
        if (this.pendingDownNodes.DxDJysLV5r()) {
            this.pendingDownNodes.cWbN6pumKk();
        } else {
            this.pendingUps++;
        }
    }

    public final void OooOOOO() {
        int i = this.moveCount;
        if (i > 0) {
            int i2 = this.removeFrom;
            if (i2 >= 0) {
                OooOOO();
                this.changeList.OooOOOo(i2, i);
                this.removeFrom = -1;
            } else {
                int i3 = this.moveTo;
                int i4 = this.moveFrom;
                OooOOO();
                this.changeList.OooOOO0(i3, i4, i);
                this.moveFrom = -1;
                this.moveTo = -1;
            }
            this.moveCount = 0;
        }
    }

    public final void OooOOOo(boolean z) {
        int OooOO0o = z ? this.composer.OoooO00().OooOO0o() : this.composer.OoooO00().OooO0O0();
        int i = OooOO0o - this.writersReaderDelta;
        if (!(i >= 0)) {
            C3000OooO0O0.DxDJysLV5r("Tried to seek backward");
            throw null;
        } else if (i > 0) {
            this.changeList.R7N8DF4OVS(i);
            this.writersReaderDelta = OooOO0o;
        }
    }

    public final void OooOOo(C3055OoooooO ooooooO) {
        this.changeList.OooOOO(ooooooO);
    }

    public final void OooOOo0() {
        OooOOO();
        if (this.startedGroup) {
            OooOoO();
            OyIbF7L6XB();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0010, code lost:
        r1 = r5.composer.OoooO00();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOoo() {
        /*
            r5 = this;
            r0 = 0
            r5.OooOOOo(r0)
            androidx.compose.runtime.DxDJysLV5r r1 = r5.composer
            oOOO0O0O.o00oO0o.ooOO r1 = r1.OoooO00()
            int r1 = r1.OooOOOO()
            if (r1 <= 0) goto L_0x004b
            androidx.compose.runtime.DxDJysLV5r r1 = r5.composer
            oOOO0O0O.o00oO0o.ooOO r1 = r1.OoooO00()
            int r2 = r1.OooOO0o()
            oOOO0O0O.o00oO0o.OooOoo r3 = r5.startedGroups
            r4 = -2
            int r3 = r3.SJowARcXwM(r4)
            if (r3 == r2) goto L_0x004b
            boolean r3 = r5.startedGroup
            r4 = 1
            if (r3 != 0) goto L_0x0036
            boolean r3 = r5.implicitRootStart
            if (r3 == 0) goto L_0x0036
            r5.OooOOOo(r0)
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r3 = r5.changeList
            r3.OooO0oo()
            r5.startedGroup = r4
        L_0x0036:
            if (r2 <= 0) goto L_0x004b
            oOOO0O0O.o00oO0o.Wja3o2vx62 r1 = r1.HISPj7KHQ7(r2)
            oOOO0O0O.o00oO0o.OooOoo r3 = r5.startedGroups
            r3.OooO00o(r2)
            r5.OooOOOo(r0)
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r0 = r5.changeList
            r0.OooO0oO(r1)
            r5.startedGroup = r4
        L_0x004b:
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r0 = r5.changeList
            r0.OooOOOO()
            int r0 = r5.writersReaderDelta
            androidx.compose.runtime.DxDJysLV5r r1 = r5.composer
            oOOO0O0O.o00oO0o.ooOO r1 = r1.OoooO00()
            int r1 = r1.OooO0oO()
            int r1 = r1 + r0
            r5.writersReaderDelta = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0O.C2987Wja3o2vx62.OooOOoo():void");
    }

    public final void OooOo(boolean z) {
        this.implicitRootStart = z;
    }

    public final void OooOo0() {
        this.changeList.OooOOo0();
    }

    public final void OooOo00(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                C3000OooO0O0.DxDJysLV5r("Invalid remove index " + i);
                throw null;
            } else if (this.removeFrom == i) {
                this.moveCount += i2;
            } else {
                OooOOOO();
                this.removeFrom = i;
                this.moveCount = i2;
            }
        }
    }

    public final void OooOo0O() {
        this.startedGroup = false;
        this.startedGroups.HISPj7KHQ7();
        this.writersReaderDelta = 0;
    }

    public final void OooOo0o(C2960HISPj7KHQ7 hISPj7KHQ7) {
        this.changeList = hISPj7KHQ7;
    }

    public final void OooOoO() {
        this.changeList.OooOOoo();
    }

    public final void OooOoO0(Function0 function0) {
        this.changeList.OooOOo(function0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        r1 = r5.composer.OoooO00();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOoOO(int r6) {
        /*
            r5 = this;
            if (r6 <= 0) goto L_0x0052
            r0 = 0
            r5.OooOOOo(r0)
            androidx.compose.runtime.DxDJysLV5r r1 = r5.composer
            oOOO0O0O.o00oO0o.ooOO r1 = r1.OoooO00()
            int r1 = r1.OooOOOO()
            if (r1 <= 0) goto L_0x004d
            androidx.compose.runtime.DxDJysLV5r r1 = r5.composer
            oOOO0O0O.o00oO0o.ooOO r1 = r1.OoooO00()
            int r2 = r1.OooOO0o()
            oOOO0O0O.o00oO0o.OooOoo r3 = r5.startedGroups
            r4 = -2
            int r3 = r3.SJowARcXwM(r4)
            if (r3 == r2) goto L_0x004d
            boolean r3 = r5.startedGroup
            r4 = 1
            if (r3 != 0) goto L_0x0038
            boolean r3 = r5.implicitRootStart
            if (r3 == 0) goto L_0x0038
            r5.OooOOOo(r0)
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r3 = r5.changeList
            r3.OooO0oo()
            r5.startedGroup = r4
        L_0x0038:
            if (r2 <= 0) goto L_0x004d
            oOOO0O0O.o00oO0o.Wja3o2vx62 r1 = r1.HISPj7KHQ7(r2)
            oOOO0O0O.o00oO0o.OooOoo r3 = r5.startedGroups
            r3.OooO00o(r2)
            r5.OooOOOo(r0)
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r0 = r5.changeList
            r0.OooO0oO(r1)
            r5.startedGroup = r4
        L_0x004d:
            oOOO0O0O.o00oO0O.HISPj7KHQ7 r0 = r5.changeList
            r0.OooOo00(r6)
        L_0x0052:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0O.C2987Wja3o2vx62.OooOoOO(int):void");
    }

    public final void OooOoo(Object obj) {
        OooOOOo(false);
        this.changeList.OooOo0O(obj);
    }

    public final void OooOoo0(Object obj, C3060Wja3o2vx62 wja3o2vx62, int i) {
        this.changeList.OooOo0(obj, wja3o2vx62, i);
    }

    public final void OooOooO(Object obj, Function2 function2) {
        OooOOO();
        this.changeList.OooOo0o(obj, function2);
    }

    public final void OooOooo(int i, Object obj) {
        OooOOOo(true);
        this.changeList.OooOo(i, obj);
    }

    public final void OyIbF7L6XB() {
        if (this.startedGroup) {
            OooOOOo(false);
            OooOOOo(false);
            this.changeList.OooO0o0();
            this.startedGroup = false;
        }
    }

    public final void R7N8DF4OVS(Function1 function1, C3001OooO0OO oooO0OO) {
        this.changeList.OooO0Oo(function1, oooO0OO);
    }

    public final void SJowARcXwM() {
        this.changeList.OooO0o();
        this.writersReaderDelta = 0;
    }

    public final void Wja3o2vx62(ArrayList arrayList, eyd3OXAZgV eyd3oxazgv) {
        this.changeList.SJowARcXwM(arrayList, eyd3oxazgv);
    }

    public final void cWbN6pumKk() {
        int OooOO0o = this.composer.OoooO00().OooOO0o();
        if (!(this.startedGroups.SJowARcXwM(-1) <= OooOO0o)) {
            C3000OooO0O0.DxDJysLV5r("Missed recording an endGroup");
            throw null;
        } else if (this.startedGroups.SJowARcXwM(-1) == OooOO0o) {
            OooOOOo(false);
            this.startedGroups.OyIbF7L6XB();
            this.changeList.OooO0o0();
        }
    }

    public final void eyd3OXAZgV(C3033Oooo0OO oooo0OO, C3002OooO0Oo oooO0Oo, C3035Oooo0o0 oooo0o0, C3035Oooo0o0 oooo0o02) {
        this.changeList.OyIbF7L6XB(oooo0OO, oooO0Oo, oooo0o0, oooo0o02);
    }
}
