package oOOO0O0O.o00oo00O;

import android.graphics.Path;
import com.airbnb.lottie.Wja3o2vx62;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oo0.C3219HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3220OooO;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00oo0o0.C3298OooO0oO;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00oo00O.OooOO0o  reason: case insensitive filesystem */
public final class C3251OooOO0o implements OooO0o, C3219HISPj7KHQ7, OooO0OO {
    private final boolean hidden;
    private boolean isPathValid;
    private final Wja3o2vx62 lottieDrawable;
    private final String name;
    private final Path path = new Path();
    private final C3220OooO shapeAnimation;
    private List<OooOO0O> shapeModifierContents;
    private final C3253eyd3OXAZgV trimPaths = new C3253eyd3OXAZgV();

    public C3251OooOO0o(Wja3o2vx62 wja3o2vx62, C3292eyd3OXAZgV eyd3oxazgv, C3298OooO0oO oooO0oO) {
        this.name = oooO0oO.Wja3o2vx62();
        this.hidden = oooO0oO.DxDJysLV5r();
        this.lottieDrawable = wja3o2vx62;
        C3220OooO oooO = new C3220OooO((List) oooO0oO.eyd3OXAZgV().o0000OO);
        this.shapeAnimation = oooO;
        eyd3oxazgv.SJowARcXwM(oooO);
        oooO.HISPj7KHQ7(this);
    }

    public final void DxDJysLV5r(C3254BsUTWEAMAI bsUTWEAMAI, int i, ArrayList arrayList, C3254BsUTWEAMAI bsUTWEAMAI2) {
        C3321OyIbF7L6XB.cWbN6pumKk(bsUTWEAMAI, i, arrayList, bsUTWEAMAI2, this);
    }

    public final void HISPj7KHQ7() {
        this.isPathValid = false;
        this.lottieDrawable.invalidateSelf();
    }

    public final void Wja3o2vx62(List list, List list2) {
        ArrayList arrayList = null;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i < arrayList2.size()) {
                C3245DxDJysLV5r dxDJysLV5r = (C3245DxDJysLV5r) arrayList2.get(i);
                if (dxDJysLV5r instanceof OooOOO) {
                    OooOOO oooOOO = (OooOOO) dxDJysLV5r;
                    if (oooOOO.OyIbF7L6XB() == ShapeTrimPath$Type.SIMULTANEOUSLY) {
                        this.trimPaths.HISPj7KHQ7(oooOOO);
                        oooOOO.eyd3OXAZgV(this);
                        i++;
                    }
                }
                if (dxDJysLV5r instanceof OooOO0O) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    OooOO0O oooOO0O = (OooOO0O) dxDJysLV5r;
                    oooOO0O.eyd3OXAZgV(this);
                    arrayList.add(oooOO0O);
                }
                i++;
            } else {
                this.shapeAnimation.OooO0o0(arrayList);
                return;
            }
        }
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        if (obj == C3191OooOOOo.OooOoo0) {
            this.shapeAnimation.OooO0OO(eyd3oxazgv);
        }
    }

    public final String getName() {
        return this.name;
    }

    public final Path getPath() {
        if (this.isPathValid && this.shapeAnimation.eyd3OXAZgV == null) {
            return this.path;
        }
        this.path.reset();
        if (this.hidden) {
            this.isPathValid = true;
            return this.path;
        }
        Path path2 = (Path) this.shapeAnimation.R7N8DF4OVS();
        if (path2 == null) {
            return this.path;
        }
        this.path.set(path2);
        this.path.setFillType(Path.FillType.EVEN_ODD);
        this.trimPaths.Wja3o2vx62(this.path);
        this.isPathValid = true;
        return this.path;
    }
}
