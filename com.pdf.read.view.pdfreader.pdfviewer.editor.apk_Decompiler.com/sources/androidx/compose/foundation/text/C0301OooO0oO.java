package androidx.compose.foundation.text;

import androidx.compose.runtime.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o00O0O.OooO0O0;
import oOOO0O0O.o00Oo0.C2362SJowARcXwM;
import oOOO0O0O.o00Oo0.C2364cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.foundation.text.OooO0oO  reason: case insensitive filesystem */
public final class C0301OooO0oO {
    private final C3036Oooo0oO drawScopeInvalidation$delegate = BsUTWEAMAI.cWbN6pumKk(Unit.INSTANCE, C3031Oooo00o.o0000OOO);
    private C1174OooO0Oo layoutCoordinates;
    private OooOO0O layoutResult;
    private Function1<? super OooOO0O, Unit> onTextLayout = TextState$onTextLayout$1.INSTANCE;
    private long previousGlobalPosition = eyd3OXAZgV.Zero;
    private C2362SJowARcXwM selectable;
    private final long selectableId;
    private long selectionBackgroundColor = oOOO0O0O.o00000Oo.OooOO0O.Unspecified;
    private OooO0O0 textDelegate;

    public C0301OooO0oO(OooO0O0 oooO0O0, long j) {
        this.textDelegate = oooO0O0;
        this.selectableId = j;
    }

    public final long BsUTWEAMAI() {
        return this.previousGlobalPosition;
    }

    public final Function1 DxDJysLV5r() {
        return this.onTextLayout;
    }

    public final void HISPj7KHQ7() {
        this.drawScopeInvalidation$delegate.getValue();
        Unit unit = Unit.INSTANCE;
    }

    public final void OooO00o(C1174OooO0Oo oooO0Oo) {
        this.layoutCoordinates = oooO0Oo;
    }

    public final void OooO0O0(OooOO0O oooOO0O) {
        this.drawScopeInvalidation$delegate.setValue(Unit.INSTANCE);
        this.layoutResult = oooOO0O;
    }

    public final void OooO0OO(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "<set-?>");
        this.onTextLayout = function1;
    }

    public final void OooO0Oo(long j) {
        this.previousGlobalPosition = j;
    }

    public final void OooO0o(long j) {
        this.selectionBackgroundColor = j;
    }

    public final void OooO0o0(C2364cWbN6pumKk cwbn6pumkk) {
        this.selectable = cwbn6pumkk;
    }

    public final void OooO0oO(OooO0O0 oooO0O0) {
        this.textDelegate = oooO0O0;
    }

    public final OooO0O0 OyIbF7L6XB() {
        return this.textDelegate;
    }

    public final C2362SJowARcXwM R7N8DF4OVS() {
        return this.selectable;
    }

    public final long SJowARcXwM() {
        return this.selectionBackgroundColor;
    }

    public final C1174OooO0Oo Wja3o2vx62() {
        return this.layoutCoordinates;
    }

    public final long cWbN6pumKk() {
        return this.selectableId;
    }

    public final OooOO0O eyd3OXAZgV() {
        return this.layoutResult;
    }
}
