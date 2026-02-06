package oOOO0O0O.o0O000oo;

import com.bumptech.glide.Registry$NoImageHeaderParserException;
import com.bumptech.glide.Registry$NoResultEncoderAvailableException;
import com.bumptech.glide.Registry$NoSourceEncoderAvailableException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o000OooO.C1504R7N8DF4OVS;
import oOOO0O0O.o0O00O0o.OooO00o;
import oOOO0O0O.o0O00OO.C3614OooO0oO;
import oOOO0O0O.o0O00OO.C3626OooOoOO;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00Ooo.C3682OooOooo;
import oOOO0O0O.o0O00Ooo.C3685Oooo00o;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0O0O0o.BsUTWEAMAI;
import oOOO0O0O.o0O0O0o.DxDJysLV5r;
import oOOO0O0O.o0O0O0o.OyIbF7L6XB;
import oOOO0O0O.o0O0O0o.R7N8DF4OVS;
import oOOO0O0O.o0O0O0o.Wja3o2vx62;
import oOOO0O0O.o0O0O0o.cWbN6pumKk;
import oOOO0O0O.o0O0O0o.eyd3OXAZgV;
import oOOO0O0O.o0O0OO.C3783Wja3o2vx62;
import oOOO0O0O.o0O0oo0o.C3947DxDJysLV5r;
import oOOO0O0O.o0O0oo0o.C3949R7N8DF4OVS;
import oOOO0O0O.o0OoO00O.C4726HISPj7KHQ7;
import oOOO0O0O.o0OoO00O.C4727OooO00o;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4734eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O000oo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3602OyIbF7L6XB {
    private static final String BUCKET_APPEND_ALL = "legacy_append";
    private static final String BUCKET_PREPEND_ALL = "legacy_prepend_all";
    private final OooO00o dataRewinderRegistry;
    private final cWbN6pumKk decoderRegistry;
    private final Wja3o2vx62 encoderRegistry;
    private final eyd3OXAZgV imageHeaderParserRegistry;
    private final DxDJysLV5r loadPathCache = new DxDJysLV5r();
    private final C3685Oooo00o modelLoaderRegistry;
    private final BsUTWEAMAI modelToResourceClassCache = new BsUTWEAMAI();
    private final OyIbF7L6XB resourceEncoderRegistry;
    private final C1502DxDJysLV5r throwableListPool;
    private final C3949R7N8DF4OVS transcoderRegistry;

    public C3602OyIbF7L6XB() {
        C3783Wja3o2vx62 wja3o2vx62 = new C3783Wja3o2vx62(new C1504R7N8DF4OVS(20), new C3711cWbN6pumKk(20), new C3711cWbN6pumKk(21));
        this.throwableListPool = wja3o2vx62;
        this.modelLoaderRegistry = new C3685Oooo00o(wja3o2vx62);
        this.encoderRegistry = new Wja3o2vx62();
        this.decoderRegistry = new cWbN6pumKk();
        this.resourceEncoderRegistry = new OyIbF7L6XB();
        this.dataRewinderRegistry = new OooO00o();
        this.transcoderRegistry = new C3949R7N8DF4OVS();
        this.imageHeaderParserRegistry = new eyd3OXAZgV();
        List<String> asList = Arrays.asList(new String[]{"Animation", "Bitmap", "BitmapDrawable"});
        ArrayList arrayList = new ArrayList(asList.size());
        arrayList.add(BUCKET_PREPEND_ALL);
        for (String add : asList) {
            arrayList.add(add);
        }
        arrayList.add(BUCKET_APPEND_ALL);
        this.decoderRegistry.DxDJysLV5r(arrayList);
    }

    public final List BsUTWEAMAI() {
        List Wja3o2vx62 = this.imageHeaderParserRegistry.Wja3o2vx62();
        if (!Wja3o2vx62.isEmpty()) {
            return Wja3o2vx62;
        }
        throw new Registry$NoImageHeaderParserException();
    }

    public final void DxDJysLV5r(String str, Class cls, Class cls2, C4729OyIbF7L6XB oyIbF7L6XB) {
        cWbN6pumKk cwbn6pumkk = this.decoderRegistry;
        synchronized (cwbn6pumkk) {
            cwbn6pumkk.Wja3o2vx62(str).add(new R7N8DF4OVS(cls, cls2, oyIbF7L6XB));
        }
    }

    public final void HISPj7KHQ7(Class cls, Class cls2, C3682OooOooo oooOooo) {
        this.modelLoaderRegistry.HISPj7KHQ7(cls, cls2, oooOooo);
    }

    public final oOOO0O0O.o0O00O0o.cWbN6pumKk OooO00o(Object obj) {
        return this.dataRewinderRegistry.HISPj7KHQ7(obj);
    }

    public final C4726HISPj7KHQ7 OooO0O0(Object obj) {
        C4726HISPj7KHQ7 Wja3o2vx62 = this.encoderRegistry.Wja3o2vx62(obj.getClass());
        if (Wja3o2vx62 != null) {
            return Wja3o2vx62;
        }
        throw new Registry$NoSourceEncoderAvailableException(obj.getClass());
    }

    public final boolean OooO0OO(C3627OooOoo oooOoo) {
        return this.resourceEncoderRegistry.Wja3o2vx62(oooOoo.eyd3OXAZgV()) != null;
    }

    public final void OooO0Oo(Class cls, Class cls2, C3947DxDJysLV5r dxDJysLV5r) {
        this.transcoderRegistry.eyd3OXAZgV(cls, cls2, dxDJysLV5r);
    }

    public final void OooO0o(C4734eyd3OXAZgV eyd3oxazgv) {
        this.imageHeaderParserRegistry.HISPj7KHQ7(eyd3oxazgv);
    }

    public final void OooO0o0(oOOO0O0O.o0O00O0o.R7N8DF4OVS r7n8df4ovs) {
        this.dataRewinderRegistry.Wja3o2vx62(r7n8df4ovs);
    }

    public final C4727OooO00o OyIbF7L6XB(C3627OooOoo oooOoo) {
        C4727OooO00o Wja3o2vx62 = this.resourceEncoderRegistry.Wja3o2vx62(oooOoo.eyd3OXAZgV());
        if (Wja3o2vx62 != null) {
            return Wja3o2vx62;
        }
        throw new Registry$NoResultEncoderAvailableException(oooOoo.eyd3OXAZgV());
    }

    public final C3626OooOoOO R7N8DF4OVS(Class cls, Class cls2, Class cls3) {
        Class cls4 = cls;
        Class cls5 = cls2;
        Class cls6 = cls3;
        C3626OooOoOO HISPj7KHQ7 = this.loadPathCache.HISPj7KHQ7(cls4, cls5, cls6);
        this.loadPathCache.getClass();
        if (DxDJysLV5r.Wja3o2vx62(HISPj7KHQ7)) {
            return null;
        }
        if (HISPj7KHQ7 == null) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.decoderRegistry.eyd3OXAZgV(cls4, cls5).iterator();
            while (it2.hasNext()) {
                Class cls7 = (Class) it2.next();
                Iterator it3 = this.transcoderRegistry.Wja3o2vx62(cls7, cls6).iterator();
                while (it3.hasNext()) {
                    Class cls8 = (Class) it3.next();
                    C3614OooO0oO oooO0oO = r1;
                    C3614OooO0oO oooO0oO2 = new C3614OooO0oO(cls, cls7, cls8, this.decoderRegistry.HISPj7KHQ7(cls4, cls7), this.transcoderRegistry.HISPj7KHQ7(cls7, cls8), this.throwableListPool);
                    arrayList.add(oooO0oO);
                }
            }
            if (arrayList.isEmpty()) {
                HISPj7KHQ7 = null;
            } else {
                HISPj7KHQ7 = new C3626OooOoOO(cls, cls2, cls3, arrayList, this.throwableListPool);
            }
            this.loadPathCache.eyd3OXAZgV(cls4, cls5, cls6, HISPj7KHQ7);
        }
        return HISPj7KHQ7;
    }

    public final List SJowARcXwM(Class cls, Class cls2, Class cls3) {
        List HISPj7KHQ7 = this.modelToResourceClassCache.HISPj7KHQ7(cls, cls2, cls3);
        ArrayList arrayList = HISPj7KHQ7;
        if (HISPj7KHQ7 == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = this.modelLoaderRegistry.Wja3o2vx62(cls).iterator();
            while (it2.hasNext()) {
                Iterator it3 = this.decoderRegistry.eyd3OXAZgV((Class) it2.next(), cls2).iterator();
                while (it3.hasNext()) {
                    Class cls4 = (Class) it3.next();
                    if (!this.transcoderRegistry.Wja3o2vx62(cls4, cls3).isEmpty() && !arrayList2.contains(cls4)) {
                        arrayList2.add(cls4);
                    }
                }
            }
            this.modelToResourceClassCache.Wja3o2vx62(cls, cls2, cls3, Collections.unmodifiableList(arrayList2));
            arrayList = arrayList2;
        }
        return arrayList;
    }

    public final void Wja3o2vx62(Class cls, C4726HISPj7KHQ7 hISPj7KHQ7) {
        this.encoderRegistry.HISPj7KHQ7(cls, hISPj7KHQ7);
    }

    public final List cWbN6pumKk(Object obj) {
        return this.modelLoaderRegistry.eyd3OXAZgV(obj);
    }

    public final void eyd3OXAZgV(Class cls, C4727OooO00o oooO00o) {
        this.resourceEncoderRegistry.HISPj7KHQ7(cls, oooO00o);
    }
}
