package oOOO0O0O.o00o0000;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.OooO.SJowARcXwM;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.OoooOo0.C0795SJowARcXwM;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

public abstract class OooOOO implements Cloneable {
    private static final int[] DEFAULT_MATCH_ORDER = {2, 1, 3, 4};
    private static final Animator[] EMPTY_ANIMATOR_ARRAY = new Animator[0];
    private static final String LOG_TAG = "Transition";
    private static final int MATCH_FIRST = 1;
    private static final String MATCH_ID_STR = "id";
    private static final String MATCH_INSTANCE_STR = "instance";
    private static final String MATCH_ITEM_ID_STR = "itemId";
    private static final int MATCH_LAST = 4;
    private static final String MATCH_NAME_STR = "name";
    private static final C2668OooO0oO STRAIGHT_PATH_MOTION = new Object();
    private static ThreadLocal<C0798eyd3OXAZgV> sRunningAnimators = new ThreadLocal<>();
    private Animator[] mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
    private OooOOO mCloneParent = null;
    private C2677OooOo0o mEndValues = new C2677OooOo0o();
    private ArrayList<C2676OooOo0O> mEndValuesList;
    private OooOO0O mEpicenterCallback;
    private TimeInterpolator mInterpolator = null;
    private ArrayList<C2670OooOO0o> mListeners = null;
    private C2670OooOO0o[] mListenersCache;
    private int[] mMatchOrder = DEFAULT_MATCH_ORDER;
    private String mName = getClass().getName();
    private C0798eyd3OXAZgV mNameOverrides;
    private C2668OooO0oO mPathMotion = STRAIGHT_PATH_MOTION;
    private boolean mPaused = false;
    private long mStartDelay = -1;
    private C2677OooOo0o mStartValues = new C2677OooOo0o();
    private ArrayList<C2676OooOo0O> mStartValuesList;
    private ArrayList<View> mTargetChildExcludes = null;
    private ArrayList<View> mTargetExcludes = null;
    private ArrayList<Integer> mTargetIdChildExcludes = null;
    private ArrayList<Integer> mTargetIdExcludes = null;
    private ArrayList<String> mTargetNameExcludes = null;
    private ArrayList<String> mTargetNames = null;
    private ArrayList<Class<?>> mTargetTypeChildExcludes = null;
    private ArrayList<Class<?>> mTargetTypeExcludes = null;
    private ArrayList<Class<?>> mTargetTypes = null;
    public final ArrayList o0000OO = new ArrayList();
    public long o0000OO0 = -1;
    public final ArrayList o0000OOO = new ArrayList();
    public C2674OooOOoo o0000OOo = null;
    public int o0000Oo = 0;
    public final ArrayList o0000Oo0 = new ArrayList();
    public boolean o0000OoO = false;
    public ArrayList o0000o0 = new ArrayList();

    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.OoooOo0.OooOOo, java.lang.Object, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    public static C0798eyd3OXAZgV OooOO0() {
        C0798eyd3OXAZgV eyd3oxazgv = sRunningAnimators.get();
        if (eyd3oxazgv != null) {
            return eyd3oxazgv;
        }
        ? oooOOo = new C0787OooOOo();
        sRunningAnimators.set(oooOOo);
        return oooOOo;
    }

    public static boolean OooOOo(C2676OooOo0O oooOo0O, C2676OooOo0O oooOo0O2, String str) {
        Object obj = oooOo0O.HISPj7KHQ7.get(str);
        Object obj2 = oooOo0O2.HISPj7KHQ7.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public static void eyd3OXAZgV(C2677OooOo0o oooOo0o, View view, C2676OooOo0O oooOo0O) {
        oooOo0o.HISPj7KHQ7.put(view, oooOo0O);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = oooOo0o.Wja3o2vx62;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, (Object) null);
            } else {
                sparseArray.put(id, view);
            }
        }
        int i = C1550OoooOo0.HISPj7KHQ7;
        String R7N8DF4OVS = C1545OoooO00.R7N8DF4OVS(view);
        if (R7N8DF4OVS != null) {
            C0798eyd3OXAZgV eyd3oxazgv = oooOo0o.DxDJysLV5r;
            if (eyd3oxazgv.containsKey(R7N8DF4OVS)) {
                eyd3oxazgv.put(R7N8DF4OVS, (Object) null);
            } else {
                eyd3oxazgv.put(R7N8DF4OVS, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                C0795SJowARcXwM sJowARcXwM = oooOo0o.eyd3OXAZgV;
                if (sJowARcXwM.BsUTWEAMAI(itemIdAtPosition) >= 0) {
                    View view2 = (View) sJowARcXwM.DxDJysLV5r(itemIdAtPosition);
                    if (view2 != null) {
                        view2.setHasTransientState(false);
                        sJowARcXwM.cWbN6pumKk(itemIdAtPosition, (Object) null);
                        return;
                    }
                    return;
                }
                view.setHasTransientState(true);
                sJowARcXwM.cWbN6pumKk(itemIdAtPosition, view);
            }
        }
    }

    public final void BsUTWEAMAI(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.mTargetIdExcludes;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.mTargetExcludes;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class<?>> arrayList3 = this.mTargetTypeExcludes;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i = 0;
                        while (i < size) {
                            if (!this.mTargetTypeExcludes.get(i).isInstance(view)) {
                                i++;
                            } else {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        C2676OooOo0O oooOo0O = new C2676OooOo0O(view);
                        if (z) {
                            cWbN6pumKk(oooOo0O);
                        } else {
                            DxDJysLV5r(oooOo0O);
                        }
                        oooOo0O.eyd3OXAZgV.add(this);
                        R7N8DF4OVS(oooOo0O);
                        if (z) {
                            eyd3OXAZgV(this.mStartValues, view, oooOo0O);
                        } else {
                            eyd3OXAZgV(this.mEndValues, view, oooOo0O);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.mTargetIdChildExcludes;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.mTargetChildExcludes;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class<?>> arrayList6 = this.mTargetTypeChildExcludes;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    int i2 = 0;
                                    while (i2 < size2) {
                                        if (!this.mTargetTypeChildExcludes.get(i2).isInstance(view)) {
                                            i2++;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                    BsUTWEAMAI(viewGroup.getChildAt(i3), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public abstract void DxDJysLV5r(C2676OooOo0O oooOo0O);

    public void HISPj7KHQ7(C2670OooOO0o oooOO0o) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
        }
        this.mListeners.add(oooOO0o);
    }

    public final OooOOO OooO() {
        C2674OooOOoo oooOOoo = this.o0000OOo;
        return oooOOoo != null ? oooOOoo.OooO() : this;
    }

    /* renamed from: OooO00o */
    public OooOOO clone() {
        try {
            OooOOO oooOOO = (OooOOO) super.clone();
            oooOOO.o0000o0 = new ArrayList();
            oooOOO.mStartValues = new C2677OooOo0o();
            oooOOO.mEndValues = new C2677OooOo0o();
            oooOOO.mStartValuesList = null;
            oooOOO.mEndValuesList = null;
            oooOOO.mCloneParent = this;
            oooOOO.mListeners = null;
            return oooOOO;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public Animator OooO0O0(ViewGroup viewGroup, C2676OooOo0O oooOo0O, C2676OooOo0O oooOo0O2) {
        return null;
    }

    /* JADX WARNING: type inference failed for: r3v11, types: [oOOO0O0O.o00o0000.OooOO0, java.lang.Object] */
    public void OooO0OO(ViewGroup viewGroup, C2677OooOo0o oooOo0o, C2677OooOo0o oooOo0o2, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        C2676OooOo0O oooOo0O;
        View view;
        C2676OooOo0O oooOo0O2;
        Animator animator;
        C0798eyd3OXAZgV OooOO0 = OooOO0();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        OooO().getClass();
        int i2 = 0;
        while (i2 < size) {
            C2676OooOo0O oooOo0O3 = (C2676OooOo0O) arrayList.get(i2);
            C2676OooOo0O oooOo0O4 = (C2676OooOo0O) arrayList2.get(i2);
            if (oooOo0O3 != null && !oooOo0O3.eyd3OXAZgV.contains(this)) {
                oooOo0O3 = null;
            }
            if (oooOo0O4 != null && !oooOo0O4.eyd3OXAZgV.contains(this)) {
                oooOo0O4 = null;
            }
            if (!(oooOo0O3 == null && oooOo0O4 == null) && (oooOo0O3 == null || oooOo0O4 == null || OooOOOo(oooOo0O3, oooOo0O4))) {
                Animator OooO0O0 = OooO0O0(viewGroup, oooOo0O3, oooOo0O4);
                if (OooO0O0 != null) {
                    if (oooOo0O4 != null) {
                        String[] OooOOO = OooOOO();
                        view = oooOo0O4.Wja3o2vx62;
                        if (OooOOO != null && OooOOO.length > 0) {
                            oooOo0O2 = new C2676OooOo0O(view);
                            C2676OooOo0O oooOo0O5 = (C2676OooOo0O) oooOo0o2.HISPj7KHQ7.get(view);
                            if (oooOo0O5 != null) {
                                int i3 = 0;
                                while (i3 < OooOOO.length) {
                                    HashMap hashMap = oooOo0O2.HISPj7KHQ7;
                                    int i4 = size;
                                    String str = OooOOO[i3];
                                    hashMap.put(str, oooOo0O5.HISPj7KHQ7.get(str));
                                    i3++;
                                    ArrayList arrayList3 = arrayList;
                                    size = i4;
                                }
                            }
                            i = size;
                            int size2 = OooOO0.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size2) {
                                    animator = OooO0O0;
                                    break;
                                }
                                OooOO0 oooOO0 = (OooOO0) OooOO0.get((Animator) OooOO0.SJowARcXwM(i5));
                                if (oooOO0.eyd3OXAZgV != null && oooOO0.HISPj7KHQ7 == view) {
                                    if (oooOO0.Wja3o2vx62.equals(this.mName) && oooOO0.eyd3OXAZgV.equals(oooOo0O2)) {
                                        animator = null;
                                        break;
                                    }
                                }
                                i5++;
                            }
                        } else {
                            C2677OooOo0o oooOo0o3 = oooOo0o2;
                            i = size;
                            animator = OooO0O0;
                            oooOo0O2 = null;
                        }
                        OooO0O0 = animator;
                        oooOo0O = oooOo0O2;
                    } else {
                        C2677OooOo0o oooOo0o4 = oooOo0o2;
                        i = size;
                        view = oooOo0O3.Wja3o2vx62;
                        oooOo0O = null;
                    }
                    if (OooO0O0 != null) {
                        String str2 = this.mName;
                        WindowId windowId = viewGroup.getWindowId();
                        ? obj = new Object();
                        obj.HISPj7KHQ7 = view;
                        obj.Wja3o2vx62 = str2;
                        obj.eyd3OXAZgV = oooOo0O;
                        obj.DxDJysLV5r = windowId;
                        obj.BsUTWEAMAI = this;
                        obj.R7N8DF4OVS = OooO0O0;
                        OooOO0.put(OooO0O0, obj);
                        this.o0000o0.add(OooO0O0);
                    }
                    i2++;
                    size = i;
                }
            } else {
                ViewGroup viewGroup2 = viewGroup;
            }
            C2677OooOo0o oooOo0o5 = oooOo0o2;
            i = size;
            i2++;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
                OooOO0 oooOO02 = (OooOO0) OooOO0.get((Animator) this.o0000o0.get(sparseIntArray.keyAt(i6)));
                long startDelay = oooOO02.R7N8DF4OVS.getStartDelay();
                oooOO02.R7N8DF4OVS.setStartDelay(startDelay + (((long) sparseIntArray.valueAt(i6)) - Long.MAX_VALUE));
            }
        }
    }

    public final void OooO0Oo() {
        int i = this.o0000Oo - 1;
        this.o0000Oo = i;
        if (i == 0) {
            OooOOoo(this, OooOOO0.OooO0oo);
            for (int i2 = 0; i2 < this.mStartValues.eyd3OXAZgV.OyIbF7L6XB(); i2++) {
                View view = (View) this.mStartValues.eyd3OXAZgV.OooO00o(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < this.mEndValues.eyd3OXAZgV.OyIbF7L6XB(); i3++) {
                View view2 = (View) this.mEndValues.eyd3OXAZgV.OooO00o(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.o0000OoO = true;
        }
    }

    public final TimeInterpolator OooO0o() {
        return this.mInterpolator;
    }

    public final OooOO0O OooO0o0() {
        return this.mEpicenterCallback;
    }

    public final C2676OooOo0O OooO0oO(View view, boolean z) {
        C2674OooOOoo oooOOoo = this.o0000OOo;
        if (oooOOoo != null) {
            return oooOOoo.OooO0oO(view, z);
        }
        ArrayList<C2676OooOo0O> arrayList = z ? this.mStartValuesList : this.mEndValuesList;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            C2676OooOo0O oooOo0O = arrayList.get(i);
            if (oooOo0O == null) {
                return null;
            }
            if (oooOo0O.Wja3o2vx62 == view) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.mEndValuesList : this.mStartValuesList).get(i);
    }

    public final C2668OooO0oO OooO0oo() {
        return this.mPathMotion;
    }

    public final long OooOO0O() {
        return this.mStartDelay;
    }

    public final ArrayList OooOO0o() {
        return this.mTargetNames;
    }

    public String[] OooOOO() {
        return null;
    }

    public final ArrayList OooOOO0() {
        return this.mTargetTypes;
    }

    public final C2676OooOo0O OooOOOO(View view, boolean z) {
        C2674OooOOoo oooOOoo = this.o0000OOo;
        if (oooOOoo != null) {
            return oooOOoo.OooOOOO(view, z);
        }
        return (C2676OooOo0O) (z ? this.mStartValues : this.mEndValues).HISPj7KHQ7.get(view);
    }

    public boolean OooOOOo(C2676OooOo0O oooOo0O, C2676OooOo0O oooOo0O2) {
        if (oooOo0O == null || oooOo0O2 == null) {
            return false;
        }
        String[] OooOOO = OooOOO();
        if (OooOOO != null) {
            int length = OooOOO.length;
            int i = 0;
            while (i < length) {
                if (!OooOOo(oooOo0O, oooOo0O2, OooOOO[i])) {
                    i++;
                }
            }
            return false;
        }
        for (String OooOOo : oooOo0O.HISPj7KHQ7.keySet()) {
            if (OooOOo(oooOo0O, oooOo0O2, OooOOo)) {
            }
        }
        return false;
        return true;
    }

    public final boolean OooOOo0(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.mTargetIdExcludes;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.mTargetExcludes;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.mTargetTypeExcludes;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.mTargetTypeExcludes.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.mTargetNameExcludes != null) {
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            if (C1545OoooO00.R7N8DF4OVS(view) != null && this.mTargetNameExcludes.contains(C1545OoooO00.R7N8DF4OVS(view))) {
                return false;
            }
        }
        ArrayList arrayList6 = this.o0000OO;
        int size2 = arrayList6.size();
        ArrayList arrayList7 = this.o0000OOO;
        if ((size2 == 0 && arrayList7.size() == 0 && (((arrayList = this.mTargetTypes) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetNames) == null || arrayList2.isEmpty()))) || arrayList6.contains(Integer.valueOf(id)) || arrayList7.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList8 = this.mTargetNames;
        if (arrayList8 != null) {
            int i3 = C1550OoooOo0.HISPj7KHQ7;
            if (arrayList8.contains(C1545OoooO00.R7N8DF4OVS(view))) {
                return true;
            }
        }
        if (this.mTargetTypes != null) {
            for (int i4 = 0; i4 < this.mTargetTypes.size(); i4++) {
                if (this.mTargetTypes.get(i4).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void OooOOoo(OooOOO oooOOO, OooOOO0 oooOOO0) {
        OooOOO oooOOO2 = this.mCloneParent;
        if (oooOOO2 != null) {
            oooOOO2.OooOOoo(oooOOO, oooOOO0);
        }
        ArrayList<C2670OooOO0o> arrayList = this.mListeners;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.mListeners.size();
            C2670OooOO0o[] oooOO0oArr = this.mListenersCache;
            if (oooOO0oArr == null) {
                oooOO0oArr = new C2670OooOO0o[size];
            }
            this.mListenersCache = null;
            C2670OooOO0o[] oooOO0oArr2 = (C2670OooOO0o[]) this.mListeners.toArray(oooOO0oArr);
            for (int i = 0; i < size; i++) {
                oooOOO0.HISPj7KHQ7(oooOO0oArr2[i], oooOOO);
                oooOO0oArr2[i] = null;
            }
            this.mListenersCache = oooOO0oArr2;
        }
    }

    public void OooOo(View view) {
        if (this.mPaused) {
            if (!this.o0000OoO) {
                ArrayList arrayList = this.o0000Oo0;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.mAnimatorCache);
                this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.mAnimatorCache = animatorArr;
                OooOOoo(this, OooOOO0.OooOO0O);
            }
            this.mPaused = false;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: oOOO0O0O.o00o0000.OooOo0O} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOo0(android.view.ViewGroup r17) {
        /*
            r16 = this;
            r6 = r16
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.mStartValuesList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.mEndValuesList = r0
            oOOO0O0O.o00o0000.OooOo0o r0 = r6.mStartValues
            oOOO0O0O.o00o0000.OooOo0o r1 = r6.mEndValues
            oOOO0O0O.OoooOo0.eyd3OXAZgV r2 = new oOOO0O0O.OoooOo0.eyd3OXAZgV
            oOOO0O0O.OoooOo0.eyd3OXAZgV r3 = r0.HISPj7KHQ7
            r2.<init>((oOOO0O0O.OoooOo0.C0787OooOOo) r3)
            oOOO0O0O.OoooOo0.eyd3OXAZgV r3 = new oOOO0O0O.OoooOo0.eyd3OXAZgV
            oOOO0O0O.OoooOo0.eyd3OXAZgV r4 = r1.HISPj7KHQ7
            r3.<init>((oOOO0O0O.OoooOo0.C0787OooOOo) r4)
            r4 = 0
            r5 = r4
        L_0x0024:
            int[] r7 = r6.mMatchOrder
            int r8 = r7.length
            r9 = 1
            if (r5 >= r8) goto L_0x015f
            r7 = r7[r5]
            if (r7 == r9) goto L_0x0123
            r8 = 2
            if (r7 == r8) goto L_0x00d5
            r8 = 3
            if (r7 == r8) goto L_0x0087
            r8 = 4
            if (r7 == r8) goto L_0x0039
            goto L_0x015b
        L_0x0039:
            oOOO0O0O.OoooOo0.SJowARcXwM r7 = r0.eyd3OXAZgV
            int r8 = r7.OyIbF7L6XB()
            r9 = r4
        L_0x0040:
            if (r9 >= r8) goto L_0x015b
            java.lang.Object r10 = r7.OooO00o(r9)
            android.view.View r10 = (android.view.View) r10
            if (r10 == 0) goto L_0x0084
            boolean r11 = r6.OooOOo0(r10)
            if (r11 == 0) goto L_0x0084
            long r11 = r7.R7N8DF4OVS(r9)
            oOOO0O0O.OoooOo0.SJowARcXwM r13 = r1.eyd3OXAZgV
            java.lang.Object r11 = r13.DxDJysLV5r(r11)
            android.view.View r11 = (android.view.View) r11
            if (r11 == 0) goto L_0x0084
            boolean r12 = r6.OooOOo0(r11)
            if (r12 == 0) goto L_0x0084
            java.lang.Object r12 = r2.get(r10)
            oOOO0O0O.o00o0000.OooOo0O r12 = (oOOO0O0O.o00o0000.C2676OooOo0O) r12
            java.lang.Object r13 = r3.get(r11)
            oOOO0O0O.o00o0000.OooOo0O r13 = (oOOO0O0O.o00o0000.C2676OooOo0O) r13
            if (r12 == 0) goto L_0x0084
            if (r13 == 0) goto L_0x0084
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r14 = r6.mStartValuesList
            r14.add(r12)
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r12 = r6.mEndValuesList
            r12.add(r13)
            r2.remove(r10)
            r3.remove(r11)
        L_0x0084:
            int r9 = r9 + 1
            goto L_0x0040
        L_0x0087:
            android.util.SparseArray r7 = r0.Wja3o2vx62
            android.util.SparseArray r8 = r1.Wja3o2vx62
            int r9 = r7.size()
            r10 = r4
        L_0x0090:
            if (r10 >= r9) goto L_0x015b
            java.lang.Object r11 = r7.valueAt(r10)
            android.view.View r11 = (android.view.View) r11
            if (r11 == 0) goto L_0x00d2
            boolean r12 = r6.OooOOo0(r11)
            if (r12 == 0) goto L_0x00d2
            int r12 = r7.keyAt(r10)
            java.lang.Object r12 = r8.get(r12)
            android.view.View r12 = (android.view.View) r12
            if (r12 == 0) goto L_0x00d2
            boolean r13 = r6.OooOOo0(r12)
            if (r13 == 0) goto L_0x00d2
            java.lang.Object r13 = r2.get(r11)
            oOOO0O0O.o00o0000.OooOo0O r13 = (oOOO0O0O.o00o0000.C2676OooOo0O) r13
            java.lang.Object r14 = r3.get(r12)
            oOOO0O0O.o00o0000.OooOo0O r14 = (oOOO0O0O.o00o0000.C2676OooOo0O) r14
            if (r13 == 0) goto L_0x00d2
            if (r14 == 0) goto L_0x00d2
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r15 = r6.mStartValuesList
            r15.add(r13)
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r13 = r6.mEndValuesList
            r13.add(r14)
            r2.remove(r11)
            r3.remove(r12)
        L_0x00d2:
            int r10 = r10 + 1
            goto L_0x0090
        L_0x00d5:
            oOOO0O0O.OoooOo0.eyd3OXAZgV r7 = r0.DxDJysLV5r
            oOOO0O0O.OoooOo0.eyd3OXAZgV r8 = r1.DxDJysLV5r
            int r9 = r7.size()
            r10 = r4
        L_0x00de:
            if (r10 >= r9) goto L_0x015b
            java.lang.Object r11 = r7.OooO0OO(r10)
            android.view.View r11 = (android.view.View) r11
            if (r11 == 0) goto L_0x0120
            boolean r12 = r6.OooOOo0(r11)
            if (r12 == 0) goto L_0x0120
            java.lang.Object r12 = r7.SJowARcXwM(r10)
            java.lang.Object r12 = r8.get(r12)
            android.view.View r12 = (android.view.View) r12
            if (r12 == 0) goto L_0x0120
            boolean r13 = r6.OooOOo0(r12)
            if (r13 == 0) goto L_0x0120
            java.lang.Object r13 = r2.get(r11)
            oOOO0O0O.o00o0000.OooOo0O r13 = (oOOO0O0O.o00o0000.C2676OooOo0O) r13
            java.lang.Object r14 = r3.get(r12)
            oOOO0O0O.o00o0000.OooOo0O r14 = (oOOO0O0O.o00o0000.C2676OooOo0O) r14
            if (r13 == 0) goto L_0x0120
            if (r14 == 0) goto L_0x0120
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r15 = r6.mStartValuesList
            r15.add(r13)
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r13 = r6.mEndValuesList
            r13.add(r14)
            r2.remove(r11)
            r3.remove(r12)
        L_0x0120:
            int r10 = r10 + 1
            goto L_0x00de
        L_0x0123:
            int r7 = r2.size()
            int r7 = r7 - r9
        L_0x0128:
            if (r7 < 0) goto L_0x015b
            java.lang.Object r8 = r2.SJowARcXwM(r7)
            android.view.View r8 = (android.view.View) r8
            if (r8 == 0) goto L_0x0158
            boolean r9 = r6.OooOOo0(r8)
            if (r9 == 0) goto L_0x0158
            java.lang.Object r8 = r3.remove(r8)
            oOOO0O0O.o00o0000.OooOo0O r8 = (oOOO0O0O.o00o0000.C2676OooOo0O) r8
            if (r8 == 0) goto L_0x0158
            android.view.View r9 = r8.Wja3o2vx62
            boolean r9 = r6.OooOOo0(r9)
            if (r9 == 0) goto L_0x0158
            java.lang.Object r9 = r2.OooO00o(r7)
            oOOO0O0O.o00o0000.OooOo0O r9 = (oOOO0O0O.o00o0000.C2676OooOo0O) r9
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r10 = r6.mStartValuesList
            r10.add(r9)
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r9 = r6.mEndValuesList
            r9.add(r8)
        L_0x0158:
            int r7 = r7 + -1
            goto L_0x0128
        L_0x015b:
            int r5 = r5 + 1
            goto L_0x0024
        L_0x015f:
            r0 = r4
        L_0x0160:
            int r1 = r2.size()
            r5 = 0
            if (r0 >= r1) goto L_0x0182
            java.lang.Object r1 = r2.OooO0OO(r0)
            oOOO0O0O.o00o0000.OooOo0O r1 = (oOOO0O0O.o00o0000.C2676OooOo0O) r1
            android.view.View r7 = r1.Wja3o2vx62
            boolean r7 = r6.OooOOo0(r7)
            if (r7 == 0) goto L_0x017f
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r7 = r6.mStartValuesList
            r7.add(r1)
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r1 = r6.mEndValuesList
            r1.add(r5)
        L_0x017f:
            int r0 = r0 + 1
            goto L_0x0160
        L_0x0182:
            int r0 = r3.size()
            if (r4 >= r0) goto L_0x01a3
            java.lang.Object r0 = r3.OooO0OO(r4)
            oOOO0O0O.o00o0000.OooOo0O r0 = (oOOO0O0O.o00o0000.C2676OooOo0O) r0
            android.view.View r1 = r0.Wja3o2vx62
            boolean r1 = r6.OooOOo0(r1)
            if (r1 == 0) goto L_0x01a0
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r1 = r6.mEndValuesList
            r1.add(r0)
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r0 = r6.mStartValuesList
            r0.add(r5)
        L_0x01a0:
            int r4 = r4 + 1
            goto L_0x0182
        L_0x01a3:
            oOOO0O0O.OoooOo0.eyd3OXAZgV r0 = OooOO0()
            int r1 = r0.size()
            android.view.WindowId r2 = r17.getWindowId()
            int r1 = r1 - r9
        L_0x01b0:
            if (r1 < 0) goto L_0x0211
            java.lang.Object r3 = r0.SJowARcXwM(r1)
            android.animation.Animator r3 = (android.animation.Animator) r3
            if (r3 == 0) goto L_0x020e
            java.lang.Object r4 = r0.get(r3)
            oOOO0O0O.o00o0000.OooOO0 r4 = (oOOO0O0O.o00o0000.OooOO0) r4
            if (r4 == 0) goto L_0x020e
            android.view.View r5 = r4.HISPj7KHQ7
            if (r5 == 0) goto L_0x020e
            android.view.WindowId r7 = r4.DxDJysLV5r
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L_0x020e
            oOOO0O0O.o00o0000.OooOo0O r7 = r6.OooOOOO(r5, r9)
            oOOO0O0O.o00o0000.OooOo0O r8 = r6.OooO0oO(r5, r9)
            if (r7 != 0) goto L_0x01e5
            if (r8 != 0) goto L_0x01e5
            oOOO0O0O.o00o0000.OooOo0o r8 = r6.mEndValues
            oOOO0O0O.OoooOo0.eyd3OXAZgV r8 = r8.HISPj7KHQ7
            java.lang.Object r5 = r8.get(r5)
            r8 = r5
            oOOO0O0O.o00o0000.OooOo0O r8 = (oOOO0O0O.o00o0000.C2676OooOo0O) r8
        L_0x01e5:
            if (r7 != 0) goto L_0x01e9
            if (r8 == 0) goto L_0x020e
        L_0x01e9:
            oOOO0O0O.o00o0000.OooOOO r5 = r4.BsUTWEAMAI
            oOOO0O0O.o00o0000.OooOo0O r4 = r4.eyd3OXAZgV
            boolean r4 = r5.OooOOOo(r4, r8)
            if (r4 == 0) goto L_0x020e
            oOOO0O0O.o00o0000.OooOOO r4 = r5.OooO()
            r4.getClass()
            boolean r4 = r3.isRunning()
            if (r4 != 0) goto L_0x020b
            boolean r4 = r3.isStarted()
            if (r4 == 0) goto L_0x0207
            goto L_0x020b
        L_0x0207:
            r0.remove(r3)
            goto L_0x020e
        L_0x020b:
            r3.cancel()
        L_0x020e:
            int r1 = r1 + -1
            goto L_0x01b0
        L_0x0211:
            oOOO0O0O.o00o0000.OooOo0o r2 = r6.mStartValues
            oOOO0O0O.o00o0000.OooOo0o r3 = r6.mEndValues
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r4 = r6.mStartValuesList
            java.util.ArrayList<oOOO0O0O.o00o0000.OooOo0O> r5 = r6.mEndValuesList
            r0 = r16
            r1 = r17
            r0.OooO0OO(r1, r2, r3, r4, r5)
            r16.OooOoO0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0000.OooOOO.OooOo0(android.view.ViewGroup):void");
    }

    public void OooOo00(View view) {
        if (!this.o0000OoO) {
            ArrayList arrayList = this.o0000Oo0;
            int size = arrayList.size();
            Animator[] animatorArr = (Animator[]) arrayList.toArray(this.mAnimatorCache);
            this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
            for (int i = size - 1; i >= 0; i--) {
                Animator animator = animatorArr[i];
                animatorArr[i] = null;
                animator.pause();
            }
            this.mAnimatorCache = animatorArr;
            OooOOoo(this, OooOOO0.OooOO0);
            this.mPaused = true;
        }
    }

    public OooOOO OooOo0O(C2670OooOO0o oooOO0o) {
        OooOOO oooOOO;
        ArrayList<C2670OooOO0o> arrayList = this.mListeners;
        if (arrayList == null) {
            return this;
        }
        if (!arrayList.remove(oooOO0o) && (oooOOO = this.mCloneParent) != null) {
            oooOOO.OooOo0O(oooOO0o);
        }
        if (this.mListeners.size() == 0) {
            this.mListeners = null;
        }
        return this;
    }

    public void OooOo0o(View view) {
        this.o0000OOO.remove(view);
    }

    public void OooOoO(long j) {
        this.o0000OO0 = j;
    }

    public void OooOoO0() {
        Oooo00o();
        C0798eyd3OXAZgV OooOO0 = OooOO0();
        Iterator it2 = this.o0000o0.iterator();
        while (it2.hasNext()) {
            Animator animator = (Animator) it2.next();
            if (OooOO0.containsKey(animator)) {
                Oooo00o();
                if (animator != null) {
                    animator.addListener(new SJowARcXwM(5, (Object) this, (Object) OooOO0));
                    long j = this.o0000OO0;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.mStartDelay;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.mInterpolator;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new C0385OooOo0O(this, 4));
                    animator.start();
                }
            }
        }
        this.o0000o0.clear();
        OooO0Oo();
    }

    public void OooOoOO(OooOO0O oooOO0O) {
        this.mEpicenterCallback = oooOO0O;
    }

    public void OooOoo(C2668OooO0oO oooO0oO) {
        if (oooO0oO == null) {
            this.mPathMotion = STRAIGHT_PATH_MOTION;
        } else {
            this.mPathMotion = oooO0oO;
        }
    }

    public void OooOoo0(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
    }

    public void OooOooO() {
    }

    public void OooOooo(long j) {
        this.mStartDelay = j;
    }

    public String Oooo0(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.o0000OO0 != -1) {
            sb.append("dur(");
            sb.append(this.o0000OO0);
            sb.append(") ");
        }
        if (this.mStartDelay != -1) {
            sb.append("dly(");
            sb.append(this.mStartDelay);
            sb.append(") ");
        }
        if (this.mInterpolator != null) {
            sb.append("interp(");
            sb.append(this.mInterpolator);
            sb.append(") ");
        }
        ArrayList arrayList = this.o0000OO;
        int size = arrayList.size();
        ArrayList arrayList2 = this.o0000OOO;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public final void Oooo00o() {
        if (this.o0000Oo == 0) {
            OooOOoo(this, OooOOO0.OooO0oO);
            this.o0000OoO = false;
        }
        this.o0000Oo++;
    }

    public final void OyIbF7L6XB(boolean z) {
        if (z) {
            this.mStartValues.HISPj7KHQ7.clear();
            this.mStartValues.Wja3o2vx62.clear();
            this.mStartValues.eyd3OXAZgV.HISPj7KHQ7();
            return;
        }
        this.mEndValues.HISPj7KHQ7.clear();
        this.mEndValues.Wja3o2vx62.clear();
        this.mEndValues.eyd3OXAZgV.HISPj7KHQ7();
    }

    public void R7N8DF4OVS(C2676OooOo0O oooOo0O) {
    }

    public final void SJowARcXwM(ViewGroup viewGroup, boolean z) {
        C0798eyd3OXAZgV eyd3oxazgv;
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        OyIbF7L6XB(z);
        ArrayList arrayList3 = this.o0000OO;
        int size = arrayList3.size();
        ArrayList arrayList4 = this.o0000OOO;
        if ((size > 0 || arrayList4.size() > 0) && (((arrayList = this.mTargetNames) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetTypes) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < arrayList3.size(); i++) {
                View findViewById = viewGroup.findViewById(((Integer) arrayList3.get(i)).intValue());
                if (findViewById != null) {
                    C2676OooOo0O oooOo0O = new C2676OooOo0O(findViewById);
                    if (z) {
                        cWbN6pumKk(oooOo0O);
                    } else {
                        DxDJysLV5r(oooOo0O);
                    }
                    oooOo0O.eyd3OXAZgV.add(this);
                    R7N8DF4OVS(oooOo0O);
                    if (z) {
                        eyd3OXAZgV(this.mStartValues, findViewById, oooOo0O);
                    } else {
                        eyd3OXAZgV(this.mEndValues, findViewById, oooOo0O);
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                View view = (View) arrayList4.get(i2);
                C2676OooOo0O oooOo0O2 = new C2676OooOo0O(view);
                if (z) {
                    cWbN6pumKk(oooOo0O2);
                } else {
                    DxDJysLV5r(oooOo0O2);
                }
                oooOo0O2.eyd3OXAZgV.add(this);
                R7N8DF4OVS(oooOo0O2);
                if (z) {
                    eyd3OXAZgV(this.mStartValues, view, oooOo0O2);
                } else {
                    eyd3OXAZgV(this.mEndValues, view, oooOo0O2);
                }
            }
        } else {
            BsUTWEAMAI(viewGroup, z);
        }
        if (!z && (eyd3oxazgv = this.mNameOverrides) != null) {
            int size2 = eyd3oxazgv.size();
            ArrayList arrayList5 = new ArrayList(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList5.add((View) this.mStartValues.DxDJysLV5r.remove((String) this.mNameOverrides.SJowARcXwM(i3)));
            }
            for (int i4 = 0; i4 < size2; i4++) {
                View view2 = (View) arrayList5.get(i4);
                if (view2 != null) {
                    this.mStartValues.DxDJysLV5r.put((String) this.mNameOverrides.OooO0OO(i4), view2);
                }
            }
        }
    }

    public void Wja3o2vx62(View view) {
        this.o0000OOO.add(view);
    }

    public abstract void cWbN6pumKk(C2676OooOo0O oooOo0O);

    public void cancel() {
        ArrayList arrayList = this.o0000Oo0;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.mAnimatorCache = animatorArr;
        OooOOoo(this, OooOOO0.OooO);
    }

    public final String toString() {
        return Oooo0("");
    }
}
