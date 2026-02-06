package oOOO0O0O.oOOO0OO;

import android.os.Looper;
import com.ironsource.d9;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import oOOO0O0O.o0000Oo0.C1229OooOo0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO0OO0O.Wja3o2vx62;
import oOOO0O0O.oOOO0OOO.HISPj7KHQ7;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.android.AndroidComponentsImpl;

/* renamed from: oOOO0O0O.oOOO0OO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9203BsUTWEAMAI {
    private static final C9214R7N8DF4OVS DEFAULT_BUILDER = new C9214R7N8DF4OVS();
    public static volatile C9203BsUTWEAMAI HISPj7KHQ7;
    private static final Map<Class<?>, List<Class<?>>> eventTypesCache = new HashMap();
    private final C9205HISPj7KHQ7 asyncPoster;
    private final C9216Wja3o2vx62 backgroundPoster;
    private final ThreadLocal<C9204DxDJysLV5r> currentPostingThreadState = new C1229OooOo0(6);
    private final boolean eventInheritance;
    private final ExecutorService executorService;
    private final int indexCount;
    private final boolean logNoSubscriberMessages;
    private final boolean logSubscriberExceptions;
    private final C9215SJowARcXwM logger;
    private final C9209OooO0Oo mainThreadPoster;
    private final C9213OyIbF7L6XB mainThreadSupport;
    private final boolean sendNoSubscriberEvent;
    private final boolean sendSubscriberExceptionEvent;
    private final Map<Class<?>, Object> stickyEvents;
    private final OooO subscriberMethodFinder;
    private final Map<Class<?>, CopyOnWriteArrayList<OooOO0>> subscriptionsByEventType;
    private final boolean throwSubscriberException;
    private final Map<Object, List<Class<?>>> typesBySubscriber;

    public C9203BsUTWEAMAI() {
        C9214R7N8DF4OVS r7n8df4ovs = DEFAULT_BUILDER;
        r7n8df4ovs.getClass();
        this.logger = HISPj7KHQ7.HISPj7KHQ7() ? HISPj7KHQ7.Wja3o2vx62().HISPj7KHQ7 : new Wja3o2vx62(2);
        this.subscriptionsByEventType = new HashMap();
        this.typesBySubscriber = new HashMap();
        this.stickyEvents = new ConcurrentHashMap();
        C9217cWbN6pumKk cwbn6pumkk = null;
        C9213OyIbF7L6XB oyIbF7L6XB = HISPj7KHQ7.HISPj7KHQ7() ? HISPj7KHQ7.Wja3o2vx62().Wja3o2vx62 : null;
        this.mainThreadSupport = oyIbF7L6XB;
        this.mainThreadPoster = oyIbF7L6XB != null ? new C9217cWbN6pumKk(this, Looper.getMainLooper()) : cwbn6pumkk;
        this.backgroundPoster = new C9216Wja3o2vx62(this);
        this.asyncPoster = new C9205HISPj7KHQ7(this);
        this.indexCount = 0;
        this.subscriberMethodFinder = new OooO();
        this.logSubscriberExceptions = true;
        this.logNoSubscriberMessages = true;
        this.sendSubscriberExceptionEvent = true;
        this.sendNoSubscriberEvent = true;
        this.throwSubscriberException = false;
        this.eventInheritance = true;
        this.executorService = r7n8df4ovs.HISPj7KHQ7;
    }

    public static void HISPj7KHQ7(ArrayList arrayList, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!arrayList.contains(cls)) {
                arrayList.add(cls);
                HISPj7KHQ7(arrayList, cls.getInterfaces());
            }
        }
    }

    public static C9203BsUTWEAMAI Wja3o2vx62() {
        C9203BsUTWEAMAI bsUTWEAMAI = HISPj7KHQ7;
        if (bsUTWEAMAI == null) {
            synchronized (C9203BsUTWEAMAI.class) {
                try {
                    bsUTWEAMAI = HISPj7KHQ7;
                    if (bsUTWEAMAI == null) {
                        bsUTWEAMAI = new C9203BsUTWEAMAI();
                        HISPj7KHQ7 = bsUTWEAMAI;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bsUTWEAMAI;
    }

    public final void BsUTWEAMAI(OooOO0 oooOO0, Object obj) {
        try {
            oooOO0.Wja3o2vx62.HISPj7KHQ7.invoke(oooOO0.HISPj7KHQ7, new Object[]{obj});
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (obj instanceof OooO0o) {
                if (this.logSubscriberExceptions) {
                    C9215SJowARcXwM sJowARcXwM = this.logger;
                    Level level = Level.SEVERE;
                    sJowARcXwM.cWbN6pumKk(level, "SubscriberExceptionEvent subscriber " + oooOO0.HISPj7KHQ7.getClass() + " threw an exception", cause);
                    OooO0o oooO0o = (OooO0o) obj;
                    C9215SJowARcXwM sJowARcXwM2 = this.logger;
                    sJowARcXwM2.cWbN6pumKk(level, "Initial event " + oooO0o.Wja3o2vx62 + " caused exception in " + oooO0o.eyd3OXAZgV, oooO0o.HISPj7KHQ7);
                }
            } else if (!this.throwSubscriberException) {
                if (this.logSubscriberExceptions) {
                    C9215SJowARcXwM sJowARcXwM3 = this.logger;
                    Level level2 = Level.SEVERE;
                    sJowARcXwM3.cWbN6pumKk(level2, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + oooOO0.HISPj7KHQ7.getClass(), cause);
                }
                if (this.sendSubscriberExceptionEvent) {
                    R7N8DF4OVS(new OooO0o(cause, obj, oooOO0.HISPj7KHQ7));
                }
            } else {
                throw new EventBusException("Invoking subscriber failed", cause);
            }
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Unexpected exception", e2);
        }
    }

    public final C9215SJowARcXwM DxDJysLV5r() {
        return this.logger;
    }

    public final void OooO00o(Object obj) {
        if (oOOO0O0O.oOOO0OOO.Wja3o2vx62.HISPj7KHQ7()) {
            try {
                int i = AndroidComponentsImpl.eyd3OXAZgV;
            } catch (ClassNotFoundException unused) {
                throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
            }
        }
        List<C9211OooO0oO> HISPj7KHQ72 = this.subscriberMethodFinder.HISPj7KHQ7(obj.getClass());
        synchronized (this) {
            try {
                for (C9211OooO0oO OooO0O0 : HISPj7KHQ72) {
                    OooO0O0(obj, OooO0O0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0O0(Object obj, C9211OooO0oO oooO0oO) {
        Object value;
        Class cls = oooO0oO.eyd3OXAZgV;
        OooOO0 oooOO0 = new OooOO0(obj, oooO0oO);
        CopyOnWriteArrayList copyOnWriteArrayList = this.subscriptionsByEventType.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.subscriptionsByEventType.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(oooOO0)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i > size) {
                break;
            } else if (i == size || oooO0oO.DxDJysLV5r > ((OooOO0) copyOnWriteArrayList.get(i)).Wja3o2vx62.DxDJysLV5r) {
                copyOnWriteArrayList.add(i, oooOO0);
            } else {
                i++;
            }
        }
        copyOnWriteArrayList.add(i, oooOO0);
        List list = this.typesBySubscriber.get(obj);
        if (list == null) {
            list = new ArrayList();
            this.typesBySubscriber.put(obj, list);
        }
        list.add(cls);
        if (!oooO0oO.BsUTWEAMAI) {
            return;
        }
        if (this.eventInheritance) {
            for (Map.Entry next : this.stickyEvents.entrySet()) {
                if (cls.isAssignableFrom((Class) next.getKey()) && (value = next.getValue()) != null) {
                    OyIbF7L6XB(oooOO0, value, this.mainThreadSupport == null || Looper.getMainLooper() == Looper.myLooper());
                }
            }
            return;
        }
        Object obj2 = this.stickyEvents.get(cls);
        if (obj2 != null) {
            if (this.mainThreadSupport == null || Looper.getMainLooper() == Looper.myLooper()) {
                z = true;
            }
            OyIbF7L6XB(oooOO0, obj2, z);
        }
    }

    public final synchronized void OooO0OO(Object obj) {
        try {
            List<Class> list = this.typesBySubscriber.get(obj);
            if (list != null) {
                for (Class cls : list) {
                    List list2 = this.subscriptionsByEventType.get(cls);
                    if (list2 != null) {
                        int size = list2.size();
                        int i = 0;
                        while (i < size) {
                            OooOO0 oooOO0 = (OooOO0) list2.get(i);
                            if (oooOO0.HISPj7KHQ7 == obj) {
                                oooOO0.eyd3OXAZgV = false;
                                list2.remove(i);
                                i--;
                                size--;
                            }
                            i++;
                        }
                    }
                }
                this.typesBySubscriber.remove(obj);
            } else {
                this.logger.SJowARcXwM(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void OyIbF7L6XB(OooOO0 oooOO0, Object obj, boolean z) {
        int i = C9218eyd3OXAZgV.HISPj7KHQ7[oooOO0.Wja3o2vx62.Wja3o2vx62.ordinal()];
        if (i == 1) {
            BsUTWEAMAI(oooOO0, obj);
        } else if (i != 2) {
            if (i == 3) {
                C9209OooO0Oo oooO0Oo = this.mainThreadPoster;
                if (oooO0Oo != null) {
                    oooO0Oo.HISPj7KHQ7(oooOO0, obj);
                } else {
                    BsUTWEAMAI(oooOO0, obj);
                }
            } else if (i != 4) {
                if (i == 5) {
                    this.asyncPoster.HISPj7KHQ7(oooOO0, obj);
                    return;
                }
                throw new IllegalStateException("Unknown thread mode: " + oooOO0.Wja3o2vx62.Wja3o2vx62);
            } else if (z) {
                this.backgroundPoster.HISPj7KHQ7(oooOO0, obj);
            } else {
                BsUTWEAMAI(oooOO0, obj);
            }
        } else if (z) {
            BsUTWEAMAI(oooOO0, obj);
        } else {
            this.mainThreadPoster.HISPj7KHQ7(oooOO0, obj);
        }
    }

    public final void R7N8DF4OVS(Object obj) {
        C9204DxDJysLV5r dxDJysLV5r = this.currentPostingThreadState.get();
        ArrayList arrayList = dxDJysLV5r.HISPj7KHQ7;
        arrayList.add(obj);
        if (!dxDJysLV5r.Wja3o2vx62) {
            dxDJysLV5r.eyd3OXAZgV = this.mainThreadSupport == null || Looper.getMainLooper() == Looper.myLooper();
            dxDJysLV5r.Wja3o2vx62 = true;
            while (!arrayList.isEmpty()) {
                try {
                    cWbN6pumKk(arrayList.remove(0), dxDJysLV5r);
                } finally {
                    dxDJysLV5r.Wja3o2vx62 = false;
                    dxDJysLV5r.eyd3OXAZgV = false;
                }
            }
        }
    }

    public final boolean SJowARcXwM(Object obj, C9204DxDJysLV5r dxDJysLV5r, Class cls) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.subscriptionsByEventType.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            dxDJysLV5r.DxDJysLV5r = obj;
            OyIbF7L6XB((OooOO0) it2.next(), obj, dxDJysLV5r.eyd3OXAZgV);
        }
        return true;
    }

    public final void cWbN6pumKk(Object obj, C9204DxDJysLV5r dxDJysLV5r) {
        boolean z;
        ArrayList arrayList;
        Class<?> cls = obj.getClass();
        if (this.eventInheritance) {
            Map<Class<?>, List<Class<?>>> map = eventTypesCache;
            synchronized (map) {
                try {
                    List list = map.get(cls);
                    arrayList = list;
                    if (list == null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                            arrayList2.add(cls2);
                            HISPj7KHQ7(arrayList2, cls2.getInterfaces());
                        }
                        eventTypesCache.put(cls, arrayList2);
                        arrayList = arrayList2;
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            int size = arrayList.size();
            z = false;
            for (int i = 0; i < size; i++) {
                z |= SJowARcXwM(obj, dxDJysLV5r, (Class) arrayList.get(i));
            }
        } else {
            z = SJowARcXwM(obj, dxDJysLV5r, cls);
        }
        if (!z) {
            if (this.logNoSubscriberMessages) {
                this.logger.SJowARcXwM(Level.FINE, "No subscribers registered for event " + cls);
            }
            if (this.sendNoSubscriberEvent && cls != C9206OooO00o.class && cls != OooO0o.class) {
                R7N8DF4OVS(new C9206OooO00o(obj));
            }
        }
    }

    public final ExecutorService eyd3OXAZgV() {
        return this.executorService;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventBus[indexCount=");
        sb.append(this.indexCount);
        sb.append(", eventInheritance=");
        return C2371HISPj7KHQ7.OooO0O0(d9.i.e, sb, this.eventInheritance);
    }
}
