package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.activity.DxDJysLV5r;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C7028OooOOoo;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.Oooo000.C0600OooOoO0;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8247DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oO0oOOoo.C8316OooO0oO;
import oOOO0O0O.oO0oOOoo.C8317OooO0oo;
import oOOO0O0O.oO0oOoo0.C8487OoooO;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8512o000oOoO;
import oOOO0O0O.oOooo0o.C3486OooO;
import oOOO0O0O.oOooo0o.C3496OooOO0O;
import oOOO0O0O.oOooo0o.C3509OooOoO;

public abstract class BsUTWEAMAI {
    private static final String KEY_BACK_STACK = "android-support-nav:controller:backStack";
    private static final String KEY_BACK_STACK_DEST_IDS = "android-support-nav:controller:backStackDestIds";
    private static final String KEY_BACK_STACK_IDS = "android-support-nav:controller:backStackIds";
    private static final String KEY_BACK_STACK_STATES_IDS = "android-support-nav:controller:backStackStates";
    private static final String KEY_BACK_STACK_STATES_PREFIX = "android-support-nav:controller:backStackStates:";
    private static final String KEY_NAVIGATOR_STATE = "android-support-nav:controller:navigatorState";
    private static final String KEY_NAVIGATOR_STATE_NAMES = "android-support-nav:controller:navigatorState:names";
    private static final String TAG = "NavController";
    /* access modifiers changed from: private */
    public static boolean deepLinkSaveState = true;
    /* access modifiers changed from: private */
    public final C8491OoooOO0 _currentBackStack;
    private final C8487OoooO _currentBackStackEntryFlow;
    private C3486OooO _graph;
    /* access modifiers changed from: private */
    public C3509OooOoO _navigatorProvider;
    /* access modifiers changed from: private */
    public final C8491OoooOO0 _visibleEntries;
    private Activity activity;
    /* access modifiers changed from: private */
    public Function1<? super eyd3OXAZgV, Unit> addToBackStackHandler;
    /* access modifiers changed from: private */
    public final OooO0o backQueue;
    private final List<eyd3OXAZgV> backStackEntriesToDispatch;
    /* access modifiers changed from: private */
    public final Map<Integer, String> backStackMap;
    private final Map<String, OooO0o> backStackStates;
    private Parcelable[] backStackToRestore;
    private final Map<eyd3OXAZgV, eyd3OXAZgV> childToParentEntries;
    private final Context context;
    private final C8501OooooOo currentBackStack;
    private final C8507R7N8DF4OVS currentBackStackEntryFlow;
    private boolean deepLinkHandled;
    private int dispatchReentrantCount;
    private boolean enableOnBackPressedCallback;
    /* access modifiers changed from: private */
    public final Map<eyd3OXAZgV, Boolean> entrySavedState;
    private Lifecycle.State hostLifecycleState;
    /* access modifiers changed from: private */
    public C3496OooOO0O inflater;
    private final LifecycleObserver lifecycleObserver;
    private LifecycleOwner lifecycleOwner;
    private final C8218SJowARcXwM navInflater$delegate;
    /* access modifiers changed from: private */
    public final Map<OooO00o, DxDJysLV5r> navigatorState;
    private Bundle navigatorStateToRestore;
    private final OooOo00 onBackPressedCallback;
    private DxDJysLV5r onBackPressedDispatcher;
    private final CopyOnWriteArrayList<Object> onDestinationChangedListeners;
    private final Map<eyd3OXAZgV, AtomicInteger> parentToChildCount;
    /* access modifiers changed from: private */
    public Function1<? super eyd3OXAZgV, Unit> popFromBackStackHandler;
    /* access modifiers changed from: private */
    public NavControllerViewModel viewModel;
    private final C8501OooooOo visibleEntries;

    public BsUTWEAMAI(Context context2) {
        Object obj;
        this.context = context2;
        Iterator it2 = C8313OooO0Oo.DxDJysLV5r(NavController$activity$1.INSTANCE, context2).iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (((Context) obj) instanceof Activity) {
                break;
            }
        }
        this.activity = (Activity) obj;
        this.backQueue = new OooO0o();
        EmptyList emptyList = EmptyList.INSTANCE;
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(emptyList);
        this._currentBackStack = HISPj7KHQ7;
        this.currentBackStack = kotlinx.coroutines.flow.BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ7);
        C7031OooOo0o HISPj7KHQ72 = C8503Oooooo0.HISPj7KHQ7(emptyList);
        this._visibleEntries = HISPj7KHQ72;
        this.visibleEntries = kotlinx.coroutines.flow.BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ72);
        this.childToParentEntries = new LinkedHashMap();
        this.parentToChildCount = new LinkedHashMap();
        this.backStackMap = new LinkedHashMap();
        this.backStackStates = new LinkedHashMap();
        this.onDestinationChangedListeners = new CopyOnWriteArrayList<>();
        this.hostLifecycleState = Lifecycle.State.INITIALIZED;
        this.lifecycleObserver = new Wja3o2vx62(this, 3);
        this.onBackPressedCallback = new C0600OooOoO0((Object) this, 6);
        this.enableOnBackPressedCallback = true;
        this._navigatorProvider = new C3509OooOoO();
        this.navigatorState = new LinkedHashMap();
        this.entrySavedState = new LinkedHashMap();
        C3509OooOoO oooOoO = this._navigatorProvider;
        oooOoO.Wja3o2vx62(new SJowARcXwM(oooOoO));
        this._navigatorProvider.Wja3o2vx62(new HISPj7KHQ7(this.context));
        this.backStackEntriesToDispatch = new ArrayList();
        this.navInflater$delegate = HISPj7KHQ7.Wja3o2vx62(new NavController$navInflater$2(this));
        C7028OooOOoo Wja3o2vx62 = C8497Ooooo00.Wja3o2vx62(1, 0, BufferOverflow.DROP_OLDEST, 2);
        this._currentBackStackEntryFlow = Wja3o2vx62;
        this.currentBackStackEntryFlow = new C8512o000oOoO(Wja3o2vx62);
    }

    public static void HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI, LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "this$0");
        C8255OooO0o0.OooOOO0(lifecycleOwner2, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        bsUTWEAMAI.hostLifecycleState = event.getTargetState();
        if (bsUTWEAMAI._graph != null) {
            Iterator it2 = OooOO0.o0000ooO(bsUTWEAMAI.backQueue).iterator();
            while (it2.hasNext()) {
                ((eyd3OXAZgV) it2.next()).cWbN6pumKk(event);
            }
        }
    }

    public static cWbN6pumKk OooO(int i, cWbN6pumKk cwbn6pumkk, cWbN6pumKk cwbn6pumkk2, boolean z) {
        C3486OooO oooO;
        if (cwbn6pumkk.OooO0O0() == i && (cwbn6pumkk2 == null || (cwbn6pumkk.equals(cwbn6pumkk2) && C8255OooO0o0.OooO0o(cwbn6pumkk.OooO0Oo(), cwbn6pumkk2.OooO0Oo())))) {
            return cwbn6pumkk;
        }
        if (cwbn6pumkk instanceof C3486OooO) {
            oooO = (C3486OooO) cwbn6pumkk;
        } else {
            oooO = cwbn6pumkk.OooO0Oo();
            C8255OooO0o0.OooOO0(oooO);
        }
        return oooO.OooOOO(i, oooO, cwbn6pumkk2, z);
    }

    public final boolean OooO0o() {
        while (!this.backQueue.isEmpty() && (((eyd3OXAZgV) this.backQueue.last()).DxDJysLV5r() instanceof C3486OooO)) {
            OooOo((eyd3OXAZgV) this.backQueue.last(), false, new OooO0o());
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.backQueue.cWbN6pumKk();
        if (eyd3oxazgv != null) {
            this.backStackEntriesToDispatch.add(eyd3oxazgv);
        }
        this.dispatchReentrantCount++;
        Oooo00o();
        int i = this.dispatchReentrantCount - 1;
        this.dispatchReentrantCount = i;
        if (i == 0) {
            ArrayList o0000ooO = OooOO0.o0000ooO(this.backStackEntriesToDispatch);
            this.backStackEntriesToDispatch.clear();
            Iterator it2 = o0000ooO.iterator();
            while (it2.hasNext()) {
                eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) it2.next();
                Iterator<Object> it3 = this.onDestinationChangedListeners.iterator();
                if (!it3.hasNext()) {
                    this._currentBackStackEntryFlow.HISPj7KHQ7(eyd3oxazgv2);
                } else {
                    C2371HISPj7KHQ7.OooOo00(it3.next());
                    eyd3oxazgv2.getClass();
                    eyd3oxazgv2.eyd3OXAZgV();
                    throw null;
                }
            }
            C8491OoooOO0 ooooOO0 = this._currentBackStack;
            ArrayList o0000ooO2 = OooOO0.o0000ooO(this.backQueue);
            C7031OooOo0o oooOo0o = (C7031OooOo0o) ooooOO0;
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, o0000ooO2);
            C8491OoooOO0 ooooOO02 = this._visibleEntries;
            ArrayList OooOoO = OooOoO();
            C7031OooOo0o oooOo0o2 = (C7031OooOo0o) ooooOO02;
            oooOo0o2.getClass();
            oooOo0o2.OooO0o0((Object) null, OooOoO);
        }
        return eyd3oxazgv != null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: androidx.navigation.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: androidx.navigation.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: androidx.navigation.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: androidx.navigation.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:2:0x0009 A[LOOP:0: B:2:0x0009->B:7:0x0036, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0o0(androidx.navigation.cWbN6pumKk r10, android.os.Bundle r11, androidx.navigation.eyd3OXAZgV r12, java.util.List r13) {
        /*
            r9 = this;
            androidx.navigation.cWbN6pumKk r0 = r12.DxDJysLV5r()
            boolean r1 = r0 instanceof oOOO0O0O.oOooo0o.C3519eyd3OXAZgV
            r2 = 1
            if (r1 != 0) goto L_0x0038
        L_0x0009:
            oOOO0O0O.oO0oO0.OooO0o r1 = r9.backQueue
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x0038
            oOOO0O0O.oO0oO0.OooO0o r1 = r9.backQueue
            java.lang.Object r1 = r1.last()
            androidx.navigation.eyd3OXAZgV r1 = (androidx.navigation.eyd3OXAZgV) r1
            androidx.navigation.cWbN6pumKk r1 = r1.DxDJysLV5r()
            boolean r1 = r1 instanceof oOOO0O0O.oOooo0o.C3519eyd3OXAZgV
            if (r1 == 0) goto L_0x0038
            oOOO0O0O.oO0oO0.OooO0o r1 = r9.backQueue
            java.lang.Object r1 = r1.last()
            androidx.navigation.eyd3OXAZgV r1 = (androidx.navigation.eyd3OXAZgV) r1
            androidx.navigation.cWbN6pumKk r1 = r1.DxDJysLV5r()
            int r1 = r1.OooO0O0()
            r3 = 0
            boolean r1 = r9.OooOo0O(r1, r2, r3)
            if (r1 != 0) goto L_0x0009
        L_0x0038:
            oOOO0O0O.oO0oO0.OooO0o r1 = new oOOO0O0O.oO0oO0.OooO0o
            r1.<init>()
            boolean r3 = r10 instanceof oOOO0O0O.oOooo0o.C3486OooO
            r4 = 0
            if (r3 == 0) goto L_0x00a6
            r3 = r0
        L_0x0043:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)
            oOOO0O0O.oOooo0o.OooO r3 = r3.OooO0Oo()
            if (r3 == 0) goto L_0x00a2
            int r5 = r13.size()
            java.util.ListIterator r5 = r13.listIterator(r5)
        L_0x0054:
            boolean r6 = r5.hasPrevious()
            if (r6 == 0) goto L_0x006c
            java.lang.Object r6 = r5.previous()
            r7 = r6
            androidx.navigation.eyd3OXAZgV r7 = (androidx.navigation.eyd3OXAZgV) r7
            androidx.navigation.cWbN6pumKk r7 = r7.DxDJysLV5r()
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r3)
            if (r7 == 0) goto L_0x0054
            goto L_0x006d
        L_0x006c:
            r6 = r4
        L_0x006d:
            androidx.navigation.eyd3OXAZgV r6 = (androidx.navigation.eyd3OXAZgV) r6
            if (r6 != 0) goto L_0x007d
            android.content.Context r5 = r9.context
            androidx.lifecycle.Lifecycle$State r6 = r9.OooOOOO()
            androidx.navigation.NavControllerViewModel r7 = r9.viewModel
            androidx.navigation.eyd3OXAZgV r6 = oOOO0O0O.oOooo0o.C3516SJowARcXwM.HISPj7KHQ7(r5, r3, r11, r6, r7)
        L_0x007d:
            r1.addFirst(r6)
            oOOO0O0O.oO0oO0.OooO0o r5 = r9.backQueue
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r2
            if (r5 == 0) goto L_0x00a2
            oOOO0O0O.oO0oO0.OooO0o r5 = r9.backQueue
            java.lang.Object r5 = r5.last()
            androidx.navigation.eyd3OXAZgV r5 = (androidx.navigation.eyd3OXAZgV) r5
            androidx.navigation.cWbN6pumKk r5 = r5.DxDJysLV5r()
            if (r5 != r3) goto L_0x00a2
            oOOO0O0O.oO0oO0.OooO0o r5 = r9.backQueue
            java.lang.Object r5 = r5.last()
            androidx.navigation.eyd3OXAZgV r5 = (androidx.navigation.eyd3OXAZgV) r5
            r9.OooOo(r5, false, new oOOO0O0O.oO0oO0.OooO0o())
        L_0x00a2:
            if (r3 == 0) goto L_0x00a6
            if (r3 != r10) goto L_0x0043
        L_0x00a6:
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L_0x00ae
            r3 = r0
            goto L_0x00b8
        L_0x00ae:
            java.lang.Object r3 = r1.first()
            androidx.navigation.eyd3OXAZgV r3 = (androidx.navigation.eyd3OXAZgV) r3
            androidx.navigation.cWbN6pumKk r3 = r3.DxDJysLV5r()
        L_0x00b8:
            if (r3 == 0) goto L_0x010e
            int r5 = r3.OooO0O0()
            androidx.navigation.cWbN6pumKk r5 = r9.OooO0oo(r5, r3)
            if (r5 == r3) goto L_0x010e
            oOOO0O0O.oOooo0o.OooO r3 = r3.OooO0Oo()
            if (r3 == 0) goto L_0x00b8
            if (r11 == 0) goto L_0x00d4
            boolean r5 = r11.isEmpty()
            if (r5 != r2) goto L_0x00d4
            r5 = r4
            goto L_0x00d5
        L_0x00d4:
            r5 = r11
        L_0x00d5:
            int r6 = r13.size()
            java.util.ListIterator r6 = r13.listIterator(r6)
        L_0x00dd:
            boolean r7 = r6.hasPrevious()
            if (r7 == 0) goto L_0x00f5
            java.lang.Object r7 = r6.previous()
            r8 = r7
            androidx.navigation.eyd3OXAZgV r8 = (androidx.navigation.eyd3OXAZgV) r8
            androidx.navigation.cWbN6pumKk r8 = r8.DxDJysLV5r()
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r3)
            if (r8 == 0) goto L_0x00dd
            goto L_0x00f6
        L_0x00f5:
            r7 = r4
        L_0x00f6:
            androidx.navigation.eyd3OXAZgV r7 = (androidx.navigation.eyd3OXAZgV) r7
            if (r7 != 0) goto L_0x010a
            android.content.Context r6 = r9.context
            android.os.Bundle r5 = r3.R7N8DF4OVS(r5)
            androidx.lifecycle.Lifecycle$State r7 = r9.OooOOOO()
            androidx.navigation.NavControllerViewModel r8 = r9.viewModel
            androidx.navigation.eyd3OXAZgV r7 = oOOO0O0O.oOooo0o.C3516SJowARcXwM.HISPj7KHQ7(r6, r3, r5, r7, r8)
        L_0x010a:
            r1.addFirst(r7)
            goto L_0x00b8
        L_0x010e:
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x0115
            goto L_0x011f
        L_0x0115:
            java.lang.Object r0 = r1.first()
            androidx.navigation.eyd3OXAZgV r0 = (androidx.navigation.eyd3OXAZgV) r0
            androidx.navigation.cWbN6pumKk r0 = r0.DxDJysLV5r()
        L_0x011f:
            oOOO0O0O.oO0oO0.OooO0o r2 = r9.backQueue
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x0167
            oOOO0O0O.oO0oO0.OooO0o r2 = r9.backQueue
            java.lang.Object r2 = r2.last()
            androidx.navigation.eyd3OXAZgV r2 = (androidx.navigation.eyd3OXAZgV) r2
            androidx.navigation.cWbN6pumKk r2 = r2.DxDJysLV5r()
            boolean r2 = r2 instanceof oOOO0O0O.oOooo0o.C3486OooO
            if (r2 == 0) goto L_0x0167
            oOOO0O0O.oO0oO0.OooO0o r2 = r9.backQueue
            java.lang.Object r2 = r2.last()
            androidx.navigation.eyd3OXAZgV r2 = (androidx.navigation.eyd3OXAZgV) r2
            androidx.navigation.cWbN6pumKk r2 = r2.DxDJysLV5r()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.navigation.NavGraph"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r2, r3)
            oOOO0O0O.oOooo0o.OooO r2 = (oOOO0O0O.oOooo0o.C3486OooO) r2
            oOOO0O0O.OoooOo0.OooOOoo r2 = r2.OooOOOO()
            int r3 = r0.OooO0O0()
            r2.getClass()
            java.lang.Object r2 = oOOO0O0O.OoooOo0.C0791OooOo00.eyd3OXAZgV(r2, r3)
            if (r2 != 0) goto L_0x0167
            oOOO0O0O.oO0oO0.OooO0o r2 = r9.backQueue
            java.lang.Object r2 = r2.last()
            androidx.navigation.eyd3OXAZgV r2 = (androidx.navigation.eyd3OXAZgV) r2
            r9.OooOo(r2, false, new oOOO0O0O.oO0oO0.OooO0o())
            goto L_0x011f
        L_0x0167:
            oOOO0O0O.oO0oO0.OooO0o r0 = r9.backQueue
            java.lang.Object r0 = r0.BsUTWEAMAI()
            androidx.navigation.eyd3OXAZgV r0 = (androidx.navigation.eyd3OXAZgV) r0
            if (r0 != 0) goto L_0x0177
            java.lang.Object r0 = r1.BsUTWEAMAI()
            androidx.navigation.eyd3OXAZgV r0 = (androidx.navigation.eyd3OXAZgV) r0
        L_0x0177:
            if (r0 == 0) goto L_0x017e
            androidx.navigation.cWbN6pumKk r0 = r0.DxDJysLV5r()
            goto L_0x017f
        L_0x017e:
            r0 = r4
        L_0x017f:
            oOOO0O0O.oOooo0o.OooO r2 = r9._graph
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r2)
            if (r0 != 0) goto L_0x01cd
            int r0 = r13.size()
            java.util.ListIterator r13 = r13.listIterator(r0)
        L_0x018f:
            boolean r0 = r13.hasPrevious()
            if (r0 == 0) goto L_0x01ac
            java.lang.Object r0 = r13.previous()
            r2 = r0
            androidx.navigation.eyd3OXAZgV r2 = (androidx.navigation.eyd3OXAZgV) r2
            androidx.navigation.cWbN6pumKk r2 = r2.DxDJysLV5r()
            oOOO0O0O.oOooo0o.OooO r3 = r9._graph
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r3)
            if (r2 == 0) goto L_0x018f
            r4 = r0
        L_0x01ac:
            androidx.navigation.eyd3OXAZgV r4 = (androidx.navigation.eyd3OXAZgV) r4
            if (r4 != 0) goto L_0x01ca
            android.content.Context r13 = r9.context
            oOOO0O0O.oOooo0o.OooO r0 = r9._graph
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            oOOO0O0O.oOooo0o.OooO r2 = r9._graph
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
            android.os.Bundle r11 = r2.R7N8DF4OVS(r11)
            androidx.lifecycle.Lifecycle$State r2 = r9.OooOOOO()
            androidx.navigation.NavControllerViewModel r3 = r9.viewModel
            androidx.navigation.eyd3OXAZgV r4 = oOOO0O0O.oOooo0o.C3516SJowARcXwM.HISPj7KHQ7(r13, r0, r11, r2, r3)
        L_0x01ca:
            r1.addFirst(r4)
        L_0x01cd:
            java.util.Iterator r11 = r1.iterator()
        L_0x01d1:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L_0x021a
            java.lang.Object r13 = r11.next()
            androidx.navigation.eyd3OXAZgV r13 = (androidx.navigation.eyd3OXAZgV) r13
            oOOO0O0O.oOooo0o.OooOoO r0 = r9._navigatorProvider
            androidx.navigation.cWbN6pumKk r2 = r13.DxDJysLV5r()
            java.lang.String r2 = r2.OooO0OO()
            androidx.navigation.OooO00o r0 = r0.eyd3OXAZgV(r2)
            java.util.Map<androidx.navigation.OooO00o, androidx.navigation.DxDJysLV5r> r2 = r9.navigatorState
            java.lang.Object r0 = r2.get(r0)
            if (r0 == 0) goto L_0x01f9
            androidx.navigation.DxDJysLV5r r0 = (androidx.navigation.DxDJysLV5r) r0
            r0.OooO0o0(r13)
            goto L_0x01d1
        L_0x01f9:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "NavigatorBackStack for "
            r11.<init>(r12)
            java.lang.String r10 = r10.OooO0OO()
            r11.append(r10)
            java.lang.String r10 = " should already be created"
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
        L_0x021a:
            oOOO0O0O.oO0oO0.OooO0o r10 = r9.backQueue
            r10.addAll(r1)
            oOOO0O0O.oO0oO0.OooO0o r10 = r9.backQueue
            r10.addLast(r12)
            java.util.ArrayList r10 = oOOO0O0O.oO0oO0.OooOO0.o0000Oo0(r12, r1)
            java.util.Iterator r10 = r10.iterator()
        L_0x022c:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x024e
            java.lang.Object r11 = r10.next()
            androidx.navigation.eyd3OXAZgV r11 = (androidx.navigation.eyd3OXAZgV) r11
            androidx.navigation.cWbN6pumKk r12 = r11.DxDJysLV5r()
            oOOO0O0O.oOooo0o.OooO r12 = r12.OooO0Oo()
            if (r12 == 0) goto L_0x022c
            int r12 = r12.OooO0O0()
            androidx.navigation.eyd3OXAZgV r12 = r9.OooOO0(r12)
            r9.OooOOo(r11, r12)
            goto L_0x022c
        L_0x024e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.BsUTWEAMAI.OooO0o0(androidx.navigation.cWbN6pumKk, android.os.Bundle, androidx.navigation.eyd3OXAZgV, java.util.List):void");
    }

    public final boolean OooO0oO(ArrayList arrayList, cWbN6pumKk cwbn6pumkk, boolean z, boolean z2) {
        boolean z3 = z2;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        OooO0o oooO0o = new OooO0o();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
            this.popFromBackStackHandler = new NavController$executePopOperations$1(ref$BooleanRef2, ref$BooleanRef, this, z2, oooO0o);
            ((OooO00o) it2.next()).OooO00o((eyd3OXAZgV) this.backQueue.last(), z3);
            this.popFromBackStackHandler = null;
            if (!ref$BooleanRef2.element) {
                break;
            }
        }
        if (z3) {
            if (!z) {
                C8316OooO0oO oooO0oO = new C8316OooO0oO(new C8317OooO0oo(C8313OooO0Oo.DxDJysLV5r(NavController$executePopOperations$2.INSTANCE, cwbn6pumkk), new NavController$executePopOperations$3(this)));
                while (oooO0oO.hasNext()) {
                    Map<Integer, String> map = this.backStackMap;
                    Integer valueOf = Integer.valueOf(((cWbN6pumKk) oooO0oO.next()).OooO0O0());
                    NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) oooO0o.BsUTWEAMAI();
                    map.put(valueOf, navBackStackEntryState != null ? navBackStackEntryState.eyd3OXAZgV() : null);
                }
            }
            if (!oooO0o.isEmpty()) {
                NavBackStackEntryState navBackStackEntryState2 = (NavBackStackEntryState) oooO0o.first();
                C8316OooO0oO oooO0oO2 = new C8316OooO0oO(new C8317OooO0oo(C8313OooO0Oo.DxDJysLV5r(NavController$executePopOperations$5.INSTANCE, OooO0oo(navBackStackEntryState2.HISPj7KHQ7(), (cWbN6pumKk) null)), new NavController$executePopOperations$6(this)));
                while (oooO0oO2.hasNext()) {
                    this.backStackMap.put(Integer.valueOf(((cWbN6pumKk) oooO0oO2.next()).OooO0O0()), navBackStackEntryState2.eyd3OXAZgV());
                }
                if (this.backStackMap.values().contains(navBackStackEntryState2.eyd3OXAZgV())) {
                    this.backStackStates.put(navBackStackEntryState2.eyd3OXAZgV(), oooO0o);
                }
            }
        }
        Oooo0();
        return ref$BooleanRef.element;
    }

    public final cWbN6pumKk OooO0oo(int i, cWbN6pumKk cwbn6pumkk) {
        cWbN6pumKk cwbn6pumkk2;
        C3486OooO oooO = this._graph;
        if (oooO == null) {
            return null;
        }
        if (oooO.OooO0O0() == i) {
            if (cwbn6pumkk == null) {
                return this._graph;
            }
            if (C8255OooO0o0.OooO0o(this._graph, cwbn6pumkk) && cwbn6pumkk.OooO0Oo() == null) {
                return this._graph;
            }
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.backQueue.cWbN6pumKk();
        if (eyd3oxazgv == null || (cwbn6pumkk2 = eyd3oxazgv.DxDJysLV5r()) == null) {
            cwbn6pumkk2 = this._graph;
            C8255OooO0o0.OooOO0(cwbn6pumkk2);
        }
        return OooO(i, cwbn6pumkk2, cwbn6pumkk, false);
    }

    public final eyd3OXAZgV OooOO0(int i) {
        Object obj;
        OooO0o oooO0o = this.backQueue;
        ListIterator listIterator = oooO0o.listIterator(oooO0o.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (((eyd3OXAZgV) obj).DxDJysLV5r().OooO0O0() == i) {
                break;
            }
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        if (eyd3oxazgv != null) {
            return eyd3oxazgv;
        }
        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "No destination with ID ", " is on the NavController's back stack. The current destination is ");
        OooOO0.append(OooOOO0());
        throw new IllegalArgumentException(OooOO0.toString().toString());
    }

    public final eyd3OXAZgV OooOO0O(String str) {
        Object obj;
        C8255OooO0o0.OooOOO0(str, "route");
        OooO0o oooO0o = this.backQueue;
        ListIterator listIterator = oooO0o.listIterator(oooO0o.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
            if (eyd3oxazgv.DxDJysLV5r().OooO0o(eyd3oxazgv.eyd3OXAZgV(), str)) {
                break;
            }
        }
        eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) obj;
        if (eyd3oxazgv2 != null) {
            return eyd3oxazgv2;
        }
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("No destination with route ", str, " is on the NavController's back stack. The current destination is ");
        OooOOO0.append(OooOOO0());
        throw new IllegalArgumentException(OooOOO0.toString().toString());
    }

    public final Context OooOO0o() {
        return this.context;
    }

    public final C3486OooO OooOOO() {
        C3486OooO oooO = this._graph;
        if (oooO != null) {
            C8255OooO0o0.OooOO0O(oooO, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            return oooO;
        }
        throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
    }

    public final cWbN6pumKk OooOOO0() {
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.backQueue.cWbN6pumKk();
        if (eyd3oxazgv != null) {
            return eyd3oxazgv.DxDJysLV5r();
        }
        return null;
    }

    public final Lifecycle.State OooOOOO() {
        return this.lifecycleOwner == null ? Lifecycle.State.CREATED : this.hostLifecycleState;
    }

    public final C3496OooOO0O OooOOOo() {
        return (C3496OooOO0O) this.navInflater$delegate.getValue();
    }

    public final void OooOOo(eyd3OXAZgV eyd3oxazgv, eyd3OXAZgV eyd3oxazgv2) {
        this.childToParentEntries.put(eyd3oxazgv, eyd3oxazgv2);
        if (this.parentToChildCount.get(eyd3oxazgv2) == null) {
            this.parentToChildCount.put(eyd3oxazgv2, new AtomicInteger(0));
        }
        AtomicInteger atomicInteger = this.parentToChildCount.get(eyd3oxazgv2);
        C8255OooO0o0.OooOO0(atomicInteger);
        atomicInteger.incrementAndGet();
    }

    public final C3509OooOoO OooOOo0() {
        return this._navigatorProvider;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:54:0x01de, code lost:
        if (r9.equals(r3) == false) goto L_0x026a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x01f2, code lost:
        if (r13.OooO0O0() == r3.OooO0O0()) goto L_0x01f4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x02a8 A[LOOP:7: B:79:0x02a2->B:81:0x02a8, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOoo(androidx.navigation.cWbN6pumKk r13, android.os.Bundle r14, oOOO0O0O.oOooo0o.C3499OooOOO0 r15) {
        /*
            r12 = this;
            java.util.Map<androidx.navigation.OooO00o, androidx.navigation.DxDJysLV5r> r0 = r12.navigatorState
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x000c:
            boolean r1 = r0.hasNext()
            r2 = 1
            if (r1 == 0) goto L_0x001d
            java.lang.Object r1 = r0.next()
            androidx.navigation.DxDJysLV5r r1 = (androidx.navigation.DxDJysLV5r) r1
            r1.OooO0OO(r2)
            goto L_0x000c
        L_0x001d:
            kotlin.jvm.internal.Ref$BooleanRef r0 = new kotlin.jvm.internal.Ref$BooleanRef
            r0.<init>()
            r1 = 0
            r3 = -1
            r4 = 0
            if (r15 == 0) goto L_0x011b
            java.lang.String r5 = r15.R7N8DF4OVS()
            if (r5 == 0) goto L_0x0042
            java.lang.String r5 = r15.R7N8DF4OVS()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r5)
            boolean r6 = r15.OyIbF7L6XB()
            boolean r7 = r15.OooO0O0()
            boolean r5 = r12.OooOo0o(r5, r6, r7)
            goto L_0x011c
        L_0x0042:
            kotlin.reflect.KClass r5 = r15.cWbN6pumKk()
            if (r5 == 0) goto L_0x0065
            kotlin.reflect.KClass r5 = r15.cWbN6pumKk()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r5)
            kotlinx.serialization.KSerializer r5 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooOoO(r5)
            int r5 = androidx.navigation.serialization.eyd3OXAZgV.HISPj7KHQ7(r5)
            boolean r6 = r15.OyIbF7L6XB()
            boolean r7 = r15.OooO0O0()
            boolean r5 = r12.OooOo0O(r5, r6, r7)
            goto L_0x011c
        L_0x0065:
            java.lang.Object r5 = r15.SJowARcXwM()
            if (r5 == 0) goto L_0x0104
            java.lang.Object r5 = r15.SJowARcXwM()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r5)
            boolean r6 = r15.OyIbF7L6XB()
            boolean r7 = r15.OooO0O0()
            java.lang.Class r8 = r5.getClass()
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r8 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r8)
            kotlinx.serialization.KSerializer r8 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooOoO(r8)
            int r8 = androidx.navigation.serialization.eyd3OXAZgV.HISPj7KHQ7(r8)
            oOOO0O0O.oOooo0o.OooO r9 = r12.OooOOO()
            androidx.navigation.cWbN6pumKk r8 = OooO(r8, r9, r1, r2)
            if (r8 == 0) goto L_0x00d6
            java.util.Map r8 = r8.SJowARcXwM()
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            int r10 = r8.size()
            int r10 = oOOO0O0O.oO0oO0.C8190OooOoO0.Wja3o2vx62(r10)
            r9.<init>(r10)
            java.util.Set r8 = r8.entrySet()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L_0x00af:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L_0x00cd
            java.lang.Object r10 = r8.next()
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10
            java.lang.Object r11 = r10.getKey()
            java.lang.Object r10 = r10.getValue()
            oOOO0O0O.oOooo0o.R7N8DF4OVS r10 = (oOOO0O0O.oOooo0o.C3515R7N8DF4OVS) r10
            oOOO0O0O.oOooo0o.OooOo0O r10 = r10.HISPj7KHQ7()
            r9.put(r11, r10)
            goto L_0x00af
        L_0x00cd:
            java.lang.String r5 = androidx.navigation.serialization.eyd3OXAZgV.Wja3o2vx62(r5, r9)
            boolean r5 = r12.OooOo0o(r5, r6, r7)
            goto L_0x011c
        L_0x00d6:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Destination with route "
            r13.<init>(r14)
            java.lang.Class r14 = r5.getClass()
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r14 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r14)
            java.lang.String r14 = r14.getSimpleName()
            r13.append(r14)
            java.lang.String r14 = " cannot be found in navigation graph "
            r13.append(r14)
            oOOO0O0O.oOooo0o.OooO r14 = r12._graph
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r14.<init>(r13)
            throw r14
        L_0x0104:
            int r5 = r15.BsUTWEAMAI()
            if (r5 == r3) goto L_0x011b
            int r5 = r15.BsUTWEAMAI()
            boolean r6 = r15.OyIbF7L6XB()
            boolean r7 = r15.OooO0O0()
            boolean r5 = r12.OooOo0O(r5, r6, r7)
            goto L_0x011c
        L_0x011b:
            r5 = r4
        L_0x011c:
            android.os.Bundle r6 = r13.R7N8DF4OVS(r14)
            if (r15 == 0) goto L_0x0145
            boolean r7 = r15.OooO0OO()
            if (r7 != r2) goto L_0x0145
            java.util.Map<java.lang.Integer, java.lang.String> r7 = r12.backStackMap
            int r8 = r13.OooO0O0()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            boolean r7 = r7.containsKey(r8)
            if (r7 == 0) goto L_0x0145
            int r13 = r13.OooO0O0()
            boolean r13 = r12.OooOoo0(r13, r6, r15)
            r0.element = r13
            r2 = r4
            goto L_0x0293
        L_0x0145:
            if (r15 == 0) goto L_0x026a
            boolean r7 = r15.OooO00o()
            if (r7 != r2) goto L_0x026a
            oOOO0O0O.oO0oO0.OooO0o r7 = r12.backQueue
            java.lang.Object r7 = r7.cWbN6pumKk()
            androidx.navigation.eyd3OXAZgV r7 = (androidx.navigation.eyd3OXAZgV) r7
            oOOO0O0O.oO0oO0.OooO0o r8 = r12.backQueue
            int r9 = r8.size()
            java.util.ListIterator r8 = r8.listIterator(r9)
        L_0x015f:
            boolean r9 = r8.hasPrevious()
            if (r9 == 0) goto L_0x0176
            java.lang.Object r9 = r8.previous()
            androidx.navigation.eyd3OXAZgV r9 = (androidx.navigation.eyd3OXAZgV) r9
            androidx.navigation.cWbN6pumKk r9 = r9.DxDJysLV5r()
            if (r9 != r13) goto L_0x015f
            int r8 = r8.nextIndex()
            goto L_0x0177
        L_0x0176:
            r8 = r3
        L_0x0177:
            if (r8 != r3) goto L_0x017b
            goto L_0x026a
        L_0x017b:
            boolean r3 = r13 instanceof oOOO0O0O.oOooo0o.C3486OooO
            if (r3 == 0) goto L_0x01e2
            int r3 = oOOO0O0O.oOooo0o.C3486OooO.o0000OO
            r3 = r13
            oOOO0O0O.oOooo0o.OooO r3 = (oOOO0O0O.oOooo0o.C3486OooO) r3
            androidx.navigation.NavGraph$Companion$childHierarchy$1 r7 = androidx.navigation.NavGraph$Companion$childHierarchy$1.INSTANCE
            oOOO0O0O.oO0oOOoo.OooO00o r3 = oOOO0O0O.oO0oOOoo.C8313OooO0Oo.DxDJysLV5r(r7, r3)
            androidx.navigation.NavController$launchSingleTopInternal$childHierarchyId$1 r7 = androidx.navigation.NavController$launchSingleTopInternal$childHierarchyId$1.INSTANCE
            oOOO0O0O.oO0oOOoo.OooOO0 r3 = oOOO0O0O.oO0oOOoo.C8313OooO0Oo.cWbN6pumKk(r3, r7)
            java.util.List r3 = oOOO0O0O.oO0oOOoo.C8313OooO0Oo.OooO0O0(r3)
            oOOO0O0O.oO0oO0.OooO0o r7 = r12.backQueue
            int r7 = r7.size()
            int r7 = r7 - r8
            int r9 = r3.size()
            if (r7 == r9) goto L_0x01a3
            goto L_0x026a
        L_0x01a3:
            oOOO0O0O.oO0oO0.OooO0o r7 = r12.backQueue
            int r9 = r7.size()
            java.util.List r7 = r7.subList(r8, r9)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r9 = new java.util.ArrayList
            r10 = 10
            int r10 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r7, r10)
            r9.<init>(r10)
            java.util.Iterator r7 = r7.iterator()
        L_0x01be:
            boolean r10 = r7.hasNext()
            if (r10 == 0) goto L_0x01da
            java.lang.Object r10 = r7.next()
            androidx.navigation.eyd3OXAZgV r10 = (androidx.navigation.eyd3OXAZgV) r10
            androidx.navigation.cWbN6pumKk r10 = r10.DxDJysLV5r()
            int r10 = r10.OooO0O0()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r9.add(r10)
            goto L_0x01be
        L_0x01da:
            boolean r3 = r9.equals(r3)
            if (r3 != 0) goto L_0x01f4
            goto L_0x026a
        L_0x01e2:
            if (r7 == 0) goto L_0x026a
            androidx.navigation.cWbN6pumKk r3 = r7.DxDJysLV5r()
            if (r3 == 0) goto L_0x026a
            int r7 = r13.OooO0O0()
            int r3 = r3.OooO0O0()
            if (r7 != r3) goto L_0x026a
        L_0x01f4:
            oOOO0O0O.oO0oO0.OooO0o r3 = new oOOO0O0O.oO0oO0.OooO0o
            r3.<init>()
        L_0x01f9:
            oOOO0O0O.oO0oO0.OooO0o r7 = r12.backQueue
            int r7 = oOOO0O0O.oO0oO0.OooOO0O.o00Oo0(r7)
            if (r7 < r8) goto L_0x021d
            oOOO0O0O.oO0oO0.OooO0o r7 = r12.backQueue
            java.lang.Object r7 = oOOO0O0O.oO0oO0.C8182OooOOOo.o000OOo(r7)
            androidx.navigation.eyd3OXAZgV r7 = (androidx.navigation.eyd3OXAZgV) r7
            r12.Oooo00O(r7)
            androidx.navigation.eyd3OXAZgV r9 = new androidx.navigation.eyd3OXAZgV
            androidx.navigation.cWbN6pumKk r10 = r7.DxDJysLV5r()
            android.os.Bundle r10 = r10.R7N8DF4OVS(r14)
            r9.<init>(r7, r10)
            r3.addFirst(r9)
            goto L_0x01f9
        L_0x021d:
            java.util.Iterator r14 = r3.iterator()
        L_0x0221:
            boolean r7 = r14.hasNext()
            if (r7 == 0) goto L_0x0248
            java.lang.Object r7 = r14.next()
            androidx.navigation.eyd3OXAZgV r7 = (androidx.navigation.eyd3OXAZgV) r7
            androidx.navigation.cWbN6pumKk r8 = r7.DxDJysLV5r()
            oOOO0O0O.oOooo0o.OooO r8 = r8.OooO0Oo()
            if (r8 == 0) goto L_0x0242
            int r8 = r8.OooO0O0()
            androidx.navigation.eyd3OXAZgV r8 = r12.OooOO0(r8)
            r12.OooOOo(r7, r8)
        L_0x0242:
            oOOO0O0O.oO0oO0.OooO0o r8 = r12.backQueue
            r8.addLast(r7)
            goto L_0x0221
        L_0x0248:
            java.util.Iterator r14 = r3.iterator()
        L_0x024c:
            boolean r3 = r14.hasNext()
            if (r3 == 0) goto L_0x026b
            java.lang.Object r3 = r14.next()
            androidx.navigation.eyd3OXAZgV r3 = (androidx.navigation.eyd3OXAZgV) r3
            oOOO0O0O.oOooo0o.OooOoO r7 = r12._navigatorProvider
            androidx.navigation.cWbN6pumKk r8 = r3.DxDJysLV5r()
            java.lang.String r8 = r8.OooO0OO()
            androidx.navigation.OooO00o r7 = r7.eyd3OXAZgV(r8)
            r7.cWbN6pumKk(r3)
            goto L_0x024c
        L_0x026a:
            r2 = r4
        L_0x026b:
            if (r2 != 0) goto L_0x0293
            android.content.Context r14 = r12.context
            androidx.lifecycle.Lifecycle$State r3 = r12.OooOOOO()
            androidx.navigation.NavControllerViewModel r7 = r12.viewModel
            androidx.navigation.eyd3OXAZgV r14 = oOOO0O0O.oOooo0o.C3516SJowARcXwM.HISPj7KHQ7(r14, r13, r6, r3, r7)
            oOOO0O0O.oOooo0o.OooOoO r3 = r12._navigatorProvider
            java.lang.String r7 = r13.OooO0OO()
            androidx.navigation.OooO00o r3 = r3.eyd3OXAZgV(r7)
            java.util.List r14 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0o0(r14)
            androidx.navigation.NavController$navigate$5 r7 = new androidx.navigation.NavController$navigate$5
            r7.<init>(r0, r12, r13, r6)
            r12.addToBackStackHandler = r7
            r3.BsUTWEAMAI(r14, r15)
            r12.addToBackStackHandler = r1
        L_0x0293:
            r12.Oooo0()
            java.util.Map<androidx.navigation.OooO00o, androidx.navigation.DxDJysLV5r> r13 = r12.navigatorState
            java.util.Collection r13 = r13.values()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
        L_0x02a2:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x02b2
            java.lang.Object r14 = r13.next()
            androidx.navigation.DxDJysLV5r r14 = (androidx.navigation.DxDJysLV5r) r14
            r14.OooO0OO(r4)
            goto L_0x02a2
        L_0x02b2:
            if (r5 != 0) goto L_0x02bf
            boolean r13 = r0.element
            if (r13 != 0) goto L_0x02bf
            if (r2 == 0) goto L_0x02bb
            goto L_0x02bf
        L_0x02bb:
            r12.Oooo00o()
            goto L_0x02c2
        L_0x02bf:
            r12.OooO0o()
        L_0x02c2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.BsUTWEAMAI.OooOOoo(androidx.navigation.cWbN6pumKk, android.os.Bundle, oOOO0O0O.oOooo0o.OooOOO0):void");
    }

    public final void OooOo(eyd3OXAZgV eyd3oxazgv, boolean z, OooO0o oooO0o) {
        NavControllerViewModel navControllerViewModel;
        C8501OooooOo Wja3o2vx62;
        Set set;
        eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) this.backQueue.last();
        if (C8255OooO0o0.OooO0o(eyd3oxazgv2, eyd3oxazgv)) {
            C8182OooOOOo.o000OOo(this.backQueue);
            DxDJysLV5r dxDJysLV5r = this.navigatorState.get(this._navigatorProvider.eyd3OXAZgV(eyd3oxazgv2.DxDJysLV5r().OooO0OO()));
            boolean z2 = true;
            if ((dxDJysLV5r == null || (Wja3o2vx62 = dxDJysLV5r.Wja3o2vx62()) == null || (set = (Set) Wja3o2vx62.getValue()) == null || !set.contains(eyd3oxazgv2)) && !this.parentToChildCount.containsKey(eyd3oxazgv2)) {
                z2 = false;
            }
            Lifecycle.State currentState = eyd3oxazgv2.getLifecycle().getCurrentState();
            Lifecycle.State state = Lifecycle.State.CREATED;
            if (currentState.isAtLeast(state)) {
                if (z) {
                    eyd3oxazgv2.OooO00o(state);
                    oooO0o.addFirst(new NavBackStackEntryState(eyd3oxazgv2));
                }
                if (!z2) {
                    eyd3oxazgv2.OooO00o(Lifecycle.State.DESTROYED);
                    Oooo00O(eyd3oxazgv2);
                } else {
                    eyd3oxazgv2.OooO00o(state);
                }
            }
            if (!z && !z2 && (navControllerViewModel = this.viewModel) != null) {
                navControllerViewModel.DxDJysLV5r(eyd3oxazgv2.BsUTWEAMAI());
                return;
            }
            return;
        }
        throw new IllegalStateException(("Attempted to pop " + eyd3oxazgv.DxDJysLV5r() + ", which is not the top of the back stack (" + eyd3oxazgv2.DxDJysLV5r() + ')').toString());
    }

    public final void OooOo0(eyd3OXAZgV eyd3oxazgv, Function0 function0) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "popUpTo");
        int indexOf = this.backQueue.indexOf(eyd3oxazgv);
        if (indexOf < 0) {
            Log.i(TAG, "Ignoring pop of " + eyd3oxazgv + " as it was not found on the current back stack");
            return;
        }
        int i = indexOf + 1;
        if (i != this.backQueue.size()) {
            OooOo0O(((eyd3OXAZgV) this.backQueue.get(i)).DxDJysLV5r().OooO0O0(), true, false);
        }
        OooOo(eyd3oxazgv, false, new OooO0o());
        function0.invoke();
        Oooo0();
        OooO0o();
    }

    public final void OooOo00() {
        if (!this.backQueue.isEmpty()) {
            cWbN6pumKk OooOOO0 = OooOOO0();
            C8255OooO0o0.OooOO0(OooOOO0);
            if (OooOo0O(OooOOO0.OooO0O0(), true, false)) {
                OooO0o();
            }
        }
    }

    public final boolean OooOo0O(int i, boolean z, boolean z2) {
        cWbN6pumKk cwbn6pumkk;
        if (this.backQueue.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = OooOO0.o0000OoO(this.backQueue).iterator();
        while (true) {
            if (!it2.hasNext()) {
                cwbn6pumkk = null;
                break;
            }
            cwbn6pumkk = ((eyd3OXAZgV) it2.next()).DxDJysLV5r();
            OooO00o eyd3OXAZgV = this._navigatorProvider.eyd3OXAZgV(cwbn6pumkk.OooO0OO());
            if (z || cwbn6pumkk.OooO0O0() != i) {
                arrayList.add(eyd3OXAZgV);
            }
            if (cwbn6pumkk.OooO0O0() == i) {
                break;
            }
        }
        if (cwbn6pumkk != null) {
            return OooO0oO(arrayList, cwbn6pumkk, z, z2);
        }
        int i2 = cWbN6pumKk.o0000OO0;
        String OooOoo0 = C3595DxDJysLV5r.OooOoo0(i, this.context);
        Log.i(TAG, "Ignoring popBackStack to destination " + OooOoo0 + " as it was not found on the current back stack");
        return false;
    }

    public final boolean OooOo0o(String str, boolean z, boolean z2) {
        cWbN6pumKk cwbn6pumkk;
        Object obj;
        if (this.backQueue.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        OooO0o oooO0o = this.backQueue;
        ListIterator listIterator = oooO0o.listIterator(oooO0o.size());
        while (true) {
            cwbn6pumkk = null;
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
            boolean OooO0o = eyd3oxazgv.DxDJysLV5r().OooO0o(eyd3oxazgv.eyd3OXAZgV(), str);
            if (z || !OooO0o) {
                arrayList.add(this._navigatorProvider.eyd3OXAZgV(eyd3oxazgv.DxDJysLV5r().OooO0OO()));
                continue;
            }
            if (OooO0o) {
                break;
            }
        }
        eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) obj;
        if (eyd3oxazgv2 != null) {
            cwbn6pumkk = eyd3oxazgv2.DxDJysLV5r();
        }
        if (cwbn6pumkk != null) {
            return OooO0oO(arrayList, cwbn6pumkk, z, z2);
        }
        Log.i(TAG, "Ignoring popBackStack to route " + str + " as it was not found on the current back stack");
        return false;
    }

    public final ArrayList OooOoO() {
        ArrayList arrayList = new ArrayList();
        for (DxDJysLV5r Wja3o2vx62 : this.navigatorState.values()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object next : (Iterable) Wja3o2vx62.Wja3o2vx62().getValue()) {
                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) next;
                if (!arrayList.contains(eyd3oxazgv) && !eyd3oxazgv.R7N8DF4OVS().isAtLeast(Lifecycle.State.STARTED)) {
                    arrayList2.add(next);
                }
            }
            C8182OooOOOo.o0OOO0o(arrayList2, arrayList);
        }
        OooO0o oooO0o = this.backQueue;
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = oooO0o.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) next2;
            if (!arrayList.contains(eyd3oxazgv2) && eyd3oxazgv2.R7N8DF4OVS().isAtLeast(Lifecycle.State.STARTED)) {
                arrayList3.add(next2);
            }
        }
        C8182OooOOOo.o0OOO0o(arrayList3, arrayList);
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            if (!(((eyd3OXAZgV) next3).DxDJysLV5r() instanceof C3486OooO)) {
                arrayList4.add(next3);
            }
        }
        return arrayList4;
    }

    public final void OooOoOO(Bundle bundle) {
        bundle.setClassLoader(this.context.getClassLoader());
        this.navigatorStateToRestore = bundle.getBundle(KEY_NAVIGATOR_STATE);
        this.backStackToRestore = bundle.getParcelableArray(KEY_BACK_STACK);
        this.backStackStates.clear();
        int[] intArray = bundle.getIntArray(KEY_BACK_STACK_DEST_IDS);
        ArrayList<String> stringArrayList = bundle.getStringArrayList(KEY_BACK_STACK_IDS);
        if (!(intArray == null || stringArrayList == null)) {
            int length = intArray.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                this.backStackMap.put(Integer.valueOf(intArray[i]), stringArrayList.get(i2));
                i++;
                i2++;
            }
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList(KEY_BACK_STACK_STATES_IDS);
        if (stringArrayList2 != null) {
            for (String str : stringArrayList2) {
                Parcelable[] parcelableArray = bundle.getParcelableArray(KEY_BACK_STACK_STATES_PREFIX + str);
                if (parcelableArray != null) {
                    Map<String, OooO0o> map = this.backStackStates;
                    C8255OooO0o0.OooOO0o(str, "id");
                    OooO0o oooO0o = new OooO0o(parcelableArray.length);
                    C8247DxDJysLV5r Oooo00o = C3595DxDJysLV5r.Oooo00o(parcelableArray);
                    while (Oooo00o.hasNext()) {
                        Parcelable parcelable = (Parcelable) Oooo00o.next();
                        C8255OooO0o0.OooOO0O(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                        oooO0o.addLast((NavBackStackEntryState) parcelable);
                    }
                    map.put(str, oooO0o);
                }
            }
        }
        this.deepLinkHandled = bundle.getBoolean("android-support-nav:controller:deepLinkHandled");
    }

    public final Bundle OooOoo() {
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : this._navigatorProvider.DxDJysLV5r().entrySet()) {
            String str = (String) entry.getKey();
            Bundle OyIbF7L6XB = ((OooO00o) entry.getValue()).OyIbF7L6XB();
            if (OyIbF7L6XB != null) {
                arrayList.add(str);
                bundle2.putBundle(str, OyIbF7L6XB);
            }
        }
        if (!arrayList.isEmpty()) {
            bundle = new Bundle();
            bundle2.putStringArrayList(KEY_NAVIGATOR_STATE_NAMES, arrayList);
            bundle.putBundle(KEY_NAVIGATOR_STATE, bundle2);
        } else {
            bundle = null;
        }
        if (!this.backQueue.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[this.backQueue.size()];
            Iterator it2 = this.backQueue.iterator();
            int i = 0;
            while (it2.hasNext()) {
                parcelableArr[i] = new NavBackStackEntryState((eyd3OXAZgV) it2.next());
                i++;
            }
            bundle.putParcelableArray(KEY_BACK_STACK, parcelableArr);
        }
        if (!this.backStackMap.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[this.backStackMap.size()];
            ArrayList arrayList2 = new ArrayList();
            int i2 = 0;
            for (Map.Entry next : this.backStackMap.entrySet()) {
                iArr[i2] = ((Number) next.getKey()).intValue();
                arrayList2.add((String) next.getValue());
                i2++;
            }
            bundle.putIntArray(KEY_BACK_STACK_DEST_IDS, iArr);
            bundle.putStringArrayList(KEY_BACK_STACK_IDS, arrayList2);
        }
        if (!this.backStackStates.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry next2 : this.backStackStates.entrySet()) {
                String str2 = (String) next2.getKey();
                OooO0o oooO0o = (OooO0o) next2.getValue();
                arrayList3.add(str2);
                Parcelable[] parcelableArr2 = new Parcelable[oooO0o.size()];
                int i3 = 0;
                for (Object next3 : oooO0o) {
                    int i4 = i3 + 1;
                    if (i3 >= 0) {
                        parcelableArr2[i3] = (NavBackStackEntryState) next3;
                        i3 = i4;
                    } else {
                        OooOO0O.o00oO0O();
                        throw null;
                    }
                }
                bundle.putParcelableArray(C0810OooO0o.OooO0o(KEY_BACK_STACK_STATES_PREFIX, str2), parcelableArr2);
            }
            bundle.putStringArrayList(KEY_BACK_STACK_STATES_IDS, arrayList3);
        }
        if (this.deepLinkHandled) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android-support-nav:controller:deepLinkHandled", this.deepLinkHandled);
        }
        return bundle;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00f6, code lost:
        r4 = (r4 = (androidx.navigation.eyd3OXAZgV) oOOO0O0O.oO0oO0.OooOO0.o000OO(r3)).DxDJysLV5r();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOoo0(int r13, android.os.Bundle r14, oOOO0O0O.oOooo0o.C3499OooOOO0 r15) {
        /*
            r12 = this;
            java.util.Map<java.lang.Integer, java.lang.String> r0 = r12.backStackMap
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L_0x000e
            r13 = 0
            return r13
        L_0x000e:
            java.util.Map<java.lang.Integer, java.lang.String> r0 = r12.backStackMap
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r13 = r0.get(r13)
            java.lang.String r13 = (java.lang.String) r13
            java.util.Map<java.lang.Integer, java.lang.String> r0 = r12.backStackMap
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            androidx.navigation.NavController$restoreStateInternal$1 r1 = new androidx.navigation.NavController$restoreStateInternal$1
            r1.<init>(r13)
            java.lang.String r2 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r2)
            r2 = 1
            oOOO0O0O.oO0oO0.C8182OooOOOo.o0OO00O(r0, r1, r2)
            java.util.Map<java.lang.String, oOOO0O0O.oO0oO0.OooO0o> r0 = r12.backStackStates
            java.util.Map r0 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooO0O0(r0)
            java.lang.Object r13 = r0.remove(r13)
            oOOO0O0O.oO0oO0.OooO0o r13 = (oOOO0O0O.oO0oO0.OooO0o) r13
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            oOOO0O0O.oO0oO0.OooO0o r1 = r12.backQueue
            java.lang.Object r1 = r1.cWbN6pumKk()
            androidx.navigation.eyd3OXAZgV r1 = (androidx.navigation.eyd3OXAZgV) r1
            if (r1 == 0) goto L_0x0051
            androidx.navigation.cWbN6pumKk r1 = r1.DxDJysLV5r()
            if (r1 != 0) goto L_0x0055
        L_0x0051:
            oOOO0O0O.oOooo0o.OooO r1 = r12.OooOOO()
        L_0x0055:
            r9 = 0
            if (r13 == 0) goto L_0x00af
            java.util.Iterator r13 = r13.iterator()
        L_0x005c:
            boolean r3 = r13.hasNext()
            if (r3 == 0) goto L_0x00af
            java.lang.Object r3 = r13.next()
            androidx.navigation.NavBackStackEntryState r3 = (androidx.navigation.NavBackStackEntryState) r3
            int r4 = r3.HISPj7KHQ7()
            androidx.navigation.cWbN6pumKk r4 = OooO(r4, r1, r9, r2)
            if (r4 == 0) goto L_0x0083
            android.content.Context r1 = r12.context
            androidx.lifecycle.Lifecycle$State r5 = r12.OooOOOO()
            androidx.navigation.NavControllerViewModel r6 = r12.viewModel
            androidx.navigation.eyd3OXAZgV r1 = r3.BsUTWEAMAI(r1, r4, r5, r6)
            r0.add(r1)
            r1 = r4
            goto L_0x005c
        L_0x0083:
            int r13 = androidx.navigation.cWbN6pumKk.o0000OO0
            android.content.Context r13 = r12.context
            int r14 = r3.HISPj7KHQ7()
            java.lang.String r13 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOoo0(r14, r13)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "Restore State failed: destination "
            r14.<init>(r15)
            r14.append(r13)
            java.lang.String r13 = " cannot be found from the current destination "
            r14.append(r13)
            r14.append(r1)
            java.lang.String r13 = r14.toString()
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r13 = r13.toString()
            r14.<init>(r13)
            throw r14
        L_0x00af:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r0.iterator()
        L_0x00bd:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00d6
            java.lang.Object r3 = r2.next()
            r4 = r3
            androidx.navigation.eyd3OXAZgV r4 = (androidx.navigation.eyd3OXAZgV) r4
            androidx.navigation.cWbN6pumKk r4 = r4.DxDJysLV5r()
            boolean r4 = r4 instanceof oOOO0O0O.oOooo0o.C3486OooO
            if (r4 != 0) goto L_0x00bd
            r1.add(r3)
            goto L_0x00bd
        L_0x00d6:
            java.util.Iterator r1 = r1.iterator()
        L_0x00da:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0122
            java.lang.Object r2 = r1.next()
            androidx.navigation.eyd3OXAZgV r2 = (androidx.navigation.eyd3OXAZgV) r2
            java.lang.Object r3 = oOOO0O0O.oO0oO0.OooOO0.o0000O(r13)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L_0x0101
            java.lang.Object r4 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r3)
            androidx.navigation.eyd3OXAZgV r4 = (androidx.navigation.eyd3OXAZgV) r4
            if (r4 == 0) goto L_0x0101
            androidx.navigation.cWbN6pumKk r4 = r4.DxDJysLV5r()
            if (r4 == 0) goto L_0x0101
            java.lang.String r4 = r4.OooO0OO()
            goto L_0x0102
        L_0x0101:
            r4 = r9
        L_0x0102:
            androidx.navigation.cWbN6pumKk r5 = r2.DxDJysLV5r()
            java.lang.String r5 = r5.OooO0OO()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x0116
            java.util.Collection r3 = (java.util.Collection) r3
            r3.add(r2)
            goto L_0x00da
        L_0x0116:
            androidx.navigation.eyd3OXAZgV[] r2 = new androidx.navigation.eyd3OXAZgV[]{r2}
            java.util.ArrayList r2 = oOOO0O0O.oO0oO0.OooOO0O.o00o0O(r2)
            r13.add(r2)
            goto L_0x00da
        L_0x0122:
            kotlin.jvm.internal.Ref$BooleanRef r1 = new kotlin.jvm.internal.Ref$BooleanRef
            r1.<init>()
            java.util.Iterator r13 = r13.iterator()
        L_0x012b:
            boolean r2 = r13.hasNext()
            if (r2 == 0) goto L_0x0162
            java.lang.Object r2 = r13.next()
            java.util.List r2 = (java.util.List) r2
            oOOO0O0O.oOooo0o.OooOoO r3 = r12._navigatorProvider
            java.lang.Object r4 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r2)
            androidx.navigation.eyd3OXAZgV r4 = (androidx.navigation.eyd3OXAZgV) r4
            androidx.navigation.cWbN6pumKk r4 = r4.DxDJysLV5r()
            java.lang.String r4 = r4.OooO0OO()
            androidx.navigation.OooO00o r10 = r3.eyd3OXAZgV(r4)
            kotlin.jvm.internal.Ref$IntRef r6 = new kotlin.jvm.internal.Ref$IntRef
            r6.<init>()
            androidx.navigation.NavController$executeRestoreState$3 r11 = new androidx.navigation.NavController$executeRestoreState$3
            r3 = r11
            r4 = r1
            r5 = r0
            r7 = r12
            r8 = r14
            r3.<init>(r4, r5, r6, r7, r8)
            r12.addToBackStackHandler = r11
            r10.BsUTWEAMAI(r2, r15)
            r12.addToBackStackHandler = r9
            goto L_0x012b
        L_0x0162:
            boolean r13 = r1.element
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.BsUTWEAMAI.OooOoo0(int, android.os.Bundle, oOOO0O0O.oOooo0o.OooOOO0):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x022d  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0230  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0242  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0266  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x02b7  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x02d2  */
    /* JADX WARNING: Removed duplicated region for block: B:229:0x02b4 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01f3  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01fa  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0202  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0209  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x020c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOooO(oOOO0O0O.oOooo0o.C3486OooO r14, android.os.Bundle r15) {
        /*
            r13 = this;
            r0 = 1
            oOOO0O0O.oO0oO0.OooO0o r1 = r13.backQueue
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x001e
            androidx.lifecycle.Lifecycle$State r1 = r13.OooOOOO()
            androidx.lifecycle.Lifecycle$State r2 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r1 == r2) goto L_0x0012
            goto L_0x001e
        L_0x0012:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController."
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        L_0x001e:
            oOOO0O0O.oOooo0o.OooO r1 = r13._graph
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r14)
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L_0x040b
            oOOO0O0O.oOooo0o.OooO r1 = r13._graph
            if (r1 == 0) goto L_0x00a2
            java.util.ArrayList r4 = new java.util.ArrayList
            java.util.Map<java.lang.Integer, java.lang.String> r5 = r13.backStackMap
            java.util.Set r5 = r5.keySet()
            java.util.Collection r5 = (java.util.Collection) r5
            r4.<init>(r5)
            java.util.Iterator r4 = r4.iterator()
        L_0x003d:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x009b
            java.lang.Object r5 = r4.next()
            java.lang.Integer r5 = (java.lang.Integer) r5
            java.lang.String r6 = "id"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            int r5 = r5.intValue()
            java.util.Map<androidx.navigation.OooO00o, androidx.navigation.DxDJysLV5r> r6 = r13.navigatorState
            java.util.Collection r6 = r6.values()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x005e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x006e
            java.lang.Object r7 = r6.next()
            androidx.navigation.DxDJysLV5r r7 = (androidx.navigation.DxDJysLV5r) r7
            r7.OooO0OO(r0)
            goto L_0x005e
        L_0x006e:
            androidx.navigation.NavController$clearBackStackInternal$restored$1 r6 = androidx.navigation.NavController$clearBackStackInternal$restored$1.INSTANCE
            oOOO0O0O.oOooo0o.OooOOO0 r6 = oOOO0O0O.o0OoooOo.C5505OooOOO0.o0OO00O(r6)
            boolean r6 = r13.OooOoo0(r5, r3, r6)
            java.util.Map<androidx.navigation.OooO00o, androidx.navigation.DxDJysLV5r> r7 = r13.navigatorState
            java.util.Collection r7 = r7.values()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L_0x0084:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x0094
            java.lang.Object r8 = r7.next()
            androidx.navigation.DxDJysLV5r r8 = (androidx.navigation.DxDJysLV5r) r8
            r8.OooO0OO(r2)
            goto L_0x0084
        L_0x0094:
            if (r6 == 0) goto L_0x003d
            boolean r5 = r13.OooOo0O(r5, r0, r2)
            goto L_0x003d
        L_0x009b:
            int r1 = r1.OooO0O0()
            r13.OooOo0O(r1, r0, r2)
        L_0x00a2:
            r13._graph = r14
            android.os.Bundle r14 = r13.navigatorStateToRestore
            if (r14 == 0) goto L_0x00d5
            java.lang.String r1 = "android-support-nav:controller:navigatorState:names"
            java.util.ArrayList r1 = r14.getStringArrayList(r1)
            if (r1 == 0) goto L_0x00d5
            java.util.Iterator r1 = r1.iterator()
        L_0x00b4:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x00d5
            java.lang.Object r4 = r1.next()
            java.lang.String r4 = (java.lang.String) r4
            oOOO0O0O.oOooo0o.OooOoO r5 = r13._navigatorProvider
            java.lang.String r6 = "name"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r6)
            androidx.navigation.OooO00o r5 = r5.eyd3OXAZgV(r4)
            android.os.Bundle r4 = r14.getBundle(r4)
            if (r4 == 0) goto L_0x00b4
            r5.SJowARcXwM(r4)
            goto L_0x00b4
        L_0x00d5:
            android.os.Parcelable[] r14 = r13.backStackToRestore
            java.lang.String r1 = " cannot be found from the current destination "
            if (r14 == 0) goto L_0x0161
            int r4 = r14.length
            r5 = r2
        L_0x00dd:
            if (r5 >= r4) goto L_0x015c
            r6 = r14[r5]
            java.lang.String r7 = "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r6, r7)
            androidx.navigation.NavBackStackEntryState r6 = (androidx.navigation.NavBackStackEntryState) r6
            int r7 = r6.HISPj7KHQ7()
            androidx.navigation.cWbN6pumKk r7 = r13.OooO0oo(r7, r3)
            if (r7 == 0) goto L_0x0139
            android.content.Context r8 = r13.context
            androidx.lifecycle.Lifecycle$State r9 = r13.OooOOOO()
            androidx.navigation.NavControllerViewModel r10 = r13.viewModel
            androidx.navigation.eyd3OXAZgV r6 = r6.BsUTWEAMAI(r8, r7, r9, r10)
            oOOO0O0O.oOooo0o.OooOoO r8 = r13._navigatorProvider
            java.lang.String r7 = r7.OooO0OO()
            androidx.navigation.OooO00o r7 = r8.eyd3OXAZgV(r7)
            java.util.Map<androidx.navigation.OooO00o, androidx.navigation.DxDJysLV5r> r8 = r13.navigatorState
            java.lang.Object r9 = r8.get(r7)
            if (r9 != 0) goto L_0x0118
            androidx.navigation.DxDJysLV5r r9 = new androidx.navigation.DxDJysLV5r
            r9.<init>(r13, r7)
            r8.put(r7, r9)
        L_0x0118:
            androidx.navigation.DxDJysLV5r r9 = (androidx.navigation.DxDJysLV5r) r9
            oOOO0O0O.oO0oO0.OooO0o r7 = r13.backQueue
            r7.addLast(r6)
            r9.OooO0o0(r6)
            androidx.navigation.cWbN6pumKk r7 = r6.DxDJysLV5r()
            oOOO0O0O.oOooo0o.OooO r7 = r7.OooO0Oo()
            if (r7 == 0) goto L_0x0137
            int r7 = r7.OooO0O0()
            androidx.navigation.eyd3OXAZgV r7 = r13.OooOO0(r7)
            r13.OooOOo(r6, r7)
        L_0x0137:
            int r5 = r5 + r0
            goto L_0x00dd
        L_0x0139:
            int r14 = androidx.navigation.cWbN6pumKk.o0000OO0
            android.content.Context r14 = r13.context
            int r15 = r6.HISPj7KHQ7()
            java.lang.String r14 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOoo0(r15, r14)
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "Restoring the Navigation back stack failed: destination "
            java.lang.StringBuilder r14 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r0, r14, r1)
            androidx.navigation.cWbN6pumKk r0 = r13.OooOOO0()
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r15.<init>(r14)
            throw r15
        L_0x015c:
            r13.Oooo0()
            r13.backStackToRestore = r3
        L_0x0161:
            oOOO0O0O.oOooo0o.OooOoO r14 = r13._navigatorProvider
            java.util.Map r14 = r14.DxDJysLV5r()
            java.util.Collection r14 = r14.values()
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r14 = r14.iterator()
        L_0x0176:
            boolean r5 = r14.hasNext()
            if (r5 == 0) goto L_0x018d
            java.lang.Object r5 = r14.next()
            r6 = r5
            androidx.navigation.OooO00o r6 = (androidx.navigation.OooO00o) r6
            boolean r6 = r6.eyd3OXAZgV()
            if (r6 != 0) goto L_0x0176
            r4.add(r5)
            goto L_0x0176
        L_0x018d:
            java.util.Iterator r14 = r4.iterator()
        L_0x0191:
            boolean r4 = r14.hasNext()
            if (r4 == 0) goto L_0x01b3
            java.lang.Object r4 = r14.next()
            androidx.navigation.OooO00o r4 = (androidx.navigation.OooO00o) r4
            java.util.Map<androidx.navigation.OooO00o, androidx.navigation.DxDJysLV5r> r5 = r13.navigatorState
            java.lang.Object r6 = r5.get(r4)
            if (r6 != 0) goto L_0x01ad
            androidx.navigation.DxDJysLV5r r6 = new androidx.navigation.DxDJysLV5r
            r6.<init>(r13, r4)
            r5.put(r4, r6)
        L_0x01ad:
            androidx.navigation.DxDJysLV5r r6 = (androidx.navigation.DxDJysLV5r) r6
            r4.R7N8DF4OVS(r6)
            goto L_0x0191
        L_0x01b3:
            oOOO0O0O.oOooo0o.OooO r14 = r13._graph
            if (r14 == 0) goto L_0x0406
            oOOO0O0O.oO0oO0.OooO0o r14 = r13.backQueue
            boolean r14 = r14.isEmpty()
            if (r14 == 0) goto L_0x0406
            boolean r14 = r13.deepLinkHandled
            if (r14 != 0) goto L_0x03fc
            android.app.Activity r14 = r13.activity
            if (r14 == 0) goto L_0x03fc
            android.content.Intent r14 = r14.getIntent()
            if (r14 != 0) goto L_0x01cf
            goto L_0x03fc
        L_0x01cf:
            android.os.Bundle r4 = r14.getExtras()
            java.lang.String r5 = "NavController"
            if (r4 == 0) goto L_0x01f0
            java.lang.String r6 = "android-support-nav:controller:deepLinkIds"
            int[] r6 = r4.getIntArray(r6)     // Catch:{ Exception -> 0x01de }
            goto L_0x01f1
        L_0x01de:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "handleDeepLink() could not extract deepLink from "
            r7.<init>(r8)
            r7.append(r14)
            java.lang.String r7 = r7.toString()
            android.util.Log.e(r5, r7, r6)
        L_0x01f0:
            r6 = r3
        L_0x01f1:
            if (r4 == 0) goto L_0x01fa
            java.lang.String r7 = "android-support-nav:controller:deepLinkArgs"
            java.util.ArrayList r7 = r4.getParcelableArrayList(r7)
            goto L_0x01fb
        L_0x01fa:
            r7 = r3
        L_0x01fb:
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            if (r4 == 0) goto L_0x0209
            java.lang.String r9 = "android-support-nav:controller:deepLinkExtras"
            android.os.Bundle r4 = r4.getBundle(r9)
            goto L_0x020a
        L_0x0209:
            r4 = r3
        L_0x020a:
            if (r4 == 0) goto L_0x020f
            r8.putAll(r4)
        L_0x020f:
            if (r6 == 0) goto L_0x0214
            int r4 = r6.length
            if (r4 != 0) goto L_0x0259
        L_0x0214:
            oOOO0O0O.oO0oO0.OooO0o r4 = r13.backQueue
            java.lang.Object r4 = r4.cWbN6pumKk()
            androidx.navigation.eyd3OXAZgV r4 = (androidx.navigation.eyd3OXAZgV) r4
            if (r4 == 0) goto L_0x0224
            androidx.navigation.cWbN6pumKk r4 = r4.DxDJysLV5r()
            if (r4 != 0) goto L_0x0229
        L_0x0224:
            oOOO0O0O.oOooo0o.OooO r4 = r13._graph
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
        L_0x0229:
            boolean r9 = r4 instanceof oOOO0O0O.oOooo0o.C3486OooO
            if (r9 == 0) goto L_0x0230
            oOOO0O0O.oOooo0o.OooO r4 = (oOOO0O0O.oOooo0o.C3486OooO) r4
            goto L_0x0237
        L_0x0230:
            oOOO0O0O.oOooo0o.OooO r4 = r4.OooO0Oo()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
        L_0x0237:
            oOOO0O0O.oOooo0o.OooO0o r9 = new oOOO0O0O.oOooo0o.OooO0o
            r9.<init>(r14)
            oOOO0O0O.oOooo0o.OooO0oO r4 = r4.OooOo00(r9, r0, r4)
            if (r4 == 0) goto L_0x0259
            androidx.navigation.cWbN6pumKk r6 = r4.Wja3o2vx62()
            int[] r7 = androidx.navigation.cWbN6pumKk.cWbN6pumKk(r6)
            android.os.Bundle r4 = r4.eyd3OXAZgV()
            android.os.Bundle r4 = r6.R7N8DF4OVS(r4)
            if (r4 == 0) goto L_0x0257
            r8.putAll(r4)
        L_0x0257:
            r6 = r7
            r7 = r3
        L_0x0259:
            if (r6 == 0) goto L_0x03fc
            int r4 = r6.length
            if (r4 != 0) goto L_0x0260
            goto L_0x03fc
        L_0x0260:
            oOOO0O0O.oOooo0o.OooO r4 = r13._graph
            int r9 = r6.length
            r10 = r2
        L_0x0264:
            if (r10 >= r9) goto L_0x02b4
            r11 = r6[r10]
            if (r10 != 0) goto L_0x027a
            oOOO0O0O.oOooo0o.OooO r12 = r13._graph
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r12)
            int r12 = r12.OooO0O0()
            if (r12 != r11) goto L_0x0278
            oOOO0O0O.oOooo0o.OooO r12 = r13._graph
            goto L_0x0281
        L_0x0278:
            r12 = r3
            goto L_0x0281
        L_0x027a:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
            androidx.navigation.cWbN6pumKk r12 = r4.OooOOO(r11, r4, r3, r2)
        L_0x0281:
            if (r12 != 0) goto L_0x028c
            int r4 = androidx.navigation.cWbN6pumKk.o0000OO0
            android.content.Context r4 = r13.context
            java.lang.String r4 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOoo0(r11, r4)
            goto L_0x02b5
        L_0x028c:
            int r11 = r6.length
            int r11 = r11 - r0
            if (r10 == r11) goto L_0x02b2
            boolean r11 = r12 instanceof oOOO0O0O.oOooo0o.C3486OooO
            if (r11 == 0) goto L_0x02b2
            oOOO0O0O.oOooo0o.OooO r12 = (oOOO0O0O.oOooo0o.C3486OooO) r12
        L_0x0296:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r12)
            int r4 = r12.OooOOo0()
            androidx.navigation.cWbN6pumKk r4 = r12.OooOOO(r4, r12, r3, r2)
            boolean r4 = r4 instanceof oOOO0O0O.oOooo0o.C3486OooO
            if (r4 == 0) goto L_0x02b1
            int r4 = r12.OooOOo0()
            androidx.navigation.cWbN6pumKk r4 = r12.OooOOO(r4, r12, r3, r2)
            r12 = r4
            oOOO0O0O.oOooo0o.OooO r12 = (oOOO0O0O.oOooo0o.C3486OooO) r12
            goto L_0x0296
        L_0x02b1:
            r4 = r12
        L_0x02b2:
            int r10 = r10 + r0
            goto L_0x0264
        L_0x02b4:
            r4 = r3
        L_0x02b5:
            if (r4 == 0) goto L_0x02d2
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Could not find destination "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r1 = " in the navigation graph, ignoring the deep link from "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            android.util.Log.i(r5, r14)
            goto L_0x03fc
        L_0x02d2:
            java.lang.String r15 = "android-support-nav:controller:deepLinkIntent"
            r8.putParcelable(r15, r14)
            int r15 = r6.length
            android.os.Bundle[] r4 = new android.os.Bundle[r15]
            r5 = r2
        L_0x02db:
            if (r5 >= r15) goto L_0x02f6
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            r9.putAll(r8)
            if (r7 == 0) goto L_0x02f2
            java.lang.Object r10 = r7.get(r5)
            android.os.Bundle r10 = (android.os.Bundle) r10
            if (r10 == 0) goto L_0x02f2
            r9.putAll(r10)
        L_0x02f2:
            r4[r5] = r9
            int r5 = r5 + r0
            goto L_0x02db
        L_0x02f6:
            int r15 = r14.getFlags()
            r5 = 268435456(0x10000000, float:2.5243549E-29)
            r5 = r5 & r15
            if (r5 == 0) goto L_0x0321
            r7 = 32768(0x8000, float:4.5918E-41)
            r15 = r15 & r7
            if (r15 != 0) goto L_0x0321
            r14.addFlags(r7)
            android.content.Context r15 = r13.context
            oOOO0O0O.o000OOO.OooOoo0 r0 = new oOOO0O0O.o000OOO.OooOoo0
            r0.<init>(r15)
            r0.HISPj7KHQ7(r14)
            r0.BsUTWEAMAI()
            android.app.Activity r14 = r13.activity
            if (r14 == 0) goto L_0x04bb
            r14.finish()
            r14.overridePendingTransition(r2, r2)
            goto L_0x04bb
        L_0x0321:
            java.lang.String r14 = "Deep Linking failed: destination "
            if (r5 == 0) goto L_0x0377
            oOOO0O0O.oO0oO0.OooO0o r15 = r13.backQueue
            boolean r15 = r15.isEmpty()
            if (r15 != 0) goto L_0x0339
            oOOO0O0O.oOooo0o.OooO r15 = r13._graph
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r15)
            int r15 = r15.OooO0O0()
            r13.OooOo0O(r15, r0, r2)
        L_0x0339:
            int r15 = r6.length
            if (r2 >= r15) goto L_0x0373
            r15 = r6[r2]
            int r5 = r2 + 1
            r2 = r4[r2]
            androidx.navigation.cWbN6pumKk r7 = r13.OooO0oo(r15, r3)
            if (r7 == 0) goto L_0x0356
            androidx.navigation.NavController$handleDeepLink$2 r15 = new androidx.navigation.NavController$handleDeepLink$2
            r15.<init>(r7, r13)
            oOOO0O0O.oOooo0o.OooOOO0 r15 = oOOO0O0O.o0OoooOo.C5505OooOOO0.o0OO00O(r15)
            r13.OooOOoo(r7, r2, r15)
            r2 = r5
            goto L_0x0339
        L_0x0356:
            int r0 = androidx.navigation.cWbN6pumKk.o0000OO0
            android.content.Context r0 = r13.context
            java.lang.String r15 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOoo0(r15, r0)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r14 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r14, r15, r1)
            androidx.navigation.cWbN6pumKk r15 = r13.OooOOO0()
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            r0.<init>(r14)
            throw r0
        L_0x0373:
            r13.deepLinkHandled = r0
            goto L_0x04bb
        L_0x0377:
            oOOO0O0O.oOooo0o.OooO r15 = r13._graph
            int r1 = r6.length
            r5 = r2
        L_0x037b:
            if (r5 >= r1) goto L_0x03f8
            r7 = r6[r5]
            r8 = r4[r5]
            if (r5 != 0) goto L_0x0386
            oOOO0O0O.oOooo0o.OooO r9 = r13._graph
            goto L_0x038d
        L_0x0386:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r15)
            androidx.navigation.cWbN6pumKk r9 = r15.OooOOO(r7, r15, r3, r2)
        L_0x038d:
            if (r9 == 0) goto L_0x03d6
            int r7 = r6.length
            int r7 = r7 - r0
            if (r5 == r7) goto L_0x03b6
            boolean r7 = r9 instanceof oOOO0O0O.oOooo0o.C3486OooO
            if (r7 == 0) goto L_0x03d4
            oOOO0O0O.oOooo0o.OooO r9 = (oOOO0O0O.oOooo0o.C3486OooO) r9
        L_0x0399:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)
            int r15 = r9.OooOOo0()
            androidx.navigation.cWbN6pumKk r15 = r9.OooOOO(r15, r9, r3, r2)
            boolean r15 = r15 instanceof oOOO0O0O.oOooo0o.C3486OooO
            if (r15 == 0) goto L_0x03b4
            int r15 = r9.OooOOo0()
            androidx.navigation.cWbN6pumKk r15 = r9.OooOOO(r15, r9, r3, r2)
            r9 = r15
            oOOO0O0O.oOooo0o.OooO r9 = (oOOO0O0O.oOooo0o.C3486OooO) r9
            goto L_0x0399
        L_0x03b4:
            r15 = r9
            goto L_0x03d4
        L_0x03b6:
            oOOO0O0O.oOooo0o.OooOO0o r7 = new oOOO0O0O.oOooo0o.OooOO0o
            r7.<init>()
            oOOO0O0O.oOooo0o.OooO r10 = r13._graph
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)
            int r10 = r10.OooO0O0()
            r7.cWbN6pumKk(r10, r0, r2)
            r7.Wja3o2vx62(r2)
            r7.eyd3OXAZgV(r2)
            oOOO0O0O.oOooo0o.OooOOO0 r7 = r7.HISPj7KHQ7()
            r13.OooOOoo(r9, r8, r7)
        L_0x03d4:
            int r5 = r5 + r0
            goto L_0x037b
        L_0x03d6:
            int r0 = androidx.navigation.cWbN6pumKk.o0000OO0
            android.content.Context r0 = r13.context
            java.lang.String r0 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOoo0(r7, r0)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r14)
            r2.append(r0)
            java.lang.String r14 = " cannot be found in graph "
            r2.append(r14)
            r2.append(r15)
            java.lang.String r14 = r2.toString()
            r1.<init>(r14)
            throw r1
        L_0x03f8:
            r13.deepLinkHandled = r0
            goto L_0x04bb
        L_0x03fc:
            oOOO0O0O.oOooo0o.OooO r14 = r13._graph
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r14)
            r13.OooOOoo(r14, r15, r3)
            goto L_0x04bb
        L_0x0406:
            r13.OooO0o()
            goto L_0x04bb
        L_0x040b:
            oOOO0O0O.OoooOo0.OooOOoo r15 = r14.OooOOOO()
            int r15 = r15.cWbN6pumKk()
            r1 = r2
        L_0x0414:
            if (r1 >= r15) goto L_0x044f
            oOOO0O0O.OoooOo0.OooOOoo r4 = r14.OooOOOO()
            java.lang.Object r4 = r4.SJowARcXwM(r1)
            androidx.navigation.cWbN6pumKk r4 = (androidx.navigation.cWbN6pumKk) r4
            oOOO0O0O.oOooo0o.OooO r5 = r13._graph
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r5)
            oOOO0O0O.OoooOo0.OooOOoo r5 = r5.OooOOOO()
            int r5 = r5.DxDJysLV5r(r1)
            oOOO0O0O.oOooo0o.OooO r6 = r13._graph
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)
            oOOO0O0O.OoooOo0.OooOOoo r6 = r6.OooOOOO()
            boolean r7 = r6.o0000OO0
            if (r7 == 0) goto L_0x043d
            oOOO0O0O.OoooOo0.C0791OooOo00.HISPj7KHQ7(r6)
        L_0x043d:
            int[] r7 = r6.o0000OO
            int r8 = r6.o0000OOo
            int r5 = oOOO0O0O.OoooOoO.C0799HISPj7KHQ7.HISPj7KHQ7(r8, r5, r7)
            if (r5 < 0) goto L_0x044d
            java.lang.Object[] r6 = r6.o0000OOO
            r7 = r6[r5]
            r6[r5] = r4
        L_0x044d:
            int r1 = r1 + r0
            goto L_0x0414
        L_0x044f:
            oOOO0O0O.oO0oO0.OooO0o r15 = r13.backQueue
            java.util.Iterator r15 = r15.iterator()
        L_0x0455:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L_0x04bb
            java.lang.Object r0 = r15.next()
            androidx.navigation.eyd3OXAZgV r0 = (androidx.navigation.eyd3OXAZgV) r0
            int r1 = androidx.navigation.cWbN6pumKk.o0000OO0
            androidx.navigation.cWbN6pumKk r1 = r0.DxDJysLV5r()
            java.lang.String r4 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r4)
            androidx.navigation.NavDestination$Companion$hierarchy$1 r5 = androidx.navigation.NavDestination$Companion$hierarchy$1.INSTANCE
            oOOO0O0O.oO0oOOoo.OooO00o r1 = oOOO0O0O.oO0oOOoo.C8313OooO0Oo.DxDJysLV5r(r5, r1)
            java.util.List r1 = oOOO0O0O.oO0oOOoo.C8313OooO0Oo.OooO0O0(r1)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r4)
            oOOO0O0O.oO0oO0.OooOoOO r4 = new oOOO0O0O.oO0oO0.OooOoOO
            r4.<init>(r1)
            oOOO0O0O.oOooo0o.OooO r1 = r13._graph
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            java.util.Iterator r4 = r4.iterator()
        L_0x0487:
            r5 = r4
            oOOO0O0O.oO0oO0.OooOoO r5 = (oOOO0O0O.oO0oO0.C8189OooOoO) r5
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x04b7
            java.lang.Object r5 = r5.next()
            androidx.navigation.cWbN6pumKk r5 = (androidx.navigation.cWbN6pumKk) r5
            oOOO0O0O.oOooo0o.OooO r6 = r13._graph
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r6)
            if (r6 == 0) goto L_0x04a5
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r14)
            if (r6 == 0) goto L_0x04a5
            goto L_0x0487
        L_0x04a5:
            boolean r6 = r1 instanceof oOOO0O0O.oOooo0o.C3486OooO
            if (r6 == 0) goto L_0x0487
            oOOO0O0O.oOooo0o.OooO r1 = (oOOO0O0O.oOooo0o.C3486OooO) r1
            int r5 = r5.OooO0O0()
            androidx.navigation.cWbN6pumKk r1 = r1.OooOOO(r5, r1, r3, r2)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            goto L_0x0487
        L_0x04b7:
            r0.OyIbF7L6XB(r1)
            goto L_0x0455
        L_0x04bb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.BsUTWEAMAI.OooOooO(oOOO0O0O.oOooo0o.OooO, android.os.Bundle):void");
    }

    public void OooOooo(LifecycleOwner lifecycleOwner2) {
        Lifecycle lifecycle;
        C8255OooO0o0.OooOOO0(lifecycleOwner2, "owner");
        if (!lifecycleOwner2.equals(this.lifecycleOwner)) {
            LifecycleOwner lifecycleOwner3 = this.lifecycleOwner;
            if (!(lifecycleOwner3 == null || (lifecycle = lifecycleOwner3.getLifecycle()) == null)) {
                lifecycle.removeObserver(this.lifecycleObserver);
            }
            this.lifecycleOwner = lifecycleOwner2;
            lifecycleOwner2.getLifecycle().addObserver(this.lifecycleObserver);
        }
    }

    public final void Oooo0() {
        int i;
        OooOo00 oooOo00 = this.onBackPressedCallback;
        boolean z = false;
        if (this.enableOnBackPressedCallback) {
            OooO0o oooO0o = this.backQueue;
            if (!(oooO0o instanceof Collection) || !oooO0o.isEmpty()) {
                Iterator it2 = oooO0o.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if ((!(((eyd3OXAZgV) it2.next()).DxDJysLV5r() instanceof C3486OooO)) && (i = i + 1) < 0) {
                        OooOO0O.o00oO0o();
                        throw null;
                    }
                }
            } else {
                i = 0;
            }
            if (i > 1) {
                z = true;
            }
        }
        oooOo00.OooO00o(z);
    }

    public void Oooo000(ViewModelStore viewModelStore) {
        NavControllerViewModel navControllerViewModel = this.viewModel;
        int i = NavControllerViewModel.o0000OO0;
        Class cls = NavControllerViewModel.class;
        if (!C8255OooO0o0.OooO0o(navControllerViewModel, (NavControllerViewModel) new ViewModelProvider(viewModelStore, NavControllerViewModel.FACTORY, (CreationExtras) null, 4, (C8263OyIbF7L6XB) null).get(cls))) {
            if (this.backQueue.isEmpty()) {
                this.viewModel = (NavControllerViewModel) new ViewModelProvider(viewModelStore, NavControllerViewModel.FACTORY, (CreationExtras) null, 4, (C8263OyIbF7L6XB) null).get(cls);
                return;
            }
            throw new IllegalStateException("ViewModelStore should be set before setGraph call".toString());
        }
    }

    public final void Oooo00O(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "child");
        eyd3OXAZgV remove = this.childToParentEntries.remove(eyd3oxazgv);
        if (remove != null) {
            AtomicInteger atomicInteger = this.parentToChildCount.get(remove);
            Integer valueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
            if (valueOf != null && valueOf.intValue() == 0) {
                DxDJysLV5r dxDJysLV5r = this.navigatorState.get(this._navigatorProvider.eyd3OXAZgV(remove.DxDJysLV5r().OooO0OO()));
                if (dxDJysLV5r != null) {
                    dxDJysLV5r.DxDJysLV5r(remove);
                }
                this.parentToChildCount.remove(remove);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0092, code lost:
        r6 = (java.util.Set) (r6 = r6.Wja3o2vx62()).getValue();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo00o() {
        /*
            r10 = this;
            oOOO0O0O.oO0oO0.OooO0o r0 = r10.backQueue
            java.util.ArrayList r0 = oOOO0O0O.oO0oO0.OooOO0.o0000ooO(r0)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x000d
            return
        L_0x000d:
            java.lang.Object r1 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r0)
            androidx.navigation.eyd3OXAZgV r1 = (androidx.navigation.eyd3OXAZgV) r1
            androidx.navigation.cWbN6pumKk r1 = r1.DxDJysLV5r()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r3 = r1 instanceof oOOO0O0O.oOooo0o.C3519eyd3OXAZgV
            if (r3 == 0) goto L_0x0043
            java.util.List r3 = oOOO0O0O.oO0oO0.OooOO0.o0000OoO(r0)
            java.util.Iterator r3 = r3.iterator()
        L_0x0028:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0043
            java.lang.Object r4 = r3.next()
            androidx.navigation.eyd3OXAZgV r4 = (androidx.navigation.eyd3OXAZgV) r4
            androidx.navigation.cWbN6pumKk r4 = r4.DxDJysLV5r()
            r2.add(r4)
            boolean r5 = r4 instanceof oOOO0O0O.oOooo0o.C3519eyd3OXAZgV
            if (r5 != 0) goto L_0x0028
            boolean r4 = r4 instanceof oOOO0O0O.oOooo0o.C3486OooO
            if (r4 != 0) goto L_0x0028
        L_0x0043:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.List r4 = oOOO0O0O.oO0oO0.OooOO0.o0000OoO(r0)
            java.util.Iterator r4 = r4.iterator()
        L_0x0050:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0128
            java.lang.Object r5 = r4.next()
            androidx.navigation.eyd3OXAZgV r5 = (androidx.navigation.eyd3OXAZgV) r5
            androidx.lifecycle.Lifecycle$State r6 = r5.R7N8DF4OVS()
            androidx.navigation.cWbN6pumKk r7 = r5.DxDJysLV5r()
            if (r1 == 0) goto L_0x00e1
            int r8 = r7.OooO0O0()
            int r9 = r1.OooO0O0()
            if (r8 != r9) goto L_0x00e1
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.RESUMED
            if (r6 == r8) goto L_0x00c6
            oOOO0O0O.oOooo0o.OooOoO r6 = r10._navigatorProvider
            androidx.navigation.cWbN6pumKk r9 = r5.DxDJysLV5r()
            java.lang.String r9 = r9.OooO0OO()
            androidx.navigation.OooO00o r6 = r6.eyd3OXAZgV(r9)
            java.util.Map<androidx.navigation.OooO00o, androidx.navigation.DxDJysLV5r> r9 = r10.navigatorState
            java.lang.Object r6 = r9.get(r6)
            androidx.navigation.DxDJysLV5r r6 = (androidx.navigation.DxDJysLV5r) r6
            if (r6 == 0) goto L_0x00a3
            oOOO0O0O.oO0oOoo0.OooooOo r6 = r6.Wja3o2vx62()
            if (r6 == 0) goto L_0x00a3
            java.lang.Object r6 = r6.getValue()
            java.util.Set r6 = (java.util.Set) r6
            if (r6 == 0) goto L_0x00a3
            boolean r6 = r6.contains(r5)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L_0x00a4
        L_0x00a3:
            r6 = 0
        L_0x00a4:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r9)
            if (r6 != 0) goto L_0x00c1
            java.util.Map<androidx.navigation.eyd3OXAZgV, java.util.concurrent.atomic.AtomicInteger> r6 = r10.parentToChildCount
            java.lang.Object r6 = r6.get(r5)
            java.util.concurrent.atomic.AtomicInteger r6 = (java.util.concurrent.atomic.AtomicInteger) r6
            if (r6 == 0) goto L_0x00bd
            int r6 = r6.get()
            if (r6 != 0) goto L_0x00bd
            goto L_0x00c1
        L_0x00bd:
            r3.put(r5, r8)
            goto L_0x00c6
        L_0x00c1:
            androidx.lifecycle.Lifecycle$State r6 = androidx.lifecycle.Lifecycle.State.STARTED
            r3.put(r5, r6)
        L_0x00c6:
            java.lang.Object r5 = oOOO0O0O.oO0oO0.OooOO0.o0000(r2)
            androidx.navigation.cWbN6pumKk r5 = (androidx.navigation.cWbN6pumKk) r5
            if (r5 == 0) goto L_0x00db
            int r5 = r5.OooO0O0()
            int r6 = r7.OooO0O0()
            if (r5 != r6) goto L_0x00db
            oOOO0O0O.oO0oO0.C8182OooOOOo.o0O0O00(r2)
        L_0x00db:
            oOOO0O0O.oOooo0o.OooO r1 = r1.OooO0Oo()
            goto L_0x0050
        L_0x00e1:
            boolean r8 = r2.isEmpty()
            r8 = r8 ^ 1
            if (r8 == 0) goto L_0x0121
            int r7 = r7.OooO0O0()
            java.lang.Object r8 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r2)
            androidx.navigation.cWbN6pumKk r8 = (androidx.navigation.cWbN6pumKk) r8
            int r8 = r8.OooO0O0()
            if (r7 != r8) goto L_0x0121
            java.lang.Object r7 = oOOO0O0O.oO0oO0.C8182OooOOOo.o0O0O00(r2)
            androidx.navigation.cWbN6pumKk r7 = (androidx.navigation.cWbN6pumKk) r7
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.RESUMED
            if (r6 != r8) goto L_0x0109
            androidx.lifecycle.Lifecycle$State r6 = androidx.lifecycle.Lifecycle.State.STARTED
            r5.OooO00o(r6)
            goto L_0x0110
        L_0x0109:
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.STARTED
            if (r6 == r8) goto L_0x0110
            r3.put(r5, r8)
        L_0x0110:
            oOOO0O0O.oOooo0o.OooO r5 = r7.OooO0Oo()
            if (r5 == 0) goto L_0x0050
            boolean r6 = r2.contains(r5)
            if (r6 != 0) goto L_0x0050
            r2.add(r5)
            goto L_0x0050
        L_0x0121:
            androidx.lifecycle.Lifecycle$State r6 = androidx.lifecycle.Lifecycle.State.CREATED
            r5.OooO00o(r6)
            goto L_0x0050
        L_0x0128:
            java.util.Iterator r0 = r0.iterator()
        L_0x012c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0148
            java.lang.Object r1 = r0.next()
            androidx.navigation.eyd3OXAZgV r1 = (androidx.navigation.eyd3OXAZgV) r1
            java.lang.Object r2 = r3.get(r1)
            androidx.lifecycle.Lifecycle$State r2 = (androidx.lifecycle.Lifecycle.State) r2
            if (r2 == 0) goto L_0x0144
            r1.OooO00o(r2)
            goto L_0x012c
        L_0x0144:
            r1.OooO0O0()
            goto L_0x012c
        L_0x0148:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.BsUTWEAMAI.Oooo00o():void");
    }
}
