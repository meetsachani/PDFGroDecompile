package oOOO0O0O.oOO0OOO;

import java.security.Permission;
import java.security.spec.ECParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.DHParameterSpec;
import oOOO0O0O.oOO0O0o0.HISPj7KHQ7;
import oOOO0O0O.oOO0OOOO.DxDJysLV5r;
import org.bouncycastle.jcajce.provider.config.ProviderConfigurationPermission;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public final class Wja3o2vx62 implements HISPj7KHQ7 {
    private static Permission BC_ADDITIONAL_EC_CURVE_PERMISSION = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "additionalEcParameters");
    private static Permission BC_DH_LOCAL_PERMISSION = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "threadLocalDhDefaultParams");
    private static Permission BC_DH_PERMISSION = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "DhDefaultParams");
    private static Permission BC_EC_CURVE_PERMISSION = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "acceptableEcCurves");
    private static Permission BC_EC_LOCAL_PERMISSION = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "threadLocalEcImplicitlyCa");
    private static Permission BC_EC_PERMISSION = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "ecImplicitlyCa");
    private volatile Set acceptableNamedCurves = new HashSet();
    private volatile Map additionalECParameters = new HashMap();
    private volatile Object dhDefaultParams;
    private ThreadLocal dhThreadSpec = new ThreadLocal();
    private volatile DxDJysLV5r ecImplicitCaParams;
    private ThreadLocal ecThreadSpec = new ThreadLocal();

    public final void DxDJysLV5r(String str, Object obj) {
        ThreadLocal threadLocal;
        SecurityManager securityManager = System.getSecurityManager();
        if (str.equals("threadLocalEcImplicitlyCa")) {
            if (securityManager != null) {
                securityManager.checkPermission(BC_EC_LOCAL_PERMISSION);
            }
            DxDJysLV5r OooOOO0 = ((obj instanceof DxDJysLV5r) || obj == null) ? (DxDJysLV5r) obj : oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOOO0((ECParameterSpec) obj);
            if (OooOOO0 == null) {
                threadLocal = this.ecThreadSpec;
            } else {
                this.ecThreadSpec.set(OooOOO0);
                return;
            }
        } else if (str.equals("ecImplicitlyCa")) {
            if (securityManager != null) {
                securityManager.checkPermission(BC_EC_PERMISSION);
            }
            if ((obj instanceof DxDJysLV5r) || obj == null) {
                this.ecImplicitCaParams = (DxDJysLV5r) obj;
                return;
            } else {
                this.ecImplicitCaParams = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOOO0((ECParameterSpec) obj);
                return;
            }
        } else if (str.equals("threadLocalDhDefaultParams")) {
            if (securityManager != null) {
                securityManager.checkPermission(BC_DH_LOCAL_PERMISSION);
            }
            if ((obj instanceof DHParameterSpec) || (obj instanceof DHParameterSpec[]) || obj == null) {
                threadLocal = this.dhThreadSpec;
                if (obj != null) {
                    threadLocal.set(obj);
                    return;
                }
            } else {
                throw new IllegalArgumentException("not a valid DHParameterSpec");
            }
        } else if (str.equals("DhDefaultParams")) {
            if (securityManager != null) {
                securityManager.checkPermission(BC_DH_PERMISSION);
            }
            if ((obj instanceof DHParameterSpec) || (obj instanceof DHParameterSpec[]) || obj == null) {
                this.dhDefaultParams = obj;
                return;
            }
            throw new IllegalArgumentException("not a valid DHParameterSpec or DHParameterSpec[]");
        } else if (str.equals("acceptableEcCurves")) {
            if (securityManager != null) {
                securityManager.checkPermission(BC_EC_CURVE_PERMISSION);
            }
            this.acceptableNamedCurves = (Set) obj;
            return;
        } else if (str.equals("additionalEcParameters")) {
            if (securityManager != null) {
                securityManager.checkPermission(BC_ADDITIONAL_EC_CURVE_PERMISSION);
            }
            this.additionalECParameters = (Map) obj;
            return;
        } else {
            return;
        }
        threadLocal.remove();
    }

    public final Set HISPj7KHQ7() {
        return Collections.unmodifiableSet(this.acceptableNamedCurves);
    }

    public final Map Wja3o2vx62() {
        return Collections.unmodifiableMap(this.additionalECParameters);
    }

    public final DxDJysLV5r eyd3OXAZgV() {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) this.ecThreadSpec.get();
        return dxDJysLV5r != null ? dxDJysLV5r : this.ecImplicitCaParams;
    }
}
