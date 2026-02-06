package oOOO0O0O.o0O000o0;

import android.content.Context;
import android.content.Intent;
import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.auth.BlockedIPErrorActivity;
import com.box.androidsdk.content.models.BoxJsonObject;
import com.box.androidsdk.content.models.BoxObject;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
import com.box.androidsdk.content.requests.BoxResponse;
import com.box.androidsdk.content.utils.HISPj7KHQ7;
import com.ironsource.d9;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.o0O000o.C3585OooO0oO;

public class Wja3o2vx62 {
    public final BoxRequest HISPj7KHQ7;
    public int Wja3o2vx62 = 0;
    private int a = 0;

    public Wja3o2vx62(BoxRequest boxRequest) {
        this.HISPj7KHQ7 = boxRequest;
    }

    public static int HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI, int i) {
        String headerField = bsUTWEAMAI.HISPj7KHQ7.getHeaderField("Retry-After");
        if (!HISPj7KHQ7.cWbN6pumKk(headerField)) {
            try {
                i = Integer.parseInt(headerField);
            } catch (NumberFormatException unused) {
            }
            if (i <= 0) {
                i = 1;
            }
        }
        return i * 1000;
    }

    public final BoxObject DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI) {
        int i = this.Wja3o2vx62;
        if (i < 1) {
            this.Wja3o2vx62 = i + 1;
            try {
                Thread.sleep((long) HISPj7KHQ7(bsUTWEAMAI, ((int) (Math.random() * 10.0d)) + 20));
                return this.HISPj7KHQ7.f();
            } catch (InterruptedException e) {
                throw new BoxException(e.getMessage(), (Throwable) e);
            }
        } else {
            throw new BoxException.RateLimitAttemptsExceeded("Max attempts exceeded", i, bsUTWEAMAI);
        }
    }

    public BoxObject Wja3o2vx62(Class cls, BsUTWEAMAI bsUTWEAMAI) {
        if (bsUTWEAMAI.Wja3o2vx62 == 429) {
            return DxDJysLV5r(bsUTWEAMAI);
        }
        if (!Thread.currentThread().isInterrupted()) {
            String str = bsUTWEAMAI.eyd3OXAZgV;
            BoxObject boxObject = (BoxObject) cls.newInstance();
            if ((boxObject instanceof BoxJsonObject) && str.contains(BoxRequest.ContentTypes.JSON.toString())) {
                ((BoxJsonObject) boxObject).e(bsUTWEAMAI.DxDJysLV5r());
            }
            return boxObject;
        }
        try {
            bsUTWEAMAI.HISPj7KHQ7.disconnect();
        } catch (Exception unused) {
            C3585OooO0oO.DxDJysLV5r();
        }
        throw new BoxException("Thread interrupted request cancelled ", (Throwable) new InterruptedException());
    }

    public boolean eyd3OXAZgV(BoxRequest boxRequest, BsUTWEAMAI bsUTWEAMAI, BoxException boxException) {
        BoxException.ErrorType d;
        String str;
        BoxSession d2 = boxRequest.d();
        if (bsUTWEAMAI != null && 401 == bsUTWEAMAI.Wja3o2vx62) {
            String headerField = bsUTWEAMAI.HISPj7KHQ7.getHeaderField("WWW-Authenticate");
            if (!HISPj7KHQ7.BsUTWEAMAI(headerField)) {
                String[] split = headerField.split(",");
                int length = split.length;
                int i = 0;
                while (i < length) {
                    String[] split2 = split[i].split(d9.i.f4696b);
                    if (split2.length != 2 || (str = split2[0]) == null || split2[1] == null || !"error".equalsIgnoreCase(str.trim()) || !"invalid_token".equalsIgnoreCase(split2[1].replace("\"", "").trim())) {
                        i++;
                    } else {
                        try {
                            BoxResponse boxResponse = (BoxResponse) d2.o().get();
                            if (boxResponse.c()) {
                                return true;
                            }
                            if (boxResponse.b() == null || !(boxResponse.b() instanceof BoxException.RefreshFailure)) {
                                return false;
                            }
                            throw ((BoxException.RefreshFailure) boxResponse.b());
                        } catch (InterruptedException | ExecutionException unused) {
                            C3585OooO0oO.Wja3o2vx62();
                        }
                    }
                }
            }
        }
        Class<BlockedIPErrorActivity> cls = BlockedIPErrorActivity.class;
        if (bsUTWEAMAI != null && bsUTWEAMAI.Wja3o2vx62 == 401) {
            BoxException.ErrorType d3 = boxException.d();
            if (!d2.p()) {
                Context b2 = d2.b();
                if (d3 == BoxException.ErrorType.IP_BLOCKED || d3 == BoxException.ErrorType.LOCATION_BLOCKED) {
                    Intent intent = new Intent(d2.b(), cls);
                    intent.addFlags(268435456);
                    b2.startActivity(intent);
                    return false;
                }
                if (d3 == BoxException.ErrorType.TERMS_OF_SERVICE_REQUIRED) {
                    HISPj7KHQ7.HISPj7KHQ7(b2, 2131624028);
                }
                if (this.a > 4) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(" Exceeded max refresh retries for ");
                    sb.append(boxRequest.getClass().getName());
                    sb.append(" response code");
                    sb.append(boxException.a());
                    sb.append(" response ");
                    sb.append(bsUTWEAMAI);
                    if (boxException.c() != null) {
                        boxException.c().j();
                    }
                    C3585OooO0oO.R7N8DF4OVS();
                    return false;
                }
                BoxResponse boxResponse2 = (BoxResponse) d2.o().get();
                if (boxResponse2.c()) {
                    this.a++;
                    return true;
                } else if (boxResponse2.b() == null || !(boxResponse2.b() instanceof BoxException.RefreshFailure)) {
                    return false;
                } else {
                    throw ((BoxException.RefreshFailure) boxResponse2.b());
                }
            }
            return false;
        }
        if (bsUTWEAMAI != null && bsUTWEAMAI.Wja3o2vx62 == 403 && ((d = boxException.d()) == BoxException.ErrorType.IP_BLOCKED || d == BoxException.ErrorType.LOCATION_BLOCKED)) {
            Context b3 = d2.b();
            Intent intent2 = new Intent(d2.b(), cls);
            intent2.addFlags(268435456);
            b3.startActivity(intent2);
        }
        return false;
    }
}
