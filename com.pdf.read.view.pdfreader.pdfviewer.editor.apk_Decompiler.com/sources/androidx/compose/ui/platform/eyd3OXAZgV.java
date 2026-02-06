package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.layout.OyIbF7L6XB;
import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.text.input.DxDJysLV5r;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.text.pdf.PdfFormField;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000.HISPj7KHQ7;
import oOOO0O0O.o00000.R7N8DF4OVS;
import oOOO0O0O.o00000O.OooOOO0;
import oOOO0O0O.o00000Oo.C1091OooO0oO;
import oOOO0O0O.o00000Oo.C1097OooOOoo;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000OOo.C1206OooOOoo;
import oOOO0O0O.o0000OOo.C1207OooOo0;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o0000OOo.C1210OooOoO;
import oOOO0O0O.o0000OOo.OooOOO;
import oOOO0O0O.o0000Oo0.C1220OooO0Oo;
import oOOO0O0O.o0000Oo0.C1221OooO0o0;
import oOOO0O0O.o0000Oo0.C1223OooO0oo;
import oOOO0O0O.o0000Oo0.C1225OooOOOo;
import oOOO0O0O.o0000Oo0.C1226OooOOo;
import oOOO0O0O.o0000Oo0.C1227OooOOo0;
import oOOO0O0O.o0000Oo0.C1232OooOoO;
import oOOO0O0O.o0000Oo0.C1233OooOoO0;
import oOOO0O0O.o0000Oo0.C1235OooOoo;
import oOOO0O0O.o0000Oo0.C1236OooOoo0;
import oOOO0O0O.o0000Oo0.C1237OooOooO;
import oOOO0O0O.o0000Oo0.C1242Oooo0O0;
import oOOO0O0O.o0000Oo0.C1245Oooo0o0;
import oOOO0O0O.o0000Oo0.C1261OooooOO;
import oOOO0O0O.o0000Oo0.C1268o00oO0o;
import oOOO0O0O.o0000Oo0.C1270o0ooOO0;
import oOOO0O0O.o0000Oo0.OooO;
import oOOO0O0O.o0000Oo0.OooO00o;
import oOOO0O0O.o0000Oo0.OooO0O0;
import oOOO0O0O.o0000Oo0.OooO0OO;
import oOOO0O0O.o0000Oo0.OooO0o;
import oOOO0O0O.o0000Oo0.OooOo00;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o0000Oo0.o00oO0O;
import oOOO0O0O.o0000Oo0.o0ooOOo;
import oOOO0O0O.o0000oOo.C1358OyIbF7L6XB;
import oOOO0O0O.o0000oOo.C1362cWbN6pumKk;
import oOOO0O0O.o0000oo.C1364HISPj7KHQ7;
import oOOO0O0O.o0000oo.C1365Wja3o2vx62;
import oOOO0O0O.o0000oo.C1366eyd3OXAZgV;
import oOOO0O0O.o0000oo0.C1382OooOOO;
import oOOO0O0O.o000OO.C1413OooO0Oo;
import oOOO0O0O.o000OO.C1414OooO0o0;
import oOOO0O0O.o000OO.C1417OooOO0o;
import oOOO0O0O.o000OO.C1419OooOOo;
import oOOO0O0O.o000OO.OooOO0;
import oOOO0O0O.o000OO.OooOO0O;
import oOOO0O0O.o000OO.cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1493eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class eyd3OXAZgV extends ViewGroup implements C1208OooOo0O, C1210OooOoO, C1419OooOOo, DefaultLifecycleObserver {
    private static final String FocusTag = "Compose Focus";
    private static final int MaximumLayerCacheSize = 10;
    /* access modifiers changed from: private */
    public static Method getBooleanMethod;
    public static final /* synthetic */ int o0000OO0 = 0;
    /* access modifiers changed from: private */
    public static Class<?> systemPropertiesClass;
    private C1232OooOoO _androidViewsHandler;
    private final HISPj7KHQ7 _autofill;
    private final androidx.compose.ui.focus.eyd3OXAZgV _focusManager;
    private final C1366eyd3OXAZgV _inputModeManager;
    private final o0ooOOo _windowInfo;
    private final DxDJysLV5r accessibilityDelegate;
    private final OooO00o accessibilityManager;
    private final R7N8DF4OVS autofillTree;
    private final C1091OooO0oO canvasHolder;
    private final OooO0O0 clipboardManager;
    private Function1<? super Configuration, Unit> configurationChangeObserver;
    private int currentFontWeightAdjustment;
    private C1491Wja3o2vx62 density;
    /* access modifiers changed from: private */
    public C1413OooO0Oo desiredPointerIcon;
    private final List<C1206OooOOoo> dirtyLayers;
    private final BsUTWEAMAI endApplyChangesListeners;
    private final C3036Oooo0oO fontFamilyResolver$delegate;
    private final C1362cWbN6pumKk fontLoader;
    private boolean forceUseMatrixCache;
    private final ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    private long globalPosition;
    private final oOOO0O0O.o0000O00.HISPj7KHQ7 hapticFeedBack;
    private boolean hoverExitReceived;
    private boolean isDrawingContent;
    private boolean isRenderNodeCompatible;
    private final oOOO0O0O.o0000O0.BsUTWEAMAI keyInputModifier;
    private long lastDownPointerPosition = oOOO0O0O.o00000OO.eyd3OXAZgV.Unspecified;
    private long lastMatrixRecalculationAnimationTime;
    private final o00oO0O layerCache;
    private final C3036Oooo0oO layoutDirection$delegate;
    private final C1236OooOoo0 matrixToWindow;
    private final OooOOO measureAndLayoutDelegate;
    private final cWbN6pumKk motionEventAdapter;
    private boolean observationClearRequested;
    private C1483HISPj7KHQ7 onMeasureConstraints;
    private Function1<? super OooO0o, Unit> onViewTreeOwnersAvailable;
    private final C1414OooO0o0 pointerIconService;
    private final C1417OooOO0o pointerInputEventProcessor;
    private List<C1206OooOOoo> postponedDirtyLayers;
    /* access modifiers changed from: private */
    public MotionEvent previousMotionEvent;
    /* access modifiers changed from: private */
    public long relayoutTime;
    private final Function0<Unit> resendMotionEventOnLayout;
    /* access modifiers changed from: private */
    public final OooO resendMotionEventRunnable;
    private final androidx.compose.ui.node.BsUTWEAMAI root;
    private final C1210OooOoO rootForTest;
    private final oOOO0O0O.o000000o.OooO0O0 rotaryInputModifier;
    private final ViewTreeObserver.OnScrollChangedListener scrollChangedListener;
    private final oOOO0O0O.o0000o0.OooO00o semanticsModifier;
    private final oOOO0O0O.o0000o0.OooO0O0 semanticsOwner;
    private final Runnable sendHoverExitEvent;
    private final C1200OooO0oO sharedDrawScope = new C1200OooO0oO();
    private boolean showLayoutBounds;
    private final androidx.compose.ui.node.OooO00o snapshotObserver;
    private boolean superclassInitComplete = true;
    private final C1382OooOOO textInputService;
    private final DxDJysLV5r textInputServiceAndroid;
    private final C1261OooooOO textToolbar;
    private final int[] tmpPositionArray;
    private final ViewTreeObserver.OnTouchModeChangeListener touchModeChangeListener;
    private final o00O0O viewConfiguration;
    private C1242Oooo0O0 viewLayersContainer;
    private final float[] viewToWindowMatrix;
    private final C3036Oooo0oO viewTreeOwners$delegate;
    private boolean wasMeasuredWithMultipleConstraints;
    private long windowPosition;
    private final float[] windowToViewMatrix;

    public eyd3OXAZgV(Context context) {
        super(context);
        this.density = new C1493eyd3OXAZgV(context.getResources().getDisplayMetrics().density, context.getResources().getConfiguration().fontScale);
        oOOO0O0O.o0000o0.OooO00o oooO00o = new oOOO0O0O.o0000o0.OooO00o(oOOO0O0O.o0000o0.OooO00o.lastIdentifier.addAndGet(1), false, false, AndroidComposeView$semanticsModifier$1.INSTANCE);
        this.semanticsModifier = oooO00o;
        androidx.compose.ui.focus.eyd3OXAZgV eyd3oxazgv = new androidx.compose.ui.focus.eyd3OXAZgV();
        this._focusManager = eyd3oxazgv;
        this._windowInfo = new o0ooOOo();
        oOOO0O0O.o0000O0.BsUTWEAMAI bsUTWEAMAI = new oOOO0O0O.o0000O0.BsUTWEAMAI(new AndroidComposeView$keyInputModifier$1(this), (Function1) null);
        this.keyInputModifier = bsUTWEAMAI;
        oOOO0O0O.o000000o.OooO0O0 Wja3o2vx62 = androidx.compose.ui.input.rotary.HISPj7KHQ7.Wja3o2vx62(AndroidComposeView$rotaryInputModifier$1.INSTANCE);
        this.rotaryInputModifier = Wja3o2vx62;
        this.canvasHolder = new C1091OooO0oO();
        androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI2 = new androidx.compose.ui.node.BsUTWEAMAI(false);
        bsUTWEAMAI2.o000000o(OyIbF7L6XB.HISPj7KHQ7);
        bsUTWEAMAI2.o00000O0(oooO00o.OoooO0O(Wja3o2vx62).OoooO0O(eyd3oxazgv.DxDJysLV5r()).OoooO0O(bsUTWEAMAI));
        bsUTWEAMAI2.o0O0O00(getDensity());
        this.root = bsUTWEAMAI2;
        this.rootForTest = this;
        this.semanticsOwner = new oOOO0O0O.o0000o0.OooO0O0(getRoot());
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(this);
        this.accessibilityDelegate = dxDJysLV5r;
        this.autofillTree = new R7N8DF4OVS();
        this.dirtyLayers = new ArrayList();
        this.motionEventAdapter = new cWbN6pumKk();
        this.pointerInputEventProcessor = new C1417OooOO0o(getRoot());
        this.configurationChangeObserver = AndroidComposeView$configurationChangeObserver$1.INSTANCE;
        this._autofill = new HISPj7KHQ7(this, getAutofillTree());
        this.clipboardManager = new OooO0O0(context);
        this.accessibilityManager = new OooO00o(context);
        this.snapshotObserver = new androidx.compose.ui.node.OooO00o(new AndroidComposeView$snapshotObserver$1(this));
        this.measureAndLayoutDelegate = new OooOOO(getRoot());
        ViewConfiguration viewConfiguration2 = ViewConfiguration.get(context);
        C8255OooO0o0.OooOO0o(viewConfiguration2, "get(context)");
        this.viewConfiguration = new C1233OooOoO0(viewConfiguration2);
        this.globalPosition = C1492cWbN6pumKk.Zero;
        this.tmpPositionArray = new int[]{0, 0};
        this.viewToWindowMatrix = C1097OooOOoo.HISPj7KHQ7();
        this.windowToViewMatrix = C1097OooOOoo.HISPj7KHQ7();
        this.lastMatrixRecalculationAnimationTime = -1;
        this.windowPosition = oOOO0O0O.o00000OO.eyd3OXAZgV.Infinite;
        this.isRenderNodeCompatible = true;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.viewTreeOwners$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.globalLayoutListener = new OooO0OO(this, 0);
        this.scrollChangedListener = new C1220OooO0Oo(this, 0);
        this.touchModeChangeListener = new C1221OooO0o0(this);
        DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(this);
        this.textInputServiceAndroid = dxDJysLV5r2;
        this.textInputService = (C1382OooOOO) BsUTWEAMAI.eyd3OXAZgV().invoke(dxDJysLV5r2);
        this.fontLoader = new OooOo00(context);
        this.fontFamilyResolver$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(Wja3o2vx62.OooOOo(context), C3031Oooo00o.o0000OOo);
        Configuration configuration = context.getResources().getConfiguration();
        C8255OooO0o0.OooOO0o(configuration, "context.resources.configuration");
        int i = Build.VERSION.SDK_INT;
        this.currentFontWeightAdjustment = i >= 31 ? configuration.fontWeightAdjustment : 0;
        Configuration configuration2 = context.getResources().getConfiguration();
        C8255OooO0o0.OooOO0o(configuration2, "context.resources.configuration");
        int layoutDirection = configuration2.getLayoutDirection();
        this.layoutDirection$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(layoutDirection != 0 ? layoutDirection != 1 ? LayoutDirection.Ltr : LayoutDirection.Rtl : LayoutDirection.Ltr, oooo00o);
        this.hapticFeedBack = new oOOO0O0O.o0000O00.Wja3o2vx62(this);
        this._inputModeManager = new C1366eyd3OXAZgV(new AndroidComposeView$_inputModeManager$1(this), isInTouchMode() ? C1364HISPj7KHQ7.Touch : C1364HISPj7KHQ7.Keyboard);
        this.textToolbar = new R7N8DF4OVS(this);
        this.layerCache = new o00oO0O();
        this.endApplyChangesListeners = new BsUTWEAMAI(new Function0[16]);
        this.resendMotionEventRunnable = new OooO(this);
        this.sendHoverExitEvent = new com.facebook.appevents.DxDJysLV5r(this, 17);
        this.resendMotionEventOnLayout = new AndroidComposeView$resendMotionEventOnLayout$1(this);
        this.matrixToWindow = i >= 29 ? new C1237OooOooO() : new C1235OooOoo();
        setWillNotDraw(false);
        setFocusable(true);
        C1226OooOOo.HISPj7KHQ7.HISPj7KHQ7(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        setTransitionGroup(true);
        C1550OoooOo0.OooO0o0(this, dxDJysLV5r);
        Function1 HISPj7KHQ7 = C1268o00oO0o.HISPj7KHQ7();
        if (HISPj7KHQ7 != null) {
            HISPj7KHQ7.invoke(this);
        }
        getRoot().OooO0oo(this);
        if (i >= 29) {
            C1225OooOOOo.HISPj7KHQ7.HISPj7KHQ7(this);
        }
        this.pointerIconService = new C1223OooO0oo(this);
    }

    public static void HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "this$0");
        eyd3oxazgv.hoverExitReceived = false;
        MotionEvent motionEvent = eyd3oxazgv.previousMotionEvent;
        C8255OooO0o0.OooOO0(motionEvent);
        if (motionEvent.getActionMasked() == 10) {
            eyd3oxazgv.Oooo0(motionEvent);
            return;
        }
        throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.".toString());
    }

    public static View OooO(int i, View view) {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", (Class[]) null);
            declaredMethod.setAccessible(true);
            if (C8255OooO0o0.OooO0o(declaredMethod.invoke(view, (Object[]) null), Integer.valueOf(i))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    C8255OooO0o0.OooOO0o(childAt, "currentView.getChildAt(i)");
                    View OooO = OooO(i, childAt);
                    if (OooO != null) {
                        return OooO;
                    }
                }
            }
        }
        return null;
    }

    public static void OooO0o(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof eyd3OXAZgV) {
                ((eyd3OXAZgV) childAt).OooOo0o();
            } else if (childAt instanceof ViewGroup) {
                OooO0o((ViewGroup) childAt);
            }
        }
    }

    public static Pair OooO0oO(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return new Pair(0, Integer.valueOf(size));
        }
        if (mode == 0) {
            return new Pair(0, Integer.MAX_VALUE);
        }
        if (mode == 1073741824) {
            return new Pair(Integer.valueOf(size), Integer.valueOf(size));
        }
        throw new IllegalStateException();
    }

    public static void OooOO0o(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        bsUTWEAMAI.Ooooo00();
        BsUTWEAMAI o000oOoO = bsUTWEAMAI.o000oOoO();
        int OooO0Oo = o000oOoO.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = o000oOoO.OooO0OO();
            int i = 0;
            do {
                OooOO0o((androidx.compose.ui.node.BsUTWEAMAI) OooO0OO[i]);
                i++;
            } while (i < OooO0Oo);
        }
    }

    public static boolean OooOOO(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        if (!Float.isInfinite(x) && !Float.isNaN(x)) {
            float y = motionEvent.getY();
            if (!Float.isInfinite(y) && !Float.isNaN(y)) {
                float rawX = motionEvent.getRawX();
                if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
                    float rawY = motionEvent.getRawY();
                    return Float.isInfinite(rawY) || Float.isNaN(rawY);
                }
            }
        }
    }

    public static void Wja3o2vx62(eyd3OXAZgV eyd3oxazgv, boolean z) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "this$0");
        eyd3oxazgv._inputModeManager.Wja3o2vx62(z ? C1364HISPj7KHQ7.Touch : C1364HISPj7KHQ7.Keyboard);
        eyd3oxazgv._focusManager.Wja3o2vx62();
    }

    @C8197BsUTWEAMAI
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public static /* synthetic */ void getTextInputService$annotations() {
    }

    private void setFontFamilyResolver(C1358OyIbF7L6XB oyIbF7L6XB) {
        this.fontFamilyResolver$delegate.setValue(oyIbF7L6XB);
    }

    private void setLayoutDirection(LayoutDirection layoutDirection) {
        this.layoutDirection$delegate.setValue(layoutDirection);
    }

    private final void setViewTreeOwners(OooO0o oooO0o) {
        this.viewTreeOwners$delegate.setValue(oooO0o);
    }

    public final Object OooO0OO(C9872eyd3OXAZgV eyd3oxazgv) {
        Object cWbN6pumKk = this.accessibilityDelegate.cWbN6pumKk(eyd3oxazgv);
        return cWbN6pumKk == CoroutineSingletons.COROUTINE_SUSPENDED ? cWbN6pumKk : Unit.INSTANCE;
    }

    public final long OooO0Oo(long j) {
        OooOoo0();
        return C1097OooOOoo.Wja3o2vx62(this.windowToViewMatrix, j);
    }

    public final long OooO0o0(long j) {
        OooOoo0();
        return C1097OooOOoo.Wja3o2vx62(this.viewToWindowMatrix, j);
    }

    public final C1206OooOOoo OooO0oo(Function0 function0, Function1 function1) {
        C1242Oooo0O0 oooo0O0;
        C8255OooO0o0.OooOOO0(function1, "drawBlock");
        C8255OooO0o0.OooOOO0(function0, "invalidateParentLayer");
        C1206OooOOoo oooOOoo = (C1206OooOOoo) this.layerCache.HISPj7KHQ7();
        if (oooOOoo != null) {
            oooOOoo.cWbN6pumKk(function0, function1);
            return oooOOoo;
        }
        if (isHardwareAccelerated() && this.isRenderNodeCompatible) {
            try {
                return new OooO0o(this, function1, function0);
            } catch (Throwable unused) {
                this.isRenderNodeCompatible = false;
            }
        }
        if (this.viewLayersContainer == null) {
            if (!C0351OooO0oo.hasRetrievedMethod) {
                C8252OooO0OO.OooOoO(new View(getContext()));
            }
            if (C0351OooO0oo.shouldUseDispatchDraw) {
                Context context = getContext();
                C8255OooO0o0.OooOO0o(context, "context");
                oooo0O0 = new C1242Oooo0O0(context);
            } else {
                Context context2 = getContext();
                C8255OooO0o0.OooOO0o(context2, "context");
                oooo0O0 = new C1242Oooo0O0(context2);
            }
            this.viewLayersContainer = oooo0O0;
            addView(oooo0O0);
        }
        C1242Oooo0O0 oooo0O02 = this.viewLayersContainer;
        C8255OooO0o0.OooOO0(oooo0O02);
        return new C0351OooO0oo(this, oooo0O02, function1, function0);
    }

    public final void OooOO0(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        this.measureAndLayoutDelegate.DxDJysLV5r(bsUTWEAMAI);
    }

    public final int OooOO0O(MotionEvent motionEvent) {
        removeCallbacks(this.resendMotionEventRunnable);
        try {
            this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
            this.matrixToWindow.HISPj7KHQ7(this, this.viewToWindowMatrix);
            C4651Wja3o2vx62.OooOooO(this.viewToWindowMatrix, this.windowToViewMatrix);
            long Wja3o2vx62 = C1097OooOOoo.Wja3o2vx62(this.viewToWindowMatrix, Wja3o2vx62.BsUTWEAMAI(motionEvent.getX(), motionEvent.getY()));
            this.windowPosition = Wja3o2vx62.BsUTWEAMAI(motionEvent.getRawX() - oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx62), motionEvent.getRawY() - oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(Wja3o2vx62));
            boolean z = true;
            this.forceUseMatrixCache = true;
            OooOOoo(false);
            this.desiredPointerIcon = null;
            Trace.beginSection("AndroidOwner:onTouch");
            int actionMasked = motionEvent.getActionMasked();
            MotionEvent motionEvent2 = this.previousMotionEvent;
            boolean z2 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
            if (!(motionEvent2 == null || (motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)))) {
                if (motionEvent2.getButtonState() == 0) {
                    int actionMasked2 = motionEvent2.getActionMasked();
                    if (!(actionMasked2 == 0 || actionMasked2 == 2 || actionMasked2 == 6)) {
                        if (motionEvent2.getActionMasked() != 10 && z2) {
                            Oooo0O0(motionEvent2, 10, motionEvent2.getEventTime(), true);
                        }
                    }
                }
                this.pointerInputEventProcessor.Wja3o2vx62();
            }
            if (motionEvent.getToolType(0) != 3) {
                z = false;
            }
            if (!z2 && z && actionMasked != 3 && actionMasked != 9 && OooOOOO(motionEvent)) {
                Oooo0O0(motionEvent, 9, motionEvent.getEventTime(), true);
            }
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            this.previousMotionEvent = MotionEvent.obtainNoHistory(motionEvent);
            int Oooo0 = Oooo0(motionEvent);
            Trace.endSection();
            C1227OooOOo0.HISPj7KHQ7.HISPj7KHQ7(this, this.desiredPointerIcon);
            this.forceUseMatrixCache = false;
            return Oooo0;
        } catch (Throwable th) {
            this.forceUseMatrixCache = false;
            throw th;
        }
    }

    public final void OooOOO0(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        int i = 0;
        this.measureAndLayoutDelegate.OooO0Oo(bsUTWEAMAI, false);
        BsUTWEAMAI o000oOoO = bsUTWEAMAI.o000oOoO();
        int OooO0Oo = o000oOoO.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = o000oOoO.OooO0OO();
            do {
                OooOOO0((androidx.compose.ui.node.BsUTWEAMAI) OooO0OO[i]);
                i++;
            } while (i < OooO0Oo);
        }
    }

    public final boolean OooOOOO(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        r0 = r4.previousMotionEvent;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOOOo(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r0 = r5.getPointerCount()
            r1 = 1
            if (r0 == r1) goto L_0x0008
            return r1
        L_0x0008:
            android.view.MotionEvent r0 = r4.previousMotionEvent
            if (r0 == 0) goto L_0x0025
            float r2 = r5.getRawX()
            float r3 = r0.getRawX()
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0025
            float r5 = r5.getRawY()
            float r0 = r0.getRawY()
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 != 0) goto L_0x0025
            r1 = 0
        L_0x0025:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.eyd3OXAZgV.OooOOOo(android.view.MotionEvent):boolean");
    }

    public final long OooOOo(long j) {
        OooOoo0();
        long Wja3o2vx62 = C1097OooOOoo.Wja3o2vx62(this.viewToWindowMatrix, j);
        return Wja3o2vx62.BsUTWEAMAI(oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(this.windowPosition) + oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx62), oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(this.windowPosition) + oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(Wja3o2vx62));
    }

    public final Object OooOOo0(C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooO0O0 = this.textInputServiceAndroid.OooO0O0(eyd3oxazgv);
        return OooO0O0 == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0O0 : Unit.INSTANCE;
    }

    public final void OooOOoo(boolean z) {
        Function0<Unit> function0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        if (z) {
            try {
                function0 = this.resendMotionEventOnLayout;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            function0 = null;
        }
        if (this.measureAndLayoutDelegate.cWbN6pumKk(function0)) {
            requestLayout();
        }
        this.measureAndLayoutDelegate.Wja3o2vx62(false);
        Unit unit = Unit.INSTANCE;
        Trace.endSection();
    }

    public final void OooOo(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        this.accessibilityDelegate.OooOO0(bsUTWEAMAI);
    }

    public final void OooOo0(C1206OooOOoo oooOOoo, boolean z) {
        C8255OooO0o0.OooOOO0(oooOOoo, "layer");
        if (!z) {
            if (!this.isDrawingContent && !this.dirtyLayers.remove(oooOOoo)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else if (!this.isDrawingContent) {
            this.dirtyLayers.add(oooOOoo);
        } else {
            List list = this.postponedDirtyLayers;
            if (list == null) {
                list = new ArrayList();
                this.postponedDirtyLayers = list;
            }
            list.add(oooOOoo);
        }
    }

    public final void OooOo00(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI, long j) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            this.measureAndLayoutDelegate.SJowARcXwM(bsUTWEAMAI, j);
            this.measureAndLayoutDelegate.Wja3o2vx62(false);
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    public final void OooOo0O(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "node");
        this.measureAndLayoutDelegate.OyIbF7L6XB(bsUTWEAMAI);
        this.observationClearRequested = true;
    }

    public final void OooOo0o() {
        if (this.observationClearRequested) {
            getSnapshotObserver().HISPj7KHQ7();
            this.observationClearRequested = false;
        }
        C1232OooOoO oooOoO = this._androidViewsHandler;
        if (oooOoO != null) {
            OooO0o(oooOoO);
        }
        while (this.endApplyChangesListeners.OooO0oO()) {
            int OooO0Oo = this.endApplyChangesListeners.OooO0Oo();
            for (int i = 0; i < OooO0Oo; i++) {
                Function0 function0 = (Function0) this.endApplyChangesListeners.OooO0OO()[i];
                this.endApplyChangesListeners.OooOOOO(i, (Object) null);
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.endApplyChangesListeners.OooOOO0(OooO0Oo);
        }
    }

    public final void OooOoO(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI, boolean z) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        if (this.measureAndLayoutDelegate.OooO0OO(bsUTWEAMAI, z)) {
            Oooo00O((androidx.compose.ui.node.BsUTWEAMAI) null);
        }
    }

    public final void OooOoO0(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI, boolean z) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        if (this.measureAndLayoutDelegate.OooO0Oo(bsUTWEAMAI, z)) {
            Oooo00O(bsUTWEAMAI);
        }
    }

    public final void OooOoOO() {
        this.accessibilityDelegate.OooOO0O();
    }

    public final void OooOoo(C1206OooOOoo oooOOoo) {
        C8255OooO0o0.OooOOO0(oooOOoo, "layer");
        if (this.viewLayersContainer != null) {
            int i = C0351OooO0oo.o0000OO0;
        }
        this.layerCache.Wja3o2vx62(oooOOoo);
    }

    public final void OooOoo0() {
        if (!this.forceUseMatrixCache) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            if (currentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
                this.lastMatrixRecalculationAnimationTime = currentAnimationTimeMillis;
                this.matrixToWindow.HISPj7KHQ7(this, this.viewToWindowMatrix);
                C4651Wja3o2vx62.OooOooO(this.viewToWindowMatrix, this.windowToViewMatrix);
                ViewParent parent = getParent();
                View view = this;
                while (parent instanceof ViewGroup) {
                    view = (View) parent;
                    parent = ((ViewGroup) view).getParent();
                }
                view.getLocationOnScreen(this.tmpPositionArray);
                int[] iArr = this.tmpPositionArray;
                view.getLocationInWindow(iArr);
                int[] iArr2 = this.tmpPositionArray;
                this.windowPosition = Wja3o2vx62.BsUTWEAMAI(((float) iArr[0]) - ((float) iArr2[0]), ((float) iArr[1]) - ((float) iArr2[1]));
            }
        }
    }

    public final void OooOooO(Function0 function0) {
        C8255OooO0o0.OooOOO0(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (!this.endApplyChangesListeners.OyIbF7L6XB(function0)) {
            this.endApplyChangesListeners.Wja3o2vx62(function0);
        }
    }

    public final void OooOooo(C1207OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.measureAndLayoutDelegate.OooO00o(oooOo0);
        Oooo00O((androidx.compose.ui.node.BsUTWEAMAI) null);
    }

    public final int Oooo0(MotionEvent motionEvent) {
        Object obj;
        OooOO0 HISPj7KHQ7 = this.motionEventAdapter.HISPj7KHQ7(motionEvent, this);
        if (HISPj7KHQ7 != null) {
            List Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62();
            ListIterator listIterator = Wja3o2vx62.listIterator(Wja3o2vx62.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (((OooOO0O) obj).HISPj7KHQ7()) {
                    break;
                }
            }
            OooOO0O oooOO0O = (OooOO0O) obj;
            if (oooOO0O != null) {
                this.lastDownPointerPosition = oooOO0O.BsUTWEAMAI();
            }
            int HISPj7KHQ72 = this.pointerInputEventProcessor.HISPj7KHQ7(HISPj7KHQ7, this, OooOOOO(motionEvent));
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked != 0 && actionMasked != 5) || (HISPj7KHQ72 & 1) != 0) {
                return HISPj7KHQ72;
            }
            this.motionEventAdapter.Wja3o2vx62(motionEvent.getPointerId(motionEvent.getActionIndex()));
            return HISPj7KHQ72;
        }
        this.pointerInputEventProcessor.Wja3o2vx62();
        return 0;
    }

    public final void Oooo000() {
        this.observationClearRequested = true;
    }

    public final void Oooo00O(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI) {
        if (!isLayoutRequested() && isAttachedToWindow()) {
            if (this.wasMeasuredWithMultipleConstraints && bsUTWEAMAI != null) {
                while (bsUTWEAMAI != null && bsUTWEAMAI.Oooo0() == LayoutNode$UsageByParent.InMeasureBlock) {
                    bsUTWEAMAI = bsUTWEAMAI.Oooo();
                }
                if (bsUTWEAMAI == getRoot()) {
                    requestLayout();
                    return;
                }
            }
            if (getWidth() == 0 || getHeight() == 0) {
                requestLayout();
            } else {
                invalidate();
            }
        }
    }

    public final long Oooo00o(long j) {
        OooOoo0();
        return C1097OooOOoo.Wja3o2vx62(this.windowToViewMatrix, Wja3o2vx62.BsUTWEAMAI(oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(j) - oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(this.windowPosition), oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(j) - oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(this.windowPosition)));
    }

    public final void Oooo0O0(MotionEvent motionEvent, int i, long j, boolean z) {
        MotionEvent motionEvent2 = motionEvent;
        int i2 = i;
        int actionMasked = motionEvent.getActionMasked();
        int i3 = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                i3 = motionEvent.getActionIndex();
            }
        } else if (!(i2 == 9 || i2 == 10)) {
            i3 = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (i3 >= 0 ? 1 : 0);
        if (pointerCount != 0) {
            MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
            for (int i4 = 0; i4 < pointerCount; i4++) {
                pointerPropertiesArr[i4] = new MotionEvent.PointerProperties();
            }
            MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
            for (int i5 = 0; i5 < pointerCount; i5++) {
                pointerCoordsArr[i5] = new MotionEvent.PointerCoords();
            }
            int i6 = 0;
            while (i6 < pointerCount) {
                int i7 = ((i3 < 0 || i6 < i3) ? 0 : 1) + i6;
                motionEvent2.getPointerProperties(i7, pointerPropertiesArr[i6]);
                MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i6];
                motionEvent2.getPointerCoords(i7, pointerCoords);
                long OooOOo = OooOOo(Wja3o2vx62.BsUTWEAMAI(pointerCoords.x, pointerCoords.y));
                pointerCoords.x = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(OooOOo);
                pointerCoords.y = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(OooOOo);
                i6++;
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
            cWbN6pumKk cwbn6pumkk = this.motionEventAdapter;
            C8255OooO0o0.OooOO0o(obtain, NotificationCompat.CATEGORY_EVENT);
            OooOO0 HISPj7KHQ7 = cwbn6pumkk.HISPj7KHQ7(obtain, this);
            C8255OooO0o0.OooOO0(HISPj7KHQ7);
            this.pointerInputEventProcessor.HISPj7KHQ7(HISPj7KHQ7, this, true);
            obtain.recycle();
        }
    }

    public final void Oooo0OO() {
        getLocationOnScreen(this.tmpPositionArray);
        long j = this.globalPosition;
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        int i2 = (int) (j >> 32);
        int[] iArr = this.tmpPositionArray;
        boolean z = false;
        int i3 = iArr[0];
        if (!(i2 == i3 && ((int) (j & 4294967295L)) == iArr[1])) {
            this.globalPosition = oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(i3, iArr[1]);
            z = true;
        }
        this.measureAndLayoutDelegate.Wja3o2vx62(z);
    }

    public final void autofill(SparseArray sparseArray) {
        C8255OooO0o0.OooOOO0(sparseArray, "values");
        HISPj7KHQ7 hISPj7KHQ7 = this._autofill;
        if (hISPj7KHQ7 != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int keyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(keyAt);
                oOOO0O0O.o00000.DxDJysLV5r dxDJysLV5r = oOOO0O0O.o00000.DxDJysLV5r.HISPj7KHQ7;
                C8255OooO0o0.OooOO0o(autofillValue, "value");
                if (dxDJysLV5r.DxDJysLV5r(autofillValue)) {
                    hISPj7KHQ7.Wja3o2vx62().Wja3o2vx62(keyAt, dxDJysLV5r.OyIbF7L6XB(autofillValue).toString());
                } else if (dxDJysLV5r.Wja3o2vx62(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                } else if (dxDJysLV5r.eyd3OXAZgV(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                } else if (dxDJysLV5r.BsUTWEAMAI(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public final boolean canScrollHorizontally(int i) {
        return this.accessibilityDelegate.SJowARcXwM(this.lastDownPointerPosition, i, false);
    }

    public final boolean canScrollVertically(int i) {
        return this.accessibilityDelegate.SJowARcXwM(this.lastDownPointerPosition, i, true);
    }

    public final void dispatchDraw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        if (!isAttachedToWindow()) {
            OooOO0o(getRoot());
        }
        OooOOoo(true);
        this.isDrawingContent = true;
        C1091OooO0oO oooO0oO = this.canvasHolder;
        Canvas OooOOO = oooO0oO.HISPj7KHQ7().OooOOO();
        oooO0oO.HISPj7KHQ7().OooOOOO(canvas);
        getRoot().OooOOOO(oooO0oO.HISPj7KHQ7());
        oooO0oO.HISPj7KHQ7().OooOOOO(OooOOO);
        if (true ^ this.dirtyLayers.isEmpty()) {
            int size = this.dirtyLayers.size();
            for (int i = 0; i < size; i++) {
                this.dirtyLayers.get(i).OyIbF7L6XB();
            }
        }
        if (C0351OooO0oo.shouldUseDispatchDraw) {
            int save = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(save);
        }
        this.dirtyLayers.clear();
        this.isDrawingContent = false;
        List<C1206OooOOoo> list = this.postponedDirtyLayers;
        if (list != null) {
            this.dirtyLayers.addAll(list);
            list.clear();
        }
    }

    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(PdfFormField.FF_DONOTSPELLCHECK)) {
            return (OooOOO(motionEvent) || !isAttachedToWindow()) ? super.dispatchGenericMotionEvent(motionEvent) : (OooOO0O(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration2 = ViewConfiguration.get(getContext());
        float f = -motionEvent.getAxisValue(26);
        getContext();
        getContext();
        oOOO0O0O.o0000OO0.HISPj7KHQ7 hISPj7KHQ7 = new oOOO0O0O.o0000OO0.HISPj7KHQ7(viewConfiguration2.getScaledVerticalScrollFactor() * f, viewConfiguration2.getScaledHorizontalScrollFactor() * f, motionEvent.getEventTime());
        androidx.compose.ui.focus.DxDJysLV5r eyd3OXAZgV = this._focusManager.eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            return eyd3OXAZgV.OooOOo(hISPj7KHQ7);
        }
        return false;
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            this.sendHoverExitEvent.run();
        }
        if (OooOOO(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.isFromSource(4098) && motionEvent.getToolType(0) == 1) {
            return this.accessibilityDelegate.OooO0O0(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && OooOOOO(motionEvent)) {
                if (motionEvent.getToolType(0) != 3) {
                    MotionEvent motionEvent2 = this.previousMotionEvent;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    this.previousMotionEvent = MotionEvent.obtainNoHistory(motionEvent);
                    this.hoverExitReceived = true;
                    post(this.sendHoverExitEvent);
                    return false;
                } else if (motionEvent.getButtonState() != 0) {
                    return false;
                }
            }
        } else if (!OooOOOo(motionEvent)) {
            return false;
        }
        return (OooOO0O(motionEvent) & 1) != 0;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C8255OooO0o0.OooOOO0(keyEvent, NotificationCompat.CATEGORY_EVENT);
        return isFocused() ? this.keyInputModifier.OooO0O0(keyEvent) : super.dispatchKeyEvent(keyEvent);
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, "motionEvent");
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            MotionEvent motionEvent2 = this.previousMotionEvent;
            C8255OooO0o0.OooOO0(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.hoverExitReceived = false;
            } else {
                this.sendHoverExitEvent.run();
            }
        }
        if (OooOOO(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !OooOOOo(motionEvent)) {
            return false;
        }
        int OooOO0O = OooOO0O(motionEvent);
        if ((OooOO0O & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (OooOO0O & 1) != 0;
    }

    public final View findViewByAccessibilityIdTraversal(int i) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return OooO(i, this);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", new Class[]{Integer.TYPE});
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(this, new Object[]{Integer.valueOf(i)});
            if (invoke instanceof View) {
                return (View) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final C1232OooOoO getAndroidViewsHandler$ui_release() {
        if (this._androidViewsHandler == null) {
            Context context = getContext();
            C8255OooO0o0.OooOO0o(context, "context");
            C1232OooOoO oooOoO = new C1232OooOoO(context);
            this._androidViewsHandler = oooOoO;
            addView(oooOoO);
        }
        C1232OooOoO oooOoO2 = this._androidViewsHandler;
        C8255OooO0o0.OooOO0(oooOoO2);
        return oooOoO2;
    }

    public oOOO0O0O.o00000.Wja3o2vx62 getAutofill() {
        return this._autofill;
    }

    public R7N8DF4OVS getAutofillTree() {
        return this.autofillTree;
    }

    public final Function1<Configuration, Unit> getConfigurationChangeObserver() {
        return this.configurationChangeObserver;
    }

    public C1491Wja3o2vx62 getDensity() {
        return this.density;
    }

    public oOOO0O0O.o00000O.BsUTWEAMAI getFocusManager() {
        return this._focusManager;
    }

    public final void getFocusedRect(Rect rect) {
        Unit unit;
        oOOO0O0O.o00000OO.DxDJysLV5r DxDJysLV5r;
        C8255OooO0o0.OooOOO0(rect, "rect");
        androidx.compose.ui.focus.DxDJysLV5r eyd3OXAZgV = this._focusManager.eyd3OXAZgV();
        if (eyd3OXAZgV == null || (DxDJysLV5r = OooOOO0.DxDJysLV5r(eyd3OXAZgV)) == null) {
            unit = null;
        } else {
            rect.left = C8275HISPj7KHQ7.OoooOO0(DxDJysLV5r.OyIbF7L6XB());
            rect.top = C8275HISPj7KHQ7.OoooOO0(DxDJysLV5r.OooO0O0());
            rect.right = C8275HISPj7KHQ7.OoooOO0(DxDJysLV5r.OooO00o());
            rect.bottom = C8275HISPj7KHQ7.OoooOO0(DxDJysLV5r.DxDJysLV5r());
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            super.getFocusedRect(rect);
        }
    }

    public C1358OyIbF7L6XB getFontFamilyResolver() {
        return (C1358OyIbF7L6XB) this.fontFamilyResolver$delegate.getValue();
    }

    public C1362cWbN6pumKk getFontLoader() {
        return this.fontLoader;
    }

    public oOOO0O0O.o0000O00.HISPj7KHQ7 getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.measureAndLayoutDelegate.BsUTWEAMAI();
    }

    public C1365Wja3o2vx62 getInputModeManager() {
        return this._inputModeManager;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.lastMatrixRecalculationAnimationTime;
    }

    public LayoutDirection getLayoutDirection() {
        return (LayoutDirection) this.layoutDirection$delegate.getValue();
    }

    public long getMeasureIteration() {
        return this.measureAndLayoutDelegate.R7N8DF4OVS();
    }

    public C1414OooO0o0 getPointerIconService() {
        return this.pointerIconService;
    }

    public androidx.compose.ui.node.BsUTWEAMAI getRoot() {
        return this.root;
    }

    public C1210OooOoO getRootForTest() {
        return this.rootForTest;
    }

    public oOOO0O0O.o0000o0.OooO0O0 getSemanticsOwner() {
        return this.semanticsOwner;
    }

    public C1200OooO0oO getSharedDrawScope() {
        return this.sharedDrawScope;
    }

    public boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    public androidx.compose.ui.node.OooO00o getSnapshotObserver() {
        return this.snapshotObserver;
    }

    public C1382OooOOO getTextInputService() {
        return this.textInputService;
    }

    public C1261OooooOO getTextToolbar() {
        return this.textToolbar;
    }

    public View getView() {
        return this;
    }

    public o00O0O getViewConfiguration() {
        return this.viewConfiguration;
    }

    public final OooO0o getViewTreeOwners() {
        return (OooO0o) this.viewTreeOwners$delegate.getValue();
    }

    public C1270o0ooOO0 getWindowInfo() {
        return this._windowInfo;
    }

    public final void onAttachedToWindow() {
        LifecycleOwner HISPj7KHQ7;
        Lifecycle lifecycle;
        super.onAttachedToWindow();
        OooOOO0(getRoot());
        OooOO0o(getRoot());
        getSnapshotObserver().R7N8DF4OVS();
        HISPj7KHQ7 hISPj7KHQ7 = this._autofill;
        if (hISPj7KHQ7 != null) {
            oOOO0O0O.o00000.BsUTWEAMAI.HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7);
        }
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        SJowARcXwM HISPj7KHQ72 = androidx.savedstate.HISPj7KHQ7.HISPj7KHQ7(this);
        OooO0o viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || !(lifecycleOwner == null || HISPj7KHQ72 == null || (lifecycleOwner == viewTreeOwners.HISPj7KHQ7() && HISPj7KHQ72 == viewTreeOwners.HISPj7KHQ7()))) {
            if (lifecycleOwner == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            } else if (HISPj7KHQ72 != null) {
                if (!(viewTreeOwners == null || (HISPj7KHQ7 = viewTreeOwners.HISPj7KHQ7()) == null || (lifecycle = HISPj7KHQ7.getLifecycle()) == null)) {
                    lifecycle.removeObserver(this);
                }
                lifecycleOwner.getLifecycle().addObserver(this);
                OooO0o oooO0o = new OooO0o(lifecycleOwner, HISPj7KHQ72);
                setViewTreeOwners(oooO0o);
                Function1<? super OooO0o, Unit> function1 = this.onViewTreeOwnersAvailable;
                if (function1 != null) {
                    function1.invoke(oooO0o);
                }
                this.onViewTreeOwnersAvailable = null;
            } else {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
        }
        OooO0o viewTreeOwners2 = getViewTreeOwners();
        C8255OooO0o0.OooOO0(viewTreeOwners2);
        viewTreeOwners2.HISPj7KHQ7().getLifecycle().addObserver(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().addOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().addOnTouchModeChangeListener(this.touchModeChangeListener);
    }

    public final boolean onCheckIsTextEditor() {
        return this.textInputServiceAndroid.R7N8DF4OVS();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        C8255OooO0o0.OooOOO0(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Context context = getContext();
        C8255OooO0o0.OooOO0o(context, "context");
        this.density = new C1493eyd3OXAZgV(context.getResources().getDisplayMetrics().density, context.getResources().getConfiguration().fontScale);
        int i = Build.VERSION.SDK_INT;
        int i2 = 0;
        if ((i >= 31 ? configuration.fontWeightAdjustment : 0) != this.currentFontWeightAdjustment) {
            if (i >= 31) {
                i2 = configuration.fontWeightAdjustment;
            }
            this.currentFontWeightAdjustment = i2;
            Context context2 = getContext();
            C8255OooO0o0.OooOO0o(context2, "context");
            setFontFamilyResolver(Wja3o2vx62.OooOOo(context2));
        }
        this.configurationChangeObserver.invoke(configuration);
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        C8255OooO0o0.OooOOO0(editorInfo, "outAttrs");
        return this.textInputServiceAndroid.DxDJysLV5r(editorInfo);
    }

    public final void onDetachedFromWindow() {
        LifecycleOwner HISPj7KHQ7;
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        getSnapshotObserver().cWbN6pumKk();
        OooO0o viewTreeOwners = getViewTreeOwners();
        if (!(viewTreeOwners == null || (HISPj7KHQ7 = viewTreeOwners.HISPj7KHQ7()) == null || (lifecycle = HISPj7KHQ7.getLifecycle()) == null)) {
            lifecycle.removeObserver(this);
        }
        HISPj7KHQ7 hISPj7KHQ7 = this._autofill;
        if (hISPj7KHQ7 != null) {
            oOOO0O0O.o00000.BsUTWEAMAI.HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().removeOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.touchModeChangeListener);
    }

    public final void onDraw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
    }

    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        Log.d(FocusTag, "Owner FocusChanged(" + z + ')');
        androidx.compose.ui.focus.eyd3OXAZgV eyd3oxazgv = this._focusManager;
        if (z) {
            eyd3oxazgv.cWbN6pumKk();
        } else {
            eyd3oxazgv.R7N8DF4OVS();
        }
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.onMeasureConstraints = null;
        Oooo0OO();
        if (this._androidViewsHandler != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i3 - i, i4 - i2);
        }
    }

    public final void onMeasure(int i, int i2) {
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                OooOOO0(getRoot());
            }
            Pair OooO0oO = OooO0oO(i);
            int intValue = ((Number) OooO0oO.component1()).intValue();
            int intValue2 = ((Number) OooO0oO.component2()).intValue();
            Pair OooO0oO2 = OooO0oO(i2);
            long HISPj7KHQ7 = C8275HISPj7KHQ7.HISPj7KHQ7(intValue, intValue2, ((Number) OooO0oO2.component1()).intValue(), ((Number) OooO0oO2.component2()).intValue());
            C1483HISPj7KHQ7 hISPj7KHQ7 = this.onMeasureConstraints;
            if (hISPj7KHQ7 == null) {
                this.onMeasureConstraints = new C1483HISPj7KHQ7(HISPj7KHQ7);
                this.wasMeasuredWithMultipleConstraints = false;
            } else if (!C1483HISPj7KHQ7.eyd3OXAZgV(hISPj7KHQ7.OooO0Oo(), HISPj7KHQ7)) {
                this.wasMeasuredWithMultipleConstraints = true;
            }
            this.measureAndLayoutDelegate.OooO0o0(HISPj7KHQ7);
            this.measureAndLayoutDelegate.cWbN6pumKk(this.resendMotionEventOnLayout);
            setMeasuredDimension(getRoot().OoooO(), getRoot().OooOo());
            if (this._androidViewsHandler != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().OoooO(), 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().OooOo(), 1073741824));
            }
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        HISPj7KHQ7 hISPj7KHQ7;
        if (viewStructure != null && (hISPj7KHQ7 = this._autofill) != null) {
            oOOO0O0O.o00000.eyd3OXAZgV eyd3oxazgv = oOOO0O0O.o00000.eyd3OXAZgV.HISPj7KHQ7;
            int HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7(viewStructure, hISPj7KHQ7.Wja3o2vx62().HISPj7KHQ7().size());
            for (Map.Entry entry : hISPj7KHQ7.Wja3o2vx62().HISPj7KHQ7().entrySet()) {
                int intValue = ((Number) entry.getKey()).intValue();
                C2371HISPj7KHQ7.OooOo00(entry.getValue());
                ViewStructure Wja3o2vx62 = eyd3oxazgv.Wja3o2vx62(viewStructure, HISPj7KHQ7);
                if (Wja3o2vx62 == null) {
                    HISPj7KHQ7++;
                } else {
                    oOOO0O0O.o00000.DxDJysLV5r dxDJysLV5r = oOOO0O0O.o00000.DxDJysLV5r.HISPj7KHQ7;
                    AutofillId HISPj7KHQ72 = dxDJysLV5r.HISPj7KHQ7(viewStructure);
                    C8255OooO0o0.OooOO0(HISPj7KHQ72);
                    dxDJysLV5r.cWbN6pumKk(Wja3o2vx62, HISPj7KHQ72, intValue);
                    eyd3oxazgv.DxDJysLV5r(Wja3o2vx62, intValue, hISPj7KHQ7.eyd3OXAZgV().getContext().getPackageName(), (String) null, (String) null);
                    dxDJysLV5r.SJowARcXwM(Wja3o2vx62, 1);
                    throw null;
                }
            }
        }
    }

    public final void onResume(LifecycleOwner lifecycleOwner) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        setShowLayoutBounds(C1245Oooo0o0.HISPj7KHQ7());
    }

    public final void onRtlPropertiesChanged(int i) {
        if (this.superclassInitComplete) {
            int i2 = BsUTWEAMAI.HISPj7KHQ7;
            LayoutDirection layoutDirection = i != 0 ? i != 1 ? LayoutDirection.Ltr : LayoutDirection.Rtl : LayoutDirection.Ltr;
            setLayoutDirection(layoutDirection);
            androidx.compose.ui.focus.eyd3OXAZgV eyd3oxazgv = this._focusManager;
            eyd3oxazgv.getClass();
            C8255OooO0o0.OooOOO0(layoutDirection, "<set-?>");
            eyd3oxazgv.HISPj7KHQ7 = layoutDirection;
        }
    }

    public final void onWindowFocusChanged(boolean z) {
        boolean HISPj7KHQ7;
        this._windowInfo.Wja3o2vx62(z);
        super.onWindowFocusChanged(z);
        if (z && getShowLayoutBounds() != (HISPj7KHQ7 = C1245Oooo0o0.HISPj7KHQ7())) {
            setShowLayoutBounds(HISPj7KHQ7);
            OooOO0o(getRoot());
        }
    }

    public final void setConfigurationChangeObserver(Function1<? super Configuration, Unit> function1) {
        C8255OooO0o0.OooOOO0(function1, "<set-?>");
        this.configurationChangeObserver = function1;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j) {
        this.lastMatrixRecalculationAnimationTime = j;
    }

    public final void setOnViewTreeOwnersAvailable(Function1<? super OooO0o, Unit> function1) {
        C8255OooO0o0.OooOOO0(function1, "callback");
        OooO0o viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            function1.invoke(viewTreeOwners);
        }
        if (!isAttachedToWindow()) {
            this.onViewTreeOwnersAvailable = function1;
        }
    }

    public void setShowLayoutBounds(boolean z) {
        this.showLayoutBounds = z;
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public OooO00o getAccessibilityManager() {
        return this.accessibilityManager;
    }

    public OooO0O0 getClipboardManager() {
        return this.clipboardManager;
    }
}
