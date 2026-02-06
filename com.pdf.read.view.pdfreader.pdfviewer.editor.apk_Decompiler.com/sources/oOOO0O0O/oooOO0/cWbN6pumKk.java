package oOOO0O0O.OooOO0;

import android.animation.Animator;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.supportv1.v4.app.Fragment$InstantiationException;
import android.supportv1.v4.app.FragmentActivity;
import android.supportv1.v4.util.SimpleArrayMap;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import oOOO0O0O.OooOo0.C0435BsUTWEAMAI;
import oOOO0O0O.R7N8DF4OVS.BsUTWEAMAI;
import oOOO0O0O.R7N8DF4OVS.DxDJysLV5r;
import oOOO0O0O.R7N8DF4OVS.HISPj7KHQ7;
import oOOO0O0O.R7N8DF4OVS.OooO00o;
import oOOO0O0O.R7N8DF4OVS.OooO0O0;
import oOOO0O0O.R7N8DF4OVS.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class cWbN6pumKk implements Wja3o2vx62, OooO0O0, ComponentCallbacks, View.OnCreateContextMenuListener {
    public static final Object o000OoOo = new Object();
    private static final SimpleArrayMap<String, Class<?>> sClassMap = new SimpleArrayMap<>();
    public OooO0OO o000;
    public R7N8DF4OVS o0000OO;
    public boolean o0000OO0;
    public Bundle o0000OOO;
    public int o0000OOo;
    public android.supportv1.v4.app.Wja3o2vx62 o0000Oo;
    public boolean o0000Oo0;
    public C0408OooOO0o o0000OoO;
    public boolean o0000o;
    public ViewGroup o0000o0;
    public int o0000o0O;
    public boolean o0000o0o;
    public int o0000oO0;
    public android.supportv1.v4.app.Wja3o2vx62 o0000oOO;
    public boolean o0000oOo;
    public boolean o0000oo0;
    public boolean o0000ooO;
    public int o000O = 0;
    public float o000O0;
    public cWbN6pumKk o000O00;
    public boolean o000O000;
    public boolean o000O00O;
    public boolean o000O0O;
    public boolean o000O0O0;
    public boolean o000O0Oo;
    public View o000O0o;
    public boolean o000O0o0;
    public Bundle o000O0oO;
    public SparseArray o000O0oo;
    public String o000OO00;
    public boolean o000OO0O;
    public int o000OO0o = -1;
    public int o000OOO;
    public boolean o000OOo0 = true;
    public View o000OOoO;
    public OooO00o o000Oo;
    public final DxDJysLV5r o000Oo0 = new DxDJysLV5r(this);
    public BsUTWEAMAI o000Oo00;
    public final BsUTWEAMAI o000Oo0O = new HISPj7KHQ7();
    public DxDJysLV5r o000Oo0o;
    public int o000OoO = -1;
    public String o000OoOO;
    public boolean o000Ooo;
    public cWbN6pumKk o0OoO0o;

    public static cWbN6pumKk R7N8DF4OVS(Context context, String str, Bundle bundle) {
        try {
            SimpleArrayMap<String, Class<?>> simpleArrayMap = sClassMap;
            Class<?> cls = (Class) simpleArrayMap.get(str);
            if (cls == null) {
                cls = context.getClassLoader().loadClass(str);
                simpleArrayMap.put(str, cls);
            }
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) cls.getConstructor((Class[]) null).newInstance((Object[]) null);
            if (bundle != null) {
                bundle.setClassLoader(cwbn6pumkk.getClass().getClassLoader());
                if (cwbn6pumkk.o000OoO >= 0) {
                    android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62 = cwbn6pumkk.o0000oOO;
                    if (wja3o2vx62 != null) {
                        if (wja3o2vx62.o000O0O || wja3o2vx62.o000Oo0) {
                            throw new IllegalStateException("Fragment already active and state has been saved");
                        }
                    }
                }
                cwbn6pumkk.o0000OOO = bundle;
            }
            return cwbn6pumkk;
        } catch (ClassNotFoundException e) {
            throw new Fragment$InstantiationException(C2371HISPj7KHQ7.OooOOO0("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public").toString(), e);
        } catch (InstantiationException e2) {
            throw new Fragment$InstantiationException(C2371HISPj7KHQ7.OooOOO0("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public").toString(), e2);
        } catch (IllegalAccessException e3) {
            throw new Fragment$InstantiationException(C2371HISPj7KHQ7.OooOOO0("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public").toString(), e3);
        } catch (NoSuchMethodException e4) {
            throw new Fragment$InstantiationException(C2371HISPj7KHQ7.OooOOO0("Unable to instantiate fragment ", str, ": could not find Fragment constructor").toString(), e4);
        } catch (InvocationTargetException e5) {
            throw new Fragment$InstantiationException(C2371HISPj7KHQ7.OooOOO0("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception").toString(), e5);
        }
    }

    public static boolean SJowARcXwM(Context context, String str) {
        try {
            SimpleArrayMap<String, Class<?>> simpleArrayMap = sClassMap;
            Class<?> cls = (Class) simpleArrayMap.get(str);
            if (cls == null) {
                cls = context.getClassLoader().loadClass(str);
                simpleArrayMap.put(str, cls);
            }
            return cWbN6pumKk.class.isAssignableFrom(cls);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final View BsUTWEAMAI() {
        return this.o000OOoO;
    }

    public final Context DxDJysLV5r() {
        OooO0OO oooO0OO = this.o000;
        if (oooO0OO == null) {
            return null;
        }
        return oooO0OO.BsUTWEAMAI();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.OooOO0.R7N8DF4OVS] */
    public final R7N8DF4OVS HISPj7KHQ7() {
        if (this.o0000OO == null) {
            ? obj = new Object();
            Object obj2 = o000OoOo;
            obj.SJowARcXwM = obj2;
            obj.cWbN6pumKk = obj2;
            obj.OyIbF7L6XB = obj2;
            this.o0000OO = obj;
        }
        return this.o0000OO;
    }

    public final void OooO() {
        this.o0000Oo0 = true;
        android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62 = this.o0000Oo;
        if (wja3o2vx62 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = wja3o2vx62.o0000OOO;
                if (i < arrayList.size()) {
                    cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(i);
                    if (cwbn6pumkk != null) {
                        cwbn6pumkk.OooO();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void OooO00o(Bundle bundle) {
        this.o0000Oo0 = true;
        OooOOOo(bundle);
        android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62 = this.o0000Oo;
        if (wja3o2vx62 != null && wja3o2vx62.o0000o0O < 1) {
            wja3o2vx62.o000O0O = false;
            wja3o2vx62.o000Oo0 = false;
            wja3o2vx62.OooOo0O(1);
        }
    }

    public View OooO0O0(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public abstract void OooO0OO();

    public abstract void OooO0Oo(int i, String[] strArr, int[] iArr);

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.o0000Oo;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO0o() {
        /*
            r1 = this;
            boolean r0 = r1.o0000oo0
            if (r0 != 0) goto L_0x0010
            android.supportv1.v4.app.Wja3o2vx62 r0 = r1.o0000Oo
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.OooO0O0()
            if (r0 == 0) goto L_0x0010
            r0 = 1
            return r0
        L_0x0010:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOO0.cWbN6pumKk.OooO0o():boolean");
    }

    public final void OooO0o0() {
        this.o0000Oo0 = true;
        android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62 = this.o0000Oo;
        if (wja3o2vx62 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = wja3o2vx62.o0000OOO;
                if (i < arrayList.size()) {
                    cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(i);
                    if (cwbn6pumkk != null) {
                        cwbn6pumkk.OooO0o0();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void OooO0oO(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62 = this.o0000Oo;
        if (wja3o2vx62 != null) {
            wja3o2vx62.Oooo0o();
        }
        this.o000O00O = true;
        this.o000Oo00 = new BsUTWEAMAI(this);
        this.o000Oo0o = null;
        View OooO0O0 = OooO0O0(layoutInflater, viewGroup);
        this.o000OOoO = OooO0O0;
        if (OooO0O0 != null) {
            this.o000Oo00.getLifecycle();
            this.o000Oo0O.BsUTWEAMAI(this.o000Oo00);
        } else if (this.o000Oo0o == null) {
            this.o000Oo00 = null;
        } else {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
    }

    public final LayoutInflater OooO0oo() {
        OooO0OO oooO0OO = this.o000;
        if (oooO0OO != null) {
            FragmentActivity fragmentActivity = ((OyIbF7L6XB) oooO0OO).o0000OOO;
            LayoutInflater cloneInContext = fragmentActivity.getLayoutInflater().cloneInContext(fragmentActivity);
            if (this.o0000Oo == null) {
                cWbN6pumKk();
                int i = this.o000O;
                if (i >= 4) {
                    android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62 = this.o0000Oo;
                    wja3o2vx62.o000O0O = false;
                    wja3o2vx62.o000Oo0 = false;
                    wja3o2vx62.OooOo0O(4);
                } else if (i >= 3) {
                    android.supportv1.v4.app.Wja3o2vx62 wja3o2vx622 = this.o0000Oo;
                    wja3o2vx622.o000O0O = false;
                    wja3o2vx622.o000Oo0 = false;
                    wja3o2vx622.OooOo0O(3);
                } else if (i >= 2) {
                    android.supportv1.v4.app.Wja3o2vx62 wja3o2vx623 = this.o0000Oo;
                    wja3o2vx623.o000O0O = false;
                    wja3o2vx623.o000Oo0 = false;
                    wja3o2vx623.OooOo0O(2);
                } else if (i >= 1) {
                    android.supportv1.v4.app.Wja3o2vx62 wja3o2vx624 = this.o0000Oo;
                    wja3o2vx624.o000O0O = false;
                    wja3o2vx624.o000Oo0 = false;
                    wja3o2vx624.OooOo0O(1);
                }
            }
            android.supportv1.v4.app.Wja3o2vx62 wja3o2vx625 = this.o0000Oo;
            wja3o2vx625.getClass();
            cloneInContext.setFactory2(wja3o2vx625);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public final void OooOO0(boolean z) {
        android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62 = this.o0000Oo;
        if (wja3o2vx62 != null) {
            ArrayList arrayList = wja3o2vx62.o0000OOO;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(size);
                if (cwbn6pumkk != null) {
                    cwbn6pumkk.OooOO0(z);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.o0000Oo;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOO0O() {
        /*
            r1 = this;
            boolean r0 = r1.o0000oo0
            if (r0 != 0) goto L_0x0010
            android.supportv1.v4.app.Wja3o2vx62 r0 = r1.o0000Oo
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.OooOOoo()
            if (r0 == 0) goto L_0x0010
            r0 = 1
            return r0
        L_0x0010:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOO0.cWbN6pumKk.OooOO0O():boolean");
    }

    public final void OooOO0o() {
        android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62;
        if (!this.o0000oo0 && (wja3o2vx62 = this.o0000Oo) != null) {
            wja3o2vx62.OooOo00();
        }
    }

    public final boolean OooOOO() {
        android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62;
        if (this.o0000oo0 || (wja3o2vx62 = this.o0000Oo) == null) {
            return false;
        }
        return wja3o2vx62.OooOo0();
    }

    public final void OooOOO0(boolean z) {
        android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62 = this.o0000Oo;
        if (wja3o2vx62 != null) {
            ArrayList arrayList = wja3o2vx62.o0000OOO;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(size);
                if (cwbn6pumkk != null) {
                    cwbn6pumkk.OooOOO0(z);
                }
            }
        }
    }

    public final void OooOOOO(Bundle bundle) {
        Parcelable OoooO0;
        android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62 = this.o0000Oo;
        if (wja3o2vx62 != null && (OoooO0 = wja3o2vx62.OoooO0()) != null) {
            bundle.putParcelable("android:support:fragments", OoooO0);
        }
    }

    public final void OooOOOo(Bundle bundle) {
        Parcelable parcelable;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            if (this.o0000Oo == null) {
                cWbN6pumKk();
            }
            this.o0000Oo.OoooO00(parcelable, this.o0000OoO);
            this.o0000OoO = null;
            android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62 = this.o0000Oo;
            wja3o2vx62.o000O0O = false;
            wja3o2vx62.o000Oo0 = false;
            wja3o2vx62.OooOo0O(1);
        }
    }

    public final void OooOOo(int i, cWbN6pumKk cwbn6pumkk) {
        String str;
        this.o000OoO = i;
        StringBuilder sb = new StringBuilder();
        if (cwbn6pumkk != null) {
            sb.append(cwbn6pumkk.o000OoOO);
            str = ":";
        } else {
            str = "android:fragment:";
        }
        sb.append(str);
        sb.append(this.o000OoO);
        this.o000OoOO = sb.toString();
    }

    public final void OooOOo0(boolean z) {
        HISPj7KHQ7().eyd3OXAZgV = z;
    }

    public final void OooOOoo(int i) {
        if (this.o0000OO != null || i != 0) {
            HISPj7KHQ7().DxDJysLV5r = i;
        }
    }

    public abstract void OyIbF7L6XB(int i, int i2, Intent intent);

    public final View Wja3o2vx62() {
        R7N8DF4OVS r7n8df4ovs = this.o0000OO;
        if (r7n8df4ovs == null) {
            return null;
        }
        return r7n8df4ovs.HISPj7KHQ7;
    }

    public final void cWbN6pumKk() {
        if (this.o000 != null) {
            android.supportv1.v4.app.Wja3o2vx62 wja3o2vx62 = new android.supportv1.v4.app.Wja3o2vx62();
            this.o0000Oo = wja3o2vx62;
            OooO0OO oooO0OO = this.o000;
            DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(this);
            if (wja3o2vx62.o0000oOo == null) {
                wja3o2vx62.o0000oOo = oooO0OO;
                wja3o2vx62.o0000OoO = dxDJysLV5r;
                wja3o2vx62.o0000ooO = this;
                return;
            }
            throw new IllegalStateException("Already attached");
        }
        throw new IllegalStateException("Fragment has not been attached yet.");
    }

    public final Animator eyd3OXAZgV() {
        R7N8DF4OVS r7n8df4ovs = this.o0000OO;
        if (r7n8df4ovs == null) {
            return null;
        }
        return r7n8df4ovs.Wja3o2vx62;
    }

    public final DxDJysLV5r getLifecycle() {
        return this.o000Oo0;
    }

    public final OooO00o getViewModelStore() {
        if (DxDJysLV5r() != null) {
            if (this.o000Oo == null) {
                this.o000Oo = new OooO00o();
            }
            return this.o000Oo;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public final void onConfigurationChanged(Configuration configuration) {
        this.o0000Oo0 = true;
    }

    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        OooO0OO oooO0OO = this.o000;
        (oooO0OO == null ? null : (FragmentActivity) oooO0OO.DxDJysLV5r()).onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public final void onLowMemory() {
        this.o0000Oo0 = true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        C0435BsUTWEAMAI.eyd3OXAZgV(this, sb);
        if (this.o000OoO >= 0) {
            sb.append(" #");
            sb.append(this.o000OoO);
        }
        if (this.o0000oO0 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.o0000oO0));
        }
        if (this.o000OO00 != null) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb.append(this.o000OO00);
        }
        sb.append('}');
        return sb.toString();
    }
}
