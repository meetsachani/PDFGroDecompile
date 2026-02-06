package oOOO0O0O.oOO0OO0;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;
import oOOO0O0O.ooooOOo0.C10058R7N8DF4OVS;
import oOOO0O0O.ooooOOo0.C10062eyd3OXAZgV;

public final class HISPj7KHQ7 extends DHParameterSpec {
    private final BigInteger j;
    private final int m;
    private final BigInteger q;
    private C10058R7N8DF4OVS validationParameters;

    public HISPj7KHQ7(int i, int i2, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        super(bigInteger, bigInteger3, i2);
        this.q = bigInteger2;
        this.j = bigInteger4;
        this.m = i;
    }

    public final C10062eyd3OXAZgV HISPj7KHQ7() {
        return new C10062eyd3OXAZgV(getP(), getG(), this.q, this.m, getL(), this.j, this.validationParameters);
    }

    public final BigInteger Wja3o2vx62() {
        return this.q;
    }

    public HISPj7KHQ7(C10062eyd3OXAZgV eyd3oxazgv) {
        this(eyd3oxazgv.DxDJysLV5r(), eyd3oxazgv.eyd3OXAZgV(), eyd3oxazgv.BsUTWEAMAI(), eyd3oxazgv.R7N8DF4OVS(), eyd3oxazgv.HISPj7KHQ7(), eyd3oxazgv.Wja3o2vx62());
        this.validationParameters = eyd3oxazgv.cWbN6pumKk();
    }
}
