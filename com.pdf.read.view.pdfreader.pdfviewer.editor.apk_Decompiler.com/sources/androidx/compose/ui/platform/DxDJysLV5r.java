package androidx.compose.ui.platform;

import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.semantics.BsUTWEAMAI;
import androidx.compose.ui.semantics.Wja3o2vx62;
import androidx.compose.ui.semantics.eyd3OXAZgV;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.OoooOo0.C0769DxDJysLV5r;
import oOOO0O0O.OoooOo0.C0789OooOOoo;
import oOOO0O0O.o0000Oo0.C1224OooOO0o;
import oOOO0O0O.o0000Oo0.C1258Ooooo00;
import oOOO0O0O.o0000Oo0.C1259Ooooo0o;
import oOOO0O0O.o0000Oo0.OooOOO;
import oOOO0O0O.o0000Oo0.OooOOO0;
import oOOO0O0O.o0000o0.C1294HISPj7KHQ7;
import oOOO0O0O.o0000o0.OooO00o;
import oOOO0O0O.o0000o0.OooO0O0;
import oOOO0O0O.o0000o0.OyIbF7L6XB;
import oOOO0O0O.o0000o0.R7N8DF4OVS;
import oOOO0O0O.o0000o0.SJowARcXwM;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000o000.cWbN6pumKk;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;

public final class DxDJysLV5r extends C1565Wja3o2vx62 {
    private static final int[] AccessibilityActionsResourceIds = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private int accessibilityCursorPosition;
    private boolean accessibilityForceEnabledForTesting;
    private final AccessibilityManager accessibilityManager;
    private C0789OooOOoo actionIdToLabel;
    private final C8515BsUTWEAMAI boundsUpdateChannel;
    private boolean checkingForSemanticsChanges;
    private Map<Integer, C1259Ooooo0o> currentSemanticsNodes;
    private boolean currentSemanticsNodesInvalidated;
    private int focusedVirtualViewId;
    /* access modifiers changed from: private */
    public final Handler handler;
    private int hoveredVirtualViewId = Integer.MIN_VALUE;
    private C0789OooOOoo labelToActionId;
    private cWbN6pumKk nodeProvider;
    private C0769DxDJysLV5r paneDisplayed;
    private OooOOO0 pendingTextTraversedEvent;
    private Map<Integer, OooOOO> previousSemanticsNodes;
    private OooOOO previousSemanticsRoot;
    private Integer previousTraversedNode;
    private final List<C1258Ooooo00> scrollObservationScopes;
    /* access modifiers changed from: private */
    public final Runnable semanticsChangeChecker;
    private final Function1<C1258Ooooo00, Unit> sendScrollEventIfNeededLambda;
    private final C0769DxDJysLV5r subtreeChangedLayoutNodes;
    private final eyd3OXAZgV view;

    public DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "view");
        this.view = eyd3oxazgv;
        Object systemService = eyd3oxazgv.getContext().getSystemService("accessibility");
        if (systemService != null) {
            this.accessibilityManager = (AccessibilityManager) systemService;
            this.handler = new Handler(Looper.getMainLooper());
            this.nodeProvider = new cWbN6pumKk(new C1224OooOO0o(this));
            this.focusedVirtualViewId = Integer.MIN_VALUE;
            this.actionIdToLabel = new C0789OooOOoo(0);
            this.labelToActionId = new C0789OooOOoo(0);
            this.accessibilityCursorPosition = -1;
            this.subtreeChangedLayoutNodes = new C0769DxDJysLV5r(0);
            this.boundsUpdateChannel = C4651Wja3o2vx62.HISPj7KHQ7(-1, 6, (BufferOverflow) null);
            this.currentSemanticsNodesInvalidated = true;
            this.currentSemanticsNodes = HISPj7KHQ7.BsUTWEAMAI();
            this.paneDisplayed = new C0769DxDJysLV5r(0);
            this.previousSemanticsNodes = new LinkedHashMap();
            this.previousSemanticsRoot = new OooOOO(eyd3oxazgv.getSemanticsOwner().HISPj7KHQ7(), HISPj7KHQ7.BsUTWEAMAI());
            eyd3oxazgv.addOnAttachStateChangeListener(new oOOO0O0O.OoooO00.DxDJysLV5r(this, 2));
            this.semanticsChangeChecker = new com.facebook.appevents.DxDJysLV5r(this, 18);
            this.scrollObservationScopes = new ArrayList();
            this.sendScrollEventIfNeededLambda = new AndroidComposeViewAccessibilityDelegateCompat$sendScrollEventIfNeededLambda$1(this);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
    }

    /* JADX WARNING: type inference failed for: r1v36, types: [oOOO0O0O.o0000o0O.DxDJysLV5r] */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0478, code lost:
        if (r0.HISPj7KHQ7() != null) goto L_0x045b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0485, code lost:
        if (r0.HISPj7KHQ7() == null) goto L_0x045b;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(androidx.compose.ui.platform.DxDJysLV5r r21) {
        /*
            r6 = r21
            r7 = 1
            java.lang.String r0 = "this$0"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            androidx.compose.ui.platform.eyd3OXAZgV r0 = r6.view
            r8 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r0.OooOOoo(r7)
            androidx.compose.ui.platform.eyd3OXAZgV r0 = r6.view
            oOOO0O0O.o0000o0.OooO0O0 r0 = r0.getSemanticsOwner()
            androidx.compose.ui.semantics.DxDJysLV5r r0 = r0.HISPj7KHQ7()
            oOOO0O0O.o0000Oo0.OooOOO r1 = r6.previousSemanticsRoot
            r6.OooOo0O(r0, r1)
            java.util.Map r10 = r21.OooO0o0()
            java.lang.String r0 = "newSemanticsNodes"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.util.ArrayList r11 = new java.util.ArrayList
            java.util.List<oOOO0O0O.o0000Oo0.Ooooo00> r0 = r6.scrollObservationScopes
            java.util.Collection r0 = (java.util.Collection) r0
            r11.<init>(r0)
            java.util.List<oOOO0O0O.o0000Oo0.Ooooo00> r0 = r6.scrollObservationScopes
            r0.clear()
            java.util.Set r0 = r10.keySet()
            java.util.Iterator r12 = r0.iterator()
        L_0x0040:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L_0x04cb
            java.lang.Object r0 = r12.next()
            java.lang.Number r0 = (java.lang.Number) r0
            int r5 = r0.intValue()
            java.util.Map<java.lang.Integer, oOOO0O0O.o0000Oo0.OooOOO> r0 = r6.previousSemanticsNodes
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Object r0 = r0.get(r1)
            r16 = r0
            oOOO0O0O.o0000Oo0.OooOOO r16 = (oOOO0O0O.o0000Oo0.OooOOO) r16
            if (r16 != 0) goto L_0x0061
            goto L_0x0040
        L_0x0061:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.lang.Object r0 = r10.get(r0)
            oOOO0O0O.o0000Oo0.Ooooo0o r0 = (oOOO0O0O.o0000Oo0.C1259Ooooo0o) r0
            if (r0 == 0) goto L_0x0074
            androidx.compose.ui.semantics.DxDJysLV5r r0 = r0.Wja3o2vx62()
            r17 = r0
            goto L_0x0076
        L_0x0074:
            r17 = 0
        L_0x0076:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r17)
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r17.OooO0o0()
            java.util.Iterator r18 = r0.iterator()
            r19 = r8
        L_0x0083:
            boolean r0 = r18.hasNext()
            r1 = 2048(0x800, float:2.87E-42)
            r2 = 8
            if (r0 == 0) goto L_0x0493
            java.lang.Object r0 = r18.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r3 = r0.getKey()
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OyIbF7L6XB()
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r3 != 0) goto L_0x00b2
            java.lang.Object r3 = r0.getKey()
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOo()
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r3 == 0) goto L_0x00b0
            goto L_0x00b2
        L_0x00b0:
            r4 = r8
            goto L_0x00c7
        L_0x00b2:
            oOOO0O0O.o0000Oo0.Ooooo00 r3 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOo0(r5, r11)
            if (r3 == 0) goto L_0x00ba
            r4 = r8
            goto L_0x00c2
        L_0x00ba:
            oOOO0O0O.o0000Oo0.Ooooo00 r3 = new oOOO0O0O.o0000Oo0.Ooooo00
            java.util.List<oOOO0O0O.o0000Oo0.Ooooo00> r4 = r6.scrollObservationScopes
            r3.<init>(r5, r4)
            r4 = r7
        L_0x00c2:
            java.util.List<oOOO0O0O.o0000Oo0.Ooooo00> r13 = r6.scrollObservationScopes
            r13.add(r3)
        L_0x00c7:
            if (r4 != 0) goto L_0x00e5
            java.lang.Object r3 = r0.getValue()
            oOOO0O0O.o0000o0.cWbN6pumKk r4 = r16.Wja3o2vx62()
            java.lang.Object r13 = r0.getKey()
            androidx.compose.ui.semantics.cWbN6pumKk r13 = (androidx.compose.ui.semantics.cWbN6pumKk) r13
            java.lang.Object r4 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r4, r13)
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r3 == 0) goto L_0x00e5
        L_0x00e1:
            r13 = r5
        L_0x00e2:
            r3 = 0
            goto L_0x040f
        L_0x00e5:
            java.lang.Object r3 = r0.getKey()
            androidx.compose.ui.semantics.cWbN6pumKk r3 = (androidx.compose.ui.semantics.cWbN6pumKk) r3
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO0oO()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r4 == 0) goto L_0x010f
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L_0x0107
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = r16.eyd3OXAZgV()
            if (r1 == 0) goto L_0x00e1
            r6.OooOOoo(r5, r2, r0)
            goto L_0x00e1
        L_0x0107:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.String"
            r0.<init>(r1)
            throw r0
        L_0x010f:
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOO0()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r4 == 0) goto L_0x011b
            r4 = r7
            goto L_0x0123
        L_0x011b:
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOo0()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
        L_0x0123:
            r13 = 64
            if (r4 == 0) goto L_0x013a
            int r0 = r6.OooOOOO(r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            OooOOo(r6, r0, r1, r3, r2)
            int r0 = r6.OooOOOO(r5)
            OooOOo(r6, r0, r1, r9, r2)
            goto L_0x00e1
        L_0x013a:
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r4 == 0) goto L_0x0157
            int r0 = r6.OooOOOO(r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            OooOOo(r6, r0, r1, r3, r2)
            int r0 = r6.OooOOOO(r5)
            OooOOo(r6, r0, r1, r9, r2)
            goto L_0x00e1
        L_0x0157:
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOO0o()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            r8 = 4
            if (r4 == 0) goto L_0x0205
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r17.R7N8DF4OVS()
            androidx.compose.ui.semantics.cWbN6pumKk r3 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOO0()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r3)
            oOOO0O0O.o0000o0.BsUTWEAMAI r0 = (oOOO0O0O.o0000o0.C1292BsUTWEAMAI) r0
            int r3 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Tab
            if (r0 != 0) goto L_0x0178
            r0 = 0
            goto L_0x0180
        L_0x0178:
            int r0 = r0.SJowARcXwM()
            boolean r0 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.cWbN6pumKk(r0, r3)
        L_0x0180:
            if (r0 == 0) goto L_0x01f1
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r17.R7N8DF4OVS()
            androidx.compose.ui.semantics.cWbN6pumKk r3 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOO0o()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r3)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r3)
            if (r0 == 0) goto L_0x01e8
            int r0 = r6.OooOOOO(r5)
            android.view.accessibility.AccessibilityEvent r0 = r6.OyIbF7L6XB(r0, r8)
            androidx.compose.ui.semantics.DxDJysLV5r r1 = new androidx.compose.ui.semantics.DxDJysLV5r
            oOOO0O0O.o0000o0.SJowARcXwM r2 = r17.OooO00o()
            r1.<init>(r2, r7)
            oOOO0O0O.o0000o0.cWbN6pumKk r2 = r1.R7N8DF4OVS()
            androidx.compose.ui.semantics.cWbN6pumKk r3 = androidx.compose.ui.semantics.BsUTWEAMAI.eyd3OXAZgV()
            java.lang.Object r2 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r2, r3)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L_0x01bc
            java.lang.String r2 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOO0(r2)
            goto L_0x01bd
        L_0x01bc:
            r2 = 0
        L_0x01bd:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r1.R7N8DF4OVS()
            androidx.compose.ui.semantics.cWbN6pumKk r3 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOOO()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r3)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L_0x01d2
            java.lang.String r1 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOO0(r1)
            goto L_0x01d3
        L_0x01d2:
            r1 = 0
        L_0x01d3:
            if (r2 == 0) goto L_0x01da
            r0.setContentDescription(r2)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L_0x01da:
            if (r1 == 0) goto L_0x01e3
            java.util.List r2 = r0.getText()
            r2.add(r1)
        L_0x01e3:
            r6.OooOOOo(r0)
            goto L_0x00e1
        L_0x01e8:
            int r0 = r6.OooOOOO(r5)
            OooOOo(r6, r0, r1, r9, r2)
            goto L_0x00e1
        L_0x01f1:
            int r0 = r6.OooOOOO(r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            OooOOo(r6, r0, r1, r3, r2)
            int r0 = r6.OooOOOO(r5)
            OooOOo(r6, r0, r1, r9, r2)
            goto L_0x00e1
        L_0x0205:
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.eyd3OXAZgV()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r4 == 0) goto L_0x022c
            int r2 = r6.OooOOOO(r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L_0x0224
            java.util.List r0 = (java.util.List) r0
            r6.OooOOo0(r2, r1, r3, r0)
            goto L_0x00e1
        L_0x0224:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"
            r0.<init>(r1)
            throw r0
        L_0x022c:
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.BsUTWEAMAI()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            java.lang.String r8 = ""
            if (r4 == 0) goto L_0x02cb
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r17.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r3 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0oO()
            boolean r0 = r0.DxDJysLV5r(r3)
            if (r0 == 0) goto L_0x02bd
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r16.Wja3o2vx62()
            oOOO0O0O.o0000o0O.DxDJysLV5r r0 = OooO0oO(r0)
            if (r0 == 0) goto L_0x0251
            goto L_0x0252
        L_0x0251:
            r0 = r8
        L_0x0252:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r17.OooO0o0()
            oOOO0O0O.o0000o0O.DxDJysLV5r r1 = OooO0oO(r1)
            if (r1 == 0) goto L_0x025d
            r8 = r1
        L_0x025d:
            int r1 = r0.length()
            int r2 = r8.length()
            if (r1 <= r2) goto L_0x0269
            r3 = r2
            goto L_0x026a
        L_0x0269:
            r3 = r1
        L_0x026a:
            r4 = 0
        L_0x026b:
            if (r4 >= r3) goto L_0x027a
            char r13 = r0.charAt(r4)
            char r14 = r8.charAt(r4)
            if (r13 == r14) goto L_0x0278
            goto L_0x027a
        L_0x0278:
            int r4 = r4 + r7
            goto L_0x026b
        L_0x027a:
            r13 = 0
        L_0x027b:
            int r14 = r3 - r4
            if (r13 >= r14) goto L_0x0293
            int r14 = r1 + -1
            int r14 = r14 - r13
            char r14 = r0.charAt(r14)
            int r20 = r2 + -1
            int r15 = r20 - r13
            char r15 = r8.charAt(r15)
            if (r14 == r15) goto L_0x0291
            goto L_0x0293
        L_0x0291:
            int r13 = r13 + r7
            goto L_0x027b
        L_0x0293:
            int r1 = r1 - r13
            int r1 = r1 - r4
            int r2 = r2 - r13
            int r2 = r2 - r4
            int r3 = r6.OooOOOO(r5)
            r13 = 16
            android.view.accessibility.AccessibilityEvent r3 = r6.OyIbF7L6XB(r3, r13)
            r3.setFromIndex(r4)
            r3.setRemovedCount(r1)
            r3.setAddedCount(r2)
            r3.setBeforeText(r0)
            java.util.List r0 = r3.getText()
            java.lang.CharSequence r1 = OooOoO0(r8)
            r0.add(r1)
            r6.OooOOOo(r3)
            goto L_0x00e1
        L_0x02bd:
            int r0 = r6.OooOOOO(r5)
            r3 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            OooOOo(r6, r0, r1, r3, r2)
            goto L_0x00e1
        L_0x02cb:
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOOo()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r4 == 0) goto L_0x0338
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r17.OooO0o0()
            oOOO0O0O.o0000o0O.DxDJysLV5r r0 = OooO0oO(r0)
            if (r0 == 0) goto L_0x02e7
            java.lang.String r0 = r0.BsUTWEAMAI()
            if (r0 != 0) goto L_0x02e6
            goto L_0x02e7
        L_0x02e6:
            r8 = r0
        L_0x02e7:
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r17.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r1 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOOo()
            java.lang.Object r0 = r0.R7N8DF4OVS(r1)
            oOOO0O0O.o0000o0O.OooOOO0 r0 = (oOOO0O0O.o0000o0O.OooOOO0) r0
            long r0 = r0.SJowARcXwM()
            int r2 = r6.OooOOOO(r5)
            r3 = 32
            long r13 = r0 >> r3
            int r3 = (int) r13
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r13 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r13
            int r0 = (int) r0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            int r0 = r8.length()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
            java.lang.CharSequence r0 = OooOoO0(r8)
            r8 = r0
            java.lang.String r8 = (java.lang.String) r8
            r0 = r21
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r13
            r13 = r5
            r5 = r8
            android.view.accessibility.AccessibilityEvent r0 = r0.OooO00o(r1, r2, r3, r4, r5)
            r6.OooOOOo(r0)
            int r0 = r17.cWbN6pumKk()
            r6.OooOo00(r0)
            goto L_0x00e2
        L_0x0338:
            r13 = r5
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OyIbF7L6XB()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r4 == 0) goto L_0x0345
            r4 = r7
            goto L_0x034d
        L_0x0345:
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOo()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
        L_0x034d:
            if (r4 == 0) goto L_0x0386
            androidx.compose.ui.node.BsUTWEAMAI r0 = r17.OyIbF7L6XB()
            r6.OooO(r0)
            java.util.List<oOOO0O0O.o0000Oo0.Ooooo00> r0 = r6.scrollObservationScopes
            oOOO0O0O.o0000Oo0.Ooooo00 r0 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOo0(r13, r0)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r17.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r2 = androidx.compose.ui.semantics.BsUTWEAMAI.OyIbF7L6XB()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r2)
            oOOO0O0O.o0000o0.R7N8DF4OVS r1 = (oOOO0O0O.o0000o0.R7N8DF4OVS) r1
            r0.R7N8DF4OVS(r1)
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r17.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r2 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOo()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r2)
            oOOO0O0O.o0000o0.R7N8DF4OVS r1 = (oOOO0O0O.o0000o0.R7N8DF4OVS) r1
            r0.OyIbF7L6XB(r1)
            r6.OooOo0(r0)
            goto L_0x00e2
        L_0x0386:
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.cWbN6pumKk()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r4 == 0) goto L_0x03c2
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L_0x03ba
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x03ad
            int r0 = r17.cWbN6pumKk()
            int r0 = r6.OooOOOO(r0)
            android.view.accessibility.AccessibilityEvent r0 = r6.OyIbF7L6XB(r0, r2)
            r6.OooOOOo(r0)
        L_0x03ad:
            int r0 = r17.cWbN6pumKk()
            int r0 = r6.OooOOOO(r0)
            OooOOo(r6, r0, r1, r9, r2)
            goto L_0x00e2
        L_0x03ba:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Boolean"
            r0.<init>(r1)
            throw r0
        L_0x03c2:
            androidx.compose.ui.semantics.cWbN6pumKk r1 = androidx.compose.ui.semantics.Wja3o2vx62.eyd3OXAZgV()
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r1)
            if (r1 == 0) goto L_0x0434
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r17.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r1 = androidx.compose.ui.semantics.Wja3o2vx62.eyd3OXAZgV()
            java.lang.Object r0 = r0.R7N8DF4OVS(r1)
            java.util.List r0 = (java.util.List) r0
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r16.Wja3o2vx62()
            androidx.compose.ui.semantics.cWbN6pumKk r2 = androidx.compose.ui.semantics.Wja3o2vx62.eyd3OXAZgV()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r2)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L_0x0427
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            int r3 = r0.size()
            if (r3 > 0) goto L_0x041d
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            int r3 = r1.size()
            if (r3 > 0) goto L_0x0413
            boolean r1 = r2.containsAll(r0)
            if (r1 == 0) goto L_0x0431
            boolean r0 = r0.containsAll(r2)
            if (r0 != 0) goto L_0x040d
            goto L_0x0431
        L_0x040d:
            r19 = 0
        L_0x040f:
            r5 = r13
            r8 = 0
            goto L_0x0083
        L_0x0413:
            r2 = 0
            java.lang.Object r0 = r1.get(r2)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r0)
            r3 = 0
            throw r3
        L_0x041d:
            r2 = 0
            r3 = 0
            java.lang.Object r0 = r0.get(r2)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r0)
            throw r3
        L_0x0427:
            r3 = 0
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r7
            if (r0 == 0) goto L_0x040f
        L_0x0431:
            r19 = r7
            goto L_0x040f
        L_0x0434:
            r3 = 0
            java.lang.Object r1 = r0.getValue()
            boolean r1 = r1 instanceof oOOO0O0O.o0000o0.C1294HISPj7KHQ7
            if (r1 == 0) goto L_0x0431
            java.lang.Object r1 = r0.getValue()
            if (r1 == 0) goto L_0x048b
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            oOOO0O0O.o0000o0.cWbN6pumKk r2 = r16.Wja3o2vx62()
            java.lang.Object r0 = r0.getKey()
            androidx.compose.ui.semantics.cWbN6pumKk r0 = (androidx.compose.ui.semantics.cWbN6pumKk) r0
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r2, r0)
            if (r1 != r0) goto L_0x0457
        L_0x0455:
            r2 = r7
            goto L_0x0488
        L_0x0457:
            boolean r2 = r0 instanceof oOOO0O0O.o0000o0.C1294HISPj7KHQ7
            if (r2 != 0) goto L_0x045d
        L_0x045b:
            r2 = 0
            goto L_0x0488
        L_0x045d:
            java.lang.String r2 = r1.Wja3o2vx62()
            oOOO0O0O.o0000o0.HISPj7KHQ7 r0 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r0
            java.lang.String r4 = r0.Wja3o2vx62()
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r4)
            if (r2 != 0) goto L_0x046e
            goto L_0x045b
        L_0x046e:
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r2 = r1.HISPj7KHQ7()
            if (r2 != 0) goto L_0x047b
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r2 = r0.HISPj7KHQ7()
            if (r2 == 0) goto L_0x047b
            goto L_0x045b
        L_0x047b:
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r1 = r1.HISPj7KHQ7()
            if (r1 == 0) goto L_0x0455
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r0 = r0.HISPj7KHQ7()
            if (r0 != 0) goto L_0x0455
            goto L_0x045b
        L_0x0488:
            r19 = r2 ^ 1
            goto L_0x040f
        L_0x048b:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"
            r0.<init>(r1)
            throw r0
        L_0x0493:
            r13 = r5
            if (r19 != 0) goto L_0x04bf
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r16.Wja3o2vx62()
            java.util.Iterator r0 = r0.iterator()
        L_0x049e:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x04bd
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            oOOO0O0O.o0000o0.cWbN6pumKk r4 = r17.R7N8DF4OVS()
            java.lang.Object r3 = r3.getKey()
            androidx.compose.ui.semantics.cWbN6pumKk r3 = (androidx.compose.ui.semantics.cWbN6pumKk) r3
            boolean r3 = r4.DxDJysLV5r(r3)
            if (r3 != 0) goto L_0x049e
            r19 = r7
            goto L_0x04bf
        L_0x04bd:
            r19 = 0
        L_0x04bf:
            if (r19 == 0) goto L_0x04c8
            int r0 = r6.OooOOOO(r13)
            OooOOo(r6, r0, r1, r9, r2)
        L_0x04c8:
            r8 = 0
            goto L_0x0040
        L_0x04cb:
            r3 = 0
            oOOO0O0O.OoooOo0.DxDJysLV5r r0 = r6.paneDisplayed
            r0.getClass()
            oOOO0O0O.OoooOo0.Wja3o2vx62 r1 = new oOOO0O0O.OoooOo0.Wja3o2vx62
            r1.<init>(r0)
        L_0x04d6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L_0x0535
            java.lang.Object r0 = r1.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            java.util.Map r2 = r21.OooO0o0()
            java.lang.Object r2 = r2.get(r0)
            oOOO0O0O.o0000Oo0.Ooooo0o r2 = (oOOO0O0O.o0000Oo0.C1259Ooooo0o) r2
            if (r2 == 0) goto L_0x04f3
            androidx.compose.ui.semantics.DxDJysLV5r r2 = r2.Wja3o2vx62()
            goto L_0x04f4
        L_0x04f3:
            r2 = r3
        L_0x04f4:
            if (r2 == 0) goto L_0x0504
            oOOO0O0O.o0000o0.cWbN6pumKk r2 = r2.R7N8DF4OVS()
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO0oO()
            boolean r2 = r2.DxDJysLV5r(r4)
            if (r2 != 0) goto L_0x04d6
        L_0x0504:
            oOOO0O0O.OoooOo0.DxDJysLV5r r2 = r6.paneDisplayed
            r2.remove(r0)
            java.lang.String r2 = "id"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            int r2 = r0.intValue()
            java.util.Map<java.lang.Integer, oOOO0O0O.o0000Oo0.OooOOO> r4 = r6.previousSemanticsNodes
            java.lang.Object r0 = r4.get(r0)
            oOOO0O0O.o0000Oo0.OooOOO r0 = (oOOO0O0O.o0000Oo0.OooOOO) r0
            if (r0 == 0) goto L_0x052f
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r0.Wja3o2vx62()
            if (r0 == 0) goto L_0x052f
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO0oO()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r4)
            java.lang.String r0 = (java.lang.String) r0
        L_0x052c:
            r4 = 32
            goto L_0x0531
        L_0x052f:
            r0 = r3
            goto L_0x052c
        L_0x0531:
            r6.OooOOoo(r2, r4, r0)
            goto L_0x04d6
        L_0x0535:
            java.util.Map<java.lang.Integer, oOOO0O0O.o0000Oo0.OooOOO> r0 = r6.previousSemanticsNodes
            r0.clear()
            java.util.Map r0 = r21.OooO0o0()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0546:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x05bd
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            oOOO0O0O.o0000Oo0.Ooooo0o r2 = (oOOO0O0O.o0000Oo0.C1259Ooooo0o) r2
            androidx.compose.ui.semantics.DxDJysLV5r r2 = r2.Wja3o2vx62()
            oOOO0O0O.o0000o0.cWbN6pumKk r2 = r2.R7N8DF4OVS()
            androidx.compose.ui.semantics.cWbN6pumKk r3 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO0oO()
            boolean r2 = r2.DxDJysLV5r(r3)
            if (r2 == 0) goto L_0x059e
            oOOO0O0O.OoooOo0.DxDJysLV5r r2 = r6.paneDisplayed
            java.lang.Object r3 = r1.getKey()
            boolean r2 = r2.add(r3)
            if (r2 == 0) goto L_0x059e
            java.lang.Object r2 = r1.getKey()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r3 = r1.getValue()
            oOOO0O0O.o0000Oo0.Ooooo0o r3 = (oOOO0O0O.o0000Oo0.C1259Ooooo0o) r3
            androidx.compose.ui.semantics.DxDJysLV5r r3 = r3.Wja3o2vx62()
            oOOO0O0O.o0000o0.cWbN6pumKk r3 = r3.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO0oO()
            java.lang.Object r3 = r3.R7N8DF4OVS(r4)
            java.lang.String r3 = (java.lang.String) r3
            r4 = 16
            r6.OooOOoo(r2, r4, r3)
            goto L_0x05a0
        L_0x059e:
            r4 = 16
        L_0x05a0:
            java.util.Map<java.lang.Integer, oOOO0O0O.o0000Oo0.OooOOO> r2 = r6.previousSemanticsNodes
            java.lang.Object r3 = r1.getKey()
            oOOO0O0O.o0000Oo0.OooOOO r5 = new oOOO0O0O.o0000Oo0.OooOOO
            java.lang.Object r1 = r1.getValue()
            oOOO0O0O.o0000Oo0.Ooooo0o r1 = (oOOO0O0O.o0000Oo0.C1259Ooooo0o) r1
            androidx.compose.ui.semantics.DxDJysLV5r r1 = r1.Wja3o2vx62()
            java.util.Map r7 = r21.OooO0o0()
            r5.<init>(r1, r7)
            r2.put(r3, r5)
            goto L_0x0546
        L_0x05bd:
            oOOO0O0O.o0000Oo0.OooOOO r0 = new oOOO0O0O.o0000Oo0.OooOOO
            androidx.compose.ui.platform.eyd3OXAZgV r1 = r6.view
            oOOO0O0O.o0000o0.OooO0O0 r1 = r1.getSemanticsOwner()
            androidx.compose.ui.semantics.DxDJysLV5r r1 = r1.HISPj7KHQ7()
            java.util.Map r2 = r21.OooO0o0()
            r0.<init>(r1, r2)
            r6.previousSemanticsRoot = r0
            r0 = 0
            r6.checkingForSemanticsChanges = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.DxDJysLV5r.HISPj7KHQ7(androidx.compose.ui.platform.DxDJysLV5r):void");
    }

    public static String OooO0o(androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r) {
        oOOO0O0O.o0000o0O.DxDJysLV5r dxDJysLV5r2;
        if (dxDJysLV5r == null) {
            return null;
        }
        if (dxDJysLV5r.OooO0o0().DxDJysLV5r(BsUTWEAMAI.eyd3OXAZgV())) {
            return C8252OooO0OO.OooOO0((List) dxDJysLV5r.OooO0o0().R7N8DF4OVS(BsUTWEAMAI.eyd3OXAZgV()));
        }
        if (dxDJysLV5r.OooO0o0().DxDJysLV5r(Wja3o2vx62.OooO0oO())) {
            oOOO0O0O.o0000o0O.DxDJysLV5r OooO0oO = OooO0oO(dxDJysLV5r.OooO0o0());
            if (OooO0oO != null) {
                return OooO0oO.BsUTWEAMAI();
            }
            return null;
        }
        List list = (List) eyd3OXAZgV.HISPj7KHQ7(dxDJysLV5r.OooO0o0(), BsUTWEAMAI.OooOOOO());
        if (list == null || (dxDJysLV5r2 = (oOOO0O0O.o0000o0O.DxDJysLV5r) OooOO0.o0000(list)) == null) {
            return null;
        }
        return dxDJysLV5r2.BsUTWEAMAI();
    }

    public static oOOO0O0O.o0000o0O.DxDJysLV5r OooO0oO(oOOO0O0O.o0000o0.cWbN6pumKk cwbn6pumkk) {
        return (oOOO0O0O.o0000o0O.DxDJysLV5r) eyd3OXAZgV.HISPj7KHQ7(cwbn6pumkk, BsUTWEAMAI.BsUTWEAMAI());
    }

    public static final boolean OooOO0o(R7N8DF4OVS r7n8df4ovs, float f) {
        return (f < 0.0f && ((Number) r7n8df4ovs.eyd3OXAZgV().invoke()).floatValue() > 0.0f) || (f > 0.0f && ((Number) r7n8df4ovs.eyd3OXAZgV().invoke()).floatValue() < ((Number) r7n8df4ovs.HISPj7KHQ7().invoke()).floatValue());
    }

    public static final boolean OooOOO(R7N8DF4OVS r7n8df4ovs) {
        return (((Number) r7n8df4ovs.eyd3OXAZgV().invoke()).floatValue() < ((Number) r7n8df4ovs.HISPj7KHQ7().invoke()).floatValue() && !r7n8df4ovs.Wja3o2vx62()) || (((Number) r7n8df4ovs.eyd3OXAZgV().invoke()).floatValue() > 0.0f && r7n8df4ovs.Wja3o2vx62());
    }

    public static final boolean OooOOO0(R7N8DF4OVS r7n8df4ovs) {
        return (((Number) r7n8df4ovs.eyd3OXAZgV().invoke()).floatValue() > 0.0f && !r7n8df4ovs.Wja3o2vx62()) || (((Number) r7n8df4ovs.eyd3OXAZgV().invoke()).floatValue() < ((Number) r7n8df4ovs.HISPj7KHQ7().invoke()).floatValue() && r7n8df4ovs.Wja3o2vx62());
    }

    public static /* synthetic */ void OooOOo(DxDJysLV5r dxDJysLV5r, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        dxDJysLV5r.OooOOo0(i, i2, num, (List) null);
    }

    public static CharSequence OooOoO0(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return charSequence;
        }
        int length = charSequence.length();
        int i = DefaultOggSeeker.MATCH_BYTE_RANGE;
        if (length <= 100000) {
            return charSequence;
        }
        if (Character.isHighSurrogate(charSequence.charAt(DescriptorProtos$Edition.EDITION_99999_TEST_ONLY_VALUE)) && Character.isLowSurrogate(charSequence.charAt(DefaultOggSeeker.MATCH_BYTE_RANGE))) {
            i = 99999;
        }
        return charSequence.subSequence(0, i);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v21, resolved type: oOOO0O0O.o0000Oo0.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v45, resolved type: oOOO0O0O.o0000Oo0.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v46, resolved type: oOOO0O0O.o0000Oo0.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v47, resolved type: oOOO0O0O.o0000Oo0.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v48, resolved type: oOOO0O0O.o0000Oo0.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v49, resolved type: oOOO0O0O.o0000Oo0.BsUTWEAMAI} */
    /* JADX WARNING: type inference failed for: r6v34, types: [oOOO0O0O.o0000Oo0.HISPj7KHQ7, oOOO0O0O.o0000Oo0.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r6v37, types: [oOOO0O0O.o0000Oo0.HISPj7KHQ7, oOOO0O0O.o0000Oo0.BsUTWEAMAI] */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x05ae, code lost:
        if (r1 != 16) goto L_0x06bf;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:431:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00ff  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean R7N8DF4OVS(androidx.compose.ui.platform.DxDJysLV5r r18, int r19, int r20, android.os.Bundle r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            java.util.Map r4 = r18.OooO0o0()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r19)
            java.lang.Object r4 = r4.get(r5)
            oOOO0O0O.o0000Oo0.Ooooo0o r4 = (oOOO0O0O.o0000Oo0.C1259Ooooo0o) r4
            r5 = 0
            if (r4 == 0) goto L_0x0767
            androidx.compose.ui.semantics.DxDJysLV5r r4 = r4.Wja3o2vx62()
            if (r4 != 0) goto L_0x0021
            goto L_0x0767
        L_0x0021:
            r6 = 65536(0x10000, float:9.18355E-41)
            r14 = 1
            r7 = 12
            r8 = 0
            r9 = 64
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == r9) goto L_0x0747
            r9 = 128(0x80, float:1.794E-43)
            if (r2 == r9) goto L_0x0737
            r6 = 2
            r9 = 512(0x200, float:7.175E-43)
            r10 = 256(0x100, float:3.59E-43)
            r11 = -1
            if (r2 == r10) goto L_0x0555
            if (r2 == r9) goto L_0x0555
            r9 = 16384(0x4000, float:2.2959E-41)
            if (r2 == r9) goto L_0x0531
            r9 = 131072(0x20000, float:1.83671E-40)
            if (r2 == r9) goto L_0x050b
            boolean r9 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO00o(r4)
            if (r9 != 0) goto L_0x004b
            goto L_0x0767
        L_0x004b:
            if (r2 == r14) goto L_0x04e7
            if (r2 == r6) goto L_0x04c5
            r6 = 0
            switch(r2) {
                case 16: goto L_0x049a;
                case 32: goto L_0x0476;
                case 4096: goto L_0x02d4;
                case 8192: goto L_0x02d4;
                case 32768: goto L_0x02b0;
                case 65536: goto L_0x028c;
                case 262144: goto L_0x0268;
                case 524288: goto L_0x0244;
                case 1048576: goto L_0x0220;
                case 2097152: goto L_0x01e8;
                case 16908342: goto L_0x00c7;
                case 16908349: goto L_0x008f;
                default: goto L_0x0053;
            }
        L_0x0053:
            switch(r2) {
                case 16908344: goto L_0x02d4;
                case 16908345: goto L_0x02d4;
                case 16908346: goto L_0x02d4;
                case 16908347: goto L_0x02d4;
                default: goto L_0x0056;
            }
        L_0x0056:
            oOOO0O0O.OoooOo0.OooOOoo r0 = r0.actionIdToLabel
            r0.getClass()
            java.lang.Object r0 = oOOO0O0O.OoooOo0.C0791OooOo00.eyd3OXAZgV(r0, r1)
            oOOO0O0O.OoooOo0.OooOOoo r0 = (oOOO0O0O.OoooOo0.C0789OooOOoo) r0
            if (r0 == 0) goto L_0x0767
            java.lang.Object r0 = oOOO0O0O.OoooOo0.C0791OooOo00.eyd3OXAZgV(r0, r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 != 0) goto L_0x006d
            goto L_0x0767
        L_0x006d:
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r1 = androidx.compose.ui.semantics.Wja3o2vx62.eyd3OXAZgV()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r1)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L_0x007f
            goto L_0x0767
        L_0x007f:
            int r1 = r0.size()
            if (r1 > 0) goto L_0x0087
            goto L_0x0767
        L_0x0087:
            java.lang.Object r0 = r0.get(r5)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r0)
            throw r8
        L_0x008f:
            if (r3 == 0) goto L_0x0767
            java.lang.String r0 = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"
            boolean r1 = r3.containsKey(r0)
            if (r1 != 0) goto L_0x009b
            goto L_0x0767
        L_0x009b:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r2 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0o0()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r2)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x0767
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r1 = r1.HISPj7KHQ7()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto L_0x0767
            float r0 = r3.getFloat(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x00c7:
            androidx.compose.ui.semantics.DxDJysLV5r r0 = r4.OooO0O0()
            if (r0 == 0) goto L_0x00de
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r0.R7N8DF4OVS()
            if (r1 == 0) goto L_0x00de
            androidx.compose.ui.semantics.cWbN6pumKk r2 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0OO()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r2)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            goto L_0x00df
        L_0x00de:
            r1 = r8
        L_0x00df:
            if (r0 == 0) goto L_0x00fb
            if (r1 == 0) goto L_0x00e4
            goto L_0x00fb
        L_0x00e4:
            androidx.compose.ui.semantics.DxDJysLV5r r0 = r0.OooO0O0()
            if (r0 == 0) goto L_0x00de
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r0.R7N8DF4OVS()
            if (r1 == 0) goto L_0x00de
            androidx.compose.ui.semantics.cWbN6pumKk r2 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0OO()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r2)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            goto L_0x00df
        L_0x00fb:
            if (r0 != 0) goto L_0x00ff
            goto L_0x0767
        L_0x00ff:
            androidx.compose.ui.node.BsUTWEAMAI r2 = r0.SJowARcXwM()
            androidx.compose.ui.node.R7N8DF4OVS r2 = r2.OooOo00()
            oOOO0O0O.o00000OO.DxDJysLV5r r2 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0O0(r2)
            androidx.compose.ui.node.BsUTWEAMAI r3 = r0.SJowARcXwM()
            androidx.compose.ui.node.R7N8DF4OVS r3 = r3.OooOo00()
            androidx.compose.ui.node.R7N8DF4OVS r3 = r3.o0O0O00()
            if (r3 == 0) goto L_0x011e
            long r7 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.Oooo0OO(r3)
            goto L_0x0122
        L_0x011e:
            long r7 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
        L_0x0122:
            oOOO0O0O.o00000OO.DxDJysLV5r r2 = r2.OooO(r7)
            long r7 = r4.OooO0OO()
            androidx.compose.ui.node.R7N8DF4OVS r3 = r4.eyd3OXAZgV()
            long r9 = r3.OooOO0O()
            long r9 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.Oooo0oo(r9)
            oOOO0O0O.o00000OO.DxDJysLV5r r3 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.Wja3o2vx62(r7, r9)
            oOOO0O0O.o0000o0.cWbN6pumKk r7 = r0.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r8 = androidx.compose.ui.semantics.BsUTWEAMAI.OyIbF7L6XB()
            java.lang.Object r7 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r7, r8)
            oOOO0O0O.o0000o0.R7N8DF4OVS r7 = (oOOO0O0O.o0000o0.R7N8DF4OVS) r7
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r0.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r8 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOo()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r8)
            oOOO0O0O.o0000o0.R7N8DF4OVS r0 = (oOOO0O0O.o0000o0.R7N8DF4OVS) r0
            float r8 = r3.OyIbF7L6XB()
            float r9 = r2.OyIbF7L6XB()
            float r8 = r8 - r9
            float r9 = r3.OooO00o()
            float r10 = r2.OooO00o()
            float r9 = r9 - r10
            float r10 = java.lang.Math.signum(r8)
            float r11 = java.lang.Math.signum(r9)
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 != 0) goto L_0x0183
            float r10 = java.lang.Math.abs(r8)
            float r11 = java.lang.Math.abs(r9)
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 >= 0) goto L_0x0181
            goto L_0x0184
        L_0x0181:
            r8 = r9
            goto L_0x0184
        L_0x0183:
            r8 = r6
        L_0x0184:
            if (r7 == 0) goto L_0x018d
            boolean r7 = r7.Wja3o2vx62()
            if (r7 != r14) goto L_0x018d
            float r8 = -r8
        L_0x018d:
            boolean r4 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO0O0(r4)
            if (r4 == 0) goto L_0x0194
            float r8 = -r8
        L_0x0194:
            float r4 = r3.OooO0O0()
            float r7 = r2.OooO0O0()
            float r4 = r4 - r7
            float r3 = r3.DxDJysLV5r()
            float r2 = r2.DxDJysLV5r()
            float r3 = r3 - r2
            float r2 = java.lang.Math.signum(r4)
            float r7 = java.lang.Math.signum(r3)
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 != 0) goto L_0x01c1
            float r2 = java.lang.Math.abs(r4)
            float r6 = java.lang.Math.abs(r3)
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 >= 0) goto L_0x01c0
            r6 = r4
            goto L_0x01c1
        L_0x01c0:
            r6 = r3
        L_0x01c1:
            if (r0 == 0) goto L_0x01ca
            boolean r0 = r0.Wja3o2vx62()
            if (r0 != r14) goto L_0x01ca
            float r6 = -r6
        L_0x01ca:
            if (r1 == 0) goto L_0x0767
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r0 = r1.HISPj7KHQ7()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            if (r0 == 0) goto L_0x0767
            java.lang.Float r1 = java.lang.Float.valueOf(r8)
            java.lang.Float r2 = java.lang.Float.valueOf(r6)
            java.lang.Object r0 = r0.invoke(r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x01e8:
            if (r3 == 0) goto L_0x01f1
            java.lang.String r0 = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE"
            java.lang.String r0 = r3.getString(r0)
            goto L_0x01f2
        L_0x01f1:
            r0 = r8
        L_0x01f2:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r2 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0oO()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r2)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x0767
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r1 = r1.HISPj7KHQ7()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto L_0x0767
            oOOO0O0O.o0000o0O.DxDJysLV5r r2 = new oOOO0O0O.o0000o0O.DxDJysLV5r
            if (r0 != 0) goto L_0x0210
            java.lang.String r0 = ""
        L_0x0210:
            r3 = 6
            r2.<init>(r0, r8, r3)
            java.lang.Object r0 = r1.invoke(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x0220:
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r1 = androidx.compose.ui.semantics.Wja3o2vx62.BsUTWEAMAI()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r1)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r0 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r0
            if (r0 == 0) goto L_0x0767
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r0 = r0.HISPj7KHQ7()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L_0x0767
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x0244:
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r1 = androidx.compose.ui.semantics.Wja3o2vx62.HISPj7KHQ7()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r1)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r0 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r0
            if (r0 == 0) goto L_0x0767
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r0 = r0.HISPj7KHQ7()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L_0x0767
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x0268:
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r1 = androidx.compose.ui.semantics.Wja3o2vx62.R7N8DF4OVS()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r1)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r0 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r0
            if (r0 == 0) goto L_0x0767
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r0 = r0.HISPj7KHQ7()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L_0x0767
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x028c:
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r1 = androidx.compose.ui.semantics.Wja3o2vx62.DxDJysLV5r()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r1)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r0 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r0
            if (r0 == 0) goto L_0x0767
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r0 = r0.HISPj7KHQ7()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L_0x0767
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x02b0:
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r1 = androidx.compose.ui.semantics.Wja3o2vx62.OooO00o()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r1)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r0 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r0
            if (r0 == 0) goto L_0x0767
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r0 = r0.HISPj7KHQ7()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L_0x0767
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x02d4:
            r0 = 4096(0x1000, float:5.74E-42)
            if (r2 != r0) goto L_0x02da
            r0 = r14
            goto L_0x02db
        L_0x02da:
            r0 = r5
        L_0x02db:
            r1 = 8192(0x2000, float:1.14794E-41)
            if (r2 != r1) goto L_0x02e1
            r1 = r14
            goto L_0x02e2
        L_0x02e1:
            r1 = r5
        L_0x02e2:
            r3 = 16908345(0x1020039, float:2.387739E-38)
            if (r2 != r3) goto L_0x02e9
            r3 = r14
            goto L_0x02ea
        L_0x02e9:
            r3 = r5
        L_0x02ea:
            r7 = 16908347(0x102003b, float:2.3877394E-38)
            if (r2 != r7) goto L_0x02f1
            r7 = r14
            goto L_0x02f2
        L_0x02f1:
            r7 = r5
        L_0x02f2:
            r8 = 16908344(0x1020038, float:2.3877386E-38)
            if (r2 != r8) goto L_0x02f9
            r8 = r14
            goto L_0x02fa
        L_0x02f9:
            r8 = r5
        L_0x02fa:
            r9 = 16908346(0x102003a, float:2.3877392E-38)
            if (r2 != r9) goto L_0x0301
            r2 = r14
            goto L_0x0302
        L_0x0301:
            r2 = r5
        L_0x0302:
            if (r3 != 0) goto L_0x030d
            if (r7 != 0) goto L_0x030d
            if (r0 != 0) goto L_0x030d
            if (r1 == 0) goto L_0x030b
            goto L_0x030d
        L_0x030b:
            r9 = r5
            goto L_0x030e
        L_0x030d:
            r9 = r14
        L_0x030e:
            if (r8 != 0) goto L_0x0319
            if (r2 != 0) goto L_0x0319
            if (r0 != 0) goto L_0x0319
            if (r1 == 0) goto L_0x0317
            goto L_0x0319
        L_0x0317:
            r2 = r5
            goto L_0x031a
        L_0x0319:
            r2 = r14
        L_0x031a:
            if (r0 != 0) goto L_0x031e
            if (r1 == 0) goto L_0x03b9
        L_0x031e:
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r10 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r10)
            oOOO0O0O.o0000o0.DxDJysLV5r r0 = (oOOO0O0O.o0000o0.C1293DxDJysLV5r) r0
            oOOO0O0O.o0000o0.cWbN6pumKk r10 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r11 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0o0()
            java.lang.Object r10 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r10, r11)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r10 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r10
            if (r0 == 0) goto L_0x03b9
            if (r10 == 0) goto L_0x03b9
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r2 = r0.eyd3OXAZgV()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r2 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r2
            java.lang.Comparable r2 = r2.Wja3o2vx62()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.eyd3OXAZgV()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r3 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r3
            java.lang.Comparable r3 = r3.eyd3OXAZgV()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r2 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo0o0(r2, r3)
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r3 = r0.eyd3OXAZgV()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r3 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r3
            java.lang.Comparable r3 = r3.eyd3OXAZgV()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r4 = r0.eyd3OXAZgV()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r4 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r4
            java.lang.Comparable r4 = r4.Wja3o2vx62()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r3 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo0o(r3, r4)
            int r4 = r0.DxDJysLV5r()
            if (r4 <= 0) goto L_0x0395
            float r2 = r2 - r3
            int r3 = r0.DxDJysLV5r()
            int r3 = r3 + r14
        L_0x0392:
            float r3 = (float) r3
            float r2 = r2 / r3
            goto L_0x0399
        L_0x0395:
            float r2 = r2 - r3
            r3 = 20
            goto L_0x0392
        L_0x0399:
            if (r1 == 0) goto L_0x039c
            float r2 = -r2
        L_0x039c:
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r1 = r10.HISPj7KHQ7()
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto L_0x0767
            float r0 = r0.Wja3o2vx62()
            float r0 = r0 + r2
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x03b9:
            androidx.compose.ui.node.BsUTWEAMAI r0 = r4.SJowARcXwM()
            androidx.compose.ui.node.R7N8DF4OVS r0 = r0.OooOo00()
            oOOO0O0O.o00000OO.DxDJysLV5r r0 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooO0O0(r0)
            float r10 = r0.OooO0o0()
            float r0 = r0.SJowARcXwM()
            long r10 = oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(r10, r0)
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r12 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0OO()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r12)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r0 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r0
            if (r0 != 0) goto L_0x03e3
            goto L_0x0767
        L_0x03e3:
            oOOO0O0O.o0000o0.cWbN6pumKk r12 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r13 = androidx.compose.ui.semantics.BsUTWEAMAI.OyIbF7L6XB()
            java.lang.Object r12 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r12, r13)
            oOOO0O0O.o0000o0.R7N8DF4OVS r12 = (oOOO0O0O.o0000o0.R7N8DF4OVS) r12
            if (r12 == 0) goto L_0x0432
            if (r9 == 0) goto L_0x0432
            float r9 = oOOO0O0O.o00000OO.R7N8DF4OVS.cWbN6pumKk(r10)
            if (r3 != 0) goto L_0x03fd
            if (r1 == 0) goto L_0x03fe
        L_0x03fd:
            float r9 = -r9
        L_0x03fe:
            boolean r13 = r12.Wja3o2vx62()
            if (r13 == 0) goto L_0x0405
            float r9 = -r9
        L_0x0405:
            boolean r13 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO0O0(r4)
            if (r13 == 0) goto L_0x0410
            if (r3 != 0) goto L_0x040f
            if (r7 == 0) goto L_0x0410
        L_0x040f:
            float r9 = -r9
        L_0x0410:
            boolean r3 = OooOO0o(r12, r9)
            if (r3 == 0) goto L_0x0432
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r0 = r0.HISPj7KHQ7()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            if (r0 == 0) goto L_0x0767
            java.lang.Float r1 = java.lang.Float.valueOf(r9)
            java.lang.Float r2 = java.lang.Float.valueOf(r6)
            java.lang.Object r0 = r0.invoke(r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x0432:
            oOOO0O0O.o0000o0.cWbN6pumKk r3 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOo()
            java.lang.Object r3 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r3, r4)
            oOOO0O0O.o0000o0.R7N8DF4OVS r3 = (oOOO0O0O.o0000o0.R7N8DF4OVS) r3
            if (r3 == 0) goto L_0x0767
            if (r2 == 0) goto L_0x0767
            float r2 = oOOO0O0O.o00000OO.R7N8DF4OVS.BsUTWEAMAI(r10)
            if (r8 != 0) goto L_0x044c
            if (r1 == 0) goto L_0x044d
        L_0x044c:
            float r2 = -r2
        L_0x044d:
            boolean r1 = r3.Wja3o2vx62()
            if (r1 == 0) goto L_0x0454
            float r2 = -r2
        L_0x0454:
            boolean r1 = OooOO0o(r3, r2)
            if (r1 == 0) goto L_0x0767
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r0 = r0.HISPj7KHQ7()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            if (r0 == 0) goto L_0x0767
            java.lang.Float r1 = java.lang.Float.valueOf(r6)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object r0 = r0.invoke(r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x0476:
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r1 = androidx.compose.ui.semantics.Wja3o2vx62.OyIbF7L6XB()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r1)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r0 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r0
            if (r0 == 0) goto L_0x0767
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r0 = r0.HISPj7KHQ7()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L_0x0767
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x049a:
            oOOO0O0O.o0000o0.cWbN6pumKk r2 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r3 = androidx.compose.ui.semantics.Wja3o2vx62.SJowARcXwM()
            java.lang.Object r2 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r2, r3)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r2 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r2
            if (r2 == 0) goto L_0x04b9
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r2 = r2.HISPj7KHQ7()
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            if (r2 == 0) goto L_0x04b9
            java.lang.Object r2 = r2.invoke()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            goto L_0x04ba
        L_0x04b9:
            r2 = r8
        L_0x04ba:
            OooOOo(r0, r1, r14, r8, r7)
            if (r2 == 0) goto L_0x0767
            boolean r5 = r2.booleanValue()
            goto L_0x0767
        L_0x04c5:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r2 = androidx.compose.ui.semantics.BsUTWEAMAI.cWbN6pumKk()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r2)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r2)
            if (r1 == 0) goto L_0x0767
            androidx.compose.ui.platform.eyd3OXAZgV r0 = r0.view
            oOOO0O0O.o00000O.BsUTWEAMAI r0 = r0.getFocusManager()
            androidx.compose.ui.focus.eyd3OXAZgV r0 = (androidx.compose.ui.focus.eyd3OXAZgV) r0
            r0.HISPj7KHQ7(r5)
        L_0x04e4:
            r5 = r14
            goto L_0x0767
        L_0x04e7:
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r1 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0O0()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r1)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r0 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r0
            if (r0 == 0) goto L_0x0767
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r0 = r0.HISPj7KHQ7()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L_0x0767
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x050b:
            if (r3 == 0) goto L_0x0514
            java.lang.String r1 = "ACTION_ARGUMENT_SELECTION_START_INT"
            int r1 = r3.getInt(r1, r11)
            goto L_0x0515
        L_0x0514:
            r1 = r11
        L_0x0515:
            if (r3 == 0) goto L_0x051d
            java.lang.String r2 = "ACTION_ARGUMENT_SELECTION_END_INT"
            int r11 = r3.getInt(r2, r11)
        L_0x051d:
            boolean r1 = r0.OooOo(r4, r1, r11, r5)
            if (r1 == 0) goto L_0x052e
            int r2 = r4.cWbN6pumKk()
            int r2 = r0.OooOOOO(r2)
            OooOOo(r0, r2, r5, r8, r7)
        L_0x052e:
            r5 = r1
            goto L_0x0767
        L_0x0531:
            oOOO0O0O.o0000o0.cWbN6pumKk r0 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r1 = androidx.compose.ui.semantics.Wja3o2vx62.Wja3o2vx62()
            java.lang.Object r0 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r0, r1)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r0 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r0
            if (r0 == 0) goto L_0x0767
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r0 = r0.HISPj7KHQ7()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L_0x0767
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            goto L_0x0767
        L_0x0555:
            if (r3 == 0) goto L_0x0767
            java.lang.String r1 = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT"
            int r1 = r3.getInt(r1)
            java.lang.String r7 = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN"
            boolean r3 = r3.getBoolean(r7)
            if (r2 != r10) goto L_0x0567
            r2 = r14
            goto L_0x0568
        L_0x0567:
            r2 = r5
        L_0x0568:
            int r7 = r4.cWbN6pumKk()
            java.lang.Integer r12 = r0.previousTraversedNode
            if (r12 != 0) goto L_0x0571
            goto L_0x0577
        L_0x0571:
            int r12 = r12.intValue()
            if (r7 == r12) goto L_0x0583
        L_0x0577:
            r0.accessibilityCursorPosition = r11
            int r7 = r4.cWbN6pumKk()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r0.previousTraversedNode = r7
        L_0x0583:
            java.lang.String r7 = OooO0o(r4)
            if (r7 == 0) goto L_0x0767
            int r12 = r7.length()
            if (r12 != 0) goto L_0x0591
            goto L_0x0767
        L_0x0591:
            java.lang.String r12 = OooO0o(r4)
            if (r12 == 0) goto L_0x06bf
            int r13 = r12.length()
            if (r13 != 0) goto L_0x059f
            goto L_0x06bf
        L_0x059f:
            java.lang.String r13 = "view.context.resources.configuration.locale"
            if (r1 == r14) goto L_0x068b
            if (r1 == r6) goto L_0x0657
            r6 = 4
            if (r1 == r6) goto L_0x05d3
            r13 = 8
            if (r1 == r13) goto L_0x05b2
            r13 = 16
            if (r1 == r13) goto L_0x05d3
            goto L_0x06bf
        L_0x05b2:
            oOOO0O0O.o0000Oo0.BsUTWEAMAI r6 = oOOO0O0O.o0000Oo0.BsUTWEAMAI.instance
            if (r6 != 0) goto L_0x05c0
            oOOO0O0O.o0000Oo0.BsUTWEAMAI r6 = new oOOO0O0O.o0000Oo0.BsUTWEAMAI
            r6.<init>()
            oOOO0O0O.o0000Oo0.BsUTWEAMAI.instance = r6
        L_0x05c0:
            oOOO0O0O.o0000Oo0.BsUTWEAMAI r6 = oOOO0O0O.o0000Oo0.BsUTWEAMAI.instance
            if (r6 == 0) goto L_0x05cb
            r6.HISPj7KHQ7 = r12
        L_0x05c8:
            r8 = r6
            goto L_0x06bf
        L_0x05cb:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator"
            r0.<init>(r1)
            throw r0
        L_0x05d3:
            oOOO0O0O.o0000o0.cWbN6pumKk r13 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r15 = androidx.compose.ui.semantics.Wja3o2vx62.cWbN6pumKk()
            boolean r13 = r13.DxDJysLV5r(r15)
            if (r13 != 0) goto L_0x05e3
            goto L_0x06bf
        L_0x05e3:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            oOOO0O0O.o0000o0.cWbN6pumKk r15 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r9 = androidx.compose.ui.semantics.Wja3o2vx62.cWbN6pumKk()
            java.lang.Object r9 = r15.R7N8DF4OVS(r9)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r9 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r9
            oOOO0O0O.oO0oO00o.R7N8DF4OVS r9 = r9.HISPj7KHQ7()
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            if (r9 == 0) goto L_0x0605
            java.lang.Object r9 = r9.invoke(r13)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            goto L_0x0606
        L_0x0605:
            r9 = r8
        L_0x0606:
            java.lang.Boolean r15 = java.lang.Boolean.TRUE
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r9, r15)
            if (r9 == 0) goto L_0x06bf
            java.lang.Object r8 = r13.get(r5)
            oOOO0O0O.o0000o0O.OooOO0O r8 = (oOOO0O0O.o0000o0O.OooOO0O) r8
            if (r1 != r6) goto L_0x0636
            oOOO0O0O.o0000Oo0.eyd3OXAZgV r6 = oOOO0O0O.o0000Oo0.eyd3OXAZgV.lineInstance
            if (r6 != 0) goto L_0x0624
            oOOO0O0O.o0000Oo0.eyd3OXAZgV r6 = new oOOO0O0O.o0000Oo0.eyd3OXAZgV
            r6.<init>()
            oOOO0O0O.o0000Oo0.eyd3OXAZgV.lineInstance = r6
        L_0x0624:
            oOOO0O0O.o0000Oo0.eyd3OXAZgV r6 = oOOO0O0O.o0000Oo0.eyd3OXAZgV.lineInstance
            if (r6 == 0) goto L_0x062e
            r6.SJowARcXwM(r12, r8)
            goto L_0x05c8
        L_0x062e:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator"
            r0.<init>(r1)
            throw r0
        L_0x0636:
            oOOO0O0O.o0000Oo0.DxDJysLV5r r6 = oOOO0O0O.o0000Oo0.DxDJysLV5r.pageInstance
            if (r6 != 0) goto L_0x0644
            oOOO0O0O.o0000Oo0.DxDJysLV5r r6 = new oOOO0O0O.o0000Oo0.DxDJysLV5r
            r6.<init>()
            oOOO0O0O.o0000Oo0.DxDJysLV5r.pageInstance = r6
        L_0x0644:
            oOOO0O0O.o0000Oo0.DxDJysLV5r r6 = oOOO0O0O.o0000Oo0.DxDJysLV5r.pageInstance
            if (r6 == 0) goto L_0x064f
            r6.SJowARcXwM(r12, r8, r4)
            goto L_0x05c8
        L_0x064f:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator"
            r0.<init>(r1)
            throw r0
        L_0x0657:
            androidx.compose.ui.platform.eyd3OXAZgV r6 = r0.view
            android.content.Context r6 = r6.getContext()
            android.content.res.Resources r6 = r6.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            java.util.Locale r6 = r6.locale
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r13)
            oOOO0O0O.o0000Oo0.R7N8DF4OVS r8 = oOOO0O0O.o0000Oo0.R7N8DF4OVS.instance
            if (r8 != 0) goto L_0x0678
            oOOO0O0O.o0000Oo0.R7N8DF4OVS r8 = new oOOO0O0O.o0000Oo0.R7N8DF4OVS
            r8.<init>(r6)
            oOOO0O0O.o0000Oo0.R7N8DF4OVS.instance = r8
        L_0x0678:
            oOOO0O0O.o0000Oo0.R7N8DF4OVS r6 = oOOO0O0O.o0000Oo0.R7N8DF4OVS.instance
            if (r6 == 0) goto L_0x0683
            r6.cWbN6pumKk(r12)
            goto L_0x05c8
        L_0x0683:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator"
            r0.<init>(r1)
            throw r0
        L_0x068b:
            androidx.compose.ui.platform.eyd3OXAZgV r6 = r0.view
            android.content.Context r6 = r6.getContext()
            android.content.res.Resources r6 = r6.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            java.util.Locale r6 = r6.locale
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r13)
            oOOO0O0O.o0000Oo0.Wja3o2vx62 r8 = oOOO0O0O.o0000Oo0.Wja3o2vx62.instance
            if (r8 != 0) goto L_0x06ac
            oOOO0O0O.o0000Oo0.Wja3o2vx62 r8 = new oOOO0O0O.o0000Oo0.Wja3o2vx62
            r8.<init>(r6)
            oOOO0O0O.o0000Oo0.Wja3o2vx62.instance = r8
        L_0x06ac:
            oOOO0O0O.o0000Oo0.Wja3o2vx62 r6 = oOOO0O0O.o0000Oo0.Wja3o2vx62.instance
            if (r6 == 0) goto L_0x06b7
            r6.cWbN6pumKk(r12)
            goto L_0x05c8
        L_0x06b7:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator"
            r0.<init>(r1)
            throw r0
        L_0x06bf:
            if (r8 != 0) goto L_0x06c3
            goto L_0x0767
        L_0x06c3:
            int r6 = r0.OooO0OO(r4)
            if (r6 != r11) goto L_0x06d1
            if (r2 == 0) goto L_0x06cd
            r6 = r5
            goto L_0x06d1
        L_0x06cd:
            int r6 = r7.length()
        L_0x06d1:
            if (r2 == 0) goto L_0x06d8
            int[] r6 = r8.HISPj7KHQ7(r6)
            goto L_0x06dc
        L_0x06d8:
            int[] r6 = r8.DxDJysLV5r(r6)
        L_0x06dc:
            if (r6 != 0) goto L_0x06e0
            goto L_0x0767
        L_0x06e0:
            r5 = r6[r5]
            r12 = r6[r14]
            if (r3 == 0) goto L_0x0714
            oOOO0O0O.o0000o0.cWbN6pumKk r3 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.eyd3OXAZgV()
            boolean r3 = r3.DxDJysLV5r(r6)
            if (r3 != 0) goto L_0x0714
            oOOO0O0O.o0000o0.cWbN6pumKk r3 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.BsUTWEAMAI()
            boolean r3 = r3.DxDJysLV5r(r6)
            if (r3 == 0) goto L_0x0714
            int r3 = r0.OooO0Oo(r4)
            if (r3 != r11) goto L_0x070d
            if (r2 == 0) goto L_0x070c
            r3 = r5
            goto L_0x070d
        L_0x070c:
            r3 = r12
        L_0x070d:
            if (r2 == 0) goto L_0x0711
            r6 = r12
            goto L_0x0712
        L_0x0711:
            r6 = r5
        L_0x0712:
            r15 = r6
            goto L_0x071a
        L_0x0714:
            if (r2 == 0) goto L_0x0718
            r3 = r12
            goto L_0x0719
        L_0x0718:
            r3 = r5
        L_0x0719:
            r15 = r3
        L_0x071a:
            if (r2 == 0) goto L_0x071e
            r8 = r10
            goto L_0x0720
        L_0x071e:
            r8 = 512(0x200, float:7.175E-43)
        L_0x0720:
            oOOO0O0O.o0000Oo0.OooOOO0 r2 = new oOOO0O0O.o0000Oo0.OooOOO0
            long r16 = android.os.SystemClock.uptimeMillis()
            r6 = r2
            r7 = r4
            r9 = r1
            r10 = r5
            r11 = r12
            r12 = r16
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r0.pendingTextTraversedEvent = r2
            r0.OooOo(r4, r3, r15, r14)
            goto L_0x04e4
        L_0x0737:
            int r2 = r0.focusedVirtualViewId
            if (r2 != r1) goto L_0x0767
            r0.focusedVirtualViewId = r10
            androidx.compose.ui.platform.eyd3OXAZgV r2 = r0.view
            r2.invalidate()
            OooOOo(r0, r1, r6, r8, r7)
            goto L_0x04e4
        L_0x0747:
            boolean r2 = r18.OooO0oo()
            if (r2 != 0) goto L_0x074e
            goto L_0x0767
        L_0x074e:
            int r2 = r0.focusedVirtualViewId
            if (r2 != r1) goto L_0x0753
            goto L_0x0767
        L_0x0753:
            if (r2 == r10) goto L_0x0758
            OooOOo(r0, r2, r6, r8, r7)
        L_0x0758:
            r0.focusedVirtualViewId = r1
            androidx.compose.ui.platform.eyd3OXAZgV r2 = r0.view
            r2.invalidate()
            r2 = 32768(0x8000, float:4.5918E-41)
            OooOOo(r0, r1, r2, r8, r7)
            goto L_0x04e4
        L_0x0767:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.DxDJysLV5r.R7N8DF4OVS(androidx.compose.ui.platform.DxDJysLV5r, int, int, android.os.Bundle):boolean");
    }

    public static final void Wja3o2vx62(DxDJysLV5r dxDJysLV5r, int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        androidx.compose.ui.semantics.DxDJysLV5r Wja3o2vx62;
        String str2;
        RectF rectF;
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        String str3 = str;
        Bundle bundle2 = bundle;
        C1259Ooooo0o ooooo0o = (C1259Ooooo0o) dxDJysLV5r.OooO0o0().get(Integer.valueOf(i));
        if (ooooo0o != null && (Wja3o2vx62 = ooooo0o.Wja3o2vx62()) != null) {
            String OooO0o = OooO0o(Wja3o2vx62);
            if (Wja3o2vx62.OooO0o0().DxDJysLV5r(Wja3o2vx62.cWbN6pumKk()) && bundle2 != null && C8255OooO0o0.OooO0o(str3, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
                int i2 = bundle2.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
                int i3 = bundle2.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
                if (i3 > 0 && i2 >= 0) {
                    if (i2 < (OooO0o != null ? OooO0o.length() : Integer.MAX_VALUE)) {
                        ArrayList arrayList = new ArrayList();
                        Function1 function1 = (Function1) ((C1294HISPj7KHQ7) Wja3o2vx62.OooO0o0().R7N8DF4OVS(Wja3o2vx62.cWbN6pumKk())).HISPj7KHQ7();
                        if (C8255OooO0o0.OooO0o(function1 != null ? (Boolean) function1.invoke(arrayList) : null, Boolean.TRUE)) {
                            OooOO0O oooOO0O = (OooOO0O) arrayList.get(0);
                            ArrayList arrayList2 = new ArrayList();
                            for (int i4 = 0; i4 < i3; i4++) {
                                int i5 = i2 + i4;
                                if (i5 >= oooOO0O.OyIbF7L6XB().OooO00o().length()) {
                                    arrayList2.add((Object) null);
                                } else {
                                    oOOO0O0O.o00000OO.DxDJysLV5r OooO = oooOO0O.eyd3OXAZgV(i5).OooO(Wja3o2vx62.OooO0OO());
                                    oOOO0O0O.o00000OO.DxDJysLV5r DxDJysLV5r = Wja3o2vx62.DxDJysLV5r();
                                    oOOO0O0O.o00000OO.DxDJysLV5r OooO0o2 = OooO.OooO0oO(DxDJysLV5r) ? OooO.OooO0o(DxDJysLV5r) : null;
                                    if (OooO0o2 != null) {
                                        long OooOOo = dxDJysLV5r2.view.OooOOo(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(OooO0o2.OyIbF7L6XB(), OooO0o2.OooO0O0()));
                                        long OooOOo2 = dxDJysLV5r2.view.OooOOo(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(OooO0o2.OooO00o(), OooO0o2.DxDJysLV5r()));
                                        rectF = new RectF(oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(OooOOo), oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(OooOOo), oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(OooOOo2), oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(OooOOo2));
                                    } else {
                                        rectF = null;
                                    }
                                    arrayList2.add(rectF);
                                }
                            }
                            Bundle extras = accessibilityNodeInfo.getExtras();
                            Object[] array = arrayList2.toArray(new RectF[0]);
                            if (array != null) {
                                extras.putParcelableArray(str3, (Parcelable[]) array);
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        }
                        return;
                    }
                }
                Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            } else if (Wja3o2vx62.OooO0o0().DxDJysLV5r(BsUTWEAMAI.OooOOO()) && bundle2 != null && C8255OooO0o0.OooO0o(str3, "androidx.compose.ui.semantics.testTag") && (str2 = (String) eyd3OXAZgV.HISPj7KHQ7(Wja3o2vx62.OooO0o0(), BsUTWEAMAI.OooOOO())) != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str3, str2);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:195:0x0501, code lost:
        if ((r1 == oOOO0O0O.o0000o0.C1297eyd3OXAZgV.Assertive) != false) goto L_0x0503;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:262:0x06d3, code lost:
        if (((r1 == null || (r1 = r1.OooO00o()) == null) ? false : oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, androidx.compose.ui.semantics.BsUTWEAMAI.cWbN6pumKk()), java.lang.Boolean.TRUE)) == false) goto L_0x06a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0010, code lost:
        r1 = (r1 = r1.HISPj7KHQ7()).getLifecycle();
     */
    /* JADX WARNING: Removed duplicated region for block: B:265:0x06d9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.view.accessibility.AccessibilityNodeInfo eyd3OXAZgV(androidx.compose.ui.platform.DxDJysLV5r r13, int r14) {
        /*
            r0 = 1
            androidx.compose.ui.platform.eyd3OXAZgV r1 = r13.view
            oOOO0O0O.o0000Oo0.OooO0o r1 = r1.getViewTreeOwners()
            r2 = 0
            if (r1 == 0) goto L_0x001b
            androidx.lifecycle.LifecycleOwner r1 = r1.HISPj7KHQ7()
            if (r1 == 0) goto L_0x001b
            androidx.lifecycle.Lifecycle r1 = r1.getLifecycle()
            if (r1 == 0) goto L_0x001b
            androidx.lifecycle.Lifecycle$State r1 = r1.getCurrentState()
            goto L_0x001c
        L_0x001b:
            r1 = r2
        L_0x001c:
            androidx.lifecycle.Lifecycle$State r3 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r1 != r3) goto L_0x0022
            goto L_0x0b36
        L_0x0022:
            android.view.accessibility.AccessibilityNodeInfo r1 = android.view.accessibility.AccessibilityNodeInfo.obtain()
            oOOO0O0O.o000o000.R7N8DF4OVS r3 = new oOOO0O0O.o000o000.R7N8DF4OVS
            r3.<init>((android.view.accessibility.AccessibilityNodeInfo) r1)
            java.util.Map r1 = r13.OooO0o0()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r14)
            java.lang.Object r1 = r1.get(r4)
            oOOO0O0O.o0000Oo0.Ooooo0o r1 = (oOOO0O0O.o0000Oo0.C1259Ooooo0o) r1
            if (r1 != 0) goto L_0x003d
            goto L_0x0b36
        L_0x003d:
            androidx.compose.ui.semantics.DxDJysLV5r r4 = r1.Wja3o2vx62()
            r5 = -1
            if (r14 != r5) goto L_0x0058
            androidx.compose.ui.platform.eyd3OXAZgV r5 = r13.view
            int r6 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            android.view.ViewParent r5 = r5.getParentForAccessibility()
            boolean r6 = r5 instanceof android.view.View
            if (r6 == 0) goto L_0x0053
            android.view.View r5 = (android.view.View) r5
            goto L_0x0054
        L_0x0053:
            r5 = r2
        L_0x0054:
            r3.OoooOOO(r5)
            goto L_0x0080
        L_0x0058:
            androidx.compose.ui.semantics.DxDJysLV5r r6 = r4.OooO0O0()
            if (r6 == 0) goto L_0x0b37
            androidx.compose.ui.semantics.DxDJysLV5r r6 = r4.OooO0O0()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)
            int r6 = r6.cWbN6pumKk()
            androidx.compose.ui.platform.eyd3OXAZgV r7 = r13.view
            oOOO0O0O.o0000o0.OooO0O0 r7 = r7.getSemanticsOwner()
            androidx.compose.ui.semantics.DxDJysLV5r r7 = r7.HISPj7KHQ7()
            int r7 = r7.cWbN6pumKk()
            if (r6 != r7) goto L_0x007a
            goto L_0x007b
        L_0x007a:
            r5 = r6
        L_0x007b:
            androidx.compose.ui.platform.eyd3OXAZgV r6 = r13.view
            r3.o000oOoO(r5, r6)
        L_0x0080:
            androidx.compose.ui.platform.eyd3OXAZgV r5 = r13.view
            r3.OooooOO(r14, r5)
            android.graphics.Rect r1 = r1.HISPj7KHQ7()
            androidx.compose.ui.platform.eyd3OXAZgV r5 = r13.view
            int r6 = r1.left
            float r6 = (float) r6
            int r7 = r1.top
            float r7 = (float) r7
            long r6 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r6, r7)
            long r5 = r5.OooOOo(r6)
            androidx.compose.ui.platform.eyd3OXAZgV r7 = r13.view
            int r8 = r1.right
            float r8 = (float) r8
            int r1 = r1.bottom
            float r1 = (float) r1
            long r8 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r8, r1)
            long r7 = r7.OooOOo(r8)
            android.graphics.Rect r1 = new android.graphics.Rect
            float r9 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r5)
            double r9 = (double) r9
            double r9 = java.lang.Math.floor(r9)
            float r9 = (float) r9
            int r9 = (int) r9
            float r5 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r5)
            double r5 = (double) r5
            double r5 = java.lang.Math.floor(r5)
            float r5 = (float) r5
            int r5 = (int) r5
            float r6 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r7)
            double r10 = (double) r6
            double r10 = java.lang.Math.ceil(r10)
            float r6 = (float) r10
            int r6 = (int) r6
            float r7 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r7)
            double r7 = (double) r7
            double r7 = java.lang.Math.ceil(r7)
            float r7 = (float) r7
            int r7 = (int) r7
            r1.<init>(r9, r5, r6, r7)
            r3.OooOo(r1)
            java.lang.String r1 = "semanticsNode"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r1)
            java.lang.String r1 = "android.view.View"
            r3.OooOoOO(r1)
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r5 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOO0()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r5)
            oOOO0O0O.o0000o0.BsUTWEAMAI r1 = (oOOO0O0O.o0000o0.C1292BsUTWEAMAI) r1
            r5 = 0
            if (r1 == 0) goto L_0x019f
            int r6 = r1.SJowARcXwM()
            boolean r7 = r4.OooO0o()
            if (r7 != 0) goto L_0x010c
            java.util.List r7 = r4.BsUTWEAMAI(r5)
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L_0x019d
        L_0x010c:
            int r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Tab
            int r8 = r1.SJowARcXwM()
            boolean r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.cWbN6pumKk(r8, r7)
            if (r7 == 0) goto L_0x0130
            androidx.compose.ui.platform.eyd3OXAZgV r6 = r13.view
            android.content.Context r6 = r6.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2131953700(0x7f130824, float:1.9543878E38)
            java.lang.String r6 = r6.getString(r7)
            r3.OoooOoO(r6)
            goto L_0x019d
        L_0x0130:
            int r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Button
            boolean r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.cWbN6pumKk(r6, r7)
            if (r7 == 0) goto L_0x013d
            java.lang.String r6 = "android.widget.Button"
            goto L_0x0172
        L_0x013d:
            int r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Checkbox
            boolean r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.cWbN6pumKk(r6, r7)
            if (r7 == 0) goto L_0x014a
            java.lang.String r6 = "android.widget.CheckBox"
            goto L_0x0172
        L_0x014a:
            int r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Switch
            boolean r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.cWbN6pumKk(r6, r7)
            if (r7 == 0) goto L_0x0157
            java.lang.String r6 = "android.widget.Switch"
            goto L_0x0172
        L_0x0157:
            int r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.RadioButton
            boolean r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.cWbN6pumKk(r6, r7)
            if (r7 == 0) goto L_0x0164
            java.lang.String r6 = "android.widget.RadioButton"
            goto L_0x0172
        L_0x0164:
            int r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Image
            boolean r6 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.cWbN6pumKk(r6, r7)
            if (r6 == 0) goto L_0x0171
            java.lang.String r6 = "android.widget.ImageView"
            goto L_0x0172
        L_0x0171:
            r6 = r2
        L_0x0172:
            int r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Image
            int r8 = r1.SJowARcXwM()
            boolean r7 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.cWbN6pumKk(r8, r7)
            if (r7 != 0) goto L_0x0184
            r3.OooOoOO(r6)
            goto L_0x019d
        L_0x0184:
            androidx.compose.ui.node.BsUTWEAMAI r7 = r4.OyIbF7L6XB()
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$populateAccessibilityNodeInfoProperties$1$ancestor$1 r8 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$populateAccessibilityNodeInfoProperties$1$ancestor$1.INSTANCE
            androidx.compose.ui.node.BsUTWEAMAI r7 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOo0O(r7, r8)
            if (r7 == 0) goto L_0x019a
            oOOO0O0O.o0000o0.cWbN6pumKk r7 = r4.OooO0o0()
            boolean r7 = r7.OooO0O0()
            if (r7 == 0) goto L_0x019d
        L_0x019a:
            r3.OooOoOO(r6)
        L_0x019d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L_0x019f:
            oOOO0O0O.o0000o0.cWbN6pumKk r6 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r7 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0oO()
            boolean r6 = r6.DxDJysLV5r(r7)
            if (r6 == 0) goto L_0x01b2
            java.lang.String r6 = "android.widget.EditText"
            r3.OooOoOO(r6)
        L_0x01b2:
            oOOO0O0O.o0000o0.cWbN6pumKk r6 = r4.R7N8DF4OVS()
            androidx.compose.ui.semantics.cWbN6pumKk r7 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOOO()
            boolean r6 = r6.DxDJysLV5r(r7)
            if (r6 == 0) goto L_0x01c5
            java.lang.String r6 = "android.widget.TextView"
            r3.OooOoOO(r6)
        L_0x01c5:
            androidx.compose.ui.platform.eyd3OXAZgV r6 = r13.view
            android.content.Context r6 = r6.getContext()
            java.lang.String r6 = r6.getPackageName()
            r3.OoooO(r6)
            java.util.List r6 = r4.BsUTWEAMAI(r0)
            int r7 = r6.size()
            r8 = r5
        L_0x01db:
            if (r8 >= r7) goto L_0x021a
            java.lang.Object r9 = r6.get(r8)
            androidx.compose.ui.semantics.DxDJysLV5r r9 = (androidx.compose.ui.semantics.DxDJysLV5r) r9
            java.util.Map r10 = r13.OooO0o0()
            int r11 = r9.cWbN6pumKk()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            boolean r10 = r10.containsKey(r11)
            if (r10 == 0) goto L_0x0218
            androidx.compose.ui.platform.eyd3OXAZgV r10 = r13.view
            oOOO0O0O.o0000Oo0.OooOoO r10 = r10.getAndroidViewsHandler$ui_release()
            java.util.HashMap r10 = r10.getLayoutNodeToHolder()
            androidx.compose.ui.node.BsUTWEAMAI r11 = r9.OyIbF7L6XB()
            java.lang.Object r10 = r10.get(r11)
            androidx.compose.ui.viewinterop.eyd3OXAZgV r10 = (androidx.compose.ui.viewinterop.eyd3OXAZgV) r10
            if (r10 == 0) goto L_0x020f
            r3.DxDJysLV5r(r10)
            goto L_0x0218
        L_0x020f:
            androidx.compose.ui.platform.eyd3OXAZgV r10 = r13.view
            int r9 = r9.cWbN6pumKk()
            r3.eyd3OXAZgV(r9, r10)
        L_0x0218:
            int r8 = r8 + r0
            goto L_0x01db
        L_0x021a:
            int r6 = r13.focusedVirtualViewId
            if (r6 != r14) goto L_0x0227
            r3.OooOo0O(r0)
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = oOOO0O0O.o000o000.BsUTWEAMAI.cWbN6pumKk
            r3.Wja3o2vx62(r6)
            goto L_0x022f
        L_0x0227:
            r3.OooOo0O(r5)
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = oOOO0O0O.o000o000.BsUTWEAMAI.R7N8DF4OVS
            r3.Wja3o2vx62(r6)
        L_0x022f:
            androidx.compose.ui.platform.eyd3OXAZgV r6 = r13.view
            oOOO0O0O.o0000oOo.OyIbF7L6XB r6 = r6.getFontFamilyResolver()
            oOOO0O0O.o0000o0.cWbN6pumKk r7 = r4.OooO0o0()
            oOOO0O0O.o0000o0O.DxDJysLV5r r7 = OooO0oO(r7)
            if (r7 == 0) goto L_0x024a
            androidx.compose.ui.platform.eyd3OXAZgV r8 = r13.view
            oOOO0O0O.o000Ooo.Wja3o2vx62 r8 = r8.getDensity()
            android.text.SpannableString r7 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0o0(r7, r8, r6)
            goto L_0x024b
        L_0x024a:
            r7 = r2
        L_0x024b:
            java.lang.CharSequence r7 = OooOoO0(r7)
            android.text.SpannableString r7 = (android.text.SpannableString) r7
            oOOO0O0O.o0000o0.cWbN6pumKk r8 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r9 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOOO()
            java.lang.Object r8 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r8, r9)
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L_0x0274
            java.lang.Object r8 = oOOO0O0O.oO0oO0.OooOO0.o0000(r8)
            oOOO0O0O.o0000o0O.DxDJysLV5r r8 = (oOOO0O0O.o0000o0O.DxDJysLV5r) r8
            if (r8 == 0) goto L_0x0274
            androidx.compose.ui.platform.eyd3OXAZgV r9 = r13.view
            oOOO0O0O.o000Ooo.Wja3o2vx62 r9 = r9.getDensity()
            android.text.SpannableString r6 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0o0(r8, r9, r6)
            goto L_0x0275
        L_0x0274:
            r6 = r2
        L_0x0275:
            java.lang.CharSequence r6 = OooOoO0(r6)
            android.text.SpannableString r6 = (android.text.SpannableString) r6
            if (r7 == 0) goto L_0x027e
            goto L_0x027f
        L_0x027e:
            r7 = r6
        L_0x027f:
            r3.Oooooo(r7)
            oOOO0O0O.o0000o0.cWbN6pumKk r6 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r7 = androidx.compose.ui.semantics.BsUTWEAMAI.R7N8DF4OVS()
            boolean r6 = r6.DxDJysLV5r(r7)
            if (r6 == 0) goto L_0x02a4
            r3.Oooo000()
            oOOO0O0O.o0000o0.cWbN6pumKk r6 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r7 = androidx.compose.ui.semantics.BsUTWEAMAI.R7N8DF4OVS()
            java.lang.Object r6 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r6, r7)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r3.Oooo0O0(r6)
        L_0x02a4:
            oOOO0O0O.o0000o0.cWbN6pumKk r6 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r7 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOO0()
            java.lang.Object r6 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r6, r7)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r3.Oooooo0(r6)
            oOOO0O0O.o0000o0.cWbN6pumKk r6 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r7 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOo0()
            java.lang.Object r6 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r6, r7)
            androidx.compose.ui.state.ToggleableState r6 = (androidx.compose.ui.state.ToggleableState) r6
            r7 = 2
            if (r6 == 0) goto L_0x0356
            r3.OooOoO0(r0)
            int[] r8 = oOOO0O0O.o0000Oo0.OooOOOO.HISPj7KHQ7
            int r6 = r6.ordinal()
            r6 = r8[r6]
            if (r6 == r0) goto L_0x0325
            if (r6 == r7) goto L_0x02f5
            r8 = 3
            if (r6 == r8) goto L_0x02da
            goto L_0x0354
        L_0x02da:
            java.lang.CharSequence r6 = r3.OooO0oO()
            if (r6 != 0) goto L_0x0354
            androidx.compose.ui.platform.eyd3OXAZgV r6 = r13.view
            android.content.Context r6 = r6.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r8 = 2131952547(0x7f1303a3, float:1.954154E38)
            java.lang.String r6 = r6.getString(r8)
            r3.Oooooo0(r6)
            goto L_0x0354
        L_0x02f5:
            r3.OooOoO(r5)
            int r6 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Switch
            if (r1 != 0) goto L_0x0300
            r6 = r5
            goto L_0x0308
        L_0x0300:
            int r8 = r1.SJowARcXwM()
            boolean r6 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.cWbN6pumKk(r8, r6)
        L_0x0308:
            if (r6 == 0) goto L_0x0354
            java.lang.CharSequence r6 = r3.OooO0oO()
            if (r6 != 0) goto L_0x0354
            androidx.compose.ui.platform.eyd3OXAZgV r6 = r13.view
            android.content.Context r6 = r6.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r8 = 2131952869(0x7f1304e5, float:1.9542193E38)
            java.lang.String r6 = r6.getString(r8)
            r3.Oooooo0(r6)
            goto L_0x0354
        L_0x0325:
            r3.OooOoO(r0)
            int r6 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Switch
            if (r1 != 0) goto L_0x0330
            r6 = r5
            goto L_0x0338
        L_0x0330:
            int r8 = r1.SJowARcXwM()
            boolean r6 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.cWbN6pumKk(r8, r6)
        L_0x0338:
            if (r6 == 0) goto L_0x0354
            java.lang.CharSequence r6 = r3.OooO0oO()
            if (r6 != 0) goto L_0x0354
            androidx.compose.ui.platform.eyd3OXAZgV r6 = r13.view
            android.content.Context r6 = r6.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r8 = 2131952882(0x7f1304f2, float:1.954222E38)
            java.lang.String r6 = r6.getString(r8)
            r3.Oooooo0(r6)
        L_0x0354:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L_0x0356:
            oOOO0O0O.o0000o0.cWbN6pumKk r6 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r8 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOO0o()
            java.lang.Object r6 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r6, r8)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            if (r6 == 0) goto L_0x03b6
            boolean r6 = r6.booleanValue()
            int r8 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.Tab
            if (r1 != 0) goto L_0x0372
            r1 = r5
            goto L_0x037a
        L_0x0372:
            int r1 = r1.SJowARcXwM()
            boolean r1 = oOOO0O0O.o0000o0.C1292BsUTWEAMAI.cWbN6pumKk(r1, r8)
        L_0x037a:
            if (r1 == 0) goto L_0x0380
            r3.Ooooo0o(r6)
            goto L_0x03b4
        L_0x0380:
            r3.OooOoO0(r0)
            r3.OooOoO(r6)
            java.lang.CharSequence r1 = r3.OooO0oO()
            if (r1 != 0) goto L_0x03b4
            if (r6 == 0) goto L_0x03a0
            androidx.compose.ui.platform.eyd3OXAZgV r1 = r13.view
            android.content.Context r1 = r1.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r6 = 2131953192(0x7f130628, float:1.9542848E38)
            java.lang.String r1 = r1.getString(r6)
            goto L_0x03b1
        L_0x03a0:
            androidx.compose.ui.platform.eyd3OXAZgV r1 = r13.view
            android.content.Context r1 = r1.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r6 = 2131952857(0x7f1304d9, float:1.9542169E38)
            java.lang.String r1 = r1.getString(r6)
        L_0x03b1:
            r3.Oooooo0(r1)
        L_0x03b4:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x03b6:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            boolean r1 = r1.OooO0O0()
            if (r1 == 0) goto L_0x03ca
            java.util.List r1 = r4.BsUTWEAMAI(r5)
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x03e5
        L_0x03ca:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.eyd3OXAZgV()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L_0x03e1
            java.lang.Object r1 = oOOO0O0O.oO0oO0.OooOO0.o0000(r1)
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x03e2
        L_0x03e1:
            r1 = r2
        L_0x03e2:
            r3.OooOooo(r1)
        L_0x03e5:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            boolean r1 = r1.OooO0O0()
            if (r1 == 0) goto L_0x03f2
            r3.OoooOoo(r0)
        L_0x03f2:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOO()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x0431
            r6 = r4
        L_0x0403:
            if (r6 == 0) goto L_0x042b
            oOOO0O0O.o0000o0.cWbN6pumKk r8 = r6.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r9 = androidx.compose.ui.semantics.R7N8DF4OVS.HISPj7KHQ7()
            boolean r8 = r8.DxDJysLV5r(r9)
            if (r8 == 0) goto L_0x0426
            oOOO0O0O.o0000o0.cWbN6pumKk r6 = r6.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r8 = androidx.compose.ui.semantics.R7N8DF4OVS.HISPj7KHQ7()
            java.lang.Object r6 = r6.R7N8DF4OVS(r8)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            goto L_0x042c
        L_0x0426:
            androidx.compose.ui.semantics.DxDJysLV5r r6 = r6.OooO0O0()
            goto L_0x0403
        L_0x042b:
            r6 = r5
        L_0x042c:
            if (r6 == 0) goto L_0x0431
            r3.o0OoOo0(r1)
        L_0x0431:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.SJowARcXwM()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            kotlin.Unit r1 = (kotlin.Unit) r1
            if (r1 == 0) goto L_0x0446
            r3.Oooo0o(r0)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0446:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.R7N8DF4OVS()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO0oo()
            boolean r1 = r1.DxDJysLV5r(r6)
            r3.OoooOOo(r1)
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0oO()
            boolean r1 = r1.DxDJysLV5r(r6)
            r3.Oooo00o(r1)
            boolean r1 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO00o(r4)
            r3.Oooo0(r1)
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.cWbN6pumKk()
            boolean r1 = r1.DxDJysLV5r(r6)
            r3.Oooo0OO(r1)
            boolean r1 = r3.OooOO0o()
            if (r1 == 0) goto L_0x04a2
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.cWbN6pumKk()
            java.lang.Object r1 = r1.R7N8DF4OVS(r6)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r3.Oooo0o0(r1)
            boolean r1 = r3.OooOOO0()
            if (r1 == 0) goto L_0x049f
            r3.HISPj7KHQ7(r7)
            goto L_0x04a2
        L_0x049f:
            r3.HISPj7KHQ7(r0)
        L_0x04a2:
            boolean r1 = r4.OooO0o()
            if (r1 == 0) goto L_0x04b5
            androidx.compose.ui.semantics.DxDJysLV5r r1 = r4.OooO0O0()
            if (r1 == 0) goto L_0x04b3
            androidx.compose.ui.node.R7N8DF4OVS r1 = r1.eyd3OXAZgV()
            goto L_0x04b9
        L_0x04b3:
            r1 = r2
            goto L_0x04b9
        L_0x04b5:
            androidx.compose.ui.node.R7N8DF4OVS r1 = r4.eyd3OXAZgV()
        L_0x04b9:
            if (r1 == 0) goto L_0x04c0
            boolean r1 = r1.o0000Ooo()
            goto L_0x04c1
        L_0x04c0:
            r1 = r5
        L_0x04c1:
            if (r1 != 0) goto L_0x04d3
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO0OO()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            if (r1 != 0) goto L_0x04d3
            r1 = r0
            goto L_0x04d4
        L_0x04d3:
            r1 = r5
        L_0x04d4:
            r3.ooOO(r1)
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO0o()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            oOOO0O0O.o0000o0.eyd3OXAZgV r1 = (oOOO0O0O.o0000o0.C1297eyd3OXAZgV) r1
            if (r1 == 0) goto L_0x0508
            int r1 = r1.eyd3OXAZgV()
            int r6 = oOOO0O0O.o0000o0.C1297eyd3OXAZgV.Polite
            if (r1 != r6) goto L_0x04f3
            r6 = r0
            goto L_0x04f4
        L_0x04f3:
            r6 = r5
        L_0x04f4:
            if (r6 == 0) goto L_0x04f8
        L_0x04f6:
            r7 = r0
            goto L_0x0503
        L_0x04f8:
            int r6 = oOOO0O0O.o0000o0.C1297eyd3OXAZgV.Assertive
            if (r1 != r6) goto L_0x0500
            r1 = r0
            goto L_0x0501
        L_0x0500:
            r1 = r5
        L_0x0501:
            if (r1 == 0) goto L_0x04f6
        L_0x0503:
            r3.Oooo(r7)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0508:
            r3.OooOoo0(r5)
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.SJowARcXwM()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x054a
            oOOO0O0O.o0000o0.cWbN6pumKk r6 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r7 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOO0o()
            java.lang.Object r6 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r6, r7)
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r7)
            r7 = r6 ^ 1
            r3.OooOoo0(r7)
            boolean r7 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO00o(r4)
            if (r7 == 0) goto L_0x0548
            if (r6 != 0) goto L_0x0548
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = new oOOO0O0O.o000o000.BsUTWEAMAI
            r7 = 16
            java.lang.String r1 = r1.Wja3o2vx62()
            r6.<init>((int) r7, (java.lang.String) r1)
            r3.Wja3o2vx62(r6)
        L_0x0548:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x054a:
            r3.OoooO00(r5)
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.OyIbF7L6XB()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x0576
            r3.OoooO00(r0)
            boolean r6 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO00o(r4)
            if (r6 == 0) goto L_0x0574
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = new oOOO0O0O.o000o000.BsUTWEAMAI
            r7 = 32
            java.lang.String r1 = r1.Wja3o2vx62()
            r6.<init>((int) r7, (java.lang.String) r1)
            r3.Wja3o2vx62(r6)
        L_0x0574:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0576:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.Wja3o2vx62()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x0596
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = new oOOO0O0O.o000o000.BsUTWEAMAI
            r7 = 16384(0x4000, float:2.2959E-41)
            java.lang.String r1 = r1.Wja3o2vx62()
            r6.<init>((int) r7, (java.lang.String) r1)
            r3.Wja3o2vx62(r6)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0596:
            boolean r1 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO00o(r4)
            if (r1 == 0) goto L_0x060f
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0oO()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x05bc
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = new oOOO0O0O.o000o000.BsUTWEAMAI
            r7 = 2097152(0x200000, float:2.938736E-39)
            java.lang.String r1 = r1.Wja3o2vx62()
            r6.<init>((int) r7, (java.lang.String) r1)
            r3.Wja3o2vx62(r6)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x05bc:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.DxDJysLV5r()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x05dc
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = new oOOO0O0O.o000o000.BsUTWEAMAI
            r7 = 65536(0x10000, float:9.18355E-41)
            java.lang.String r1 = r1.Wja3o2vx62()
            r6.<init>((int) r7, (java.lang.String) r1)
            r3.Wja3o2vx62(r6)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x05dc:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.OooO00o()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x060f
            boolean r6 = r3.OooOOO0()
            if (r6 == 0) goto L_0x060d
            androidx.compose.ui.platform.eyd3OXAZgV r6 = r13.view
            oOOO0O0O.o0000Oo0.OooO0O0 r6 = r6.getClipboardManager()
            boolean r6 = r6.Wja3o2vx62()
            if (r6 == 0) goto L_0x060d
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = new oOOO0O0O.o000o000.BsUTWEAMAI
            r7 = 32768(0x8000, float:4.5918E-41)
            java.lang.String r1 = r1.Wja3o2vx62()
            r6.<init>((int) r7, (java.lang.String) r1)
            r3.Wja3o2vx62(r6)
        L_0x060d:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x060f:
            java.lang.String r1 = OooO0o(r4)
            if (r1 == 0) goto L_0x061e
            int r1 = r1.length()
            if (r1 != 0) goto L_0x061c
            goto L_0x061e
        L_0x061c:
            r1 = r5
            goto L_0x061f
        L_0x061e:
            r1 = r0
        L_0x061f:
            if (r1 != 0) goto L_0x06e2
            int r1 = r13.OooO0Oo(r4)
            int r6 = r13.OooO0OO(r4)
            r3.OoooooO(r1, r6)
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0o()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = new oOOO0O0O.o000o000.BsUTWEAMAI
            if (r1 == 0) goto L_0x0643
            java.lang.String r1 = r1.Wja3o2vx62()
            goto L_0x0644
        L_0x0643:
            r1 = r2
        L_0x0644:
            r7 = 131072(0x20000, float:1.83671E-40)
            r6.<init>((int) r7, (java.lang.String) r1)
            r3.Wja3o2vx62(r6)
            r1 = 256(0x100, float:3.59E-43)
            r3.HISPj7KHQ7(r1)
            r1 = 512(0x200, float:7.175E-43)
            r3.HISPj7KHQ7(r1)
            r1 = 11
            r3.OoooO0O(r1)
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.eyd3OXAZgV()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            java.util.List r1 = (java.util.List) r1
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x0676
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0674
            goto L_0x0676
        L_0x0674:
            r1 = r5
            goto L_0x0677
        L_0x0676:
            r1 = r0
        L_0x0677:
            if (r1 == 0) goto L_0x06e2
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.cWbN6pumKk()
            boolean r1 = r1.DxDJysLV5r(r6)
            if (r1 == 0) goto L_0x06e2
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0oO()
            boolean r1 = r1.DxDJysLV5r(r6)
            if (r1 == 0) goto L_0x06ab
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.cWbN6pumKk()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r6)
            if (r1 != 0) goto L_0x06ab
        L_0x06a9:
            r1 = r0
            goto L_0x06d7
        L_0x06ab:
            androidx.compose.ui.node.BsUTWEAMAI r1 = r4.OyIbF7L6XB()
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1 r6 = androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.INSTANCE
            androidx.compose.ui.node.BsUTWEAMAI r1 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOo0O(r1, r6)
            if (r1 == 0) goto L_0x06d6
            oOOO0O0O.o0000o0.SJowARcXwM r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.Oooo0(r1)
            if (r1 == 0) goto L_0x06d2
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r1.OooO00o()
            if (r1 == 0) goto L_0x06d2
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.cWbN6pumKk()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r6)
            goto L_0x06d3
        L_0x06d2:
            r1 = r5
        L_0x06d3:
            if (r1 != 0) goto L_0x06d6
            goto L_0x06a9
        L_0x06d6:
            r1 = r5
        L_0x06d7:
            if (r1 != 0) goto L_0x06e2
            int r1 = r3.OooO0o0()
            r1 = r1 | 20
            r3.OoooO0O(r1)
        L_0x06e2:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.CharSequence r6 = r3.OooO0oo()
            if (r6 == 0) goto L_0x06f6
            int r6 = r6.length()
            if (r6 != 0) goto L_0x06f4
            goto L_0x06f6
        L_0x06f4:
            r6 = r5
            goto L_0x06f7
        L_0x06f6:
            r6 = r0
        L_0x06f7:
            if (r6 != 0) goto L_0x070c
            oOOO0O0O.o0000o0.cWbN6pumKk r6 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r7 = androidx.compose.ui.semantics.Wja3o2vx62.cWbN6pumKk()
            boolean r6 = r6.DxDJysLV5r(r7)
            if (r6 == 0) goto L_0x070c
            java.lang.String r6 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"
            r1.add(r6)
        L_0x070c:
            oOOO0O0O.o0000o0.cWbN6pumKk r6 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r7 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOO()
            boolean r6 = r6.DxDJysLV5r(r7)
            if (r6 == 0) goto L_0x071f
            java.lang.String r6 = "androidx.compose.ui.semantics.testTag"
            r1.add(r6)
        L_0x071f:
            boolean r6 = r1.isEmpty()
            if (r6 != 0) goto L_0x0733
            oOOO0O0O.o0000Oo0.SJowARcXwM r6 = oOOO0O0O.o0000Oo0.SJowARcXwM.HISPj7KHQ7
            android.view.accessibility.AccessibilityNodeInfo r7 = r3.o00O0O()
            java.lang.String r8 = "info.unwrap()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)
            r6.HISPj7KHQ7(r7, r1)
        L_0x0733:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            oOOO0O0O.o0000o0.DxDJysLV5r r1 = (oOOO0O0O.o0000o0.C1293DxDJysLV5r) r1
            r6 = 0
            if (r1 == 0) goto L_0x08ba
            oOOO0O0O.o0000o0.cWbN6pumKk r7 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r8 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0o0()
            boolean r7 = r7.DxDJysLV5r(r8)
            if (r7 == 0) goto L_0x0758
            java.lang.String r7 = "android.widget.SeekBar"
            r3.OooOoOO(r7)
            goto L_0x075d
        L_0x0758:
            java.lang.String r7 = "android.widget.ProgressBar"
            r3.OooOoOO(r7)
        L_0x075d:
            oOOO0O0O.o0000o0.DxDJysLV5r r7 = oOOO0O0O.o0000o0.C1293DxDJysLV5r.Indeterminate
            if (r1 == r7) goto L_0x082a
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r7 = r1.eyd3OXAZgV()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r7 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r7
            java.lang.Comparable r7 = r7.eyd3OXAZgV()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r8 = r1.eyd3OXAZgV()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r8 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r8
            java.lang.Comparable r8 = r8.Wja3o2vx62()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            float r9 = r1.Wja3o2vx62()
            oOOO0O0O.oOOO0OO.OooO00o r10 = new oOOO0O0O.oOOO0OO.OooO00o
            android.view.accessibility.AccessibilityNodeInfo$RangeInfo r7 = android.view.accessibility.AccessibilityNodeInfo.RangeInfo.obtain(r0, r7, r8, r9)
            r10.<init>(r7)
            r3.OoooOo0(r10)
            java.lang.CharSequence r7 = r3.OooO0oO()
            if (r7 != 0) goto L_0x0844
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r7 = r1.eyd3OXAZgV()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r7 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r7
            java.lang.Comparable r8 = r7.Wja3o2vx62()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            java.lang.Comparable r9 = r7.eyd3OXAZgV()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            float r8 = r8 - r9
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 != 0) goto L_0x07ba
            r8 = r0
            goto L_0x07bb
        L_0x07ba:
            r8 = r5
        L_0x07bb:
            if (r8 == 0) goto L_0x07bf
            r8 = r6
            goto L_0x07e4
        L_0x07bf:
            float r8 = r1.Wja3o2vx62()
            java.lang.Comparable r9 = r7.eyd3OXAZgV()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            float r8 = r8 - r9
            java.lang.Comparable r9 = r7.Wja3o2vx62()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            java.lang.Comparable r7 = r7.eyd3OXAZgV()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            float r9 = r9 - r7
            float r8 = r8 / r9
        L_0x07e4:
            r7 = 1065353216(0x3f800000, float:1.0)
            float r8 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo(r8, r6, r7)
            int r9 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r9 != 0) goto L_0x07f0
            r9 = r0
            goto L_0x07f1
        L_0x07f0:
            r9 = r5
        L_0x07f1:
            if (r9 == 0) goto L_0x07f5
            r9 = r5
            goto L_0x080d
        L_0x07f5:
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 != 0) goto L_0x07fb
            r7 = r0
            goto L_0x07fc
        L_0x07fb:
            r7 = r5
        L_0x07fc:
            r9 = 100
            if (r7 == 0) goto L_0x0801
            goto L_0x080d
        L_0x0801:
            float r7 = (float) r9
            float r8 = r8 * r7
            int r7 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r8)
            r8 = 99
            int r9 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooO00(r7, r0, r8)
        L_0x080d:
            androidx.compose.ui.platform.eyd3OXAZgV r7 = r13.view
            android.content.Context r7 = r7.getContext()
            android.content.res.Resources r7 = r7.getResources()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            r9 = 2131953721(0x7f130839, float:1.954392E38)
            java.lang.String r7 = r7.getString(r9, r8)
            r3.Oooooo0(r7)
            goto L_0x0844
        L_0x082a:
            java.lang.CharSequence r7 = r3.OooO0oO()
            if (r7 != 0) goto L_0x0844
            androidx.compose.ui.platform.eyd3OXAZgV r7 = r13.view
            android.content.Context r7 = r7.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131952545(0x7f1303a1, float:1.9541536E38)
            java.lang.String r7 = r7.getString(r8)
            r3.Oooooo0(r7)
        L_0x0844:
            oOOO0O0O.o0000o0.cWbN6pumKk r7 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r8 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0o0()
            boolean r7 = r7.DxDJysLV5r(r8)
            if (r7 == 0) goto L_0x08ba
            boolean r7 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO00o(r4)
            if (r7 == 0) goto L_0x08ba
            float r7 = r1.Wja3o2vx62()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r8 = r1.eyd3OXAZgV()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r8 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r8
            java.lang.Comparable r8 = r8.Wja3o2vx62()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r9 = r1.eyd3OXAZgV()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r9 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r9
            java.lang.Comparable r9 = r9.eyd3OXAZgV()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            float r8 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo0o0(r8, r9)
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 >= 0) goto L_0x0889
            oOOO0O0O.o000o000.BsUTWEAMAI r7 = oOOO0O0O.o000o000.BsUTWEAMAI.SJowARcXwM
            r3.Wja3o2vx62(r7)
        L_0x0889:
            float r7 = r1.Wja3o2vx62()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r8 = r1.eyd3OXAZgV()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r8 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r8
            java.lang.Comparable r8 = r8.eyd3OXAZgV()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            oOOO0O0O.oO0oOOoO.BsUTWEAMAI r1 = r1.eyd3OXAZgV()
            oOOO0O0O.oO0oOOoO.DxDJysLV5r r1 = (oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r) r1
            java.lang.Comparable r1 = r1.Wja3o2vx62()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r1 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo0o(r8, r1)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x08ba
            oOOO0O0O.o000o000.BsUTWEAMAI r1 = oOOO0O0O.o000o000.BsUTWEAMAI.OyIbF7L6XB
            r3.Wja3o2vx62(r1)
        L_0x08ba:
            oOOO0O0O.o0000Oo0.OooOO0.HISPj7KHQ7(r3, r4)
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.R7N8DF4OVS()
            androidx.compose.ui.semantics.cWbN6pumKk r7 = androidx.compose.ui.semantics.BsUTWEAMAI.HISPj7KHQ7()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r7)
            oOOO0O0O.o0000o0.Wja3o2vx62 r1 = (oOOO0O0O.o0000o0.C1296Wja3o2vx62) r1
            if (r1 == 0) goto L_0x08dd
            int r7 = r1.Wja3o2vx62()
            int r1 = r1.HISPj7KHQ7()
            oOOO0O0O.oOOO0OO.OooO00o r1 = oOOO0O0O.oOOO0OO.C9206OooO00o.Wja3o2vx62(r7, r1, r5, r5)
            r3.OooOoo(r1)
            goto L_0x0936
        L_0x08dd:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            oOOO0O0O.o0000o0.cWbN6pumKk r7 = r4.R7N8DF4OVS()
            androidx.compose.ui.semantics.cWbN6pumKk r8 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOO0O()
            java.lang.Object r7 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r7, r8)
            if (r7 == 0) goto L_0x0914
            java.util.List r7 = r4.BsUTWEAMAI(r5)
            int r8 = r7.size()
            r9 = r5
        L_0x08f9:
            if (r9 >= r8) goto L_0x0914
            java.lang.Object r10 = r7.get(r9)
            androidx.compose.ui.semantics.DxDJysLV5r r10 = (androidx.compose.ui.semantics.DxDJysLV5r) r10
            oOOO0O0O.o0000o0.cWbN6pumKk r11 = r10.R7N8DF4OVS()
            androidx.compose.ui.semantics.cWbN6pumKk r12 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOO0o()
            boolean r11 = r11.DxDJysLV5r(r12)
            if (r11 == 0) goto L_0x0912
            r1.add(r10)
        L_0x0912:
            int r9 = r9 + r0
            goto L_0x08f9
        L_0x0914:
            boolean r7 = r1.isEmpty()
            r7 = r7 ^ r0
            if (r7 == 0) goto L_0x0936
            boolean r7 = androidx.compose.ui.platform.accessibility.HISPj7KHQ7.HISPj7KHQ7(r1)
            if (r7 == 0) goto L_0x0923
            r8 = r0
            goto L_0x0927
        L_0x0923:
            int r8 = r1.size()
        L_0x0927:
            if (r7 == 0) goto L_0x092e
            int r1 = r1.size()
            goto L_0x092f
        L_0x092e:
            r1 = r0
        L_0x092f:
            oOOO0O0O.oOOO0OO.OooO00o r1 = oOOO0O0O.oOOO0OO.C9206OooO00o.Wja3o2vx62(r8, r1, r5, r5)
            r3.OooOoo(r1)
        L_0x0936:
            androidx.compose.ui.platform.accessibility.HISPj7KHQ7.eyd3OXAZgV(r3, r4)
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r7 = androidx.compose.ui.semantics.BsUTWEAMAI.OyIbF7L6XB()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r7)
            oOOO0O0O.o0000o0.R7N8DF4OVS r1 = (oOOO0O0O.o0000o0.R7N8DF4OVS) r1
            oOOO0O0O.o0000o0.cWbN6pumKk r7 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r8 = androidx.compose.ui.semantics.Wja3o2vx62.OooO0OO()
            java.lang.Object r7 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r7, r8)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r7 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r7
            if (r1 == 0) goto L_0x09b1
            if (r7 == 0) goto L_0x09b1
            boolean r8 = androidx.compose.ui.platform.accessibility.HISPj7KHQ7.Wja3o2vx62(r4)
            if (r8 != 0) goto L_0x0964
            java.lang.String r8 = "android.widget.HorizontalScrollView"
            r3.OooOoOO(r8)
        L_0x0964:
            kotlin.jvm.functions.Function0 r8 = r1.HISPj7KHQ7()
            java.lang.Object r8 = r8.invoke()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 <= 0) goto L_0x0979
            r3.Ooooo00(r0)
        L_0x0979:
            boolean r8 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO00o(r4)
            if (r8 == 0) goto L_0x09b1
            boolean r8 = OooOOO(r1)
            if (r8 == 0) goto L_0x0998
            oOOO0O0O.o000o000.BsUTWEAMAI r8 = oOOO0O0O.o000o000.BsUTWEAMAI.SJowARcXwM
            r3.Wja3o2vx62(r8)
            boolean r8 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO0O0(r4)
            if (r8 != 0) goto L_0x0993
            oOOO0O0O.o000o000.BsUTWEAMAI r8 = oOOO0O0O.o000o000.BsUTWEAMAI.OooO0oO
            goto L_0x0995
        L_0x0993:
            oOOO0O0O.o000o000.BsUTWEAMAI r8 = oOOO0O0O.o000o000.BsUTWEAMAI.OooO0o0
        L_0x0995:
            r3.Wja3o2vx62(r8)
        L_0x0998:
            boolean r1 = OooOOO0(r1)
            if (r1 == 0) goto L_0x09b1
            oOOO0O0O.o000o000.BsUTWEAMAI r1 = oOOO0O0O.o000o000.BsUTWEAMAI.OyIbF7L6XB
            r3.Wja3o2vx62(r1)
            boolean r1 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO0O0(r4)
            if (r1 != 0) goto L_0x09ac
            oOOO0O0O.o000o000.BsUTWEAMAI r1 = oOOO0O0O.o000o000.BsUTWEAMAI.OooO0o0
            goto L_0x09ae
        L_0x09ac:
            oOOO0O0O.o000o000.BsUTWEAMAI r1 = oOOO0O0O.o000o000.BsUTWEAMAI.OooO0oO
        L_0x09ae:
            r3.Wja3o2vx62(r1)
        L_0x09b1:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r8 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOo()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r8)
            oOOO0O0O.o0000o0.R7N8DF4OVS r1 = (oOOO0O0O.o0000o0.R7N8DF4OVS) r1
            if (r1 == 0) goto L_0x0a09
            if (r7 == 0) goto L_0x0a09
            boolean r7 = androidx.compose.ui.platform.accessibility.HISPj7KHQ7.Wja3o2vx62(r4)
            if (r7 != 0) goto L_0x09ce
            java.lang.String r7 = "android.widget.ScrollView"
            r3.OooOoOO(r7)
        L_0x09ce:
            kotlin.jvm.functions.Function0 r7 = r1.HISPj7KHQ7()
            java.lang.Object r7 = r7.invoke()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r6 <= 0) goto L_0x09e3
            r3.Ooooo00(r0)
        L_0x09e3:
            boolean r6 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO00o(r4)
            if (r6 == 0) goto L_0x0a09
            boolean r6 = OooOOO(r1)
            if (r6 == 0) goto L_0x09f9
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = oOOO0O0O.o000o000.BsUTWEAMAI.SJowARcXwM
            r3.Wja3o2vx62(r6)
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = oOOO0O0O.o000o000.BsUTWEAMAI.OooO0o
            r3.Wja3o2vx62(r6)
        L_0x09f9:
            boolean r1 = OooOOO0(r1)
            if (r1 == 0) goto L_0x0a09
            oOOO0O0O.o000o000.BsUTWEAMAI r1 = oOOO0O0O.o000o000.BsUTWEAMAI.OyIbF7L6XB
            r3.Wja3o2vx62(r1)
            oOOO0O0O.o000o000.BsUTWEAMAI r1 = oOOO0O0O.o000o000.BsUTWEAMAI.OooO0Oo
            r3.Wja3o2vx62(r1)
        L_0x0a09:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO0oO()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r3.OoooOO0(r1)
            boolean r1 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO00o(r4)
            if (r1 == 0) goto L_0x0b32
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.R7N8DF4OVS()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x0a40
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = new oOOO0O0O.o000o000.BsUTWEAMAI
            r7 = 262144(0x40000, float:3.67342E-40)
            java.lang.String r1 = r1.Wja3o2vx62()
            r6.<init>((int) r7, (java.lang.String) r1)
            r3.Wja3o2vx62(r6)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0a40:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.HISPj7KHQ7()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x0a60
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = new oOOO0O0O.o000o000.BsUTWEAMAI
            r7 = 524288(0x80000, float:7.34684E-40)
            java.lang.String r1 = r1.Wja3o2vx62()
            r6.<init>((int) r7, (java.lang.String) r1)
            r3.Wja3o2vx62(r6)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0a60:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.BsUTWEAMAI()
            java.lang.Object r1 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r1, r6)
            oOOO0O0O.o0000o0.HISPj7KHQ7 r1 = (oOOO0O0O.o0000o0.C1294HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x0a80
            oOOO0O0O.o000o000.BsUTWEAMAI r6 = new oOOO0O0O.o000o000.BsUTWEAMAI
            r7 = 1048576(0x100000, float:1.469368E-39)
            java.lang.String r1 = r1.Wja3o2vx62()
            r6.<init>((int) r7, (java.lang.String) r1)
            r3.Wja3o2vx62(r6)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0a80:
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r6 = androidx.compose.ui.semantics.Wja3o2vx62.eyd3OXAZgV()
            boolean r1 = r1.DxDJysLV5r(r6)
            if (r1 == 0) goto L_0x0b32
            oOOO0O0O.o0000o0.cWbN6pumKk r1 = r4.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r4 = androidx.compose.ui.semantics.Wja3o2vx62.eyd3OXAZgV()
            java.lang.Object r1 = r1.R7N8DF4OVS(r4)
            java.util.List r1 = (java.util.List) r1
            int r4 = r1.size()
            int[] r6 = AccessibilityActionsResourceIds
            int r7 = r6.length
            if (r4 >= r7) goto L_0x0b1e
            oOOO0O0O.OoooOo0.OooOOoo r4 = new oOOO0O0O.OoooOo0.OooOOoo
            r4.<init>(r5)
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            oOOO0O0O.OoooOo0.OooOOoo r8 = r13.labelToActionId
            boolean r9 = r8.o0000OO0
            if (r9 == 0) goto L_0x0ab8
            oOOO0O0O.OoooOo0.C0791OooOo00.HISPj7KHQ7(r8)
        L_0x0ab8:
            int[] r9 = r8.o0000OO
            int r8 = r8.o0000OOo
            int r8 = oOOO0O0O.OoooOoO.C0799HISPj7KHQ7.HISPj7KHQ7(r8, r14, r9)
            if (r8 < 0) goto L_0x0ac3
            goto L_0x0ac4
        L_0x0ac3:
            r0 = r5
        L_0x0ac4:
            if (r0 == 0) goto L_0x0b03
            oOOO0O0O.OoooOo0.OooOOoo r0 = r13.labelToActionId
            r0.getClass()
            java.lang.Object r0 = oOOO0O0O.OoooOo0.C0791OooOo00.eyd3OXAZgV(r0, r14)
            java.util.Map r0 = (java.util.Map) r0
            java.util.ArrayList r6 = oOOO0O0O.oO0oO0.C8179OooO0oO.o000000o(r6)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            int r9 = r1.size()
            if (r9 > 0) goto L_0x0af8
            int r0 = r8.size()
            if (r0 > 0) goto L_0x0ae7
            goto L_0x0b09
        L_0x0ae7:
            java.lang.Object r13 = r8.get(r5)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r13)
            java.lang.Object r13 = r6.get(r5)
            java.lang.Number r13 = (java.lang.Number) r13
            r13.intValue()
            throw r2
        L_0x0af8:
            java.lang.Object r13 = r1.get(r5)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r13)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            throw r2
        L_0x0b03:
            int r0 = r1.size()
            if (r0 > 0) goto L_0x0b14
        L_0x0b09:
            oOOO0O0O.OoooOo0.OooOOoo r0 = r13.actionIdToLabel
            r0.BsUTWEAMAI(r14, r4)
            oOOO0O0O.OoooOo0.OooOOoo r13 = r13.labelToActionId
            r13.BsUTWEAMAI(r14, r7)
            goto L_0x0b32
        L_0x0b14:
            java.lang.Object r13 = r1.get(r5)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r13)
            r13 = r6[r5]
            throw r2
        L_0x0b1e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "Can't have more than "
            r14.<init>(r0)
            int r0 = r6.length
            java.lang.String r1 = " custom actions for one widget"
            java.lang.String r14 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0o0(r14, r0, r1)
            r13.<init>(r14)
            throw r13
        L_0x0b32:
            android.view.accessibility.AccessibilityNodeInfo r2 = r3.o00O0O()
        L_0x0b36:
            return r2
        L_0x0b37:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "semanticsNode "
            java.lang.String r1 = " has null parent"
            java.lang.String r14 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r0, r14, r1)
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.DxDJysLV5r.eyd3OXAZgV(androidx.compose.ui.platform.DxDJysLV5r, int):android.view.accessibility.AccessibilityNodeInfo");
    }

    public final void OooO(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        if (this.subtreeChangedLayoutNodes.add(bsUTWEAMAI)) {
            this.boundsUpdateChannel.SJowARcXwM(Unit.INSTANCE);
        }
    }

    public final AccessibilityEvent OooO00o(int i, Integer num, Integer num2, Integer num3, String str) {
        AccessibilityEvent OyIbF7L6XB = OyIbF7L6XB(i, 8192);
        if (num != null) {
            OyIbF7L6XB.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            OyIbF7L6XB.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            OyIbF7L6XB.setItemCount(num3.intValue());
        }
        if (str != null) {
            OyIbF7L6XB.getText().add(str);
        }
        return OyIbF7L6XB;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006b, code lost:
        r0 = r0.HISPj7KHQ7();
     */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO0O0(android.view.MotionEvent r14) {
        /*
            r13 = this;
            java.lang.String r0 = "event"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            boolean r0 = r13.OooO0oo()
            r1 = 0
            if (r0 != 0) goto L_0x000d
            return r1
        L_0x000d:
            int r0 = r14.getAction()
            r2 = 256(0x100, float:3.59E-43)
            r3 = 12
            r4 = 128(0x80, float:1.794E-43)
            r5 = 0
            r6 = 1
            r7 = 7
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r7) goto L_0x0042
            r7 = 9
            if (r0 == r7) goto L_0x0042
            r7 = 10
            if (r0 == r7) goto L_0x0027
            return r1
        L_0x0027:
            int r0 = r13.hoveredVirtualViewId
            if (r0 == r8) goto L_0x0037
            if (r0 != r8) goto L_0x002e
            goto L_0x0041
        L_0x002e:
            r13.hoveredVirtualViewId = r8
            OooOOo(r13, r8, r4, r5, r3)
            OooOOo(r13, r0, r2, r5, r3)
            goto L_0x0041
        L_0x0037:
            androidx.compose.ui.platform.eyd3OXAZgV r0 = r13.view
            oOOO0O0O.o0000Oo0.OooOoO r0 = r0.getAndroidViewsHandler$ui_release()
            boolean r6 = r0.dispatchGenericMotionEvent(r14)
        L_0x0041:
            return r6
        L_0x0042:
            float r0 = r14.getX()
            float r7 = r14.getY()
            androidx.compose.ui.platform.eyd3OXAZgV r9 = r13.view
            r9.OooOOoo(r6)
            oOOO0O0O.o0000OOo.R7N8DF4OVS r9 = new oOOO0O0O.o0000OOo.R7N8DF4OVS
            r9.<init>()
            androidx.compose.ui.platform.eyd3OXAZgV r10 = r13.view
            androidx.compose.ui.node.BsUTWEAMAI r10 = r10.getRoot()
            long r11 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r0, r7)
            int r0 = androidx.compose.ui.node.BsUTWEAMAI.o0000OO0
            r10.OoooOo0(r11, r9, r6)
            java.lang.Object r0 = oOOO0O0O.oO0oO0.OooOO0.o0000O(r9)
            oOOO0O0O.o0000o0.SJowARcXwM r0 = (oOOO0O0O.o0000o0.SJowARcXwM) r0
            if (r0 == 0) goto L_0x0076
            androidx.compose.ui.node.BsUTWEAMAI r0 = r0.HISPj7KHQ7()
            if (r0 == 0) goto L_0x0076
            oOOO0O0O.o0000o0.SJowARcXwM r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.Oooo0(r0)
            goto L_0x0077
        L_0x0076:
            r0 = r5
        L_0x0077:
            if (r0 == 0) goto L_0x00bd
            androidx.compose.ui.semantics.DxDJysLV5r r7 = new androidx.compose.ui.semantics.DxDJysLV5r
            r7.<init>(r0, r1)
            androidx.compose.ui.node.R7N8DF4OVS r1 = r7.eyd3OXAZgV()
            oOOO0O0O.o0000o0.cWbN6pumKk r7 = r7.OooO0o0()
            androidx.compose.ui.semantics.cWbN6pumKk r9 = androidx.compose.ui.semantics.BsUTWEAMAI.OooO0OO()
            boolean r7 = r7.DxDJysLV5r(r9)
            if (r7 != 0) goto L_0x00bd
            boolean r1 = r1.o0000Ooo()
            if (r1 != 0) goto L_0x00bd
            androidx.compose.ui.platform.eyd3OXAZgV r1 = r13.view
            oOOO0O0O.o0000Oo0.OooOoO r1 = r1.getAndroidViewsHandler$ui_release()
            java.util.HashMap r1 = r1.getLayoutNodeToHolder()
            androidx.compose.ui.node.BsUTWEAMAI r7 = r0.HISPj7KHQ7()
            java.lang.Object r1 = r1.get(r7)
            androidx.compose.ui.viewinterop.eyd3OXAZgV r1 = (androidx.compose.ui.viewinterop.eyd3OXAZgV) r1
            if (r1 != 0) goto L_0x00bd
            oOOO0O0O.o000000o.OooO0O0 r0 = r0.eyd3OXAZgV()
            oOOO0O0O.o0000o0.OyIbF7L6XB r0 = (oOOO0O0O.o0000o0.OyIbF7L6XB) r0
            oOOO0O0O.o0000o0.OooO00o r0 = (oOOO0O0O.o0000o0.OooO00o) r0
            int r0 = r0.SJowARcXwM()
            int r0 = r13.OooOOOO(r0)
            goto L_0x00be
        L_0x00bd:
            r0 = r8
        L_0x00be:
            androidx.compose.ui.platform.eyd3OXAZgV r1 = r13.view
            oOOO0O0O.o0000Oo0.OooOoO r1 = r1.getAndroidViewsHandler$ui_release()
            boolean r14 = r1.dispatchGenericMotionEvent(r14)
            int r1 = r13.hoveredVirtualViewId
            if (r1 != r0) goto L_0x00cd
            goto L_0x00d5
        L_0x00cd:
            r13.hoveredVirtualViewId = r0
            OooOOo(r13, r0, r4, r5, r3)
            OooOOo(r13, r1, r2, r5, r3)
        L_0x00d5:
            if (r0 != r8) goto L_0x00d8
            r6 = r14
        L_0x00d8:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.DxDJysLV5r.OooO0O0(android.view.MotionEvent):boolean");
    }

    public final int OooO0OO(androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r) {
        return (dxDJysLV5r.OooO0o0().DxDJysLV5r(BsUTWEAMAI.eyd3OXAZgV()) || !dxDJysLV5r.OooO0o0().DxDJysLV5r(BsUTWEAMAI.OooOOOo())) ? this.accessibilityCursorPosition : (int) (((oOOO0O0O.o0000o0O.OooOOO0) dxDJysLV5r.OooO0o0().R7N8DF4OVS(BsUTWEAMAI.OooOOOo())).SJowARcXwM() & 4294967295L);
    }

    public final int OooO0Oo(androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r) {
        return (dxDJysLV5r.OooO0o0().DxDJysLV5r(BsUTWEAMAI.eyd3OXAZgV()) || !dxDJysLV5r.OooO0o0().DxDJysLV5r(BsUTWEAMAI.OooOOOo())) ? this.accessibilityCursorPosition : (int) (((oOOO0O0O.o0000o0O.OooOOO0) dxDJysLV5r.OooO0o0().R7N8DF4OVS(BsUTWEAMAI.OooOOOo())).SJowARcXwM() >> 32);
    }

    public final Map OooO0o0() {
        if (this.currentSemanticsNodesInvalidated) {
            OooO0O0 semanticsOwner = this.view.getSemanticsOwner();
            C8255OooO0o0.OooOOO0(semanticsOwner, "<this>");
            androidx.compose.ui.semantics.DxDJysLV5r HISPj7KHQ72 = semanticsOwner.HISPj7KHQ7();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (HISPj7KHQ72.OyIbF7L6XB().OooooOO() && HISPj7KHQ72.OyIbF7L6XB().OooooO0()) {
                Region region = new Region();
                region.set(C8255OooO0o0.Ooooo0o(HISPj7KHQ72.DxDJysLV5r()));
                C3595DxDJysLV5r.OooOoO(region, HISPj7KHQ72, linkedHashMap, HISPj7KHQ72);
            }
            this.currentSemanticsNodes = linkedHashMap;
            this.currentSemanticsNodesInvalidated = false;
        }
        return this.currentSemanticsNodes;
    }

    public final boolean OooO0oo() {
        return this.accessibilityForceEnabledForTesting || (this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled());
    }

    public final void OooOO0(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        this.currentSemanticsNodesInvalidated = true;
        if (OooO0oo()) {
            OooO(bsUTWEAMAI);
        }
    }

    public final void OooOO0O() {
        this.currentSemanticsNodesInvalidated = true;
        if (OooO0oo() && !this.checkingForSemanticsChanges) {
            this.checkingForSemanticsChanges = true;
            this.handler.post(this.semanticsChangeChecker);
        }
    }

    public final int OooOOOO(int i) {
        if (i == this.view.getSemanticsOwner().HISPj7KHQ7().cWbN6pumKk()) {
            return -1;
        }
        return i;
    }

    public final boolean OooOOOo(AccessibilityEvent accessibilityEvent) {
        if (!OooO0oo()) {
            return false;
        }
        return this.view.getParent().requestSendAccessibilityEvent(this.view, accessibilityEvent);
    }

    public final boolean OooOOo0(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !OooO0oo()) {
            return false;
        }
        AccessibilityEvent OyIbF7L6XB = OyIbF7L6XB(i, i2);
        if (num != null) {
            OyIbF7L6XB.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            OyIbF7L6XB.setContentDescription(C8252OooO0OO.OooOO0(list));
        }
        return OooOOOo(OyIbF7L6XB);
    }

    public final void OooOOoo(int i, int i2, String str) {
        AccessibilityEvent OyIbF7L6XB = OyIbF7L6XB(OooOOOO(i), 32);
        OyIbF7L6XB.setContentChangeTypes(i2);
        if (str != null) {
            OyIbF7L6XB.getText().add(str);
        }
        OooOOOo(OyIbF7L6XB);
    }

    public final boolean OooOo(androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r, int i, int i2, boolean z) {
        String OooO0o;
        boolean z2 = false;
        if (dxDJysLV5r.OooO0o0().DxDJysLV5r(Wja3o2vx62.OooO0o()) && C3595DxDJysLV5r.OooO00o(dxDJysLV5r)) {
            Function3 function3 = (Function3) ((C1294HISPj7KHQ7) dxDJysLV5r.OooO0o0().R7N8DF4OVS(Wja3o2vx62.OooO0o())).HISPj7KHQ7();
            if (function3 != null) {
                return ((Boolean) function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
            return false;
        } else if ((i == i2 && i2 == this.accessibilityCursorPosition) || (OooO0o = OooO0o(dxDJysLV5r)) == null) {
            return false;
        } else {
            if (i < 0 || i != i2 || i2 > OooO0o.length()) {
                i = -1;
            }
            this.accessibilityCursorPosition = i;
            if (OooO0o.length() > 0) {
                z2 = true;
            }
            int OooOOOO = OooOOOO(dxDJysLV5r.cWbN6pumKk());
            Integer num = null;
            Integer valueOf = z2 ? Integer.valueOf(this.accessibilityCursorPosition) : null;
            Integer valueOf2 = z2 ? Integer.valueOf(this.accessibilityCursorPosition) : null;
            if (z2) {
                num = Integer.valueOf(OooO0o.length());
            }
            OooOOOo(OooO00o(OooOOOO, valueOf, valueOf2, num, OooO0o));
            OooOo00(dxDJysLV5r.cWbN6pumKk());
            return true;
        }
    }

    public final void OooOo0(C1258Ooooo00 ooooo00) {
        if (ooooo00.OooOoo0()) {
            this.view.getSnapshotObserver().BsUTWEAMAI(ooooo00, this.sendScrollEventIfNeededLambda, new AndroidComposeViewAccessibilityDelegateCompat$sendScrollEventIfNeeded$1(ooooo00, this));
        }
    }

    public final void OooOo00(int i) {
        OooOOO0 oooOOO0 = this.pendingTextTraversedEvent;
        if (oooOOO0 != null) {
            if (i == oooOOO0.DxDJysLV5r().cWbN6pumKk()) {
                if (SystemClock.uptimeMillis() - oooOOO0.R7N8DF4OVS() <= 1000) {
                    AccessibilityEvent OyIbF7L6XB = OyIbF7L6XB(OooOOOO(oooOOO0.DxDJysLV5r().cWbN6pumKk()), 131072);
                    OyIbF7L6XB.setFromIndex(oooOOO0.Wja3o2vx62());
                    OyIbF7L6XB.setToIndex(oooOOO0.BsUTWEAMAI());
                    OyIbF7L6XB.setAction(oooOOO0.HISPj7KHQ7());
                    OyIbF7L6XB.setMovementGranularity(oooOOO0.eyd3OXAZgV());
                    OyIbF7L6XB.getText().add(OooO0o(oooOOO0.DxDJysLV5r()));
                    OooOOOo(OyIbF7L6XB);
                }
            } else {
                return;
            }
        }
        this.pendingTextTraversedEvent = null;
    }

    public final void OooOo0O(androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r, OooOOO oooOOO) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List BsUTWEAMAI = dxDJysLV5r.BsUTWEAMAI(false);
        int size = BsUTWEAMAI.size();
        for (int i = 0; i < size; i++) {
            androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r2 = (androidx.compose.ui.semantics.DxDJysLV5r) BsUTWEAMAI.get(i);
            if (OooO0o0().containsKey(Integer.valueOf(dxDJysLV5r2.cWbN6pumKk()))) {
                if (!oooOOO.HISPj7KHQ7().contains(Integer.valueOf(dxDJysLV5r2.cWbN6pumKk()))) {
                    OooO(dxDJysLV5r.OyIbF7L6XB());
                    return;
                }
                linkedHashSet.add(Integer.valueOf(dxDJysLV5r2.cWbN6pumKk()));
            }
        }
        for (Number intValue : oooOOO.HISPj7KHQ7()) {
            if (!linkedHashSet.contains(Integer.valueOf(intValue.intValue()))) {
                OooO(dxDJysLV5r.OyIbF7L6XB());
                return;
            }
        }
        List BsUTWEAMAI2 = dxDJysLV5r.BsUTWEAMAI(false);
        int size2 = BsUTWEAMAI2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r3 = (androidx.compose.ui.semantics.DxDJysLV5r) BsUTWEAMAI2.get(i2);
            if (OooO0o0().containsKey(Integer.valueOf(dxDJysLV5r3.cWbN6pumKk()))) {
                OooOOO oooOOO2 = this.previousSemanticsNodes.get(Integer.valueOf(dxDJysLV5r3.cWbN6pumKk()));
                C8255OooO0o0.OooOO0(oooOOO2);
                OooOo0O(dxDJysLV5r3, oooOOO2);
            }
        }
    }

    public final void OooOo0o(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI, C0769DxDJysLV5r dxDJysLV5r) {
        androidx.compose.ui.node.BsUTWEAMAI OooOo0O;
        SJowARcXwM Oooo0;
        if (bsUTWEAMAI.OooooO0() && !this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(bsUTWEAMAI)) {
            SJowARcXwM Oooo02 = C8255OooO0o0.Oooo0(bsUTWEAMAI);
            if (Oooo02 == null) {
                androidx.compose.ui.node.BsUTWEAMAI OooOo0O2 = C3595DxDJysLV5r.OooOo0O(bsUTWEAMAI, AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsWrapper$1.INSTANCE);
                Oooo02 = OooOo0O2 != null ? C8255OooO0o0.Oooo0(OooOo0O2) : null;
                if (Oooo02 == null) {
                    return;
                }
            }
            if (!(Oooo02.OooO00o().OooO0O0() || (OooOo0O = C3595DxDJysLV5r.OooOo0O(bsUTWEAMAI, AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$1.INSTANCE)) == null || (Oooo0 = C8255OooO0o0.Oooo0(OooOo0O)) == null)) {
                Oooo02 = Oooo0;
            }
            int SJowARcXwM = ((OooO00o) ((OyIbF7L6XB) Oooo02.eyd3OXAZgV())).SJowARcXwM();
            if (dxDJysLV5r.add(Integer.valueOf(SJowARcXwM))) {
                OooOOo(this, OooOOOO(SJowARcXwM), 2048, 1, 8);
            }
        }
    }

    public final AccessibilityEvent OyIbF7L6XB(int i, int i2) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        C8255OooO0o0.OooOO0o(obtain, "obtain(eventType)");
        obtain.setEnabled(true);
        obtain.setClassName("android.view.View");
        obtain.setPackageName(this.view.getContext().getPackageName());
        obtain.setSource(this.view, i);
        C1259Ooooo0o ooooo0o = (C1259Ooooo0o) OooO0o0().get(Integer.valueOf(i));
        if (ooooo0o != null) {
            obtain.setPassword(ooooo0o.Wja3o2vx62().R7N8DF4OVS().DxDJysLV5r(BsUTWEAMAI.OooO0oo()));
        }
        return obtain;
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00d6 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean SJowARcXwM(long r10, int r12, boolean r13) {
        /*
            r9 = this;
            java.util.Map r0 = r9.OooO0o0()
            java.util.Collection r0 = r0.values()
            java.lang.String r1 = "currentSemanticsNodes"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            long r1 = oOOO0O0O.o00000OO.eyd3OXAZgV.Unspecified
            boolean r1 = oOOO0O0O.o00000OO.eyd3OXAZgV.DxDJysLV5r(r10, r1)
            r2 = 0
            if (r1 != 0) goto L_0x00ea
            float r1 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r10)
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x00de
            float r1 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r10)
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x00de
            r1 = 1
            if (r13 != r1) goto L_0x0034
            androidx.compose.ui.semantics.cWbN6pumKk r13 = androidx.compose.ui.semantics.BsUTWEAMAI.OooOOo()
            goto L_0x003a
        L_0x0034:
            if (r13 != 0) goto L_0x00d8
            androidx.compose.ui.semantics.cWbN6pumKk r13 = androidx.compose.ui.semantics.BsUTWEAMAI.OyIbF7L6XB()
        L_0x003a:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x0047
            goto L_0x00ea
        L_0x0047:
            java.util.Iterator r0 = r0.iterator()
        L_0x004b:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x00ea
            java.lang.Object r3 = r0.next()
            oOOO0O0O.o0000Oo0.Ooooo0o r3 = (oOOO0O0O.o0000Oo0.C1259Ooooo0o) r3
            android.graphics.Rect r4 = r3.HISPj7KHQ7()
            java.lang.String r5 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r5)
            oOOO0O0O.o00000OO.DxDJysLV5r r5 = new oOOO0O0O.o00000OO.DxDJysLV5r
            int r6 = r4.left
            float r6 = (float) r6
            int r7 = r4.top
            float r7 = (float) r7
            int r8 = r4.right
            float r8 = (float) r8
            int r4 = r4.bottom
            float r4 = (float) r4
            r5.<init>(r6, r7, r8, r4)
            boolean r4 = r5.Wja3o2vx62(r10)
            if (r4 != 0) goto L_0x0079
        L_0x0077:
            r3 = r2
            goto L_0x00d4
        L_0x0079:
            androidx.compose.ui.semantics.DxDJysLV5r r3 = r3.Wja3o2vx62()
            oOOO0O0O.o0000o0.cWbN6pumKk r3 = r3.R7N8DF4OVS()
            java.lang.Object r3 = androidx.compose.ui.semantics.eyd3OXAZgV.HISPj7KHQ7(r3, r13)
            oOOO0O0O.o0000o0.R7N8DF4OVS r3 = (oOOO0O0O.o0000o0.R7N8DF4OVS) r3
            if (r3 != 0) goto L_0x008a
            goto L_0x0077
        L_0x008a:
            boolean r4 = r3.Wja3o2vx62()
            if (r4 == 0) goto L_0x0092
            int r4 = -r12
            goto L_0x0093
        L_0x0092:
            r4 = r12
        L_0x0093:
            if (r12 != 0) goto L_0x009c
            boolean r5 = r3.Wja3o2vx62()
            if (r5 == 0) goto L_0x009c
            r4 = -1
        L_0x009c:
            if (r4 >= 0) goto L_0x00b3
            kotlin.jvm.functions.Function0 r3 = r3.eyd3OXAZgV()
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x0077
        L_0x00b1:
            r3 = r1
            goto L_0x00d4
        L_0x00b3:
            kotlin.jvm.functions.Function0 r4 = r3.eyd3OXAZgV()
            java.lang.Object r4 = r4.invoke()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            kotlin.jvm.functions.Function0 r3 = r3.HISPj7KHQ7()
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x0077
            goto L_0x00b1
        L_0x00d4:
            if (r3 == 0) goto L_0x004b
            r2 = r1
            goto L_0x00ea
        L_0x00d8:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L_0x00de:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Offset argument contained a NaN value."
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L_0x00ea:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.DxDJysLV5r.SJowARcXwM(long, int, boolean):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0070 A[Catch:{ all -> 0x0038 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0071 A[Catch:{ all -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x007c A[Catch:{ all -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object cWbN6pumKk(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 r0 = (androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 r0 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1
            r0.<init>(r11, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0053
            if (r2 == r5) goto L_0x0043
            if (r2 != r4) goto L_0x003b
            java.lang.Object r2 = r0.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r2 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r2
            java.lang.Object r6 = r0.L$1
            oOOO0O0O.OoooOo0.DxDJysLV5r r6 = (oOOO0O0O.OoooOo0.C0769DxDJysLV5r) r6
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.platform.DxDJysLV5r r7 = (androidx.compose.ui.platform.DxDJysLV5r) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0038 }
        L_0x0036:
            r12 = r6
            goto L_0x0062
        L_0x0038:
            r12 = move-exception
            goto L_0x00cf
        L_0x003b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0043:
            java.lang.Object r2 = r0.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r2 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r2
            java.lang.Object r6 = r0.L$1
            oOOO0O0O.OoooOo0.DxDJysLV5r r6 = (oOOO0O0O.OoooOo0.C0769DxDJysLV5r) r6
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.platform.DxDJysLV5r r7 = (androidx.compose.ui.platform.DxDJysLV5r) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0038 }
            goto L_0x0074
        L_0x0053:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            oOOO0O0O.OoooOo0.DxDJysLV5r r12 = new oOOO0O0O.OoooOo0.DxDJysLV5r     // Catch:{ all -> 0x00cd }
            r12.<init>(r3)     // Catch:{ all -> 0x00cd }
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r2 = r11.boundsUpdateChannel     // Catch:{ all -> 0x00cd }
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r2 = r2.iterator()     // Catch:{ all -> 0x00cd }
            r7 = r11
        L_0x0062:
            r0.L$0 = r7     // Catch:{ all -> 0x0038 }
            r0.L$1 = r12     // Catch:{ all -> 0x0038 }
            r0.L$2 = r2     // Catch:{ all -> 0x0038 }
            r0.label = r5     // Catch:{ all -> 0x0038 }
            java.lang.Object r6 = r2.Wja3o2vx62(r0)     // Catch:{ all -> 0x0038 }
            if (r6 != r1) goto L_0x0071
            return r1
        L_0x0071:
            r10 = r6
            r6 = r12
            r12 = r10
        L_0x0074:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x0038 }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x0038 }
            if (r12 == 0) goto L_0x00c5
            r2.eyd3OXAZgV()     // Catch:{ all -> 0x0038 }
            boolean r12 = r7.OooO0oo()     // Catch:{ all -> 0x0038 }
            if (r12 == 0) goto L_0x00af
            oOOO0O0O.OoooOo0.DxDJysLV5r r12 = r7.subtreeChangedLayoutNodes     // Catch:{ all -> 0x0038 }
            int r12 = r12.size()     // Catch:{ all -> 0x0038 }
            r8 = r3
        L_0x008c:
            if (r8 >= r12) goto L_0x009f
            oOOO0O0O.OoooOo0.DxDJysLV5r r9 = r7.subtreeChangedLayoutNodes     // Catch:{ all -> 0x0038 }
            java.lang.Object r9 = r9.OooO00o(r8)     // Catch:{ all -> 0x0038 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)     // Catch:{ all -> 0x0038 }
            androidx.compose.ui.node.BsUTWEAMAI r9 = (androidx.compose.ui.node.BsUTWEAMAI) r9     // Catch:{ all -> 0x0038 }
            r7.OooOo0o(r9, r6)     // Catch:{ all -> 0x0038 }
            int r8 = r8 + 1
            goto L_0x008c
        L_0x009f:
            r6.clear()     // Catch:{ all -> 0x0038 }
            boolean r12 = r7.checkingForSemanticsChanges     // Catch:{ all -> 0x0038 }
            if (r12 != 0) goto L_0x00af
            r7.checkingForSemanticsChanges = r5     // Catch:{ all -> 0x0038 }
            android.os.Handler r12 = r7.handler     // Catch:{ all -> 0x0038 }
            java.lang.Runnable r8 = r7.semanticsChangeChecker     // Catch:{ all -> 0x0038 }
            r12.post(r8)     // Catch:{ all -> 0x0038 }
        L_0x00af:
            oOOO0O0O.OoooOo0.DxDJysLV5r r12 = r7.subtreeChangedLayoutNodes     // Catch:{ all -> 0x0038 }
            r12.clear()     // Catch:{ all -> 0x0038 }
            r0.L$0 = r7     // Catch:{ all -> 0x0038 }
            r0.L$1 = r6     // Catch:{ all -> 0x0038 }
            r0.L$2 = r2     // Catch:{ all -> 0x0038 }
            r0.label = r4     // Catch:{ all -> 0x0038 }
            r8 = 100
            java.lang.Object r12 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r8, r0)     // Catch:{ all -> 0x0038 }
            if (r12 != r1) goto L_0x0036
            return r1
        L_0x00c5:
            oOOO0O0O.OoooOo0.DxDJysLV5r r12 = r7.subtreeChangedLayoutNodes
            r12.clear()
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L_0x00cd:
            r12 = move-exception
            r7 = r11
        L_0x00cf:
            oOOO0O0O.OoooOo0.DxDJysLV5r r0 = r7.subtreeChangedLayoutNodes
            r0.clear()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.DxDJysLV5r.cWbN6pumKk(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final cWbN6pumKk getAccessibilityNodeProvider(View view2) {
        C8255OooO0o0.OooOOO0(view2, "host");
        return this.nodeProvider;
    }
}
