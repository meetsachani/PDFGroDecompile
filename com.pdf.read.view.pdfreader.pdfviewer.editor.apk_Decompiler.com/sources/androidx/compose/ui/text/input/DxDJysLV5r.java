package androidx.compose.ui.text.input;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o0000oo0.C1368DxDJysLV5r;
import oOOO0O0O.o0000oo0.C1370OooO;
import oOOO0O0O.o0000oo0.C1371OooO00o;
import oOOO0O0O.o0000oo0.C1373OooO0OO;
import oOOO0O0O.o0000oo0.C1374OooO0Oo;
import oOOO0O0O.o0000oo0.C1376OooO0o0;
import oOOO0O0O.o0000oo0.C1379OooOO0;
import oOOO0O0O.o0000oo0.C1388OyIbF7L6XB;
import oOOO0O0O.o000o00.C1576HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;

public final class DxDJysLV5r implements C1370OooO {
    private final C8218SJowARcXwM baseInputConnection$delegate = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.NONE, new TextInputServiceAndroid$baseInputConnection$2(this));
    private boolean editorHasFocus;
    private Rect focusedRect;
    private C1379OooOO0 ic;
    private C1371OooO00o imeOptions = C1371OooO00o.Default;
    private final C1373OooO0OO inputMethodManager;
    /* access modifiers changed from: private */
    public Function1<? super List<? extends C1368DxDJysLV5r>, Unit> onEditCommand = TextInputServiceAndroid$onEditCommand$1.INSTANCE;
    /* access modifiers changed from: private */
    public Function1<? super C1388OyIbF7L6XB, Unit> onImeActionPerformed = TextInputServiceAndroid$onImeActionPerformed$1.INSTANCE;
    private Wja3o2vx62 state = new Wja3o2vx62("", OooOOO0.Zero, 4);
    private final C8515BsUTWEAMAI textInputCommandChannel = C4651Wja3o2vx62.HISPj7KHQ7(Integer.MAX_VALUE, 6, (BufferOverflow) null);
    private final View view;

    public DxDJysLV5r(View view2) {
        C8255OooO0o0.OooOOO0(view2, "view");
        Context context = view2.getContext();
        C8255OooO0o0.OooOO0o(context, "view.context");
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(context);
        this.view = view2;
        this.inputMethodManager = hISPj7KHQ7;
    }

    public static final BaseInputConnection HISPj7KHQ7(DxDJysLV5r dxDJysLV5r) {
        return (BaseInputConnection) dxDJysLV5r.baseInputConnection$delegate.getValue();
    }

    public final View BsUTWEAMAI() {
        return this.view;
    }

    public final C1379OooOO0 DxDJysLV5r(EditorInfo editorInfo) {
        C8255OooO0o0.OooOOO0(editorInfo, "outAttrs");
        if (!this.editorHasFocus) {
            return null;
        }
        C1371OooO00o oooO00o = this.imeOptions;
        Wja3o2vx62 wja3o2vx62 = this.state;
        C8255OooO0o0.OooOOO0(oooO00o, "imeOptions");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "textFieldValue");
        int DxDJysLV5r = oooO00o.DxDJysLV5r();
        int i = 6;
        if (C1388OyIbF7L6XB.OyIbF7L6XB(DxDJysLV5r, C1388OyIbF7L6XB.Default)) {
            if (!oooO00o.R7N8DF4OVS()) {
                i = 0;
            }
        } else if (C1388OyIbF7L6XB.OyIbF7L6XB(DxDJysLV5r, C1388OyIbF7L6XB.None)) {
            i = 1;
        } else if (C1388OyIbF7L6XB.OyIbF7L6XB(DxDJysLV5r, C1388OyIbF7L6XB.Go)) {
            i = 2;
        } else if (C1388OyIbF7L6XB.OyIbF7L6XB(DxDJysLV5r, C1388OyIbF7L6XB.Next)) {
            i = 5;
        } else if (C1388OyIbF7L6XB.OyIbF7L6XB(DxDJysLV5r, C1388OyIbF7L6XB.Previous)) {
            i = 7;
        } else if (C1388OyIbF7L6XB.OyIbF7L6XB(DxDJysLV5r, C1388OyIbF7L6XB.Search)) {
            i = 3;
        } else if (C1388OyIbF7L6XB.OyIbF7L6XB(DxDJysLV5r, C1388OyIbF7L6XB.Send)) {
            i = 4;
        } else if (!C1388OyIbF7L6XB.OyIbF7L6XB(DxDJysLV5r, C1388OyIbF7L6XB.Done)) {
            throw new IllegalStateException("invalid ImeAction".toString());
        }
        editorInfo.imeOptions = i;
        int BsUTWEAMAI = oooO00o.BsUTWEAMAI();
        if (C1376OooO0o0.OooO00o(BsUTWEAMAI, C1376OooO0o0.Text)) {
            editorInfo.inputType = 1;
        } else if (C1376OooO0o0.OooO00o(BsUTWEAMAI, C1376OooO0o0.Ascii)) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (C1376OooO0o0.OooO00o(BsUTWEAMAI, C1376OooO0o0.Number)) {
            editorInfo.inputType = 2;
        } else if (C1376OooO0o0.OooO00o(BsUTWEAMAI, C1376OooO0o0.Phone)) {
            editorInfo.inputType = 3;
        } else if (C1376OooO0o0.OooO00o(BsUTWEAMAI, C1376OooO0o0.Uri)) {
            editorInfo.inputType = 17;
        } else if (C1376OooO0o0.OooO00o(BsUTWEAMAI, C1376OooO0o0.Email)) {
            editorInfo.inputType = 33;
        } else if (C1376OooO0o0.OooO00o(BsUTWEAMAI, C1376OooO0o0.Password)) {
            editorInfo.inputType = 129;
        } else if (C1376OooO0o0.OooO00o(BsUTWEAMAI, C1376OooO0o0.NumberPassword)) {
            editorInfo.inputType = 18;
        } else if (C1376OooO0o0.OooO00o(BsUTWEAMAI, C1376OooO0o0.Decimal)) {
            editorInfo.inputType = 8194;
        } else {
            throw new IllegalStateException("Invalid Keyboard Type".toString());
        }
        if (!oooO00o.R7N8DF4OVS()) {
            int i2 = editorInfo.inputType;
            if ((i2 & 1) == 1) {
                editorInfo.inputType = i2 | 131072;
                if (C1388OyIbF7L6XB.OyIbF7L6XB(oooO00o.DxDJysLV5r(), C1388OyIbF7L6XB.Default)) {
                    editorInfo.imeOptions |= 1073741824;
                }
            }
        }
        if ((editorInfo.inputType & 1) == 1) {
            int eyd3OXAZgV = oooO00o.eyd3OXAZgV();
            if (C1374OooO0Oo.BsUTWEAMAI(eyd3OXAZgV, C1374OooO0Oo.Characters)) {
                editorInfo.inputType |= 4096;
            } else if (C1374OooO0Oo.BsUTWEAMAI(eyd3OXAZgV, C1374OooO0Oo.Words)) {
                editorInfo.inputType |= 8192;
            } else if (C1374OooO0Oo.BsUTWEAMAI(eyd3OXAZgV, C1374OooO0Oo.Sentences)) {
                editorInfo.inputType |= 16384;
            }
            if (oooO00o.Wja3o2vx62()) {
                editorInfo.inputType |= 32768;
            }
        }
        long BsUTWEAMAI2 = wja3o2vx62.BsUTWEAMAI();
        int i3 = OooOOO0.HISPj7KHQ7;
        editorInfo.initialSelStart = (int) (BsUTWEAMAI2 >> 32);
        editorInfo.initialSelEnd = (int) (wja3o2vx62.BsUTWEAMAI() & 4294967295L);
        C1576HISPj7KHQ7.HISPj7KHQ7(editorInfo, wja3o2vx62.R7N8DF4OVS());
        editorInfo.imeOptions |= 33554432;
        C1379OooOO0 oooOO0 = new C1379OooOO0(this.state, new eyd3OXAZgV(this, 12), this.imeOptions.Wja3o2vx62());
        this.ic = oooOO0;
        return oooOO0;
    }

    public final void OooO00o() {
        this.editorHasFocus = false;
        this.onEditCommand = TextInputServiceAndroid$stopInput$1.INSTANCE;
        this.onImeActionPerformed = TextInputServiceAndroid$stopInput$2.INSTANCE;
        this.focusedRect = null;
        this.textInputCommandChannel.SJowARcXwM(TextInputServiceAndroid$TextInputCommand.StopInput);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooO0O0(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof androidx.compose.ui.text.input.TextInputServiceAndroid$textInputCommandEventLoop$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            androidx.compose.ui.text.input.TextInputServiceAndroid$textInputCommandEventLoop$1 r0 = (androidx.compose.ui.text.input.TextInputServiceAndroid$textInputCommandEventLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.ui.text.input.TextInputServiceAndroid$textInputCommandEventLoop$1 r0 = new androidx.compose.ui.text.input.TextInputServiceAndroid$textInputCommandEventLoop$1
            r0.<init>(r10, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r2 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r2
            java.lang.Object r4 = r0.L$0
            androidx.compose.ui.text.input.DxDJysLV5r r4 = (androidx.compose.ui.text.input.DxDJysLV5r) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x004f
        L_0x002f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r11 = r10.textInputCommandChannel
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r11 = r11.iterator()
            r4 = r10
            r2 = r11
        L_0x0042:
            r0.L$0 = r4
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r11 = r2.Wja3o2vx62(r0)
            if (r11 != r1) goto L_0x004f
            return r1
        L_0x004f:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x0111
            java.lang.Object r11 = r2.eyd3OXAZgV()
            androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r11 = (androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand) r11
            android.view.View r5 = r4.view
            boolean r5 = r5.isFocused()
            if (r5 != 0) goto L_0x0071
        L_0x0065:
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r11 = r4.textInputCommandChannel
            java.lang.Object r11 = r11.OooO()
            boolean r11 = r11 instanceof oOOO0O0O.oO0oOooo.C8530SJowARcXwM
            r11 = r11 ^ r3
            if (r11 != 0) goto L_0x0065
            goto L_0x0042
        L_0x0071:
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
        L_0x007b:
            r7 = 0
            if (r11 == 0) goto L_0x00c2
            int[] r8 = androidx.compose.ui.text.input.eyd3OXAZgV.HISPj7KHQ7
            int r9 = r11.ordinal()
            r8 = r8[r9]
            if (r8 == r3) goto L_0x00af
            r9 = 2
            if (r8 == r9) goto L_0x00a8
            r9 = 3
            if (r8 == r9) goto L_0x0092
            r9 = 4
            if (r8 == r9) goto L_0x0092
            goto L_0x00b5
        L_0x0092:
            T r8 = r5.element
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r9)
            if (r8 != 0) goto L_0x00b5
            androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r8 = androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand.ShowKeyboard
            if (r11 != r8) goto L_0x00a1
            r7 = r3
        L_0x00a1:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r7)
            r6.element = r11
            goto L_0x00b5
        L_0x00a8:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r5.element = r11
            r6.element = r11
            goto L_0x00b5
        L_0x00af:
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r5.element = r11
            r6.element = r11
        L_0x00b5:
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r11 = r4.textInputCommandChannel
            java.lang.Object r11 = r11.OooO()
            java.lang.Object r11 = oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB.eyd3OXAZgV(r11)
            androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r11 = (androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand) r11
            goto L_0x007b
        L_0x00c2:
            T r11 = r5.element
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r8)
            if (r11 == 0) goto L_0x00cf
            r4.cWbN6pumKk()
        L_0x00cf:
            T r11 = r6.element
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            if (r11 == 0) goto L_0x0102
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x00f1
            oOOO0O0O.o0000oo0.OooO0OO r11 = r4.inputMethodManager
            android.view.View r6 = r4.view
            androidx.compose.ui.text.input.HISPj7KHQ7 r11 = (androidx.compose.ui.text.input.HISPj7KHQ7) r11
            r11.getClass()
            java.lang.String r8 = "view"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r8)
            android.view.inputmethod.InputMethodManager r11 = r11.HISPj7KHQ7()
            r11.showSoftInput(r6, r7)
            goto L_0x0102
        L_0x00f1:
            oOOO0O0O.o0000oo0.OooO0OO r11 = r4.inputMethodManager
            android.view.View r6 = r4.view
            android.os.IBinder r6 = r6.getWindowToken()
            androidx.compose.ui.text.input.HISPj7KHQ7 r11 = (androidx.compose.ui.text.input.HISPj7KHQ7) r11
            android.view.inputmethod.InputMethodManager r11 = r11.HISPj7KHQ7()
            r11.hideSoftInputFromWindow(r6, r7)
        L_0x0102:
            T r11 = r5.element
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r5)
            if (r11 == 0) goto L_0x0042
            r4.cWbN6pumKk()
            goto L_0x0042
        L_0x0111:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.input.DxDJysLV5r.OooO0O0(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void OooO0OO(Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622) {
        boolean z = !OooOOO0.Wja3o2vx62(this.state.BsUTWEAMAI(), wja3o2vx622.BsUTWEAMAI()) || !C8255OooO0o0.OooO0o(this.state.DxDJysLV5r(), wja3o2vx622.DxDJysLV5r());
        this.state = wja3o2vx622;
        C1379OooOO0 oooOO0 = this.ic;
        if (oooOO0 != null) {
            oooOO0.DxDJysLV5r(wja3o2vx622);
        }
        if (C8255OooO0o0.OooO0o(wja3o2vx62, wja3o2vx622)) {
            if (z) {
                C1373OooO0OO oooO0OO = this.inputMethodManager;
                View view2 = this.view;
                int BsUTWEAMAI = OooOOO0.BsUTWEAMAI(wja3o2vx622.BsUTWEAMAI());
                int DxDJysLV5r = OooOOO0.DxDJysLV5r(wja3o2vx622.BsUTWEAMAI());
                OooOOO0 DxDJysLV5r2 = this.state.DxDJysLV5r();
                int BsUTWEAMAI2 = DxDJysLV5r2 != null ? OooOOO0.BsUTWEAMAI(DxDJysLV5r2.SJowARcXwM()) : -1;
                OooOOO0 DxDJysLV5r3 = this.state.DxDJysLV5r();
                int DxDJysLV5r4 = DxDJysLV5r3 != null ? OooOOO0.DxDJysLV5r(DxDJysLV5r3.SJowARcXwM()) : -1;
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) oooO0OO;
                hISPj7KHQ7.getClass();
                C8255OooO0o0.OooOOO0(view2, "view");
                hISPj7KHQ7.HISPj7KHQ7().updateSelection(view2, BsUTWEAMAI, DxDJysLV5r, BsUTWEAMAI2, DxDJysLV5r4);
            }
        } else if (wja3o2vx62 == null || (C8255OooO0o0.OooO0o(wja3o2vx62.R7N8DF4OVS(), wja3o2vx622.R7N8DF4OVS()) && (!OooOOO0.Wja3o2vx62(wja3o2vx62.BsUTWEAMAI(), wja3o2vx622.BsUTWEAMAI()) || C8255OooO0o0.OooO0o(wja3o2vx62.DxDJysLV5r(), wja3o2vx622.DxDJysLV5r())))) {
            C1379OooOO0 oooOO02 = this.ic;
            if (oooOO02 != null) {
                oooOO02.BsUTWEAMAI(this.state, this.inputMethodManager, this.view);
            }
        } else {
            cWbN6pumKk();
        }
    }

    public final void OyIbF7L6XB(Wja3o2vx62 wja3o2vx62, C1371OooO00o oooO00o, Function1 function1, Function1 function12) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
        C8255OooO0o0.OooOOO0(oooO00o, "imeOptions");
        this.editorHasFocus = true;
        this.state = wja3o2vx62;
        this.imeOptions = oooO00o;
        this.onEditCommand = function1;
        this.onImeActionPerformed = function12;
        this.textInputCommandChannel.SJowARcXwM(TextInputServiceAndroid$TextInputCommand.StartInput);
    }

    public final boolean R7N8DF4OVS() {
        return this.editorHasFocus;
    }

    public final void SJowARcXwM() {
        this.textInputCommandChannel.SJowARcXwM(TextInputServiceAndroid$TextInputCommand.ShowKeyboard);
    }

    public final void cWbN6pumKk() {
        C1373OooO0OO oooO0OO = this.inputMethodManager;
        View view2 = this.view;
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) oooO0OO;
        hISPj7KHQ7.getClass();
        C8255OooO0o0.OooOOO0(view2, "view");
        hISPj7KHQ7.HISPj7KHQ7().restartInput(view2);
    }
}
