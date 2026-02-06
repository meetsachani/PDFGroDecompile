package androidx.compose.ui.node;

import androidx.compose.ui.layout.R7N8DF4OVS;
import androidx.compose.ui.platform.eyd3OXAZgV;
import androidx.compose.ui.unit.LayoutDirection;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6937OooO0Oo;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1180OooOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o0000OO.C1188OooOoOO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OO.OooOo;
import oOOO0O0O.o0000OO.OooOo00;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000OOo.C1198OooO0Oo;
import oOOO0O0O.o0000OOo.C1199OooO0o0;
import oOOO0O0O.o0000OOo.C1201OooO0oo;
import oOOO0O0O.o0000OOo.C1206OooOOoo;
import oOOO0O0O.o0000OOo.C1207OooOo0;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o0000OOo.C1209OooOo0o;
import oOOO0O0O.o0000OOo.C1212OooOoOO;
import oOOO0O0O.o0000OOo.C1215eyd3OXAZgV;
import oOOO0O0O.o0000OOo.OooO;
import oOOO0O0O.o0000OOo.OooO0O0;
import oOOO0O0O.o0000OOo.OooO0OO;
import oOOO0O0O.o0000OOo.OooO0o;
import oOOO0O0O.o0000OOo.OooOOOO;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1493eyd3OXAZgV;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI implements C1178OooOO0o, C1188OooOoOO, C1209OooOo0o, C1197HISPj7KHQ7, C1207OooOo0 {
    /* access modifiers changed from: private */
    public static final Function0<BsUTWEAMAI> Constructor = LayoutNode$Companion$Constructor$1.INSTANCE;
    private static final o00O0O DummyViewConfiguration = new Object();
    private static final OooO0OO ErrorMeasurePolicy = new OooO0OO("Undefined intrinsics block and it is required");
    /* access modifiers changed from: private */
    public static final oOOO0O0O.o0000OOO.BsUTWEAMAI ModifierLocalNothing = SJowARcXwM.OooOo(LayoutNode$Companion$ModifierLocalNothing$1.INSTANCE);
    private static final OooO0O0 SentinelModifierLocalProvider = new Object();
    public static final /* synthetic */ int o0000OO0 = 0;
    private final Comparator<BsUTWEAMAI> ZComparator;
    private final oOOO0O0O.o0ooOO0.BsUTWEAMAI _foldedChildren = new oOOO0O0O.o0ooOO0.BsUTWEAMAI(new BsUTWEAMAI[16]);
    private BsUTWEAMAI _foldedParent;
    private R7N8DF4OVS _innerLayerWrapper;
    private oOOO0O0O.o0ooOO0.BsUTWEAMAI _unfoldedChildren;
    private final oOOO0O0O.o0ooOO0.BsUTWEAMAI _zSortedChildren = new oOOO0O0O.o0ooOO0.BsUTWEAMAI(new BsUTWEAMAI[16]);
    private final OooO0o alignmentLines = new OooO0o(this);
    private boolean canMultiMeasure;
    private C1491Wja3o2vx62 density = new C1493eyd3OXAZgV(1.0f, 1.0f);
    private int depth;
    /* access modifiers changed from: private */
    public boolean ignoreRemeasureRequests;
    private boolean innerLayerWrapperIsDirty;
    private final R7N8DF4OVS innerLayoutNodeWrapper;
    private final oOOO0O0O.o0000OOo.SJowARcXwM intrinsicsPolicy = new oOOO0O0O.o0000OOo.SJowARcXwM(this);
    private LayoutNode$UsageByParent intrinsicsUsageByParent;
    private boolean isPlaced;
    private final boolean isVirtual;
    private LayoutDirection layoutDirection = LayoutDirection.Ltr;
    private boolean layoutPending;
    private LayoutNode$LayoutState layoutState = LayoutNode$LayoutState.Idle;
    private boolean measurePending;
    private OooOOO0 measurePolicy = ErrorMeasurePolicy;
    private final C1179OooOOOo measureScope = new C1199OooO0o0(this);
    private LayoutNode$UsageByParent measuredByParent;
    private oOOO0O0O.o000000o.OooO0O0 modifier;
    private final OooOOOO modifierLocalsHead;
    private OooOOOO modifierLocalsTail;
    private boolean needsOnPositionedDispatch;
    /* access modifiers changed from: private */
    public int nextChildPlaceOrder;
    private Function1<? super C1208OooOo0O, Unit> onAttach;
    private Function1<? super C1208OooOo0O, Unit> onDetach;
    private oOOO0O0O.o0ooOO0.BsUTWEAMAI onPositionedCallbacks;
    private final OyIbF7L6XB outerMeasurablePlaceable;
    private C1208OooOo0O owner;
    /* access modifiers changed from: private */
    public int placeOrder = Integer.MAX_VALUE;
    private LayoutNode$UsageByParent previousIntrinsicsUsageByParent;
    /* access modifiers changed from: private */
    public int previousPlaceOrder = Integer.MAX_VALUE;
    private boolean relayoutWithoutParentInProgress;
    private R7N8DF4OVS subcompositionsState;
    private boolean unfoldedVirtualChildrenListDirty;
    private o00O0O viewConfiguration = DummyViewConfiguration;
    private int virtualChildrenCount;
    /* access modifiers changed from: private */
    public oOOO0O0O.o0ooOO0.BsUTWEAMAI wrapperCache = new oOOO0O0O.o0ooOO0.BsUTWEAMAI(new cWbN6pumKk[16]);
    private float zIndex;
    private boolean zSortedChildrenInvalidated = true;

    public BsUTWEAMAI(boolean z) {
        this.isVirtual = z;
        LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.NotUsed;
        this.measuredByParent = layoutNode$UsageByParent;
        this.intrinsicsUsageByParent = layoutNode$UsageByParent;
        this.previousIntrinsicsUsageByParent = layoutNode$UsageByParent;
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(this);
        this.innerLayoutNodeWrapper = dxDJysLV5r;
        this.outerMeasurablePlaceable = new OyIbF7L6XB(this, dxDJysLV5r);
        this.innerLayerWrapperIsDirty = true;
        OooOOOO oooOOOO = new OooOOOO(this, SentinelModifierLocalProvider);
        this.modifierLocalsHead = oooOOOO;
        this.modifierLocalsTail = oooOOOO;
        this.modifier = OyIbF7L6XB.o0000OO0;
        this.ZComparator = new C6937OooO0Oo(2);
    }

    public static final cWbN6pumKk OooO0OO(BsUTWEAMAI bsUTWEAMAI, R7N8DF4OVS r7n8df4ovs, androidx.compose.ui.layout.BsUTWEAMAI bsUTWEAMAI2) {
        int i;
        if (bsUTWEAMAI.wrapperCache.OooO0o()) {
            return null;
        }
        oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI.wrapperCache;
        int OooO0Oo = bsUTWEAMAI3.OooO0Oo();
        int i2 = -1;
        if (OooO0Oo > 0) {
            i = OooO0Oo - 1;
            Object[] OooO0OO = bsUTWEAMAI3.OooO0OO();
            while (true) {
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) OooO0OO[i];
                if (cwbn6pumkk.o0000oOO() && cwbn6pumkk.o0000oO0() == bsUTWEAMAI2) {
                    break;
                }
                i--;
                if (i < 0) {
                    break;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        if (i < 0) {
            oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI4 = bsUTWEAMAI.wrapperCache;
            int OooO0Oo2 = bsUTWEAMAI4.OooO0Oo();
            if (OooO0Oo2 > 0) {
                int i3 = OooO0Oo2 - 1;
                Object[] OooO0OO2 = bsUTWEAMAI4.OooO0OO();
                while (true) {
                    if (!(!((cWbN6pumKk) OooO0OO2[i3]).o0000oOO())) {
                        i3--;
                        if (i3 < 0) {
                            break;
                        }
                    } else {
                        i2 = i3;
                        break;
                    }
                }
            }
            i = i2;
        }
        if (i < 0) {
            return null;
        }
        cWbN6pumKk cwbn6pumkk2 = (cWbN6pumKk) bsUTWEAMAI.wrapperCache.OooOO0o(i);
        cwbn6pumkk2.o0000oo0(bsUTWEAMAI2);
        cwbn6pumkk2.o000(r7n8df4ovs);
        return cwbn6pumkk2;
    }

    public static int R7N8DF4OVS(BsUTWEAMAI bsUTWEAMAI, BsUTWEAMAI bsUTWEAMAI2) {
        float f = bsUTWEAMAI.zIndex;
        float f2 = bsUTWEAMAI2.zIndex;
        return f == f2 ? C8255OooO0o0.OooOOo(bsUTWEAMAI.placeOrder, bsUTWEAMAI2.placeOrder) : Float.compare(f, f2);
    }

    public final int BsUTWEAMAI(int i) {
        return this.outerMeasurablePlaceable.BsUTWEAMAI(i);
    }

    public final int DxDJysLV5r(int i) {
        return this.outerMeasurablePlaceable.DxDJysLV5r(i);
    }

    public final int HISPj7KHQ7(int i) {
        return this.outerMeasurablePlaceable.HISPj7KHQ7(i);
    }

    public final Map OooO() {
        if (!this.outerMeasurablePlaceable.OooooO0()) {
            if (this.layoutState == LayoutNode$LayoutState.Measuring) {
                this.alignmentLines.OooO0oo(true);
                if (this.alignmentLines.HISPj7KHQ7()) {
                    this.layoutPending = true;
                }
            } else {
                this.alignmentLines.OooO0oO(true);
            }
        }
        OooooOo();
        return this.alignmentLines.Wja3o2vx62();
    }

    public final void OooO0oo(C1208OooOo0O oooOo0O) {
        C8255OooO0o0.OooOOO0(oooOo0O, "owner");
        if (this.owner == null) {
            BsUTWEAMAI bsUTWEAMAI = this._foldedParent;
            if (bsUTWEAMAI == null || C8255OooO0o0.OooO0o(bsUTWEAMAI.owner, oooOo0O)) {
                BsUTWEAMAI Oooo = Oooo();
                if (Oooo == null) {
                    this.isPlaced = true;
                }
                this.owner = oooOo0O;
                this.depth = (Oooo != null ? Oooo.depth : -1) + 1;
                if (C8255OooO0o0.Oooo0(this) != null) {
                    ((eyd3OXAZgV) oooOo0O).OooOoOO();
                }
                oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI2 = this._foldedChildren;
                int OooO0Oo = bsUTWEAMAI2.OooO0Oo();
                if (OooO0Oo > 0) {
                    Object[] OooO0OO = bsUTWEAMAI2.OooO0OO();
                    int i = 0;
                    do {
                        ((BsUTWEAMAI) OooO0OO[i]).OooO0oo(oooOo0O);
                        i++;
                    } while (i < OooO0Oo);
                }
                o0Oo0oo(false);
                if (Oooo != null) {
                    Oooo.o0Oo0oo(false);
                }
                R7N8DF4OVS OooooOo = this.outerMeasurablePlaceable.OooooOo();
                R7N8DF4OVS o000000 = this.innerLayoutNodeWrapper.o000000();
                while (!C8255OooO0o0.OooO0o(OooooOo, o000000) && OooooOo != null) {
                    OooooOo.OoooooO();
                    OooooOo = OooooOo.o000000();
                }
                for (OooOOOO oooOOOO = this.modifierLocalsHead; oooOOOO != null; oooOOOO = oooOOOO.SJowARcXwM()) {
                    oooOOOO.HISPj7KHQ7();
                }
                Function1<? super C1208OooOo0O, Unit> function1 = this.onAttach;
                if (function1 != null) {
                    function1.invoke(oooOo0O);
                    return;
                }
                return;
            }
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(oooOo0O);
            sb.append(") than the parent's owner(");
            BsUTWEAMAI Oooo2 = Oooo();
            String str = null;
            sb.append(Oooo2 != null ? Oooo2.owner : null);
            sb.append("). This tree: ");
            sb.append(OooOO0o(0));
            sb.append(" Parent tree: ");
            BsUTWEAMAI bsUTWEAMAI3 = this._foldedParent;
            if (bsUTWEAMAI3 != null) {
                str = bsUTWEAMAI3.OooOO0o(0);
            }
            sb.append(str);
            throw new IllegalStateException(sb.toString().toString());
        }
        throw new IllegalStateException(("Cannot attach " + this + " as it already is attached.  Tree: " + OooOO0o(0)).toString());
    }

    public final void OooOO0() {
        this.previousIntrinsicsUsageByParent = this.intrinsicsUsageByParent;
        this.intrinsicsUsageByParent = LayoutNode$UsageByParent.NotUsed;
        oOOO0O0O.o0ooOO0.BsUTWEAMAI o000oOoO = o000oOoO();
        int OooO0Oo = o000oOoO.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = o000oOoO.OooO0OO();
            int i = 0;
            do {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) OooO0OO[i];
                if (bsUTWEAMAI.intrinsicsUsageByParent != LayoutNode$UsageByParent.NotUsed) {
                    bsUTWEAMAI.OooOO0();
                }
                i++;
            } while (i < OooO0Oo);
        }
    }

    public final void OooOO0O() {
        this.previousIntrinsicsUsageByParent = this.intrinsicsUsageByParent;
        this.intrinsicsUsageByParent = LayoutNode$UsageByParent.NotUsed;
        oOOO0O0O.o0ooOO0.BsUTWEAMAI o000oOoO = o000oOoO();
        int OooO0Oo = o000oOoO.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = o000oOoO.OooO0OO();
            int i = 0;
            do {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) OooO0OO[i];
                if (bsUTWEAMAI.intrinsicsUsageByParent == LayoutNode$UsageByParent.InLayoutBlock) {
                    bsUTWEAMAI.OooOO0O();
                }
                i++;
            } while (i < OooO0Oo);
        }
    }

    public final String OooOO0o(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append(10);
        oOOO0O0O.o0ooOO0.BsUTWEAMAI o000oOoO = o000oOoO();
        int OooO0Oo = o000oOoO.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = o000oOoO.OooO0OO();
            int i3 = 0;
            do {
                sb.append(((BsUTWEAMAI) OooO0OO[i3]).OooOO0o(i + 1));
                i3++;
            } while (i3 < OooO0Oo);
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "tree.toString()");
        if (i != 0) {
            return sb2;
        }
        String substring = sb2.substring(0, sb2.length() - 1);
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final void OooOOO() {
        oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI;
        int OooO0Oo;
        if (this.layoutState == LayoutNode$LayoutState.Idle && !this.layoutPending && !this.measurePending && this.isPlaced && (bsUTWEAMAI = this.onPositionedCallbacks) != null && (OooO0Oo = bsUTWEAMAI.OooO0Oo()) > 0) {
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            int i = 0;
            do {
                Pair pair = (Pair) OooO0OO[i];
                ((C1180OooOOo) pair.getSecond()).OooOoOO((C1174OooO0Oo) pair.getFirst());
                i++;
            } while (i < OooO0Oo);
        }
    }

    public final void OooOOO0() {
        C1208OooOo0O oooOo0O = this.owner;
        String str = null;
        if (oooOo0O == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            BsUTWEAMAI Oooo = Oooo();
            if (Oooo != null) {
                str = Oooo.OooOO0o(0);
            }
            sb.append(str);
            throw new IllegalStateException(sb.toString().toString());
        }
        BsUTWEAMAI Oooo2 = Oooo();
        if (Oooo2 != null) {
            Oooo2.OoooOoo();
            Oooo2.o0Oo0oo(false);
        }
        this.alignmentLines.OooO0Oo();
        Function1<? super C1208OooOo0O, Unit> function1 = this.onDetach;
        if (function1 != null) {
            function1.invoke(oooOo0O);
        }
        for (OooOOOO oooOOOO = this.modifierLocalsHead; oooOOOO != null; oooOOOO = oooOOOO.SJowARcXwM()) {
            oooOOOO.eyd3OXAZgV();
        }
        R7N8DF4OVS OooooOo = this.outerMeasurablePlaceable.OooooOo();
        R7N8DF4OVS o000000 = this.innerLayoutNodeWrapper.o000000();
        while (!C8255OooO0o0.OooO0o(OooooOo, o000000) && OooooOo != null) {
            OooooOo.ooOO();
            OooooOo = OooooOo.o000000();
        }
        if (C8255OooO0o0.Oooo0(this) != null) {
            ((eyd3OXAZgV) oooOo0O).OooOoOO();
        }
        ((eyd3OXAZgV) oooOo0O).OooOo0O(this);
        this.owner = null;
        this.depth = 0;
        oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI = this._foldedChildren;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            int i = 0;
            do {
                ((BsUTWEAMAI) OooO0OO[i]).OooOOO0();
                i++;
            } while (i < OooO0Oo);
        }
        this.placeOrder = Integer.MAX_VALUE;
        this.previousPlaceOrder = Integer.MAX_VALUE;
        this.isPlaced = false;
    }

    public final void OooOOOO(oOOO0O0O.o00000Oo.OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "canvas");
        this.outerMeasurablePlaceable.OooooOo().o00Oo0(oooO0o);
    }

    public final void OooOOOo() {
        o0Oo0oo(false);
        C1483HISPj7KHQ7 OooooOO = this.outerMeasurablePlaceable.OooooOO();
        if (OooooOO != null) {
            C1208OooOo0O oooOo0O = this.owner;
            if (oooOo0O != null) {
                ((eyd3OXAZgV) oooOo0O).OooOo00(this, OooooOO.OooO0Oo());
                return;
            }
            return;
        }
        C1208OooOo0O oooOo0O2 = this.owner;
        if (oooOo0O2 != null) {
            ((eyd3OXAZgV) oooOo0O2).OooOOoo(true);
        }
    }

    public final boolean OooOOo() {
        return this.canMultiMeasure;
    }

    public final OooO0o OooOOo0() {
        return this.alignmentLines;
    }

    public final List OooOOoo() {
        return o000oOoO().cWbN6pumKk();
    }

    public final int OooOo() {
        return this.outerMeasurablePlaceable.OooO0oO();
    }

    public final C1491Wja3o2vx62 OooOo0() {
        return this.density;
    }

    public final R7N8DF4OVS OooOo00() {
        return this.innerLayoutNodeWrapper;
    }

    public final int OooOo0O() {
        return this.depth;
    }

    public final List OooOo0o() {
        return this._foldedChildren.cWbN6pumKk();
    }

    public final oOOO0O0O.o0000OOo.SJowARcXwM OooOoO() {
        return this.intrinsicsPolicy;
    }

    public final R7N8DF4OVS OooOoO0() {
        return this.innerLayoutNodeWrapper;
    }

    public final LayoutNode$UsageByParent OooOoOO() {
        return this.intrinsicsUsageByParent;
    }

    public final LayoutDirection OooOoo() {
        return this.layoutDirection;
    }

    public final boolean OooOoo0() {
        return OooooO0();
    }

    public final boolean OooOooO() {
        return this.layoutPending;
    }

    public final LayoutNode$LayoutState OooOooo() {
        return this.layoutState;
    }

    public final BsUTWEAMAI Oooo() {
        BsUTWEAMAI bsUTWEAMAI = this._foldedParent;
        if (bsUTWEAMAI == null || !bsUTWEAMAI.isVirtual) {
            return bsUTWEAMAI;
        }
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI.Oooo();
        }
        return null;
    }

    public final LayoutNode$UsageByParent Oooo0() {
        return this.measuredByParent;
    }

    public final boolean Oooo000() {
        return this.measurePending;
    }

    public final OooOOO0 Oooo00O() {
        return this.measurePolicy;
    }

    public final C1179OooOOOo Oooo00o() {
        return this.measureScope;
    }

    public final OooOOOO Oooo0O0() {
        return this.modifierLocalsHead;
    }

    public final OooOOOO Oooo0OO() {
        return this.modifierLocalsTail;
    }

    public final oOOO0O0O.o0ooOO0.BsUTWEAMAI Oooo0o() {
        oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI = this.onPositionedCallbacks;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI;
        }
        oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI2 = new oOOO0O0O.o0ooOO0.BsUTWEAMAI(new Pair[16]);
        this.onPositionedCallbacks = bsUTWEAMAI2;
        return bsUTWEAMAI2;
    }

    public final boolean Oooo0o0() {
        return this.needsOnPositionedDispatch;
    }

    public final R7N8DF4OVS Oooo0oO() {
        return this.outerMeasurablePlaceable.OooooOo();
    }

    public final C1208OooOo0O Oooo0oo() {
        return this.owner;
    }

    public final int OoooO() {
        return this.outerMeasurablePlaceable.OooOoOO();
    }

    public final R7N8DF4OVS OoooO0() {
        return this.subcompositionsState;
    }

    public final int OoooO00() {
        return this.placeOrder;
    }

    public final o00O0O OoooO0O() {
        return this.viewConfiguration;
    }

    public final oOOO0O0O.o0ooOO0.BsUTWEAMAI OoooOO0() {
        if (this.zSortedChildrenInvalidated) {
            this._zSortedChildren.SJowARcXwM();
            oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI = this._zSortedChildren;
            bsUTWEAMAI.DxDJysLV5r(bsUTWEAMAI.OooO0Oo(), o000oOoO());
            this._zSortedChildren.OooOOo0(this.ZComparator);
            this.zSortedChildrenInvalidated = false;
        }
        return this._zSortedChildren;
    }

    public final void OoooOOO(OooOOO oooOOO) {
        C8255OooO0o0.OooOOO0(oooOOO, "measureResult");
        this.innerLayoutNodeWrapper.o0000OO(oooOOO);
    }

    public final void OoooOOo(long j, oOOO0O0O.o0000OOo.R7N8DF4OVS r7n8df4ovs, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "hitTestResult");
        long oo000o = this.outerMeasurablePlaceable.OooooOo().oo000o(j);
        R7N8DF4OVS OooooOo = this.outerMeasurablePlaceable.OooooOo();
        int i = R7N8DF4OVS.o0000OO0;
        OooooOo.o00000O0(R7N8DF4OVS.PointerInputSource, oo000o, r7n8df4ovs, z, z2);
    }

    public final void OoooOo0(long j, oOOO0O0O.o0000OOo.R7N8DF4OVS r7n8df4ovs, boolean z) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "hitSemanticsEntities");
        this.outerMeasurablePlaceable.OooooOo().o00000O0(R7N8DF4OVS.SemanticsSource, this.outerMeasurablePlaceable.OooooOo().oo000o(j), r7n8df4ovs, true, z);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r4v0 */
    /* JADX WARNING: type inference failed for: r4v3, types: [androidx.compose.ui.node.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r4v6 */
    /* JADX WARNING: type inference failed for: r4v7 */
    /* JADX WARNING: type inference failed for: r4v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OoooOoO(int r6, androidx.compose.ui.node.BsUTWEAMAI r7) {
        /*
            r5 = this;
            java.lang.String r0 = "instance"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            androidx.compose.ui.node.BsUTWEAMAI r0 = r7._foldedParent
            java.lang.String r1 = " Other tree: "
            java.lang.String r2 = "Cannot insert "
            r3 = 0
            r4 = 0
            if (r0 != 0) goto L_0x00aa
            oOOO0O0O.o0000OOo.OooOo0O r0 = r7.owner
            if (r0 != 0) goto L_0x007e
            r7._foldedParent = r5
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r0 = r5._foldedChildren
            r0.HISPj7KHQ7(r6, r7)
            r5.o00o0O()
            boolean r6 = r7.isVirtual
            if (r6 == 0) goto L_0x003a
            boolean r6 = r5.isVirtual
            r6 = r6 ^ 1
            if (r6 == 0) goto L_0x002e
            int r6 = r5.virtualChildrenCount
            int r6 = r6 + 1
            r5.virtualChildrenCount = r6
            goto L_0x003a
        L_0x002e:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Virtual LayoutNode can't be added into a virtual parent"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L_0x003a:
            r5.Ooooo0o()
            androidx.compose.ui.node.OyIbF7L6XB r6 = r7.outerMeasurablePlaceable
            androidx.compose.ui.node.R7N8DF4OVS r6 = r6.OooooOo()
            boolean r0 = r5.isVirtual
            if (r0 == 0) goto L_0x004e
            androidx.compose.ui.node.BsUTWEAMAI r0 = r5._foldedParent
            if (r0 == 0) goto L_0x0050
            androidx.compose.ui.node.R7N8DF4OVS r4 = r0.innerLayoutNodeWrapper
            goto L_0x0050
        L_0x004e:
            androidx.compose.ui.node.R7N8DF4OVS r4 = r5.innerLayoutNodeWrapper
        L_0x0050:
            r6.o0000OOo(r4)
            boolean r6 = r7.isVirtual
            if (r6 == 0) goto L_0x0076
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r6 = r7._foldedChildren
            int r0 = r6.OooO0Oo()
            if (r0 <= 0) goto L_0x0076
            java.lang.Object[] r6 = r6.OooO0OO()
        L_0x0063:
            r1 = r6[r3]
            androidx.compose.ui.node.BsUTWEAMAI r1 = (androidx.compose.ui.node.BsUTWEAMAI) r1
            androidx.compose.ui.node.OyIbF7L6XB r1 = r1.outerMeasurablePlaceable
            androidx.compose.ui.node.R7N8DF4OVS r1 = r1.OooooOo()
            androidx.compose.ui.node.R7N8DF4OVS r2 = r5.innerLayoutNodeWrapper
            r1.o0000OOo(r2)
            int r3 = r3 + 1
            if (r3 < r0) goto L_0x0063
        L_0x0076:
            oOOO0O0O.o0000OOo.OooOo0O r6 = r5.owner
            if (r6 == 0) goto L_0x007d
            r7.OooO0oo(r6)
        L_0x007d:
            return
        L_0x007e:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r2)
            r6.append(r7)
            java.lang.String r0 = " because it already has an owner. This tree: "
            r6.append(r0)
            java.lang.String r0 = r5.OooOO0o(r3)
            r6.append(r0)
            r6.append(r1)
            java.lang.String r7 = r7.OooOO0o(r3)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L_0x00aa:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r2)
            r6.append(r7)
            java.lang.String r0 = " because it already has a parent. This tree: "
            r6.append(r0)
            java.lang.String r0 = r5.OooOO0o(r3)
            r6.append(r0)
            r6.append(r1)
            androidx.compose.ui.node.BsUTWEAMAI r7 = r7._foldedParent
            if (r7 == 0) goto L_0x00c9
            java.lang.String r4 = r7.OooOO0o(r3)
        L_0x00c9:
            r6.append(r4)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.BsUTWEAMAI.OoooOoO(int, androidx.compose.ui.node.BsUTWEAMAI):void");
    }

    public final void OoooOoo() {
        if (this.innerLayerWrapperIsDirty) {
            R7N8DF4OVS r7n8df4ovs = this.innerLayoutNodeWrapper;
            R7N8DF4OVS o000000O = this.outerMeasurablePlaceable.OooooOo().o000000O();
            this._innerLayerWrapper = null;
            while (true) {
                if (C8255OooO0o0.OooO0o(r7n8df4ovs, o000000O)) {
                    break;
                }
                if ((r7n8df4ovs != null ? r7n8df4ovs.o0ooOO0() : null) != null) {
                    this._innerLayerWrapper = r7n8df4ovs;
                    break;
                }
                r7n8df4ovs = r7n8df4ovs != null ? r7n8df4ovs.o000000O() : null;
            }
        }
        R7N8DF4OVS r7n8df4ovs2 = this._innerLayerWrapper;
        if (r7n8df4ovs2 != null && r7n8df4ovs2.o0ooOO0() == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        } else if (r7n8df4ovs2 != null) {
            r7n8df4ovs2.o00000OO();
        } else {
            BsUTWEAMAI Oooo = Oooo();
            if (Oooo != null) {
                Oooo.OoooOoo();
            }
        }
    }

    public final void Ooooo00() {
        R7N8DF4OVS OooooOo = this.outerMeasurablePlaceable.OooooOo();
        R7N8DF4OVS r7n8df4ovs = this.innerLayoutNodeWrapper;
        while (!C8255OooO0o0.OooO0o(OooooOo, r7n8df4ovs)) {
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) OooooOo;
            C1206OooOOoo o0ooOO0 = cwbn6pumkk.o0ooOO0();
            if (o0ooOO0 != null) {
                o0ooOO0.invalidate();
            }
            OooooOo = cwbn6pumkk.o000000();
        }
        C1206OooOOoo o0ooOO02 = this.innerLayoutNodeWrapper.o0ooOO0();
        if (o0ooOO02 != null) {
            o0ooOO02.invalidate();
        }
    }

    public final void Ooooo0o() {
        BsUTWEAMAI Oooo;
        if (this.virtualChildrenCount > 0) {
            this.unfoldedVirtualChildrenListDirty = true;
        }
        if (this.isVirtual && (Oooo = Oooo()) != null) {
            Oooo.unfoldedVirtualChildrenListDirty = true;
        }
    }

    public final boolean OooooO0() {
        return this.owner != null;
    }

    public final boolean OooooOO() {
        return this.isPlaced;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooooOo() {
        /*
            r7 = this;
            oOOO0O0O.o0000OOo.OooO0o r0 = r7.alignmentLines
            r0.OooO0OO()
            boolean r0 = r7.layoutPending
            r1 = 0
            if (r0 == 0) goto L_0x003a
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r0 = r7.o000oOoO()
            int r2 = r0.OooO0Oo()
            if (r2 <= 0) goto L_0x003a
            java.lang.Object[] r0 = r0.OooO0OO()
            r3 = r1
        L_0x0019:
            r4 = r0[r3]
            androidx.compose.ui.node.BsUTWEAMAI r4 = (androidx.compose.ui.node.BsUTWEAMAI) r4
            boolean r5 = r4.measurePending
            if (r5 == 0) goto L_0x0036
            androidx.compose.ui.node.LayoutNode$UsageByParent r5 = r4.measuredByParent
            androidx.compose.ui.node.LayoutNode$UsageByParent r6 = androidx.compose.ui.node.LayoutNode$UsageByParent.InMeasureBlock
            if (r5 != r6) goto L_0x0036
            androidx.compose.ui.node.OyIbF7L6XB r5 = r4.outerMeasurablePlaceable
            oOOO0O0O.o000Ooo.HISPj7KHQ7 r5 = r5.OooooOO()
            boolean r4 = r4.o00oO0o(r5)
            if (r4 == 0) goto L_0x0036
            r7.o0Oo0oo(r1)
        L_0x0036:
            int r3 = r3 + 1
            if (r3 < r2) goto L_0x0019
        L_0x003a:
            boolean r0 = r7.layoutPending
            if (r0 == 0) goto L_0x005a
            r7.layoutPending = r1
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode$LayoutState.LayingOut
            r7.layoutState = r0
            oOOO0O0O.o0000OOo.OooOo0O r0 = oOOO0O0O.o0000OOo.OooO.HISPj7KHQ7(r7)
            androidx.compose.ui.platform.eyd3OXAZgV r0 = (androidx.compose.ui.platform.eyd3OXAZgV) r0
            androidx.compose.ui.node.OooO00o r0 = r0.getSnapshotObserver()
            androidx.compose.ui.node.LayoutNode$layoutChildren$1 r1 = new androidx.compose.ui.node.LayoutNode$layoutChildren$1
            r1.<init>(r7)
            r0.eyd3OXAZgV(r7, r1)
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode$LayoutState.Idle
            r7.layoutState = r0
        L_0x005a:
            oOOO0O0O.o0000OOo.OooO0o r0 = r7.alignmentLines
            boolean r0 = r0.SJowARcXwM()
            if (r0 == 0) goto L_0x0068
            oOOO0O0O.o0000OOo.OooO0o r0 = r7.alignmentLines
            r1 = 1
            r0.OooO0o(r1)
        L_0x0068:
            oOOO0O0O.o0000OOo.OooO0o r0 = r7.alignmentLines
            boolean r0 = r0.HISPj7KHQ7()
            if (r0 == 0) goto L_0x007d
            oOOO0O0O.o0000OOo.OooO0o r0 = r7.alignmentLines
            boolean r0 = r0.BsUTWEAMAI()
            if (r0 == 0) goto L_0x007d
            oOOO0O0O.o0000OOo.OooO0o r0 = r7.alignmentLines
            r0.OooO00o()
        L_0x007d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.BsUTWEAMAI.OooooOo():void");
    }

    public final void Oooooo() {
        this.measurePending = true;
    }

    public final void Oooooo0() {
        this.layoutPending = true;
    }

    public final void OoooooO() {
        this.isPlaced = true;
        R7N8DF4OVS OooooOo = this.outerMeasurablePlaceable.OooooOo();
        R7N8DF4OVS o000000 = this.innerLayoutNodeWrapper.o000000();
        while (!C8255OooO0o0.OooO0o(OooooOo, o000000) && OooooOo != null) {
            if (OooooOo.o00oO0O()) {
                OooooOo.o00000OO();
            }
            OooooOo = OooooOo.o000000();
        }
        oOOO0O0O.o0ooOO0.BsUTWEAMAI o000oOoO = o000oOoO();
        int OooO0Oo = o000oOoO.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = o000oOoO.OooO0OO();
            int i = 0;
            do {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) OooO0OO[i];
                if (bsUTWEAMAI.placeOrder != Integer.MAX_VALUE) {
                    bsUTWEAMAI.OoooooO();
                    if (C1198OooO0Oo.HISPj7KHQ7[bsUTWEAMAI.layoutState.ordinal()] != 1) {
                        throw new IllegalStateException("Unexpected state " + bsUTWEAMAI.layoutState);
                    } else if (bsUTWEAMAI.measurePending) {
                        bsUTWEAMAI.o0Oo0oo(true);
                    } else if (bsUTWEAMAI.layoutPending) {
                        bsUTWEAMAI.o0OOO0o(true);
                    }
                }
                i++;
            } while (i < OooO0Oo);
        }
    }

    public final void Ooooooo() {
        if (this.isPlaced) {
            int i = 0;
            this.isPlaced = false;
            oOOO0O0O.o0ooOO0.BsUTWEAMAI o000oOoO = o000oOoO();
            int OooO0Oo = o000oOoO.OooO0Oo();
            if (OooO0Oo > 0) {
                Object[] OooO0OO = o000oOoO.OooO0OO();
                do {
                    ((BsUTWEAMAI) OooO0OO[i]).Ooooooo();
                    i++;
                } while (i < OooO0Oo);
            }
        }
    }

    public final Object Wja3o2vx62() {
        return this.outerMeasurablePlaceable.Wja3o2vx62();
    }

    public final C1186OooOoO cWbN6pumKk(long j) {
        if (this.intrinsicsUsageByParent == LayoutNode$UsageByParent.NotUsed) {
            OooOO0();
        }
        OyIbF7L6XB oyIbF7L6XB = this.outerMeasurablePlaceable;
        oyIbF7L6XB.cWbN6pumKk(j);
        return oyIbF7L6XB;
    }

    public final int eyd3OXAZgV(int i) {
        return this.outerMeasurablePlaceable.eyd3OXAZgV(i);
    }

    public final void o00000(LayoutNode$UsageByParent layoutNode$UsageByParent) {
        C8255OooO0o0.OooOOO0(layoutNode$UsageByParent, "<set-?>");
        this.measuredByParent = layoutNode$UsageByParent;
    }

    public final void o000000(LayoutNode$UsageByParent layoutNode$UsageByParent) {
        C8255OooO0o0.OooOOO0(layoutNode$UsageByParent, "<set-?>");
        this.intrinsicsUsageByParent = layoutNode$UsageByParent;
    }

    public final void o000000O(LayoutDirection layoutDirection2) {
        C8255OooO0o0.OooOOO0(layoutDirection2, "value");
        if (this.layoutDirection != layoutDirection2) {
            this.layoutDirection = layoutDirection2;
            o0Oo0oo(false);
            BsUTWEAMAI Oooo = Oooo();
            if (Oooo != null) {
                Oooo.OoooOoo();
            }
            Ooooo00();
        }
    }

    public final void o000000o(OooOOO0 oooOOO0) {
        C8255OooO0o0.OooOOO0(oooOOO0, "value");
        if (!C8255OooO0o0.OooO0o(this.measurePolicy, oooOOO0)) {
            this.measurePolicy = oooOOO0;
            this.intrinsicsPolicy.R7N8DF4OVS(oooOOO0);
            o0Oo0oo(false);
        }
    }

    public final void o00000O(boolean z) {
        this.needsOnPositionedDispatch = z;
    }

    public final void o00000O0(oOOO0O0O.o000000o.OooO0O0 oooO0O0) {
        R7N8DF4OVS r7n8df4ovs;
        BsUTWEAMAI Oooo;
        BsUTWEAMAI Oooo2;
        C1208OooOo0O oooOo0O;
        C8255OooO0o0.OooOOO0(oooO0O0, "value");
        if (!oooO0O0.equals(this.modifier)) {
            if (C8255OooO0o0.OooO0o(this.modifier, OyIbF7L6XB.o0000OO0) || (!this.isVirtual)) {
                this.modifier = oooO0O0;
                boolean o00000oO = o00000oO();
                R7N8DF4OVS OooooOo = this.outerMeasurablePlaceable.OooooOo();
                R7N8DF4OVS r7n8df4ovs2 = this.innerLayoutNodeWrapper;
                while (!C8255OooO0o0.OooO0o(OooooOo, r7n8df4ovs2)) {
                    cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) OooooOo;
                    this.wrapperCache.Wja3o2vx62(cwbn6pumkk);
                    OooooOo = cwbn6pumkk.o000000();
                }
                R7N8DF4OVS OooooOo2 = this.outerMeasurablePlaceable.OooooOo();
                R7N8DF4OVS o000000 = this.innerLayoutNodeWrapper.o000000();
                while (true) {
                    r7n8df4ovs = null;
                    if (C8255OooO0o0.OooO0o(OooooOo2, o000000) || OooooOo2 == null) {
                        oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI = this.wrapperCache;
                        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
                    } else {
                        C1201OooO0oo[] o00oO0o = OooooOo2.o00oO0o();
                        for (C1201OooO0oo oooO0oo : o00oO0o) {
                            while (oooO0oo != null) {
                                if (oooO0oo.R7N8DF4OVS()) {
                                    oooO0oo.SJowARcXwM();
                                }
                                oooO0oo = oooO0oo.DxDJysLV5r();
                            }
                        }
                        int length = o00oO0o.length;
                        for (int i = 0; i < length; i++) {
                            o00oO0o[i] = null;
                        }
                        OooooOo2 = OooooOo2.o000000();
                    }
                }
                oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI2 = this.wrapperCache;
                int OooO0Oo2 = bsUTWEAMAI2.OooO0Oo();
                if (OooO0Oo2 > 0) {
                    Object[] OooO0OO = bsUTWEAMAI2.OooO0OO();
                    int i2 = 0;
                    do {
                        ((cWbN6pumKk) OooO0OO[i2]).o0000ooO(false);
                        i2++;
                    } while (i2 < OooO0Oo2);
                }
                oooO0O0.Wja3o2vx62(Unit.INSTANCE, new LayoutNode$markReusedModifiers$2(this));
                R7N8DF4OVS OooooOo3 = this.outerMeasurablePlaceable.OooooOo();
                if (C8255OooO0o0.Oooo0(this) != null && OooooO0()) {
                    C1208OooOo0O oooOo0O2 = this.owner;
                    C8255OooO0o0.OooOO0(oooOo0O2);
                    ((eyd3OXAZgV) oooOo0O2).OooOoOO();
                }
                boolean booleanValue = ((Boolean) this.modifier.OooO00o(Boolean.FALSE, new LayoutNode$hasNewPositioningCallback$1(this.onPositionedCallbacks))).booleanValue();
                oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI3 = this.onPositionedCallbacks;
                if (bsUTWEAMAI3 != null) {
                    bsUTWEAMAI3.SJowARcXwM();
                }
                this.innerLayoutNodeWrapper.o0000oo();
                R7N8DF4OVS r7n8df4ovs3 = (R7N8DF4OVS) this.modifier.OooO00o(this.innerLayoutNodeWrapper, new LayoutNode$modifier$outerWrapper$1(this));
                oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI4 = new oOOO0O0O.o0ooOO0.BsUTWEAMAI(new SJowARcXwM[16]);
                for (OooOOOO oooOOOO = this.modifierLocalsHead; oooOOOO != null; oooOOOO = oooOOOO.SJowARcXwM()) {
                    bsUTWEAMAI4.DxDJysLV5r(bsUTWEAMAI4.OooO0Oo(), oooOOOO.BsUTWEAMAI());
                    oooOOOO.BsUTWEAMAI().SJowARcXwM();
                }
                OooOOOO oooOOOO2 = (OooOOOO) oooO0O0.Wja3o2vx62(this.modifierLocalsHead, new LayoutNode$setModifierLocals$1(this, bsUTWEAMAI4));
                this.modifierLocalsTail = oooOOOO2;
                this.modifierLocalsTail.OooO0O0((OooOOOO) null);
                if (OooooO0()) {
                    int OooO0Oo3 = bsUTWEAMAI4.OooO0Oo();
                    if (OooO0Oo3 > 0) {
                        Object[] OooO0OO2 = bsUTWEAMAI4.OooO0OO();
                        int i3 = 0;
                        do {
                            ((SJowARcXwM) OooO0OO2[i3]).eyd3OXAZgV();
                            i3++;
                        } while (i3 < OooO0Oo3);
                    }
                    for (OooOOOO SJowARcXwM = oooOOOO2.SJowARcXwM(); SJowARcXwM != null; SJowARcXwM = SJowARcXwM.SJowARcXwM()) {
                        SJowARcXwM.eyd3OXAZgV();
                    }
                    for (OooOOOO oooOOOO3 = this.modifierLocalsHead; oooOOOO3 != null; oooOOOO3 = oooOOOO3.SJowARcXwM()) {
                        oooOOOO3.Wja3o2vx62();
                    }
                }
                BsUTWEAMAI Oooo3 = Oooo();
                if (Oooo3 != null) {
                    r7n8df4ovs = Oooo3.innerLayoutNodeWrapper;
                }
                r7n8df4ovs3.o0000OOo(r7n8df4ovs);
                this.outerMeasurablePlaceable.o00O0O(r7n8df4ovs3);
                if (OooooO0()) {
                    oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI5 = this.wrapperCache;
                    int OooO0Oo4 = bsUTWEAMAI5.OooO0Oo();
                    if (OooO0Oo4 > 0) {
                        Object[] OooO0OO3 = bsUTWEAMAI5.OooO0OO();
                        int i4 = 0;
                        do {
                            ((cWbN6pumKk) OooO0OO3[i4]).ooOO();
                            i4++;
                        } while (i4 < OooO0Oo4);
                    }
                    R7N8DF4OVS OooooOo4 = this.outerMeasurablePlaceable.OooooOo();
                    R7N8DF4OVS o0000002 = this.innerLayoutNodeWrapper.o000000();
                    while (!C8255OooO0o0.OooO0o(OooooOo4, o0000002) && OooooOo4 != null) {
                        if (!OooooOo4.o00000Oo()) {
                            OooooOo4.OoooooO();
                        } else {
                            for (C1201OooO0oo oooO0oo2 : OooooOo4.o00oO0o()) {
                                while (oooO0oo2 != null) {
                                    oooO0oo2.cWbN6pumKk();
                                    oooO0oo2 = oooO0oo2.DxDJysLV5r();
                                }
                            }
                        }
                        OooooOo4 = OooooOo4.o000000();
                    }
                }
                this.wrapperCache.SJowARcXwM();
                R7N8DF4OVS OooooOo5 = this.outerMeasurablePlaceable.OooooOo();
                R7N8DF4OVS o0000003 = this.innerLayoutNodeWrapper.o000000();
                while (!C8255OooO0o0.OooO0o(OooooOo5, o0000003) && OooooOo5 != null) {
                    OooooOo5.o0000O0O();
                    OooooOo5 = OooooOo5.o000000();
                }
                if (!C8255OooO0o0.OooO0o(OooooOo3, this.innerLayoutNodeWrapper) || !r7n8df4ovs3.equals(this.innerLayoutNodeWrapper)) {
                    o0Oo0oo(false);
                } else if (this.layoutState == LayoutNode$LayoutState.Idle && !this.measurePending && booleanValue) {
                    o0Oo0oo(false);
                } else if (C1215eyd3OXAZgV.OooO00o(this.innerLayoutNodeWrapper.o00oO0o(), C1215eyd3OXAZgV.OnPlacedEntityType) && (oooOo0O = this.owner) != null) {
                    ((eyd3OXAZgV) oooOo0O).OooOooo(this);
                }
                Object Wja3o2vx62 = this.outerMeasurablePlaceable.Wja3o2vx62();
                this.outerMeasurablePlaceable.Ooooooo();
                if (!C8255OooO0o0.OooO0o(Wja3o2vx62, this.outerMeasurablePlaceable.Wja3o2vx62()) && (Oooo2 = Oooo()) != null) {
                    Oooo2.o0Oo0oo(false);
                }
                if ((o00000oO || o00000oO()) && (Oooo = Oooo()) != null) {
                    Oooo.OoooOoo();
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Modifiers are not supported on virtual LayoutNodes".toString());
        }
    }

    public final void o00000OO(Function1 function1) {
        this.onAttach = function1;
    }

    public final void o00000Oo(Function1 function1) {
        this.onDetach = function1;
    }

    public final void o00000o0(R7N8DF4OVS r7n8df4ovs) {
        this.subcompositionsState = r7n8df4ovs;
    }

    public final boolean o00000oO() {
        R7N8DF4OVS OooooOo = this.outerMeasurablePlaceable.OooooOo();
        R7N8DF4OVS o000000 = this.innerLayoutNodeWrapper.o000000();
        while (!C8255OooO0o0.OooO0o(OooooOo, o000000) && OooooOo != null) {
            if (OooooOo.o0ooOO0() != null) {
                return false;
            }
            if (C1215eyd3OXAZgV.OooO00o(OooooOo.o00oO0o(), C1215eyd3OXAZgV.DrawEntityType)) {
                return true;
            }
            OooooOo = OooooOo.o000000();
        }
        return true;
    }

    public final void o0000Ooo(o00O0O o00o0o) {
        C8255OooO0o0.OooOOO0(o00o0o, "<set-?>");
        this.viewConfiguration = o00o0o;
    }

    public final void o000OOo() {
        this.innerLayerWrapperIsDirty = true;
    }

    public final oOOO0O0O.o0ooOO0.BsUTWEAMAI o000oOoO() {
        if (this.virtualChildrenCount == 0) {
            return this._foldedChildren;
        }
        if (this.unfoldedVirtualChildrenListDirty) {
            int i = 0;
            this.unfoldedVirtualChildrenListDirty = false;
            oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI = this._unfoldedChildren;
            if (bsUTWEAMAI == null) {
                bsUTWEAMAI = new oOOO0O0O.o0ooOO0.BsUTWEAMAI(new BsUTWEAMAI[16]);
                this._unfoldedChildren = bsUTWEAMAI;
            }
            bsUTWEAMAI.SJowARcXwM();
            oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI2 = this._foldedChildren;
            int OooO0Oo = bsUTWEAMAI2.OooO0Oo();
            if (OooO0Oo > 0) {
                Object[] OooO0OO = bsUTWEAMAI2.OooO0OO();
                do {
                    BsUTWEAMAI bsUTWEAMAI3 = (BsUTWEAMAI) OooO0OO[i];
                    if (bsUTWEAMAI3.isVirtual) {
                        bsUTWEAMAI.DxDJysLV5r(bsUTWEAMAI.OooO0Oo(), bsUTWEAMAI3.o000oOoO());
                    } else {
                        bsUTWEAMAI.Wja3o2vx62(bsUTWEAMAI3);
                    }
                    i++;
                } while (i < OooO0Oo);
            }
        }
        oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI4 = this._unfoldedChildren;
        C8255OooO0o0.OooOO0(bsUTWEAMAI4);
        return bsUTWEAMAI4;
    }

    public final void o00O0O(BsUTWEAMAI bsUTWEAMAI) {
        if (this.owner != null) {
            bsUTWEAMAI.OooOOO0();
        }
        bsUTWEAMAI._foldedParent = null;
        bsUTWEAMAI.outerMeasurablePlaceable.OooooOo().o0000OOo((R7N8DF4OVS) null);
        if (bsUTWEAMAI.isVirtual) {
            this.virtualChildrenCount--;
            oOOO0O0O.o0ooOO0.BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI._foldedChildren;
            int OooO0Oo = bsUTWEAMAI2.OooO0Oo();
            if (OooO0Oo > 0) {
                Object[] OooO0OO = bsUTWEAMAI2.OooO0OO();
                int i = 0;
                do {
                    ((BsUTWEAMAI) OooO0OO[i]).outerMeasurablePlaceable.OooooOo().o0000OOo((R7N8DF4OVS) null);
                    i++;
                } while (i < OooO0Oo);
            }
        }
        Ooooo0o();
        o00o0O();
    }

    public final void o00Oo0() {
        for (C1201OooO0oo oooO0oo = this.innerLayoutNodeWrapper.o00oO0o()[C1215eyd3OXAZgV.OnPlacedEntityType]; oooO0oo != null; oooO0oo = oooO0oo.DxDJysLV5r()) {
            ((OooOo00) ((C1212OooOoOO) oooO0oo).eyd3OXAZgV()).OooO0oo(this.innerLayoutNodeWrapper);
        }
    }

    public final void o00Ooo() {
        BsUTWEAMAI Oooo = Oooo();
        float o000000o = this.innerLayoutNodeWrapper.o000000o();
        R7N8DF4OVS OooooOo = this.outerMeasurablePlaceable.OooooOo();
        R7N8DF4OVS r7n8df4ovs = this.innerLayoutNodeWrapper;
        while (!C8255OooO0o0.OooO0o(OooooOo, r7n8df4ovs)) {
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) OooooOo;
            o000000o += cwbn6pumkk.o000000o();
            OooooOo = cwbn6pumkk.o000000();
        }
        if (o000000o != this.zIndex) {
            this.zIndex = o000000o;
            if (Oooo != null) {
                Oooo.o00o0O();
            }
            if (Oooo != null) {
                Oooo.OoooOoo();
            }
        }
        if (!this.isPlaced) {
            if (Oooo != null) {
                Oooo.OoooOoo();
            }
            OoooooO();
        }
        if (Oooo == null) {
            this.placeOrder = 0;
        } else if (!this.relayoutWithoutParentInProgress && Oooo.layoutState == LayoutNode$LayoutState.LayingOut) {
            if (this.placeOrder == Integer.MAX_VALUE) {
                int i = Oooo.nextChildPlaceOrder;
                this.placeOrder = i;
                Oooo.nextChildPlaceOrder = i + 1;
            } else {
                throw new IllegalStateException("Place was called on a node which was placed already".toString());
            }
        }
        OooooOo();
    }

    public final void o00o0O() {
        if (this.isVirtual) {
            BsUTWEAMAI Oooo = Oooo();
            if (Oooo != null) {
                Oooo.o00o0O();
                return;
            }
            return;
        }
        this.zSortedChildrenInvalidated = true;
    }

    public final boolean o00oO0o(C1483HISPj7KHQ7 hISPj7KHQ7) {
        if (hISPj7KHQ7 == null) {
            return false;
        }
        if (this.intrinsicsUsageByParent == LayoutNode$UsageByParent.NotUsed) {
            OooOO0();
        }
        return this.outerMeasurablePlaceable.o0OoOo0(hISPj7KHQ7.OooO0Oo());
    }

    public final void o00ooo(long j) {
        LayoutNode$LayoutState layoutNode$LayoutState = LayoutNode$LayoutState.Measuring;
        this.layoutState = layoutNode$LayoutState;
        this.measurePending = false;
        ((eyd3OXAZgV) OooO.HISPj7KHQ7(this)).getSnapshotObserver().DxDJysLV5r(this, new LayoutNode$performMeasure$1(this, j));
        if (this.layoutState == layoutNode$LayoutState) {
            this.layoutPending = true;
            this.layoutState = LayoutNode$LayoutState.Idle;
        }
    }

    public final void o0O0O00(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
        if (!C8255OooO0o0.OooO0o(this.density, wja3o2vx62)) {
            this.density = wja3o2vx62;
            o0Oo0oo(false);
            BsUTWEAMAI Oooo = Oooo();
            if (Oooo != null) {
                Oooo.OoooOoo();
            }
            Ooooo00();
        }
    }

    public final void o0OO00O() {
        oOOO0O0O.o0ooOO0.BsUTWEAMAI o000oOoO = o000oOoO();
        int OooO0Oo = o000oOoO.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = o000oOoO.OooO0OO();
            int i = 0;
            do {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) OooO0OO[i];
                LayoutNode$UsageByParent layoutNode$UsageByParent = bsUTWEAMAI.previousIntrinsicsUsageByParent;
                bsUTWEAMAI.intrinsicsUsageByParent = layoutNode$UsageByParent;
                if (layoutNode$UsageByParent != LayoutNode$UsageByParent.NotUsed) {
                    bsUTWEAMAI.o0OO00O();
                }
                i++;
            } while (i < OooO0Oo);
        }
    }

    public final void o0OOO0o(boolean z) {
        C1208OooOo0O oooOo0O;
        if (!this.isVirtual && (oooOo0O = this.owner) != null) {
            ((eyd3OXAZgV) oooOo0O).OooOoO(this, z);
        }
    }

    public final void o0Oo0oo(boolean z) {
        C1208OooOo0O oooOo0O;
        if (!this.ignoreRemeasureRequests && !this.isVirtual && (oooOo0O = this.owner) != null) {
            ((eyd3OXAZgV) oooOo0O).OooOoO0(this, z);
            this.outerMeasurablePlaceable.Oooooo0(z);
        }
    }

    public final void o0OoOo0(int i, int i2, int i3) {
        if (i != i2) {
            for (int i4 = 0; i4 < i3; i4++) {
                this._foldedChildren.HISPj7KHQ7(i > i2 ? i2 + i4 : (i2 + i3) - 2, (BsUTWEAMAI) this._foldedChildren.OooOO0o(i > i2 ? i + i4 : i));
            }
            o00o0O();
            Ooooo0o();
            o0Oo0oo(false);
        }
    }

    public final void o0ooOO0() {
        int OooO0Oo = this._foldedChildren.OooO0Oo();
        while (true) {
            OooO0Oo--;
            if (-1 < OooO0Oo) {
                o00O0O((BsUTWEAMAI) this._foldedChildren.OooO0OO()[OooO0Oo]);
            } else {
                this._foldedChildren.SJowARcXwM();
                return;
            }
        }
    }

    public final void o0ooOOo(int i, int i2) {
        if (i2 >= 0) {
            int i3 = (i2 + i) - 1;
            if (i <= i3) {
                while (true) {
                    o00O0O((BsUTWEAMAI) this._foldedChildren.OooOO0o(i3));
                    if (i3 != i) {
                        i3--;
                    } else {
                        return;
                    }
                }
            }
        } else {
            throw new IllegalArgumentException(oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM("count (", i2, ") must be greater than 0").toString());
        }
    }

    /* JADX INFO: finally extract failed */
    public final void o0ooOoO() {
        if (this.intrinsicsUsageByParent == LayoutNode$UsageByParent.NotUsed) {
            OooOO0O();
        }
        try {
            this.relayoutWithoutParentInProgress = true;
            this.outerMeasurablePlaceable.ooOO();
            this.relayoutWithoutParentInProgress = false;
        } catch (Throwable th) {
            this.relayoutWithoutParentInProgress = false;
            throw th;
        }
    }

    public final void oo000o() {
        if (this.intrinsicsUsageByParent == LayoutNode$UsageByParent.NotUsed) {
            OooOO0O();
        }
        OooOo oooOo = C1187OooOoO0.HISPj7KHQ7;
        int OooOO0o = this.outerMeasurablePlaceable.OooOO0o();
        LayoutDirection layoutDirection2 = this.layoutDirection;
        int eyd3OXAZgV = C1187OooOoO0.parentWidth;
        LayoutDirection HISPj7KHQ7 = C1187OooOoO0.parentLayoutDirection;
        C1187OooOoO0.parentWidth = OooOO0o;
        C1187OooOoO0.parentLayoutDirection = layoutDirection2;
        C1187OooOoO0.OooO00o(oooOo, this.outerMeasurablePlaceable, 0, 0);
        C1187OooOoO0.parentWidth = eyd3OXAZgV;
        C1187OooOoO0.parentLayoutDirection = HISPj7KHQ7;
    }

    public final void oo0o0Oo(boolean z) {
        this.canMultiMeasure = z;
    }

    public final void ooOO() {
        if (!this.alignmentLines.HISPj7KHQ7()) {
            this.alignmentLines.OooO0o0();
            BsUTWEAMAI Oooo = Oooo();
            if (Oooo != null) {
                if (this.alignmentLines.OyIbF7L6XB()) {
                    Oooo.o0Oo0oo(false);
                } else if (this.alignmentLines.eyd3OXAZgV()) {
                    Oooo.o0OOO0o(false);
                }
                if (this.alignmentLines.cWbN6pumKk()) {
                    o0Oo0oo(false);
                }
                if (this.alignmentLines.R7N8DF4OVS()) {
                    Oooo.o0OOO0o(false);
                }
                Oooo.ooOO();
            }
        }
    }

    public final String toString() {
        return C5505OooOOO0.o0000O(this) + " children: " + OooOOoo().size() + " measurePolicy: " + this.measurePolicy;
    }
}
