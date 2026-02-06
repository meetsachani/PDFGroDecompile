package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.ironsource.d9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.qt;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.w6  reason: case insensitive filesystem */
public final class C6059w6 extends Ic {
    public final byte[] d;
    public final long e;
    public final C5810f5 f;
    public final WeakReference g;
    public short h;
    public String i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6059w6(Q0 q0, C6062w9 w9Var, byte[] bArr, long j, C5810f5 f5Var) {
        super(q0, (byte) 3);
        C8255OooO0o0.OooOOO0(q0, "adUnit");
        C8255OooO0o0.OooOOO0(w9Var, "oAManager");
        C8255OooO0o0.OooOOO0(bArr, qt.n);
        this.d = bArr;
        this.e = j;
        this.f = f5Var;
        this.g = new WeakReference(w9Var);
    }

    public final void a(Object obj) {
        C6067x0 x0Var = (C6067x0) obj;
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("LoadWithResponseWorker", "onComplete");
        }
        C6062w9 w9Var = (C6062w9) this.g.get();
        if (w9Var == null) {
            C5810f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("LoadWithResponseWorker", "oAManager is null");
            }
        } else if (x0Var == null) {
            short s = this.h;
            if (s != 0) {
                HashMap cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk(new Pair(IronSourceConstants.EVENTS_ERROR_CODE, Short.valueOf(s)));
                String str = this.i;
                if (str != null) {
                    cWbN6pumKk.put("reason", str);
                }
                w9Var.a.b((Map<String, Object>) cWbN6pumKk);
            }
            w9Var.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 0);
            C5810f5 f5Var3 = this.f;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).b("LoadWithResponseWorker", "adSet null. fail with error code - " + this.h);
            }
        } else {
            C5810f5 f5Var4 = this.f;
            if (f5Var4 != null) {
                ((C5825g5) f5Var4).c("LoadWithResponseWorker", "loading response");
            }
            w9Var.a.b(x0Var);
        }
    }

    public final void c() {
        Q0 q0;
        super.c();
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            ((C5825g5) f5Var).b("LoadWithResponseWorker", "Encountered OOM");
        }
        C6062w9 w9Var = (C6062w9) this.g.get();
        if (w9Var != null && (q0 = w9Var.a) != null) {
            q0.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), 2146);
        }
    }

    public final void a() {
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("LoadWithResponseWorker", "execute task start");
        }
        C6062w9 w9Var = (C6062w9) this.g.get();
        if (w9Var == null) {
            C5810f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("LoadWithResponseWorker", "OAManager null. failing.");
            }
            this.h = 2142;
            b((Object) null);
            return;
        }
        C5810f5 f5Var3 = this.f;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).a("LoadWithResponseWorker", "getting network response from byte array");
        }
        byte[] bArr = this.d;
        C8255OooO0o0.OooOOO0(bArr, qt.n);
        C5919m9 m9Var = new C5919m9();
        if (bArr.length == 0) {
            m9Var.f4534b = new byte[0];
        } else {
            byte[] bArr2 = new byte[bArr.length];
            m9Var.f4534b = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        C5859i9 i9Var = m9Var.c;
        if (i9Var != null) {
            switch (T.a[i9Var.a.ordinal()]) {
                case 1:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
                    break;
                case 2:
                    InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID);
                    C5859i9 i9Var2 = m9Var.c;
                    String str = i9Var2 != null ? i9Var2.f4512b : null;
                    if (str != null) {
                        inMobiAdRequestStatus.setCustomMessage(str);
                        break;
                    }
                    break;
                case 3:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT);
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.SERVER_ERROR);
                    break;
                case 9:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED);
                    break;
                default:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
                    break;
            }
        }
        try {
            C5810f5 f5Var4 = this.f;
            if (f5Var4 != null) {
                ((C5825g5) f5Var4).a("LoadWithResponseWorker", "start parsing response");
            }
            JSONObject jSONObject = new JSONObject(m9Var.a());
            long j = jSONObject.getLong(d9.j);
            if (this.e == j) {
                C5810f5 f5Var5 = this.f;
                if (f5Var5 != null) {
                    ((C5825g5) f5Var5).e("placementID", String.valueOf(j));
                }
                C5810f5 f5Var6 = this.f;
                if (f5Var6 != null) {
                    ((C5825g5) f5Var6).a("LoadWithResponseWorker", "placement id match - success");
                }
                A0 p = w9Var.a.p();
                p.getClass();
                b(p.a(jSONObject));
                return;
            }
            C5810f5 f5Var7 = this.f;
            if (f5Var7 != null) {
                ((C5825g5) f5Var7).b("LoadWithResponseWorker", "Placement Id of Request and response doesn't match");
            }
            this.h = 2144;
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), this.h);
        } catch (K e2) {
            this.h = e2.f4370b;
            C5810f5 f5Var8 = this.f;
            if (f5Var8 != null) {
                String e3 = Q0.e();
                C8255OooO0o0.OooOO0o(e3, "<get-TAG>(...)");
                ((C5825g5) f5Var8).a(e3, "Exception while parsing OAResponse", e2);
            }
            b((Object) null);
        } catch (JSONException e4) {
            this.h = 2145;
            this.i = e4.getMessage();
            C5810f5 f5Var9 = this.f;
            if (f5Var9 != null) {
                String e5 = Q0.e();
                C8255OooO0o0.OooOO0o(e5, "<get-TAG>(...)");
                ((C5825g5) f5Var9).a(e5, "Exception while parsing OAResponse", e4);
            }
            b((Object) null);
        }
    }
}
