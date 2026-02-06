package oOOO0O0O.oOOOOo0O;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import oOOO0O0O.oOOOOo0.C9261HISPj7KHQ7;
import oOOO0O0O.oOOOOo0.C9262Wja3o2vx62;
import org.slf4j.helpers.NOPLogger;

public final class HISPj7KHQ7 implements oOOO0O0O.oOOOOo00.HISPj7KHQ7 {
    private volatile oOOO0O0O.oOOOOo00.HISPj7KHQ7 _delegate;
    private final boolean createdPostInitialization;
    private Boolean delegateEventAware;
    private Queue<C9262Wja3o2vx62> eventQueue;
    private C9261HISPj7KHQ7 eventRecodingLogger;
    private Method logMethodCache;
    private final String name;

    public HISPj7KHQ7(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z) {
        this.name = str;
        this.eventQueue = linkedBlockingQueue;
        this.createdPostInitialization = z;
    }

    public final void BsUTWEAMAI(C9262Wja3o2vx62 wja3o2vx62) {
        if (Wja3o2vx62()) {
            try {
                this.logMethodCache.invoke(this._delegate, new Object[]{wja3o2vx62});
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    public final boolean DxDJysLV5r() {
        return this._delegate == null;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, oOOO0O0O.oOOOOo0.HISPj7KHQ7] */
    public final oOOO0O0O.oOOOOo00.HISPj7KHQ7 HISPj7KHQ7() {
        if (this._delegate != null) {
            return this._delegate;
        }
        if (this.createdPostInitialization) {
            return NOPLogger.NOP_LOGGER;
        }
        if (this.eventRecodingLogger == null) {
            Queue<C9262Wja3o2vx62> queue = this.eventQueue;
            ? obj = new Object();
            obj.o0000OO = this;
            obj.o0000OO0 = getName();
            obj.o0000OOO = queue;
            this.eventRecodingLogger = obj;
        }
        return this.eventRecodingLogger;
    }

    public final void R7N8DF4OVS(oOOO0O0O.oOOOOo00.HISPj7KHQ7 hISPj7KHQ7) {
        this._delegate = hISPj7KHQ7;
    }

    public final boolean Wja3o2vx62() {
        Boolean bool = this.delegateEventAware;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.logMethodCache = this._delegate.getClass().getMethod("log", new Class[]{C9262Wja3o2vx62.class});
            this.delegateEventAware = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.delegateEventAware = Boolean.FALSE;
        }
        return this.delegateEventAware.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && HISPj7KHQ7.class == obj.getClass() && this.name.equals(((HISPj7KHQ7) obj).name);
    }

    public final boolean eyd3OXAZgV() {
        return this._delegate instanceof NOPLogger;
    }

    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final void trace(String str) {
        HISPj7KHQ7().trace(str);
    }

    public final void warn(String str) {
        HISPj7KHQ7().warn(str);
    }
}
