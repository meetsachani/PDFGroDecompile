package coil.compose;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import coil.Wja3o2vx62;
import coil.size.Precision;
import coil.size.Scale;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o00000Oo.C1087DxDJysLV5r;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000oO.C1135HISPj7KHQ7;
import oOOO0O0O.o00000oO.C1136Wja3o2vx62;
import oOOO0O0O.o0000OO.R7N8DF4OVS;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1288cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3055OoooooO;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.o00oOo0O.C3143cWbN6pumKk;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0oOOo.cWbN6pumKk;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.o0ooOO.C3467BsUTWEAMAI;
import oOOO0O0O.o0ooOO.C3469HISPj7KHQ7;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.o0ooOO.C3474cWbN6pumKk;
import oOOO0O0O.o0ooOO.C3475eyd3OXAZgV;
import oOOO0O0O.o0ooOO.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8417o0ooOoO;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class BsUTWEAMAI extends HISPj7KHQ7 implements C3055OoooooO {
    /* access modifiers changed from: private */
    public static final Function1<C3467BsUTWEAMAI, C3467BsUTWEAMAI> DefaultTransform = AsyncImagePainter$Companion$DefaultTransform$1.INSTANCE;
    public static final /* synthetic */ int o0000OO0 = 0;
    private HISPj7KHQ7 _painter;
    private C3467BsUTWEAMAI _state;
    private final C3036Oooo0oO alpha$delegate;
    private final C3036Oooo0oO colorFilter$delegate;
    private R7N8DF4OVS contentScale;
    /* access modifiers changed from: private */
    public final C8491OoooOO0 drawSize = C8503Oooooo0.HISPj7KHQ7(new oOOO0O0O.o00000OO.R7N8DF4OVS(oOOO0O0O.o00000OO.R7N8DF4OVS.Zero));
    private int filterQuality;
    private final C3036Oooo0oO imageLoader$delegate;
    private boolean isPreview;
    private Function1<? super C3467BsUTWEAMAI, Unit> onState;
    private final C3036Oooo0oO painter$delegate;
    private C8365OooOo0 rememberScope;
    private final C3036Oooo0oO request$delegate;
    private final C3036Oooo0oO state$delegate;
    private Function1<? super C3467BsUTWEAMAI, ? extends C3467BsUTWEAMAI> transform;

    public BsUTWEAMAI(C3139OyIbF7L6XB oyIbF7L6XB, cWbN6pumKk cwbn6pumkk) {
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.painter$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.alpha$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(Float.valueOf(1.0f), oooo00o);
        this.colorFilter$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        C3469HISPj7KHQ7 hISPj7KHQ7 = C3469HISPj7KHQ7.HISPj7KHQ7;
        this._state = hISPj7KHQ7;
        this.transform = DefaultTransform;
        this.contentScale = oOOO0O0O.o0000OO.BsUTWEAMAI.HISPj7KHQ7();
        C1286SJowARcXwM.SJowARcXwM.getClass();
        this.filterQuality = C1288cWbN6pumKk.Wja3o2vx62();
        this.state$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(hISPj7KHQ7, oooo00o);
        this.request$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(oyIbF7L6XB, oooo00o);
        this.imageLoader$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(cwbn6pumkk, oooo00o);
    }

    public static final C3139OyIbF7L6XB OooO0OO(BsUTWEAMAI bsUTWEAMAI, C3139OyIbF7L6XB oyIbF7L6XB) {
        bsUTWEAMAI.getClass();
        C3143cWbN6pumKk Oooo00o = C3139OyIbF7L6XB.Oooo00o(oyIbF7L6XB);
        Oooo00o.cWbN6pumKk(new C3471R7N8DF4OVS(bsUTWEAMAI, 0));
        if (oyIbF7L6XB.OooO0oo().OooO0Oo() == null) {
            Oooo00o.R7N8DF4OVS(new C3474cWbN6pumKk(bsUTWEAMAI));
        }
        if (oyIbF7L6XB.OooO0oo().OooO0OO() == null) {
            R7N8DF4OVS r7n8df4ovs = bsUTWEAMAI.contentScale;
            int i = OooO0OO.HISPj7KHQ7;
            Oooo00o.BsUTWEAMAI(C8255OooO0o0.OooO0o(r7n8df4ovs, oOOO0O0O.o0000OO.BsUTWEAMAI.HISPj7KHQ7()) ? true : C8255OooO0o0.OooO0o(r7n8df4ovs, oOOO0O0O.o0000OO.BsUTWEAMAI.Wja3o2vx62()) ? Scale.FIT : Scale.FILL);
        }
        if (oyIbF7L6XB.OooO0oo().OooO0O0() != Precision.EXACT) {
            Oooo00o.DxDJysLV5r(Precision.INEXACT);
        }
        return Oooo00o.HISPj7KHQ7();
    }

    public final void BsUTWEAMAI(C1093OooOO0o oooOO0o) {
        this.colorFilter$delegate.setValue(oooOO0o);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.compose.ui.graphics.painter.HISPj7KHQ7] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r() {
        /*
            r3 = this;
            oOOO0O0O.oO0oOoO0.OooOo0 r0 = r3.rememberScope
            r1 = 0
            if (r0 == 0) goto L_0x0008
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0oo(r0, r1)
        L_0x0008:
            r3.rememberScope = r1
            androidx.compose.ui.graphics.painter.HISPj7KHQ7 r0 = r3._painter
            boolean r2 = r0 instanceof oOOO0O0O.o00oO0o.C3055OoooooO
            if (r2 == 0) goto L_0x0013
            r1 = r0
            oOOO0O0O.o00oO0o.OoooooO r1 = (oOOO0O0O.o00oO0o.C3055OoooooO) r1
        L_0x0013:
            if (r1 == 0) goto L_0x0018
            r1.DxDJysLV5r()
        L_0x0018:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.compose.BsUTWEAMAI.DxDJysLV5r():void");
    }

    public final void HISPj7KHQ7() {
        if (this.rememberScope == null) {
            C8417o0ooOoO HISPj7KHQ7 = OooO0O0.HISPj7KHQ7();
            int i = C8374OooOooO.HISPj7KHQ7;
            C8577R7N8DF4OVS HISPj7KHQ72 = C6887OooO0oo.HISPj7KHQ7(oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo0o(C8562OooO0oo.HISPj7KHQ7.OooO0O0(), HISPj7KHQ7));
            this.rememberScope = HISPj7KHQ72;
            HISPj7KHQ7 hISPj7KHQ7 = this._painter;
            HISPj7KHQ7 hISPj7KHQ72 = null;
            C3055OoooooO ooooooO = hISPj7KHQ7 instanceof C3055OoooooO ? (C3055OoooooO) hISPj7KHQ7 : null;
            if (ooooooO != null) {
                ooooooO.HISPj7KHQ7();
            }
            if (this.isPreview) {
                C3143cWbN6pumKk Oooo00o = C3139OyIbF7L6XB.Oooo00o(OooO0o0());
                Oooo00o.eyd3OXAZgV(((Wja3o2vx62) OooO0Oo()).BsUTWEAMAI());
                Drawable OooOo0o = Oooo00o.HISPj7KHQ7().OooOo0o();
                if (OooOo0o != null) {
                    hISPj7KHQ72 = OooOOO(OooOo0o);
                }
                OooOOOO(new C3475eyd3OXAZgV(hISPj7KHQ72));
                return;
            }
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(HISPj7KHQ72, (C9869SJowARcXwM) null, (CoroutineStart) null, new AsyncImagePainter$onRemembered$1(this, (C9872eyd3OXAZgV<? super AsyncImagePainter$onRemembered$1>) null), 3);
        }
    }

    public final void OooO(cWbN6pumKk cwbn6pumkk) {
        this.imageLoader$delegate.setValue(cwbn6pumkk);
    }

    public final cWbN6pumKk OooO0Oo() {
        return (cWbN6pumKk) this.imageLoader$delegate.getValue();
    }

    public final C3467BsUTWEAMAI OooO0o() {
        return (C3467BsUTWEAMAI) this.state$delegate.getValue();
    }

    public final C3139OyIbF7L6XB OooO0o0() {
        return (C3139OyIbF7L6XB) this.request$delegate.getValue();
    }

    public final void OooO0oO(R7N8DF4OVS r7n8df4ovs) {
        this.contentScale = r7n8df4ovs;
    }

    public final void OooO0oo(int i) {
        this.filterQuality = i;
    }

    public final void OooOO0(Function1 function1) {
        this.onState = function1;
    }

    public final void OooOO0O(boolean z) {
        this.isPreview = z;
    }

    public final void OooOO0o(C3139OyIbF7L6XB oyIbF7L6XB) {
        this.request$delegate.setValue(oyIbF7L6XB);
    }

    public final HISPj7KHQ7 OooOOO(Drawable drawable) {
        if (!(drawable instanceof BitmapDrawable)) {
            return drawable instanceof ColorDrawable ? new C1136Wja3o2vx62(C6676OooO0o.OooOoO0(((ColorDrawable) drawable).getColor())) : new com.google.accompanist.drawablepainter.HISPj7KHQ7(drawable.mutate());
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        C8255OooO0o0.OooOOO0(bitmap, "<this>");
        C1087DxDJysLV5r dxDJysLV5r = new C1087DxDJysLV5r(bitmap);
        int i = this.filterQuality;
        C1135HISPj7KHQ7 hISPj7KHQ7 = new C1135HISPj7KHQ7(dxDJysLV5r, C1492cWbN6pumKk.Zero, C9591OooOO0o.eyd3OXAZgV(dxDJysLV5r.DxDJysLV5r(), dxDJysLV5r.eyd3OXAZgV()));
        hISPj7KHQ7.OooO00o(i);
        return hISPj7KHQ7;
    }

    public final void OooOOO0(Function1 function1) {
        this.transform = function1;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [androidx.compose.ui.graphics.painter.HISPj7KHQ7] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOOO(oOOO0O0O.o0ooOO.C3467BsUTWEAMAI r4) {
        /*
            r3 = this;
            oOOO0O0O.o0ooOO.BsUTWEAMAI r0 = r3._state
            kotlin.jvm.functions.Function1<? super oOOO0O0O.o0ooOO.BsUTWEAMAI, ? extends oOOO0O0O.o0ooOO.BsUTWEAMAI> r1 = r3.transform
            java.lang.Object r4 = r1.invoke(r4)
            oOOO0O0O.o0ooOO.BsUTWEAMAI r4 = (oOOO0O0O.o0ooOO.C3467BsUTWEAMAI) r4
            r3._state = r4
            oOOO0O0O.o00oO0o.Oooo0oO r1 = r3.state$delegate
            r1.setValue(r4)
            boolean r1 = r4 instanceof oOOO0O0O.o0ooOO.C3468DxDJysLV5r
            if (r1 == 0) goto L_0x001d
            r1 = r4
            oOOO0O0O.o0ooOO.DxDJysLV5r r1 = (oOOO0O0O.o0ooOO.C3468DxDJysLV5r) r1
            oOOO0O0O.o00oOo0O.OooO0oO r1 = r1.Wja3o2vx62()
            goto L_0x0028
        L_0x001d:
            boolean r1 = r4 instanceof oOOO0O0O.o0ooOO.C3473Wja3o2vx62
            if (r1 == 0) goto L_0x0035
            r1 = r4
            oOOO0O0O.o0ooOO.Wja3o2vx62 r1 = (oOOO0O0O.o0ooOO.C3473Wja3o2vx62) r1
            oOOO0O0O.o00oOo0O.DxDJysLV5r r1 = r1.eyd3OXAZgV()
        L_0x0028:
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r1 = r1.Wja3o2vx62()
            oOOO0O0O.o00oOoO.Wja3o2vx62 r1 = r1.Oooo00O()
            oOOO0O0O.o00oOoO.HISPj7KHQ7 r1 = (oOOO0O0O.o00oOoO.C3155HISPj7KHQ7) r1
            r1.getClass()
        L_0x0035:
            androidx.compose.ui.graphics.painter.HISPj7KHQ7 r1 = r4.HISPj7KHQ7()
            r3._painter = r1
            oOOO0O0O.o00oO0o.Oooo0oO r2 = r3.painter$delegate
            r2.setValue(r1)
            oOOO0O0O.oO0oOoO0.OooOo0 r1 = r3.rememberScope
            if (r1 == 0) goto L_0x0070
            androidx.compose.ui.graphics.painter.HISPj7KHQ7 r1 = r0.HISPj7KHQ7()
            androidx.compose.ui.graphics.painter.HISPj7KHQ7 r2 = r4.HISPj7KHQ7()
            if (r1 == r2) goto L_0x0070
            androidx.compose.ui.graphics.painter.HISPj7KHQ7 r0 = r0.HISPj7KHQ7()
            boolean r1 = r0 instanceof oOOO0O0O.o00oO0o.C3055OoooooO
            r2 = 0
            if (r1 == 0) goto L_0x005a
            oOOO0O0O.o00oO0o.OoooooO r0 = (oOOO0O0O.o00oO0o.C3055OoooooO) r0
            goto L_0x005b
        L_0x005a:
            r0 = r2
        L_0x005b:
            if (r0 == 0) goto L_0x0060
            r0.DxDJysLV5r()
        L_0x0060:
            androidx.compose.ui.graphics.painter.HISPj7KHQ7 r0 = r4.HISPj7KHQ7()
            boolean r1 = r0 instanceof oOOO0O0O.o00oO0o.C3055OoooooO
            if (r1 == 0) goto L_0x006b
            r2 = r0
            oOOO0O0O.o00oO0o.OoooooO r2 = (oOOO0O0O.o00oO0o.C3055OoooooO) r2
        L_0x006b:
            if (r2 == 0) goto L_0x0070
            r2.HISPj7KHQ7()
        L_0x0070:
            kotlin.jvm.functions.Function1<? super oOOO0O0O.o0ooOO.BsUTWEAMAI, kotlin.Unit> r0 = r3.onState
            if (r0 == 0) goto L_0x0077
            r0.invoke(r4)
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.compose.BsUTWEAMAI.OooOOOO(oOOO0O0O.o0ooOO.BsUTWEAMAI):void");
    }

    public final void OyIbF7L6XB(C1286SJowARcXwM sJowARcXwM) {
        C8491OoooOO0 ooooOO0 = this.drawSize;
        oOOO0O0O.o00000OO.R7N8DF4OVS r7n8df4ovs = new oOOO0O0O.o00000OO.R7N8DF4OVS(sJowARcXwM.SJowARcXwM());
        C7031OooOo0o oooOo0o = (C7031OooOo0o) ooooOO0;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, r7n8df4ovs);
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.painter$delegate.getValue();
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.cWbN6pumKk(sJowARcXwM, sJowARcXwM.SJowARcXwM(), ((Number) this.alpha$delegate.getValue()).floatValue(), (C1093OooOO0o) this.colorFilter$delegate.getValue());
        }
    }

    public final long SJowARcXwM() {
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.painter$delegate.getValue();
        return hISPj7KHQ7 != null ? hISPj7KHQ7.SJowARcXwM() : oOOO0O0O.o00000OO.R7N8DF4OVS.Unspecified;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.compose.ui.graphics.painter.HISPj7KHQ7] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62() {
        /*
            r3 = this;
            oOOO0O0O.oO0oOoO0.OooOo0 r0 = r3.rememberScope
            r1 = 0
            if (r0 == 0) goto L_0x0008
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0oo(r0, r1)
        L_0x0008:
            r3.rememberScope = r1
            androidx.compose.ui.graphics.painter.HISPj7KHQ7 r0 = r3._painter
            boolean r2 = r0 instanceof oOOO0O0O.o00oO0o.C3055OoooooO
            if (r2 == 0) goto L_0x0013
            r1 = r0
            oOOO0O0O.o00oO0o.OoooooO r1 = (oOOO0O0O.o00oO0o.C3055OoooooO) r1
        L_0x0013:
            if (r1 == 0) goto L_0x0018
            r1.Wja3o2vx62()
        L_0x0018:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.compose.BsUTWEAMAI.Wja3o2vx62():void");
    }

    public final void eyd3OXAZgV(float f) {
        this.alpha$delegate.setValue(Float.valueOf(f));
    }
}
