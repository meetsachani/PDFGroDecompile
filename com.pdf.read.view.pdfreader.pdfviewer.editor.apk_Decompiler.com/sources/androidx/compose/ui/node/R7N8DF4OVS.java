package androidx.compose.ui.node;

import androidx.compose.ui.platform.eyd3OXAZgV;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000000.SJowARcXwM;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.Wja3o2vx62;
import oOOO0O0O.o00000Oo.C1111Oooo0O0;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o00000Oo.OooOOOO;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1183OooOo0;
import oOOO0O0O.o0000OO.C1185OooOo0o;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.HISPj7KHQ7;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOo00;
import oOOO0O0O.o0000OOo.C1201OooO0oo;
import oOOO0O0O.o0000OOo.C1206OooOOoo;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o0000OOo.C1209OooOo0o;
import oOOO0O0O.o0000OOo.C1212OooOoOO;
import oOOO0O0O.o0000OOo.C1215eyd3OXAZgV;
import oOOO0O0O.o0000OOo.OooO;
import oOOO0O0O.o0000OOo.OooOO0;
import oOOO0O0O.o0000OOo.OooOO0O;
import oOOO0O0O.o0000OOo.OooOo;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public abstract class R7N8DF4OVS extends C1186OooOoO implements C1178OooOO0o, C1174OooO0Oo, C1209OooOo0o, Function1 {
    /* access modifiers changed from: private */
    public static final OooOO0O PointerInputSource = new OooOO0(0);
    /* access modifiers changed from: private */
    public static final OooOO0O SemanticsSource = new OooOO0(1);
    /* access modifiers changed from: private */
    public static final C1111Oooo0O0 graphicsLayerScope = new C1111Oooo0O0();
    public static final /* synthetic */ int o0000OO0 = 0;
    private static final Function1<R7N8DF4OVS, Unit> onCommitAffectingLayer = LayoutNodeWrapper$Companion$onCommitAffectingLayer$1.INSTANCE;
    private static final Function1<R7N8DF4OVS, Unit> onCommitAffectingLayerParams = LayoutNodeWrapper$Companion$onCommitAffectingLayerParams$1.INSTANCE;
    private boolean _isAttached;
    private OooOOO _measureResult;
    private Wja3o2vx62 _rectCache;
    private final C1201OooO0oo[] entities;
    private final Function0<Unit> invalidateParentLayer;
    private boolean isClipping;
    private boolean isShallowPlacing;
    private float lastLayerAlpha = 0.8f;
    private boolean lastLayerDrawingWasSkipped;
    private C1206OooOOoo layer;
    private Function1<? super OooOOOO, Unit> layerBlock;
    private C1491Wja3o2vx62 layerDensity;
    private LayoutDirection layerLayoutDirection;
    private final BsUTWEAMAI layoutNode;
    private Map<HISPj7KHQ7, Integer> oldAlignmentLines;
    private long position;
    private R7N8DF4OVS wrappedBy;
    private float zIndex;

    public R7N8DF4OVS(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        this.layoutNode = bsUTWEAMAI;
        this.layerDensity = bsUTWEAMAI.OooOo0();
        this.layerLayoutDirection = bsUTWEAMAI.OooOoo();
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        this.position = C1492cWbN6pumKk.Zero;
        this.entities = new C1201OooO0oo[6];
        this.invalidateParentLayer = new LayoutNodeWrapper$invalidateParentLayer$1(this);
    }

    public final int OooO00o(HISPj7KHQ7 hISPj7KHQ7) {
        int Ooooooo;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "alignmentLine");
        if (this._measureResult == null || (Ooooooo = Ooooooo(hISPj7KHQ7)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        long OooO0OO = OooO0OO();
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        return Ooooooo + ((int) (OooO0OO & 4294967295L));
    }

    public final boolean OooOoo0() {
        return this.layer != null;
    }

    public void Oooo00O(long j, float f, Function1 function1) {
        o0000oO(function1);
        long j2 = this.position;
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        if (j2 != j) {
            this.position = j;
            C1206OooOOoo oooOOoo = this.layer;
            if (oooOOoo != null) {
                oooOOoo.SJowARcXwM(j);
            } else {
                R7N8DF4OVS r7n8df4ovs = this.wrappedBy;
                if (r7n8df4ovs != null) {
                    r7n8df4ovs.o00000OO();
                }
            }
            R7N8DF4OVS o000000 = o000000();
            if (!C8255OooO0o0.OooO0o(o000000 != null ? o000000.layoutNode : null, this.layoutNode)) {
                this.layoutNode.ooOO();
            } else {
                BsUTWEAMAI Oooo = this.layoutNode.Oooo();
                if (Oooo != null) {
                    Oooo.ooOO();
                }
            }
            C1208OooOo0O Oooo0oo = this.layoutNode.Oooo0oo();
            if (Oooo0oo != null) {
                ((eyd3OXAZgV) Oooo0oo).OooOo(this.layoutNode);
            }
        }
        this.zIndex = f;
    }

    public final long Oooooo(R7N8DF4OVS r7n8df4ovs, long j) {
        if (r7n8df4ovs == this) {
            return j;
        }
        R7N8DF4OVS r7n8df4ovs2 = this.wrappedBy;
        return (r7n8df4ovs2 == null || C8255OooO0o0.OooO0o(r7n8df4ovs, r7n8df4ovs2)) ? oo000o(j) : oo000o(r7n8df4ovs2.Oooooo(r7n8df4ovs, j));
    }

    public final void Oooooo0(R7N8DF4OVS r7n8df4ovs, Wja3o2vx62 wja3o2vx62, boolean z) {
        if (r7n8df4ovs != this) {
            R7N8DF4OVS r7n8df4ovs2 = this.wrappedBy;
            if (r7n8df4ovs2 != null) {
                r7n8df4ovs2.Oooooo0(r7n8df4ovs, wja3o2vx62, z);
            }
            long j = this.position;
            int i = C1492cWbN6pumKk.HISPj7KHQ7;
            float f = (float) ((int) (j >> 32));
            wja3o2vx62.OyIbF7L6XB(wja3o2vx62.Wja3o2vx62() - f);
            wja3o2vx62.OooO00o(wja3o2vx62.eyd3OXAZgV() - f);
            float f2 = (float) ((int) (this.position & 4294967295L));
            wja3o2vx62.OooO0O0(wja3o2vx62.DxDJysLV5r() - f2);
            wja3o2vx62.SJowARcXwM(wja3o2vx62.HISPj7KHQ7() - f2);
            C1206OooOOoo oooOOoo = this.layer;
            if (oooOOoo != null) {
                oooOOoo.BsUTWEAMAI(wja3o2vx62, true);
                if (this.isClipping && z) {
                    wja3o2vx62.BsUTWEAMAI(0.0f, 0.0f, (float) ((int) (OooOO0O() >> 32)), (float) ((int) (OooOO0O() & 4294967295L)));
                }
            }
        }
    }

    public final void OoooooO() {
        this._isAttached = true;
        o0000oO(this.layerBlock);
        for (C1201OooO0oo oooO0oo : this.entities) {
            while (oooO0oo != null) {
                oooO0oo.cWbN6pumKk();
                oooO0oo = oooO0oo.DxDJysLV5r();
            }
        }
    }

    public abstract int Ooooooo(HISPj7KHQ7 hISPj7KHQ7);

    public final Object Wja3o2vx62() {
        return oo0o0Oo((C1212OooOoOO) this.entities[C1215eyd3OXAZgV.ParentDataEntityType]);
    }

    public final Object invoke(Object obj) {
        OooO0o oooO0o = (OooO0o) obj;
        C8255OooO0o0.OooOOO0(oooO0o, "canvas");
        if (this.layoutNode.OooooOO()) {
            ((eyd3OXAZgV) OooO.HISPj7KHQ7(this.layoutNode)).getSnapshotObserver().BsUTWEAMAI(this, onCommitAffectingLayer, new LayoutNodeWrapper$invoke$1(this, oooO0o));
            this.lastLayerDrawingWasSkipped = false;
        } else {
            this.lastLayerDrawingWasSkipped = true;
        }
        return Unit.INSTANCE;
    }

    public final long o0000(long j) {
        if (o00000Oo()) {
            for (R7N8DF4OVS r7n8df4ovs = this; r7n8df4ovs != null; r7n8df4ovs = r7n8df4ovs.wrappedBy) {
                j = r7n8df4ovs.o0000OoO(j);
            }
            return j;
        }
        throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
    }

    public final void o00000(C1201OooO0oo oooO0oo, OooOO0O oooOO0O, long j, oOOO0O0O.o0000OOo.R7N8DF4OVS r7n8df4ovs, boolean z, boolean z2, float f) {
        if (oooO0oo == null) {
            o00000O(oooOO0O, j, r7n8df4ovs, z, z2);
            return;
        }
        Object DxDJysLV5r = oooOO0O.DxDJysLV5r(oooO0oo);
        LayoutNodeWrapper$hitNear$1 layoutNodeWrapper$hitNear$1 = new LayoutNodeWrapper$hitNear$1(this, oooO0oo, oooOO0O, j, r7n8df4ovs, z, z2, f);
        r7n8df4ovs.SJowARcXwM(DxDJysLV5r, f, z2, layoutNodeWrapper$hitNear$1);
    }

    public R7N8DF4OVS o000000() {
        return null;
    }

    public final R7N8DF4OVS o000000O() {
        return this.wrappedBy;
    }

    public final float o000000o() {
        return this.zIndex;
    }

    public void o00000O(OooOO0O oooOO0O, long j, oOOO0O0O.o0000OOo.R7N8DF4OVS r7n8df4ovs, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(oooOO0O, "hitTestSource");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "hitTestResult");
        R7N8DF4OVS o000000 = o000000();
        if (o000000 != null) {
            o000000.o00000O0(oooOO0O, o000000.oo000o(j), r7n8df4ovs, z, z2);
        }
    }

    public final void o00000O0(OooOO0O oooOO0O, long j, oOOO0O0O.o0000OOo.R7N8DF4OVS r7n8df4ovs, boolean z, boolean z2) {
        OooOO0O oooOO0O2 = oooOO0O;
        long j2 = j;
        oOOO0O0O.o0000OOo.R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        boolean z3 = z2;
        C8255OooO0o0.OooOOO0(oooOO0O, "hitTestSource");
        C8255OooO0o0.OooOOO0(r7n8df4ovs2, "hitTestResult");
        C1201OooO0oo oooO0oo = this.entities[oooOO0O.HISPj7KHQ7()];
        if (!o0000o(j2)) {
            if (z) {
                float o00O0O = o00O0O(j2, o0OO00O());
                if (!Float.isInfinite(o00O0O) && !Float.isNaN(o00O0O) && r7n8df4ovs2.OooO00o(o00O0O, false)) {
                    o00000(oooO0oo, oooOO0O, j, r7n8df4ovs, z, false, o00O0O);
                }
            }
        } else if (oooO0oo == null) {
            o00000O(oooOO0O, j, r7n8df4ovs, z, z2);
        } else {
            float R7N8DF4OVS = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(j);
            float cWbN6pumKk = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(j);
            if (R7N8DF4OVS < 0.0f || cWbN6pumKk < 0.0f || R7N8DF4OVS >= ((float) OooOO0o()) || cWbN6pumKk >= ((float) OooO0oo())) {
                float o00O0O2 = !z ? Float.POSITIVE_INFINITY : o00O0O(j2, o0OO00O());
                if (Float.isInfinite(o00O0O2) || Float.isNaN(o00O0O2) || !r7n8df4ovs2.OooO00o(o00O0O2, z3)) {
                    o0000Oo(oooO0oo, oooOO0O, j, r7n8df4ovs, z, z2, o00O0O2);
                } else {
                    o00000(oooO0oo, oooOO0O, j, r7n8df4ovs, z, z2, o00O0O2);
                }
            } else {
                r7n8df4ovs2.SJowARcXwM(oooOO0O.DxDJysLV5r(oooO0oo), -1.0f, z3, new LayoutNodeWrapper$hit$1(this, oooO0oo, oooOO0O, j, r7n8df4ovs, z, z2));
            }
        }
    }

    public final void o00000OO() {
        C1206OooOOoo oooOOoo = this.layer;
        if (oooOOoo != null) {
            oooOOoo.invalidate();
            return;
        }
        R7N8DF4OVS r7n8df4ovs = this.wrappedBy;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.o00000OO();
        }
    }

    public final boolean o00000Oo() {
        if (!this._isAttached || this.layoutNode.OooooO0()) {
            return this._isAttached;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final boolean o00000o0() {
        return this.isShallowPlacing;
    }

    public final DxDJysLV5r o00000oO(C1174OooO0Oo oooO0Oo, boolean z) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "sourceCoordinates");
        if (o00000Oo()) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) oooO0Oo;
            if (r7n8df4ovs.o00000Oo()) {
                R7N8DF4OVS r7n8df4ovs2 = (R7N8DF4OVS) oooO0Oo;
                R7N8DF4OVS o00ooo = o00ooo(r7n8df4ovs2);
                Wja3o2vx62 wja3o2vx62 = this._rectCache;
                if (wja3o2vx62 == null) {
                    wja3o2vx62 = new Wja3o2vx62();
                    this._rectCache = wja3o2vx62;
                }
                wja3o2vx62.OyIbF7L6XB(0.0f);
                wja3o2vx62.OooO0O0(0.0f);
                wja3o2vx62.OooO00o((float) ((int) (r7n8df4ovs.OooOO0O() >> 32)));
                wja3o2vx62.SJowARcXwM((float) ((int) (r7n8df4ovs.OooOO0O() & 4294967295L)));
                while (r7n8df4ovs2 != o00ooo) {
                    r7n8df4ovs2.o0000OO0(wja3o2vx62, z, false);
                    if (wja3o2vx62.R7N8DF4OVS()) {
                        return DxDJysLV5r.Zero;
                    }
                    r7n8df4ovs2 = r7n8df4ovs2.wrappedBy;
                    C8255OooO0o0.OooOO0(r7n8df4ovs2);
                }
                Oooooo0(o00ooo, wja3o2vx62, z);
                return new DxDJysLV5r(wja3o2vx62.Wja3o2vx62(), wja3o2vx62.DxDJysLV5r(), wja3o2vx62.eyd3OXAZgV(), wja3o2vx62.HISPj7KHQ7());
            }
            throw new IllegalStateException(("LayoutCoordinates " + oooO0Oo + " is not attached!").toString());
        }
        throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
    }

    public final long o00000oo(C1174OooO0Oo oooO0Oo, long j) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "sourceCoordinates");
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) oooO0Oo;
        R7N8DF4OVS o00ooo = o00ooo(r7n8df4ovs);
        while (r7n8df4ovs != o00ooo) {
            j = r7n8df4ovs.o0000OoO(j);
            r7n8df4ovs = r7n8df4ovs.wrappedBy;
            C8255OooO0o0.OooOO0(r7n8df4ovs);
        }
        return Oooooo(o00ooo, j);
    }

    public abstract void o0000O(OooO0o oooO0o);

    public final void o0000O0() {
        SJowARcXwM OooO0OO;
        if (C1215eyd3OXAZgV.OooO00o(this.entities, C1215eyd3OXAZgV.RemeasureEntityType)) {
            SJowARcXwM OooOO0 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOO0((SJowARcXwM) androidx.compose.runtime.snapshots.eyd3OXAZgV.threadSnapshot.HISPj7KHQ7(), (Function1) null, false);
            try {
                OooO0OO = OooOO0.OooO0OO();
                for (C1201OooO0oo oooO0oo = this.entities[C1215eyd3OXAZgV.RemeasureEntityType]; oooO0oo != null; oooO0oo = oooO0oo.DxDJysLV5r()) {
                    ((C1183OooOo0) ((C1212OooOoOO) oooO0oo).eyd3OXAZgV()).OooO0OO(OooOO0O());
                }
                Unit unit = Unit.INSTANCE;
                SJowARcXwM.OooOO0(OooO0OO);
                OooOO0.DxDJysLV5r();
            } catch (Throwable th) {
                OooOO0.DxDJysLV5r();
                throw th;
            }
        }
    }

    public final long o0000O00(long j) {
        return ((eyd3OXAZgV) OooO.HISPj7KHQ7(this.layoutNode)).OooO0o0(o0000(j));
    }

    public void o0000O0O() {
        C1206OooOOoo oooOOoo = this.layer;
        if (oooOOoo != null) {
            oooOOoo.invalidate();
        }
    }

    public final void o0000OO(OooOOO oooOOO) {
        BsUTWEAMAI Oooo;
        C8255OooO0o0.OooOOO0(oooOOO, "value");
        OooOOO oooOOO2 = this._measureResult;
        if (oooOOO != oooOOO2) {
            this._measureResult = oooOOO;
            if (!(oooOOO2 != null && oooOOO.getWidth() == oooOOO2.getWidth() && oooOOO.getHeight() == oooOOO2.getHeight())) {
                int width = oooOOO.getWidth();
                int height = oooOOO.getHeight();
                C1206OooOOoo oooOOoo = this.layer;
                if (oooOOoo != null) {
                    oooOOoo.eyd3OXAZgV(C9591OooOO0o.eyd3OXAZgV(width, height));
                } else {
                    R7N8DF4OVS r7n8df4ovs = this.wrappedBy;
                    if (r7n8df4ovs != null) {
                        r7n8df4ovs.o00000OO();
                    }
                }
                C1208OooOo0O Oooo0oo = this.layoutNode.Oooo0oo();
                if (Oooo0oo != null) {
                    ((eyd3OXAZgV) Oooo0oo).OooOo(this.layoutNode);
                }
                OoooO0O(C9591OooOO0o.eyd3OXAZgV(width, height));
                for (C1201OooO0oo oooO0oo = this.entities[C1215eyd3OXAZgV.DrawEntityType]; oooO0oo != null; oooO0oo = oooO0oo.DxDJysLV5r()) {
                    ((eyd3OXAZgV) oooO0oo).OooO0o0();
                }
            }
            Map<HISPj7KHQ7, Integer> map = this.oldAlignmentLines;
            if (((map != null && !map.isEmpty()) || (!oooOOO.DxDJysLV5r().isEmpty())) && !C8255OooO0o0.OooO0o(oooOOO.DxDJysLV5r(), this.oldAlignmentLines)) {
                R7N8DF4OVS o000000 = o000000();
                if (C8255OooO0o0.OooO0o(o000000 != null ? o000000.layoutNode : null, this.layoutNode)) {
                    BsUTWEAMAI Oooo2 = this.layoutNode.Oooo();
                    if (Oooo2 != null) {
                        Oooo2.ooOO();
                    }
                    if (this.layoutNode.OooOOo0().OyIbF7L6XB()) {
                        BsUTWEAMAI Oooo3 = this.layoutNode.Oooo();
                        if (Oooo3 != null) {
                            Oooo3.o0Oo0oo(false);
                        }
                    } else if (this.layoutNode.OooOOo0().SJowARcXwM() && (Oooo = this.layoutNode.Oooo()) != null) {
                        Oooo.o0OOO0o(false);
                    }
                } else {
                    this.layoutNode.ooOO();
                }
                this.layoutNode.OooOOo0().OooO0o0();
                Map map2 = this.oldAlignmentLines;
                if (map2 == null) {
                    map2 = new LinkedHashMap();
                    this.oldAlignmentLines = map2;
                }
                map2.clear();
                map2.putAll(oooOOO.DxDJysLV5r());
            }
        }
    }

    public final void o0000OO0(Wja3o2vx62 wja3o2vx62, boolean z, boolean z2) {
        C1206OooOOoo oooOOoo = this.layer;
        if (oooOOoo != null) {
            if (this.isClipping) {
                if (z2) {
                    long o0OO00O = o0OO00O();
                    float cWbN6pumKk = oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(o0OO00O) / 2.0f;
                    float BsUTWEAMAI = oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(o0OO00O) / 2.0f;
                    wja3o2vx62.BsUTWEAMAI(-cWbN6pumKk, -BsUTWEAMAI, ((float) ((int) (OooOO0O() >> 32))) + cWbN6pumKk, ((float) ((int) (OooOO0O() & 4294967295L))) + BsUTWEAMAI);
                } else if (z) {
                    wja3o2vx62.BsUTWEAMAI(0.0f, 0.0f, (float) ((int) (OooOO0O() >> 32)), (float) ((int) (OooOO0O() & 4294967295L)));
                }
                if (wja3o2vx62.R7N8DF4OVS()) {
                    return;
                }
            }
            oooOOoo.BsUTWEAMAI(wja3o2vx62, false);
        }
        long j = this.position;
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        float f = (float) ((int) (j >> 32));
        wja3o2vx62.OyIbF7L6XB(wja3o2vx62.Wja3o2vx62() + f);
        wja3o2vx62.OooO00o(wja3o2vx62.eyd3OXAZgV() + f);
        float f2 = (float) ((int) (this.position & 4294967295L));
        wja3o2vx62.OooO0O0(wja3o2vx62.DxDJysLV5r() + f2);
        wja3o2vx62.SJowARcXwM(wja3o2vx62.HISPj7KHQ7() + f2);
    }

    public final void o0000OOO(boolean z) {
        this.isShallowPlacing = z;
    }

    public final void o0000OOo(R7N8DF4OVS r7n8df4ovs) {
        this.wrappedBy = r7n8df4ovs;
    }

    public final void o0000Oo(C1201OooO0oo oooO0oo, OooOO0O oooOO0O, long j, oOOO0O0O.o0000OOo.R7N8DF4OVS r7n8df4ovs, boolean z, boolean z2, float f) {
        OooOO0O oooOO0O2 = oooOO0O;
        if (oooO0oo == null) {
            o00000O(oooOO0O, j, r7n8df4ovs, z, z2);
        } else if (oooOO0O.eyd3OXAZgV(oooO0oo)) {
            float f2 = f;
            r7n8df4ovs.OooO0OO(oooOO0O.DxDJysLV5r(oooO0oo), f2, z2, new LayoutNodeWrapper$speculativeHit$1(this, oooO0oo, oooOO0O, j, r7n8df4ovs, z, z2, f));
        } else {
            o0000Oo(oooO0oo.DxDJysLV5r(), oooOO0O, j, r7n8df4ovs, z, z2, f);
        }
    }

    public final boolean o0000Oo0() {
        OooOo oooOo = (OooOo) this.entities[C1215eyd3OXAZgV.PointerInputEntityType];
        if (oooOo != null && oooOo.OooO00o()) {
            return true;
        }
        R7N8DF4OVS o000000 = o000000();
        return o000000 != null && o000000.o0000Oo0();
    }

    public final long o0000OoO(long j) {
        C1206OooOOoo oooOOoo = this.layer;
        if (oooOOoo != null) {
            j = oooOOoo.Wja3o2vx62(j, false);
        }
        long j2 = this.position;
        float R7N8DF4OVS = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(j);
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        return oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(R7N8DF4OVS + ((float) ((int) (j2 >> 32))), oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(j) + ((float) ((int) (j2 & 4294967295L))));
    }

    public final boolean o0000Ooo() {
        if (this.layer != null && this.lastLayerAlpha <= 0.0f) {
            return true;
        }
        R7N8DF4OVS r7n8df4ovs = this.wrappedBy;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs.o0000Ooo();
        }
        return false;
    }

    public final boolean o0000o(long j) {
        float R7N8DF4OVS = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(j);
        if (Float.isInfinite(R7N8DF4OVS) || Float.isNaN(R7N8DF4OVS)) {
            return false;
        }
        float cWbN6pumKk = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(j);
        if (Float.isInfinite(cWbN6pumKk) || Float.isNaN(cWbN6pumKk)) {
            return false;
        }
        C1206OooOOoo oooOOoo = this.layer;
        return oooOOoo == null || !this.isClipping || oooOOoo.R7N8DF4OVS(j);
    }

    public final DxDJysLV5r o0000o0() {
        if (!o00000Oo()) {
            return DxDJysLV5r.Zero;
        }
        C1174OooO0Oo OooOOoo = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOOoo(this);
        Wja3o2vx62 wja3o2vx62 = this._rectCache;
        if (wja3o2vx62 == null) {
            wja3o2vx62 = new Wja3o2vx62();
            this._rectCache = wja3o2vx62;
        }
        long o0OoOo0 = o0OoOo0(o0OO00O());
        wja3o2vx62.OyIbF7L6XB(-oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(o0OoOo0));
        wja3o2vx62.OooO0O0(-oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(o0OoOo0));
        wja3o2vx62.OooO00o(oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(o0OoOo0) + ((float) OooOO0o()));
        wja3o2vx62.SJowARcXwM(oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(o0OoOo0) + ((float) OooO0oo()));
        R7N8DF4OVS r7n8df4ovs = this;
        while (r7n8df4ovs != OooOOoo) {
            r7n8df4ovs.o0000OO0(wja3o2vx62, false, true);
            if (wja3o2vx62.R7N8DF4OVS()) {
                return DxDJysLV5r.Zero;
            }
            r7n8df4ovs = r7n8df4ovs.wrappedBy;
            C8255OooO0o0.OooOO0(r7n8df4ovs);
        }
        return new DxDJysLV5r(wja3o2vx62.Wja3o2vx62(), wja3o2vx62.DxDJysLV5r(), wja3o2vx62.eyd3OXAZgV(), wja3o2vx62.HISPj7KHQ7());
    }

    public final void o0000o0O() {
        C1206OooOOoo oooOOoo = this.layer;
        if (oooOOoo != null) {
            Function1<? super OooOOOO, Unit> function1 = this.layerBlock;
            if (function1 != null) {
                C1111Oooo0O0 oooo0O0 = graphicsLayerScope;
                oooo0O0.Oooo00O();
                oooo0O0.OooooOO(this.layoutNode.OooOo0());
                ((eyd3OXAZgV) OooO.HISPj7KHQ7(this.layoutNode)).getSnapshotObserver().BsUTWEAMAI(this, onCommitAffectingLayerParams, new LayoutNodeWrapper$updateLayerParameters$1(function1));
                float OooO0OO = oooo0O0.OooO0OO();
                float OooO0oO = oooo0O0.OooO0oO();
                float HISPj7KHQ7 = oooo0O0.HISPj7KHQ7();
                float OooOoOO = oooo0O0.OooOoOO();
                float OooOoo0 = oooo0O0.OooOoo0();
                float OooO0oo = oooo0O0.OooO0oo();
                long Wja3o2vx62 = oooo0O0.Wja3o2vx62();
                long OooOO0o = oooo0O0.OooOO0o();
                C1111Oooo0O0 oooo0O02 = oooo0O0;
                float f = OooO0OO;
                oooOOoo.HISPj7KHQ7(f, OooO0oO, HISPj7KHQ7, OooOoOO, OooOoo0, OooO0oo, oooo0O0.cWbN6pumKk(), oooo0O0.OyIbF7L6XB(), oooo0O0.OooO00o(), oooo0O0.eyd3OXAZgV(), oooo0O0.OooOOO(), oooo0O0.OooOO0O(), oooo0O0.DxDJysLV5r(), oooo0O02.BsUTWEAMAI(), Wja3o2vx62, OooOO0o, this.layoutNode.OooOoo(), this.layoutNode.OooOo0());
                this.isClipping = oooo0O02.DxDJysLV5r();
            } else {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        } else if (this.layerBlock != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.lastLayerAlpha = graphicsLayerScope.HISPj7KHQ7();
        C1208OooOo0O Oooo0oo = this.layoutNode.Oooo0oo();
        if (Oooo0oo != null) {
            ((eyd3OXAZgV) Oooo0oo).OooOo(this.layoutNode);
        }
    }

    public final long o0000o0o(long j) {
        if (o00000Oo()) {
            C1174OooO0Oo OooOOoo = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOOoo(this);
            return o00000oo(OooOOoo, oOOO0O0O.o00000OO.eyd3OXAZgV.SJowARcXwM(((eyd3OXAZgV) OooO.HISPj7KHQ7(this.layoutNode)).OooO0Oo(j), oOOO0O0O.oOOO0OO0.Wja3o2vx62.Oooo0OO(OooOOoo)));
        }
        throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
    }

    public final void o0000oO(Function1 function1) {
        C1208OooOo0O Oooo0oo;
        boolean z = (this.layerBlock == function1 && C8255OooO0o0.OooO0o(this.layerDensity, this.layoutNode.OooOo0()) && this.layerLayoutDirection == this.layoutNode.OooOoo()) ? false : true;
        this.layerBlock = function1;
        this.layerDensity = this.layoutNode.OooOo0();
        this.layerLayoutDirection = this.layoutNode.OooOoo();
        if (!o00000Oo() || function1 == null) {
            C1206OooOOoo oooOOoo = this.layer;
            if (oooOOoo != null) {
                oooOOoo.destroy();
                this.layoutNode.o000OOo();
                this.invalidateParentLayer.invoke();
                if (o00000Oo() && (Oooo0oo = this.layoutNode.Oooo0oo()) != null) {
                    ((eyd3OXAZgV) Oooo0oo).OooOo(this.layoutNode);
                }
            }
            this.layer = null;
            this.lastLayerDrawingWasSkipped = false;
        } else if (this.layer == null) {
            C1206OooOOoo OooO0oo = ((eyd3OXAZgV) OooO.HISPj7KHQ7(this.layoutNode)).OooO0oo(this.invalidateParentLayer, this);
            OooO0oo.eyd3OXAZgV(OooOO0O());
            OooO0oo.SJowARcXwM(this.position);
            this.layer = OooO0oo;
            o0000o0O();
            this.layoutNode.o000OOo();
            this.invalidateParentLayer.invoke();
        } else if (z) {
            o0000o0O();
        }
    }

    public void o0000oo() {
        C1206OooOOoo oooOOoo = this.layer;
        if (oooOOoo != null) {
            oooOOoo.invalidate();
        }
    }

    public final void o000OO() {
        for (C1201OooO0oo oooO0oo = this.entities[C1215eyd3OXAZgV.OnPlacedEntityType]; oooO0oo != null; oooO0oo = oooO0oo.DxDJysLV5r()) {
            ((OooOo00) ((C1212OooOoOO) oooO0oo).eyd3OXAZgV()).OooO0oo(this);
        }
    }

    public final long o000OOo() {
        return this.position;
    }

    public final float o00O0O(long j, long j2) {
        if (((float) OooOO0o()) >= oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(j2) && ((float) OooO0oo()) >= oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        long o0OoOo0 = o0OoOo0(j2);
        float cWbN6pumKk = oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(o0OoOo0);
        float BsUTWEAMAI = oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(o0OoOo0);
        float R7N8DF4OVS = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(j);
        float max = Math.max(0.0f, R7N8DF4OVS < 0.0f ? -R7N8DF4OVS : R7N8DF4OVS - ((float) OooOO0o()));
        float cWbN6pumKk2 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(j);
        long BsUTWEAMAI2 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(max, Math.max(0.0f, cWbN6pumKk2 < 0.0f ? -cWbN6pumKk2 : cWbN6pumKk2 - ((float) OooO0oo())));
        if ((cWbN6pumKk <= 0.0f && BsUTWEAMAI <= 0.0f) || oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(BsUTWEAMAI2) > cWbN6pumKk || oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(BsUTWEAMAI2) > BsUTWEAMAI) {
            return Float.POSITIVE_INFINITY;
        }
        return (oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(BsUTWEAMAI2) * oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(BsUTWEAMAI2)) + (oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(BsUTWEAMAI2) * oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(BsUTWEAMAI2));
    }

    public final void o00Oo0(OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "canvas");
        C1206OooOOoo oooOOoo = this.layer;
        if (oooOOoo != null) {
            oooOOoo.DxDJysLV5r(oooO0o);
            return;
        }
        long j = this.position;
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        float f = (float) ((int) (j >> 32));
        float f2 = (float) ((int) (j & 4294967295L));
        oooO0o.cWbN6pumKk(f, f2);
        o00o0O(oooO0o);
        oooO0o.cWbN6pumKk(-f, -f2);
    }

    public final void o00Ooo(OooO0o oooO0o, oOOO0O0O.o00000Oo.OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooO0o, "canvas");
        C8255OooO0o0.OooOOO0(oooOo, "paint");
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(0.5f, 0.5f, ((float) ((int) (OooOO0O() >> 32))) - 0.5f, ((float) ((int) (OooOO0O() & 4294967295L))) - 0.5f);
        oooO0o.BsUTWEAMAI(dxDJysLV5r.OyIbF7L6XB(), dxDJysLV5r.OooO0O0(), dxDJysLV5r.OooO00o(), dxDJysLV5r.DxDJysLV5r(), oooOo);
    }

    public final void o00o0O(OooO0o oooO0o) {
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.entities[C1215eyd3OXAZgV.DrawEntityType];
        if (eyd3oxazgv == null) {
            o0000O(oooO0o);
        } else {
            eyd3oxazgv.OooO0Oo(oooO0o);
        }
    }

    public final boolean o00oO0O() {
        return this.lastLayerDrawingWasSkipped;
    }

    public final C1201OooO0oo[] o00oO0o() {
        return this.entities;
    }

    public final R7N8DF4OVS o00ooo(R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "other");
        BsUTWEAMAI bsUTWEAMAI = r7n8df4ovs.layoutNode;
        BsUTWEAMAI bsUTWEAMAI2 = this.layoutNode;
        if (bsUTWEAMAI == bsUTWEAMAI2) {
            R7N8DF4OVS Oooo0oO = bsUTWEAMAI2.Oooo0oO();
            R7N8DF4OVS r7n8df4ovs2 = this;
            while (r7n8df4ovs2 != Oooo0oO && r7n8df4ovs2 != r7n8df4ovs) {
                r7n8df4ovs2 = r7n8df4ovs2.wrappedBy;
                C8255OooO0o0.OooOO0(r7n8df4ovs2);
            }
            return r7n8df4ovs2 == r7n8df4ovs ? r7n8df4ovs : this;
        }
        while (bsUTWEAMAI.OooOo0O() > bsUTWEAMAI2.OooOo0O()) {
            bsUTWEAMAI = bsUTWEAMAI.Oooo();
            C8255OooO0o0.OooOO0(bsUTWEAMAI);
        }
        while (bsUTWEAMAI2.OooOo0O() > bsUTWEAMAI.OooOo0O()) {
            bsUTWEAMAI2 = bsUTWEAMAI2.Oooo();
            C8255OooO0o0.OooOO0(bsUTWEAMAI2);
        }
        while (bsUTWEAMAI != bsUTWEAMAI2) {
            bsUTWEAMAI = bsUTWEAMAI.Oooo();
            bsUTWEAMAI2 = bsUTWEAMAI2.Oooo();
            if (bsUTWEAMAI != null) {
                if (bsUTWEAMAI2 == null) {
                }
            }
            throw new IllegalArgumentException("layouts are not part of the same hierarchy");
        }
        return bsUTWEAMAI2 == this.layoutNode ? this : bsUTWEAMAI == r7n8df4ovs.layoutNode ? r7n8df4ovs : bsUTWEAMAI.OooOoO0();
    }

    public final R7N8DF4OVS o0O0O00() {
        if (o00000Oo()) {
            return this.layoutNode.Oooo0oO().wrappedBy;
        }
        throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
    }

    public final long o0OO00O() {
        return this.layerDensity.OoooOOo(this.layoutNode.OoooO0O().eyd3OXAZgV());
    }

    public final OooOOO o0OOO0o() {
        OooOOO oooOOO = this._measureResult;
        if (oooOOO != null) {
            return oooOOO;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier".toString());
    }

    public abstract C1179OooOOOo o0Oo0oo();

    public final long o0OoOo0(long j) {
        return oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(Math.max(0.0f, (oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(j) - ((float) OooOO0o())) / 2.0f), Math.max(0.0f, (oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(j) - ((float) OooO0oo())) / 2.0f));
    }

    public final C1206OooOOoo o0ooOO0() {
        return this.layer;
    }

    public final Function1 o0ooOOo() {
        return this.layerBlock;
    }

    public final BsUTWEAMAI o0ooOoO() {
        return this.layoutNode;
    }

    public final long oo000o(long j) {
        long j2 = this.position;
        float R7N8DF4OVS = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(j);
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        long BsUTWEAMAI = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(R7N8DF4OVS - ((float) ((int) (j2 >> 32))), oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(j) - ((float) ((int) (j2 & 4294967295L))));
        C1206OooOOoo oooOOoo = this.layer;
        return oooOOoo != null ? oooOOoo.Wja3o2vx62(BsUTWEAMAI, true) : BsUTWEAMAI;
    }

    public final Object oo0o0Oo(C1212OooOoOO oooOoOO) {
        if (oooOoOO != null) {
            return ((C1185OooOo0o) oooOoOO.eyd3OXAZgV()).OooO0oO(o0Oo0oo(), oo0o0Oo((C1212OooOoOO) oooOoOO.DxDJysLV5r()));
        }
        R7N8DF4OVS o000000 = o000000();
        if (o000000 != null) {
            return o000000.Wja3o2vx62();
        }
        return null;
    }

    public final void ooOO() {
        for (C1201OooO0oo oooO0oo : this.entities) {
            while (oooO0oo != null) {
                oooO0oo.SJowARcXwM();
                oooO0oo = oooO0oo.DxDJysLV5r();
            }
        }
        this._isAttached = false;
        o0000oO(this.layerBlock);
        BsUTWEAMAI Oooo = this.layoutNode.Oooo();
        if (Oooo != null) {
            Oooo.OoooOoo();
        }
    }
}
