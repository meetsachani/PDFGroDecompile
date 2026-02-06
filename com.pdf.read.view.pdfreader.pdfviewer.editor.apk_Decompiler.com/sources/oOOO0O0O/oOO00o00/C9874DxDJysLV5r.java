package oOOO0O0O.oOo00o00;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

/* renamed from: oOOO0O0O.oOo00o00.DxDJysLV5r  reason: case insensitive filesystem */
public final class C9874DxDJysLV5r extends C8817OooO0o {
    private C9881eyd3OXAZgV encryptedContentInfo;
    private OooO0OO originatorInfo;
    private C8829OooOOo0 recipientInfos;
    private C8829OooOOo0 unprotectedAttrs;
    private C8816OooO0Oo version;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.oOo00o00.DxDJysLV5r] */
    public static C9874DxDJysLV5r OooO0O0(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof C9874DxDJysLV5r) {
            return (C9874DxDJysLV5r) cwbn6pumkk;
        }
        if (cwbn6pumkk == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
        ? obj = new Object();
        obj.version = (C8816OooO0Oo) OooOOO0.OooOOOO(0);
        C8877cWbN6pumKk OooOOOO = OooOOO0.OooOOOO(1);
        int i = 2;
        if (OooOOOO instanceof C8833OooOo00) {
            obj.originatorInfo = OooO0OO.OooO00o((C8833OooOo00) OooOOOO);
            OooOOOO = OooOOO0.OooOOOO(2);
            i = 3;
        }
        obj.recipientInfos = C8829OooOOo0.OooOO0o(OooOOOO);
        int i2 = i + 1;
        obj.encryptedContentInfo = C9881eyd3OXAZgV.OooO0Oo(OooOOO0.OooOOOO(i));
        if (OooOOO0.size() > i2) {
            obj.unprotectedAttrs = (C8829OooOOo0) C8829OooOOo0.o0000OOO.OooO0oo((C8833OooOo00) OooOOO0.OooOOOO(i2), false);
        }
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(5);
        sJowARcXwM.HISPj7KHQ7(this.version);
        OooO0OO oooO0OO = this.originatorInfo;
        if (oooO0OO != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 0, oooO0OO));
        }
        sJowARcXwM.HISPj7KHQ7(this.recipientInfos);
        sJowARcXwM.HISPj7KHQ7(this.encryptedContentInfo);
        C8829OooOOo0 oooOOo0 = this.unprotectedAttrs;
        if (oooOOo0 != null) {
            sJowARcXwM.HISPj7KHQ7(new C8833OooOo00(false, 1, oooOOo0));
        }
        return new C8827OooOOOo(sJowARcXwM);
    }

    public final C9881eyd3OXAZgV OooO00o() {
        return this.encryptedContentInfo;
    }

    public final OooO0OO OooO0OO() {
        return this.originatorInfo;
    }

    public final C8829OooOOo0 OooO0Oo() {
        return this.recipientInfos;
    }

    public final C8829OooOOo0 OooO0o0() {
        return this.unprotectedAttrs;
    }
}
