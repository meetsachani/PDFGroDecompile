package oOOO0O0O.o0O00OO;

import java.security.MessageDigest;
import java.util.Map;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.o0OoO00O.C4728OooO0O0;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class OooOo00 implements C4724BsUTWEAMAI {
    private int hashCode;
    private final int height;
    private final Object model;
    private final C4731SJowARcXwM options;
    private final Class<?> resourceClass;
    private final C4724BsUTWEAMAI signature;
    private final Class<?> transcodeClass;
    private final Map<Class<?>, C4728OooO0O0> transformations;
    private final int width;

    public OooOo00(Object obj, C4724BsUTWEAMAI bsUTWEAMAI, int i, int i2, Map map, Class cls, Class cls2, C4731SJowARcXwM sJowARcXwM) {
        C8368OooOo0o.OooOOo0(obj, "Argument must not be null");
        this.model = obj;
        C8368OooOo0o.OooOOo0(bsUTWEAMAI, "Signature must not be null");
        this.signature = bsUTWEAMAI;
        this.width = i;
        this.height = i2;
        C8368OooOo0o.OooOOo0(map, "Argument must not be null");
        this.transformations = map;
        C8368OooOo0o.OooOOo0(cls, "Resource class must not be null");
        this.resourceClass = cls;
        C8368OooOo0o.OooOOo0(cls2, "Transcode class must not be null");
        this.transcodeClass = cls2;
        C8368OooOo0o.OooOOo0(sJowARcXwM, "Argument must not be null");
        this.options = sJowARcXwM;
    }

    public final void HISPj7KHQ7(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof OooOo00)) {
            return false;
        }
        OooOo00 oooOo00 = (OooOo00) obj;
        return this.model.equals(oooOo00.model) && this.signature.equals(oooOo00.signature) && this.height == oooOo00.height && this.width == oooOo00.width && this.transformations.equals(oooOo00.transformations) && this.resourceClass.equals(oooOo00.resourceClass) && this.transcodeClass.equals(oooOo00.transcodeClass) && this.options.equals(oooOo00.options);
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            int hashCode2 = this.model.hashCode();
            this.hashCode = hashCode2;
            int hashCode3 = ((((this.signature.hashCode() + (hashCode2 * 31)) * 31) + this.width) * 31) + this.height;
            this.hashCode = hashCode3;
            int hashCode4 = this.transformations.hashCode() + (hashCode3 * 31);
            this.hashCode = hashCode4;
            int hashCode5 = this.resourceClass.hashCode() + (hashCode4 * 31);
            this.hashCode = hashCode5;
            int hashCode6 = this.transcodeClass.hashCode() + (hashCode5 * 31);
            this.hashCode = hashCode6;
            this.hashCode = this.options.hashCode() + (hashCode6 * 31);
        }
        return this.hashCode;
    }

    public final String toString() {
        return "EngineKey{model=" + this.model + ", width=" + this.width + ", height=" + this.height + ", resourceClass=" + this.resourceClass + ", transcodeClass=" + this.transcodeClass + ", signature=" + this.signature + ", hashCode=" + this.hashCode + ", transformations=" + this.transformations + ", options=" + this.options + '}';
    }
}
