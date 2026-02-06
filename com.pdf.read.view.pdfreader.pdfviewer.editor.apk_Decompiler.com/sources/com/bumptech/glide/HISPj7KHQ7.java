package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3594BsUTWEAMAI;
import oOOO0O0O.o0O000oo.C3597OooO00o;
import oOOO0O0O.o0O000oo.C3601OooO0o0;
import oOOO0O0O.o0O000oo.C3602OyIbF7L6XB;
import oOOO0O0O.o0O000oo.C3603R7N8DF4OVS;
import oOOO0O0O.o0O000oo.C3604SJowARcXwM;
import oOOO0O0O.o0O000oo.C3605Wja3o2vx62;
import oOOO0O0O.o0O00OO.OooOOO;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0O00Oo.C3641OooO0O0;
import oOOO0O0O.o0O00Oo.C3643OooO0Oo;
import oOOO0O0O.o0O00OoO.C3654HISPj7KHQ7;
import oOOO0O0O.o0O0O0Oo.C3756OooO0oo;
import oOOO0O0O.o0O0O0Oo.eyd3OXAZgV;
import oOOO0O0O.o0O0O0oo.C3777cWbN6pumKk;
import oOOO0O0O.o0O0OO0O.OooO0O0;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class HISPj7KHQ7 implements ComponentCallbacks2 {
    private static final String DEFAULT_DISK_CACHE_DIR = "image_manager_disk_cache";
    private static final String DESTROYED_ACTIVITY_WARNING = "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).";
    private static final String TAG = "Glide";
    private static volatile HISPj7KHQ7 glide;
    private static volatile boolean isInitializing;
    private final Wja3o2vx62 arrayPool;
    private final DxDJysLV5r bitmapPool;
    @Nullable
    private C3654HISPj7KHQ7 bitmapPreFiller;
    private final eyd3OXAZgV connectivityMonitorFactory;
    private final C3605Wja3o2vx62 defaultRequestOptionsFactory;
    private final OooOOO engine;
    private final C3603R7N8DF4OVS glideContext;
    private final List<C3601OooO0o0> managers = new ArrayList();
    private final C3643OooO0Oo memoryCache;
    private MemoryCategory memoryCategory = MemoryCategory.NORMAL;
    private final C3756OooO0oo requestManagerRetriever;

    /* JADX WARNING: type inference failed for: r6v0, types: [oOOO0O0O.o0O0O0oo.BsUTWEAMAI, java.lang.Object] */
    public HISPj7KHQ7(Context context, OooOOO oooOOO, C3643OooO0Oo oooO0Oo, DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62, C3756OooO0oo oooO0oo, eyd3OXAZgV eyd3oxazgv, int i, C3605Wja3o2vx62 wja3o2vx622, Map map, List list, ArrayList arrayList, C8275HISPj7KHQ7 hISPj7KHQ7, C3604SJowARcXwM sJowARcXwM) {
        this.engine = oooOOO;
        this.bitmapPool = dxDJysLV5r;
        this.arrayPool = wja3o2vx62;
        this.memoryCache = oooO0Oo;
        this.requestManagerRetriever = oooO0oo;
        this.connectivityMonitorFactory = eyd3oxazgv;
        this.defaultRequestOptionsFactory = wja3o2vx622;
        this.glideContext = new C3603R7N8DF4OVS(context, wja3o2vx62, new C3597OooO00o(this, arrayList, hISPj7KHQ7), new Object(), wja3o2vx622, map, list, oooOOO, sJowARcXwM, i);
    }

    /* JADX INFO: finally extract failed */
    public static HISPj7KHQ7 HISPj7KHQ7(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (glide == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(new Class[]{Context.class}).newInstance(new Object[]{context.getApplicationContext().getApplicationContext()});
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable(TAG, 5)) {
                    Log.w(TAG, "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
                generatedAppGlideModule = null;
            } catch (InstantiationException e) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
            } catch (IllegalAccessException e2) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
            } catch (NoSuchMethodException e3) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
            }
            synchronized (HISPj7KHQ7.class) {
                if (glide == null) {
                    if (!isInitializing) {
                        isInitializing = true;
                        try {
                            SJowARcXwM(context, generatedAppGlideModule);
                            isInitializing = false;
                        } catch (Throwable th) {
                            isInitializing = false;
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                }
            }
        }
        return glide;
    }

    public static C3601OooO0o0 OooO0OO(Context context) {
        C8368OooOo0o.OooOOo0(context, DESTROYED_ACTIVITY_WARNING);
        return HISPj7KHQ7(context).requestManagerRetriever.Wja3o2vx62(context);
    }

    public static void SJowARcXwM(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        C3594BsUTWEAMAI bsUTWEAMAI = new C3594BsUTWEAMAI();
        Context applicationContext = context.getApplicationContext();
        Collections.emptyList();
        ArrayList HISPj7KHQ7 = new oOOO0O0O.o0O0O0o0.HISPj7KHQ7(applicationContext).HISPj7KHQ7();
        if (generatedAppGlideModule != null && !new HashSet().isEmpty()) {
            new HashSet();
            Iterator it2 = HISPj7KHQ7.iterator();
            if (it2.hasNext()) {
                C2371HISPj7KHQ7.OooOo00(it2.next());
                throw null;
            }
        }
        if (Log.isLoggable(TAG, 3)) {
            Iterator it3 = HISPj7KHQ7.iterator();
            if (it3.hasNext()) {
                C2371HISPj7KHQ7.OooOo00(it3.next());
                throw null;
            }
        }
        bsUTWEAMAI.Wja3o2vx62();
        Iterator it4 = HISPj7KHQ7.iterator();
        if (!it4.hasNext()) {
            HISPj7KHQ7 HISPj7KHQ72 = bsUTWEAMAI.HISPj7KHQ7(applicationContext, HISPj7KHQ7, generatedAppGlideModule);
            applicationContext.registerComponentCallbacks(HISPj7KHQ72);
            glide = HISPj7KHQ72;
            return;
        }
        C2371HISPj7KHQ7.OooOo00(it4.next());
        throw null;
    }

    public final Context BsUTWEAMAI() {
        return this.glideContext.getBaseContext();
    }

    public final eyd3OXAZgV DxDJysLV5r() {
        return this.connectivityMonitorFactory;
    }

    public final boolean OooO00o(C3777cWbN6pumKk cwbn6pumkk) {
        synchronized (this.managers) {
            try {
                for (C3601OooO0o0 OooO00o : this.managers) {
                    if (OooO00o.OooO00o(cwbn6pumkk)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0O0(C3601OooO0o0 oooO0o0) {
        synchronized (this.managers) {
            try {
                if (this.managers.contains(oooO0o0)) {
                    this.managers.remove(oooO0o0);
                } else {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OyIbF7L6XB(C3601OooO0o0 oooO0o0) {
        synchronized (this.managers) {
            try {
                if (!this.managers.contains(oooO0o0)) {
                    this.managers.add(oooO0o0);
                } else {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C3603R7N8DF4OVS R7N8DF4OVS() {
        return this.glideContext;
    }

    public final Wja3o2vx62 Wja3o2vx62() {
        return this.arrayPool;
    }

    public final C3602OyIbF7L6XB cWbN6pumKk() {
        return this.glideContext.OyIbF7L6XB();
    }

    public final DxDJysLV5r eyd3OXAZgV() {
        return this.bitmapPool;
    }

    public final void onConfigurationChanged(Configuration configuration) {
    }

    public final void onLowMemory() {
        OooO0o.HISPj7KHQ7();
        ((OooO0O0) this.memoryCache).cWbN6pumKk(0);
        this.bitmapPool.OooOO0o();
        oOOO0O0O.o0O00OOO.OooO0O0 oooO0O0 = (oOOO0O0O.o0O00OOO.OooO0O0) this.arrayPool;
        synchronized (oooO0O0) {
            oooO0O0.Wja3o2vx62(0);
        }
    }

    public final void onTrimMemory(int i) {
        OooO0o.HISPj7KHQ7();
        synchronized (this.managers) {
            try {
                for (C3601OooO0o0 onTrimMemory : this.managers) {
                    onTrimMemory.onTrimMemory(i);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        C3641OooO0O0 oooO0O0 = (C3641OooO0O0) this.memoryCache;
        oooO0O0.getClass();
        if (i >= 40) {
            oooO0O0.cWbN6pumKk(0);
        } else if (i >= 20 || i == 15) {
            oooO0O0.cWbN6pumKk(oooO0O0.Wja3o2vx62() / 2);
        }
        this.bitmapPool.eyd3OXAZgV(i);
        ((oOOO0O0O.o0O00OOO.OooO0O0) this.arrayPool).OyIbF7L6XB(i);
    }
}
