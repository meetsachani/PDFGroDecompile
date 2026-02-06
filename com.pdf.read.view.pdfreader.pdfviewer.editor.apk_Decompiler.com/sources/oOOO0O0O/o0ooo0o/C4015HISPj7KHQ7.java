package oOOO0O0O.o0OOO0O;

import android.os.Handler;
import com.five_corp.ad.internal.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.util.regex.Pattern;
import oOOO0O0O.OoooO0.C0698Oooo0OO;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOO0O0.BsUTWEAMAI;
import oOOO0O0O.o0OOO0OO.HISPj7KHQ7;
import oOOO0O0O.o0OOOO.C4019HISPj7KHQ7;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OOO0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4015HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ Wja3o2vx62 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4015HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, int i) {
        this.o0000OO0 = i;
        this.o0000OO = wja3o2vx62;
    }

    private final void HISPj7KHQ7() {
        String str;
        String str2;
        cWbN6pumKk cwbn6pumkk;
        Wja3o2vx62 wja3o2vx62 = this.o0000OO;
        C4023Wja3o2vx62 BsUTWEAMAI = ((HISPj7KHQ7) wja3o2vx62.R7N8DF4OVS).BsUTWEAMAI();
        if (!BsUTWEAMAI.o0000OO0) {
            wja3o2vx62.R7N8DF4OVS((cWbN6pumKk) BsUTWEAMAI.o0000OO);
            return;
        }
        int intValue = ((Integer) BsUTWEAMAI.o0000OOO).intValue();
        boolean z = false;
        cWbN6pumKk cwbn6pumkk2 = null;
        if (intValue == 206) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) wja3o2vx62.R7N8DF4OVS;
            hISPj7KHQ7.getClass();
            try {
                str2 = hISPj7KHQ7.HISPj7KHQ7.getHeaderField("Content-Range");
            } catch (Throwable unused) {
                str2 = null;
            }
            Pattern pattern = C4016Wja3o2vx62.HISPj7KHQ7;
            int HISPj7KHQ7 = C4016Wja3o2vx62.HISPj7KHQ7(str2, pattern, 1);
            if (HISPj7KHQ7 < 0) {
                cwbn6pumkk = new cWbN6pumKk(n.HTTP_DOWNLOAD_CLIENT_CONTENT_RANGE_START_POSITION_UNAVAILABLE_FOR_206, (String) null, (Throwable) null);
            } else {
                int HISPj7KHQ72 = C4016Wja3o2vx62.HISPj7KHQ7(str2, pattern, 2);
                if (HISPj7KHQ72 < 0) {
                    cwbn6pumkk = new cWbN6pumKk(n.HTTP_DOWNLOAD_CLIENT_CONTENT_RANGE_END_POSITION_UNAVAILABLE_FOR_206, (String) null, (Throwable) null);
                } else {
                    int HISPj7KHQ73 = C4016Wja3o2vx62.HISPj7KHQ7(str2, C4016Wja3o2vx62.Wja3o2vx62, 1);
                    if (HISPj7KHQ73 < 0) {
                        cwbn6pumkk = new cWbN6pumKk(n.HTTP_DOWNLOAD_CLIENT_CONTENT_RANGE_WHOLE_LENGTH_UNAVAILABLE_FOR_206, (String) null, (Throwable) null);
                    } else {
                        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) wja3o2vx62.Wja3o2vx62;
                        synchronized (bsUTWEAMAI.R7N8DF4OVS) {
                            try {
                                if (bsUTWEAMAI.OyIbF7L6XB < HISPj7KHQ7) {
                                    cwbn6pumkk2 = new cWbN6pumKk(n.AUXILIARY_RESOURCE_CACHE_DISCONTINUOUS_RESPONSE_DATA, (String) null, (Throwable) null);
                                }
                            } catch (Throwable th) {
                                while (true) {
                                    throw th;
                                }
                            }
                        }
                        if (cwbn6pumkk2 != null) {
                            bsUTWEAMAI.Wja3o2vx62(cwbn6pumkk2);
                        } else {
                            C4023Wja3o2vx62 HISPj7KHQ74 = bsUTWEAMAI.Wja3o2vx62.HISPj7KHQ7(HISPj7KHQ7, bsUTWEAMAI);
                            if (!HISPj7KHQ74.o0000OO0) {
                                bsUTWEAMAI.eyd3OXAZgV((cWbN6pumKk) HISPj7KHQ74.o0000OO);
                            } else {
                                synchronized (bsUTWEAMAI.R7N8DF4OVS) {
                                    bsUTWEAMAI.SJowARcXwM = (C4019HISPj7KHQ7) HISPj7KHQ74.o0000OOO;
                                    if (HISPj7KHQ72 + 1 == HISPj7KHQ73) {
                                        z = true;
                                    }
                                    bsUTWEAMAI.OooO00o = z;
                                }
                            }
                        }
                        ((Handler) wja3o2vx62.DxDJysLV5r).post(new C4015HISPj7KHQ7(wja3o2vx62, 2));
                        return;
                    }
                }
            }
            wja3o2vx62.R7N8DF4OVS(cwbn6pumkk);
        } else if (intValue == 416) {
            HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) wja3o2vx62.R7N8DF4OVS;
            hISPj7KHQ72.getClass();
            try {
                str = hISPj7KHQ72.HISPj7KHQ7.getHeaderField("Content-Range");
            } catch (Throwable unused2) {
                str = null;
            }
            int HISPj7KHQ75 = C4016Wja3o2vx62.HISPj7KHQ7(str, C4016Wja3o2vx62.Wja3o2vx62, 1);
            if (HISPj7KHQ75 < 0) {
                wja3o2vx62.R7N8DF4OVS(new cWbN6pumKk(n.HTTP_DOWNLOAD_CLIENT_CONTENT_RANGE_WHOLE_LENGTH_UNAVAILABLE_FOR_416, (String) null, (Throwable) null));
                return;
            }
            BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) wja3o2vx62.Wja3o2vx62;
            synchronized (bsUTWEAMAI2.R7N8DF4OVS) {
                try {
                    if (bsUTWEAMAI2.OyIbF7L6XB == HISPj7KHQ75) {
                        bsUTWEAMAI2.OooO00o = true;
                    } else {
                        bsUTWEAMAI2.eyd3OXAZgV(new cWbN6pumKk(n.AUXILIARY_RESOURCE_CACHE_RANGE_RESPONSE_ERROR_MISMATCH_DOWNLOADED_FILE_SIZE, (String) null, (Throwable) null));
                    }
                } catch (Throwable th2) {
                    while (true) {
                        throw th2;
                    }
                }
            }
            ((BsUTWEAMAI) wja3o2vx62.Wja3o2vx62).HISPj7KHQ7();
            wja3o2vx62.OooO0O0();
        } else {
            int i = intValue / 100;
            if (i == 2) {
                BsUTWEAMAI bsUTWEAMAI3 = (BsUTWEAMAI) wja3o2vx62.Wja3o2vx62;
                C4023Wja3o2vx62 HISPj7KHQ76 = bsUTWEAMAI3.Wja3o2vx62.HISPj7KHQ7(0, bsUTWEAMAI3);
                if (!HISPj7KHQ76.o0000OO0) {
                    bsUTWEAMAI3.eyd3OXAZgV((cWbN6pumKk) HISPj7KHQ76.o0000OO);
                } else {
                    synchronized (bsUTWEAMAI3.R7N8DF4OVS) {
                        bsUTWEAMAI3.SJowARcXwM = (C4019HISPj7KHQ7) HISPj7KHQ76.o0000OOO;
                        bsUTWEAMAI3.OooO00o = true;
                    }
                }
                ((Handler) wja3o2vx62.DxDJysLV5r).post(new C4015HISPj7KHQ7(wja3o2vx62, 2));
                return;
            }
            wja3o2vx62.R7N8DF4OVS(i == 3 ? new cWbN6pumKk(n.HTTP_DOWNLOAD_CLIENT_UNEXPECTED_RESPONSE_CODE_3XX, (String) null, (Throwable) null) : i == 4 ? new cWbN6pumKk(n.HTTP_DOWNLOAD_CLIENT_UNEXPECTED_RESPONSE_CODE_4XX, (String) null, (Throwable) null) : i == 5 ? new cWbN6pumKk(n.HTTP_DOWNLOAD_CLIENT_UNEXPECTED_RESPONSE_CODE_5XX, (String) null, (Throwable) null) : new cWbN6pumKk(n.HTTP_DOWNLOAD_CLIENT_UNEXPECTED_RESPONSE_CODE, (String) null, (Throwable) null));
        }
    }

    public final void run() {
        C4019HISPj7KHQ7 hISPj7KHQ7;
        C4019HISPj7KHQ7 hISPj7KHQ72;
        switch (this.o0000OO0) {
            case 0:
                Wja3o2vx62 wja3o2vx62 = this.o0000OO;
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) wja3o2vx62.Wja3o2vx62;
                synchronized (bsUTWEAMAI.R7N8DF4OVS) {
                    bsUTWEAMAI.cWbN6pumKk = null;
                    hISPj7KHQ7 = bsUTWEAMAI.SJowARcXwM;
                    bsUTWEAMAI.SJowARcXwM = null;
                }
                if (hISPj7KHQ7 != null) {
                    hISPj7KHQ7.DxDJysLV5r.post(new oOOO0O0O.o0OOO0O0.Wja3o2vx62(hISPj7KHQ7, 2));
                }
                bsUTWEAMAI.DxDJysLV5r();
                wja3o2vx62.OooO0O0();
                return;
            case 1:
                HISPj7KHQ7();
                return;
            default:
                Wja3o2vx62 wja3o2vx622 = this.o0000OO;
                byte[] bArr = new byte[8192];
                C4023Wja3o2vx62 Wja3o2vx62 = ((HISPj7KHQ7) wja3o2vx622.R7N8DF4OVS).Wja3o2vx62(bArr);
                if (!Wja3o2vx62.o0000OO0) {
                    wja3o2vx622.R7N8DF4OVS((cWbN6pumKk) Wja3o2vx62.o0000OO);
                    return;
                }
                int intValue = ((Integer) Wja3o2vx62.o0000OOO).intValue();
                if (intValue < 0) {
                    ((BsUTWEAMAI) wja3o2vx622.Wja3o2vx62).HISPj7KHQ7();
                    wja3o2vx622.OooO0O0();
                    return;
                }
                BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) wja3o2vx622.Wja3o2vx62;
                synchronized (bsUTWEAMAI2.R7N8DF4OVS) {
                    hISPj7KHQ72 = bsUTWEAMAI2.SJowARcXwM;
                }
                if (hISPj7KHQ72 == null) {
                    bsUTWEAMAI2.Wja3o2vx62(new cWbN6pumKk(n.AUXILIARY_RESOURCE_CACHE_RECEIVE_DATA_UNEXPECTED_WRITER_CLOSE, (String) null, (Throwable) null));
                } else {
                    hISPj7KHQ72.DxDJysLV5r.post(new C0698Oooo0OO((Object) hISPj7KHQ72, (Object) bArr, intValue, 3));
                }
                ((Handler) wja3o2vx622.DxDJysLV5r).post(new C4015HISPj7KHQ7(wja3o2vx622, 2));
                return;
        }
    }
}
