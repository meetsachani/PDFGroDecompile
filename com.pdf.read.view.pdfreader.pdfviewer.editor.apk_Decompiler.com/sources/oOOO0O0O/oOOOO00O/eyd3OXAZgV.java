package oOOO0O0O.oOOOO00o;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOOOO0O0.Wja3o2vx62;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.HISPj7KHQ7;
import org.koin.core.error.InstanceCreationException;
import org.koin.core.logger.Level;

public abstract class eyd3OXAZgV {
    @NotNull
    private final HISPj7KHQ7 beanDefinition;

    public eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7) {
        this.beanDefinition = hISPj7KHQ7;
    }

    public Object HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "context");
        wja3o2vx62.HISPj7KHQ7().HISPj7KHQ7("| (+) '" + this.beanDefinition + '\'');
        try {
            C9245HISPj7KHQ7 Wja3o2vx62 = wja3o2vx62.Wja3o2vx62();
            if (Wja3o2vx62 == null) {
                Wja3o2vx62 = new C9245HISPj7KHQ7(3, (ArrayList) null);
            }
            return this.beanDefinition.HISPj7KHQ7().invoke(wja3o2vx62.eyd3OXAZgV(), Wja3o2vx62);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(e);
            sb.append("\n\t");
            StackTraceElement[] stackTrace = e.getStackTrace();
            C8255OooO0o0.OooOO0o(stackTrace, "getStackTrace(...)");
            ArrayList arrayList = new ArrayList();
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                C8255OooO0o0.OooOO0o(className, "getClassName(...)");
                if (!(!OooOO0.o0Oo0oo(className, "sun.reflect", false))) {
                    break;
                }
                arrayList.add(stackTraceElement);
            }
            sb.append(oOOO0O0O.oO0oO0.OooOO0.o0000O0O(arrayList, "\n\t", (String) null, (String) null, (Function1) null, 62));
            String sb2 = sb.toString();
            Wja3o2vx62 HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
            String str = "* Instance creation error : could not create instance for '" + this.beanDefinition + "': " + sb2;
            HISPj7KHQ7.getClass();
            C8255OooO0o0.OooOOO0(str, "msg");
            HISPj7KHQ7.DxDJysLV5r(Level.ERROR, str);
            throw new InstanceCreationException("Could not create instance for '" + this.beanDefinition + '\'', e);
        }
    }

    public abstract Object Wja3o2vx62(Wja3o2vx62 wja3o2vx62);

    public final boolean equals(Object obj) {
        HISPj7KHQ7 hISPj7KHQ7 = null;
        eyd3OXAZgV eyd3oxazgv = obj instanceof eyd3OXAZgV ? (eyd3OXAZgV) obj : null;
        if (eyd3oxazgv != null) {
            hISPj7KHQ7 = eyd3oxazgv.beanDefinition;
        }
        return C8255OooO0o0.OooO0o(this.beanDefinition, hISPj7KHQ7);
    }

    public final HISPj7KHQ7 eyd3OXAZgV() {
        return this.beanDefinition;
    }

    public final int hashCode() {
        return this.beanDefinition.hashCode();
    }
}
