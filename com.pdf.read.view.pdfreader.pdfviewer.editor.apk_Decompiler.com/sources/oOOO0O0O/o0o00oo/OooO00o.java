package oOOO0O0O.o0O00OO;

import com.bumptech.glide.Priority;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0O000oo.C3603R7N8DF4OVS;
import oOOO0O0O.o0O00O0o.cWbN6pumKk;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0O00Oo.C3651Wja3o2vx62;
import oOOO0O0O.o0O00Ooo.C3679OooOoo;
import oOOO0O0O.o0O00Ooo.C3681OooOooO;
import oOOO0O0O.o0O00o0O.C3717eyd3OXAZgV;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.o0OoO00O.C4726HISPj7KHQ7;
import oOOO0O0O.o0OoO00O.C4727OooO00o;
import oOOO0O0O.o0OoO00O.C4728OooO0O0;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

public final class OooO00o {
    private final List<C4724BsUTWEAMAI> cacheKeys = new ArrayList();
    private C3613OooO0o0 diskCacheProvider;
    private OooO diskCacheStrategy;
    private C3603R7N8DF4OVS glideContext;
    private int height;
    private boolean isCacheKeysSet;
    private boolean isLoadDataSet;
    private boolean isScaleOnlyOrNoTransform;
    private boolean isTransformationRequired;
    private final List<C3679OooOoo> loadData = new ArrayList();
    private Object model;
    private C4731SJowARcXwM options;
    private Priority priority;
    private Class<?> resourceClass;
    private C4724BsUTWEAMAI signature;
    private Class<Object> transcodeClass;
    private Map<Class<?>, C4728OooO0O0> transformations;
    private int width;

    public final OooO BsUTWEAMAI() {
        return this.diskCacheStrategy;
    }

    public final C3651Wja3o2vx62 DxDJysLV5r() {
        return ((C3616OooOO0o) this.diskCacheProvider).HISPj7KHQ7();
    }

    public final void HISPj7KHQ7() {
        this.glideContext = null;
        this.model = null;
        this.signature = null;
        this.resourceClass = null;
        this.transcodeClass = null;
        this.options = null;
        this.priority = null;
        this.transformations = null;
        this.diskCacheStrategy = null;
        this.loadData.clear();
        this.isLoadDataSet = false;
        this.cacheKeys.clear();
        this.isCacheKeysSet = false;
    }

    public final Class OooO() {
        return this.transcodeClass;
    }

    public final List OooO00o(File file) {
        return this.glideContext.OyIbF7L6XB().cWbN6pumKk(file);
    }

    public final C4731SJowARcXwM OooO0O0() {
        return this.options;
    }

    public final Priority OooO0OO() {
        return this.priority;
    }

    public final List OooO0Oo() {
        return this.glideContext.OyIbF7L6XB().SJowARcXwM(this.model.getClass(), this.resourceClass, this.transcodeClass);
    }

    public final cWbN6pumKk OooO0o(Object obj) {
        return this.glideContext.OyIbF7L6XB().OooO00o(obj);
    }

    public final C4727OooO00o OooO0o0(C3627OooOoo oooOoo) {
        return this.glideContext.OyIbF7L6XB().OyIbF7L6XB(oooOoo);
    }

    public final C4724BsUTWEAMAI OooO0oO() {
        return this.signature;
    }

    public final C4726HISPj7KHQ7 OooO0oo(Object obj) {
        return this.glideContext.OyIbF7L6XB().OooO0O0(obj);
    }

    public final C4728OooO0O0 OooOO0(Class cls) {
        C4728OooO0O0 oooO0O0 = this.transformations.get(cls);
        if (oooO0O0 == null) {
            Iterator<Map.Entry<Class<?>, C4728OooO0O0>> it2 = this.transformations.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry next = it2.next();
                if (((Class) next.getKey()).isAssignableFrom(cls)) {
                    oooO0O0 = (C4728OooO0O0) next.getValue();
                    break;
                }
            }
        }
        if (oooO0O0 != null) {
            return oooO0O0;
        }
        if (!this.transformations.isEmpty() || !this.isTransformationRequired) {
            return C3717eyd3OXAZgV.eyd3OXAZgV();
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO00o(cls, "Missing transformation for ", ". If you wish to ignore unknown resource types, use the optional transformation methods."));
    }

    public final int OooOO0O() {
        return this.width;
    }

    public final void OooOO0o(C3603R7N8DF4OVS r7n8df4ovs, Object obj, C4724BsUTWEAMAI bsUTWEAMAI, int i, int i2, OooO oooO, Class cls, Class cls2, Priority priority2, C4731SJowARcXwM sJowARcXwM, Map map, boolean z, boolean z2, C3613OooO0o0 oooO0o0) {
        this.glideContext = r7n8df4ovs;
        this.model = obj;
        this.signature = bsUTWEAMAI;
        this.width = i;
        this.height = i2;
        this.diskCacheStrategy = oooO;
        this.resourceClass = cls;
        this.diskCacheProvider = oooO0o0;
        this.transcodeClass = cls2;
        this.priority = priority2;
        this.options = sJowARcXwM;
        this.transformations = map;
        this.isTransformationRequired = z;
        this.isScaleOnlyOrNoTransform = z2;
    }

    public final boolean OooOOO() {
        return this.isScaleOnlyOrNoTransform;
    }

    public final boolean OooOOO0(C3627OooOoo oooOoo) {
        return this.glideContext.OyIbF7L6XB().OooO0OO(oooOoo);
    }

    public final Class OyIbF7L6XB() {
        return this.model.getClass();
    }

    public final int R7N8DF4OVS() {
        return this.height;
    }

    public final C3626OooOoOO SJowARcXwM(Class cls) {
        return this.glideContext.OyIbF7L6XB().R7N8DF4OVS(cls, this.resourceClass, this.transcodeClass);
    }

    public final Wja3o2vx62 Wja3o2vx62() {
        return this.glideContext.Wja3o2vx62();
    }

    public final List cWbN6pumKk() {
        if (!this.isLoadDataSet) {
            this.isLoadDataSet = true;
            this.loadData.clear();
            List cWbN6pumKk = this.glideContext.OyIbF7L6XB().cWbN6pumKk(this.model);
            int size = cWbN6pumKk.size();
            for (int i = 0; i < size; i++) {
                C3679OooOoo Wja3o2vx62 = ((C3681OooOooO) cWbN6pumKk.get(i)).Wja3o2vx62(this.model, this.width, this.height, this.options);
                if (Wja3o2vx62 != null) {
                    this.loadData.add(Wja3o2vx62);
                }
            }
        }
        return this.loadData;
    }

    public final List eyd3OXAZgV() {
        if (!this.isCacheKeysSet) {
            this.isCacheKeysSet = true;
            this.cacheKeys.clear();
            List cWbN6pumKk = cWbN6pumKk();
            int size = cWbN6pumKk.size();
            for (int i = 0; i < size; i++) {
                C3679OooOoo oooOoo = (C3679OooOoo) cWbN6pumKk.get(i);
                if (!this.cacheKeys.contains(oooOoo.HISPj7KHQ7)) {
                    this.cacheKeys.add(oooOoo.HISPj7KHQ7);
                }
                int i2 = 0;
                while (true) {
                    List list = oooOoo.Wja3o2vx62;
                    if (i2 >= list.size()) {
                        break;
                    }
                    if (!this.cacheKeys.contains(list.get(i2))) {
                        this.cacheKeys.add(list.get(i2));
                    }
                    i2++;
                }
            }
        }
        return this.cacheKeys;
    }
}
