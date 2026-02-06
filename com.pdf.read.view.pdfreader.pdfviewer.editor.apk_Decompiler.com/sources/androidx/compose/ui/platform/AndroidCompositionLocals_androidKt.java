package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.Oooo0o0.C0646OyIbF7L6XB;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000Oo0.C1228OooOOoo;
import oOOO0O0O.o0000Oo0.C1241Oooo00o;
import oOOO0O0O.o0000Oo0.OooO0o;
import oOOO0O0O.o0000Oo0.OooOo;
import oOOO0O0O.o0000OoO.C1276eyd3OXAZgV;
import oOOO0O0O.o000OOo.C1440DxDJysLV5r;
import oOOO0O0O.o000OOo.C1444eyd3OXAZgV;
import oOOO0O0O.o00Ooo00.R7N8DF4OVS;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.o00oO0o.C2998OooO;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3020OooOo0O;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3045OoooOo0;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class AndroidCompositionLocals_androidKt {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final C3045OoooOo0 LocalConfiguration = new C3020OooOo0O(C3031Oooo00o.o0000OOO, AndroidCompositionLocals_androidKt$LocalConfiguration$1.INSTANCE);
    private static final C3045OoooOo0 LocalContext = new C2998OooO(AndroidCompositionLocals_androidKt$LocalContext$1.INSTANCE);
    private static final C3045OoooOo0 LocalImageVectorCache = new C2998OooO(AndroidCompositionLocals_androidKt$LocalImageVectorCache$1.INSTANCE);
    private static final C3045OoooOo0 LocalLifecycleOwner = new C2998OooO(AndroidCompositionLocals_androidKt$LocalLifecycleOwner$1.INSTANCE);
    private static final C3045OoooOo0 LocalSavedStateRegistryOwner = new C2998OooO(AndroidCompositionLocals_androidKt$LocalSavedStateRegistryOwner$1.INSTANCE);
    private static final C3045OoooOo0 LocalView = new C2998OooO(AndroidCompositionLocals_androidKt$LocalView$1.INSTANCE);

    public static final C3045OoooOo0 BsUTWEAMAI() {
        return LocalImageVectorCache;
    }

    public static final C3045OoooOo0 DxDJysLV5r() {
        return LocalContext;
    }

    public static final void HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv, Function2 function2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        boolean z;
        LinkedHashMap linkedHashMap;
        boolean z2;
        eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        Function2 function22 = function2;
        int i2 = i;
        C8255OooO0o0.OooOOO0(eyd3oxazgv2, "owner");
        C8255OooO0o0.OooOOO0(function22, "content");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1396852028);
        Context context = eyd3oxazgv.getContext();
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = BsUTWEAMAI.cWbN6pumKk(context.getResources().getConfiguration(), C3031Oooo00o.o0000OOO);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        C3036Oooo0oO oooo0oO = (C3036Oooo0oO) OooooOo;
        dxDJysLV5r.o0ooOO0(1157296644);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(oooo0oO);
        Object OooooOo2 = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo2 = new AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$1$1(oooo0oO);
            dxDJysLV5r.o000000(OooooOo2);
        }
        dxDJysLV5r.OooOo(false);
        eyd3oxazgv2.setConfigurationChangeObserver((Function1) OooooOo2);
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo3 = dxDJysLV5r.OooooOo();
        if (OooooOo3 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            C8255OooO0o0.OooOO0o(context, "context");
            OooooOo3 = new OooOo(context);
            dxDJysLV5r.o000000(OooooOo3);
        }
        dxDJysLV5r.OooOo(false);
        OooOo oooOo = (OooOo) OooooOo3;
        OooO0o viewTreeOwners = eyd3oxazgv.getViewTreeOwners();
        if (viewTreeOwners != null) {
            dxDJysLV5r.o0ooOO0(-492369756);
            Object OooooOo4 = dxDJysLV5r.OooooOo();
            if (OooooOo4 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                SJowARcXwM Wja3o2vx62 = viewTreeOwners.Wja3o2vx62();
                C8255OooO0o0.OooOOO0(Wja3o2vx62, "owner");
                ViewParent parent = eyd3oxazgv.getParent();
                if (parent != null) {
                    View view = (View) parent;
                    Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                    String str = tag instanceof String ? (String) tag : null;
                    if (str == null) {
                        str = String.valueOf(view.getId());
                    }
                    C8255OooO0o0.OooOOO0(str, "id");
                    String str2 = C1444eyd3OXAZgV.class.getSimpleName() + ':' + str;
                    R7N8DF4OVS savedStateRegistry = Wja3o2vx62.getSavedStateRegistry();
                    Bundle Wja3o2vx622 = savedStateRegistry.Wja3o2vx62(str2);
                    if (Wja3o2vx622 != null) {
                        linkedHashMap = new LinkedHashMap();
                        Set<String> keySet = Wja3o2vx622.keySet();
                        C8255OooO0o0.OooOO0o(keySet, "this.keySet()");
                        Iterator it2 = keySet.iterator();
                        while (it2.hasNext()) {
                            String str3 = (String) it2.next();
                            ArrayList parcelableArrayList = Wja3o2vx622.getParcelableArrayList(str3);
                            if (parcelableArrayList != null) {
                                C8255OooO0o0.OooOO0o(str3, "key");
                                linkedHashMap.put(str3, parcelableArrayList);
                                it2 = it2;
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
                            }
                        }
                    } else {
                        linkedHashMap = null;
                    }
                    DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1 disposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1 = DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1.INSTANCE;
                    int i3 = androidx.compose.runtime.saveable.R7N8DF4OVS.HISPj7KHQ7;
                    C1440DxDJysLV5r dxDJysLV5r2 = new C1440DxDJysLV5r(linkedHashMap, disposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1);
                    try {
                        savedStateRegistry.cWbN6pumKk(str2, new C0646OyIbF7L6XB(dxDJysLV5r2, 1));
                        z2 = true;
                    } catch (IllegalArgumentException unused) {
                        z2 = false;
                    }
                    C1241Oooo00o oooo00o = new C1241Oooo00o(dxDJysLV5r2, new DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$1(z2, savedStateRegistry, str2));
                    dxDJysLV5r.o000000(oooo00o);
                    OooooOo4 = oooo00o;
                    z = false;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                }
            } else {
                z = false;
            }
            dxDJysLV5r.OooOo(z);
            C1241Oooo00o oooo00o2 = (C1241Oooo00o) OooooOo4;
            C3017OooOo.Wja3o2vx62(Unit.INSTANCE, new AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2(oooo00o2), dxDJysLV5r);
            C8255OooO0o0.OooOO0o(context, "context");
            T t = (Configuration) oooo0oO.getValue();
            Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r, -485908294, -492369756);
            if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                cWbN6pumKk = new C1276eyd3OXAZgV();
                dxDJysLV5r.o000000(cWbN6pumKk);
            }
            dxDJysLV5r.OooOo(false);
            C1276eyd3OXAZgV eyd3oxazgv3 = (C1276eyd3OXAZgV) cWbN6pumKk;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            dxDJysLV5r.o0ooOO0(-492369756);
            T OooooOo5 = dxDJysLV5r.OooooOo();
            if (OooooOo5 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                dxDJysLV5r.o000000(t);
            } else {
                t = OooooOo5;
            }
            dxDJysLV5r.OooOo(false);
            ref$ObjectRef.element = t;
            dxDJysLV5r.o0ooOO0(-492369756);
            Object OooooOo6 = dxDJysLV5r.OooooOo();
            if (OooooOo6 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo6 = new C1228OooOOoo(ref$ObjectRef, eyd3oxazgv3);
                dxDJysLV5r.o000000(OooooOo6);
            }
            dxDJysLV5r.OooOo(false);
            C3017OooOo.Wja3o2vx62(eyd3oxazgv3, new AndroidCompositionLocals_androidKt$obtainImageVectorCache$1(context, (C1228OooOOoo) OooooOo6), dxDJysLV5r);
            dxDJysLV5r.OooOo(false);
            C3045OoooOo0 ooooOo0 = LocalConfiguration;
            Configuration configuration = (Configuration) oooo0oO.getValue();
            C8255OooO0o0.OooOO0o(configuration, "configuration");
            BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{ooooOo0.eyd3OXAZgV(configuration), LocalContext.eyd3OXAZgV(context), LocalLifecycleOwner.eyd3OXAZgV(viewTreeOwners.HISPj7KHQ7()), LocalSavedStateRegistryOwner.eyd3OXAZgV(viewTreeOwners.Wja3o2vx62()), androidx.compose.runtime.saveable.R7N8DF4OVS.HISPj7KHQ7().eyd3OXAZgV(oooo00o2), LocalView.eyd3OXAZgV(eyd3oxazgv.getView()), LocalImageVectorCache.eyd3OXAZgV(eyd3oxazgv3)}, HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r, 1471621628, new AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$3(eyd3oxazgv2, oooOo, function22, i2)), dxDJysLV5r, 56);
            C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
            if (OooOoo0 != null) {
                OooOoo0.OooOoO0(new AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$4(eyd3oxazgv2, function22, i2));
                return;
            }
            return;
        }
        throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
    }

    public static final C3045OoooOo0 R7N8DF4OVS() {
        return LocalSavedStateRegistryOwner;
    }

    public static final void Wja3o2vx62(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final C3045OoooOo0 cWbN6pumKk() {
        return LocalView;
    }

    public static final C3045OoooOo0 eyd3OXAZgV() {
        return LocalConfiguration;
    }

    public static final C3045OoooOo0 getLocalLifecycleOwner() {
        return LocalLifecycleOwner;
    }
}
