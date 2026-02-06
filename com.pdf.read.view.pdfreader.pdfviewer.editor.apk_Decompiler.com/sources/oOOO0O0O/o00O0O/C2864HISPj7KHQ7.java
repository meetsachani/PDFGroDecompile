package oOOO0O0O.o00o0o;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2864HISPj7KHQ7 extends C2862BsUTWEAMAI {
    public final /* synthetic */ int HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2864HISPj7KHQ7(Context context, C2951Wja3o2vx62 wja3o2vx62, int i) {
        super(context, wja3o2vx62);
        this.HISPj7KHQ7 = i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0038, code lost:
        if (r0.equals("android.intent.action.DEVICE_STORAGE_OK") == false) goto L_0x0041;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object DxDJysLV5r() {
        /*
            r5 = this;
            int r0 = r5.HISPj7KHQ7
            switch(r0) {
                case 0: goto L_0x0047;
                default: goto L_0x0005;
            }
        L_0x0005:
            android.content.Context r0 = r5.eyd3OXAZgV()
            android.content.IntentFilter r1 = r5.OyIbF7L6XB()
            r2 = 0
            android.content.Intent r0 = r0.registerReceiver(r2, r1)
            r1 = 1
            if (r0 == 0) goto L_0x0042
            java.lang.String r2 = r0.getAction()
            if (r2 != 0) goto L_0x001c
            goto L_0x0042
        L_0x001c:
            java.lang.String r0 = r0.getAction()
            r2 = 0
            if (r0 == 0) goto L_0x0041
            int r3 = r0.hashCode()
            r4 = -1181163412(0xffffffffb998e06c, float:-2.9158907E-4)
            if (r3 == r4) goto L_0x003b
            r4 = -730838620(0xffffffffd47049a4, float:-4.12811054E12)
            if (r3 == r4) goto L_0x0032
            goto L_0x0041
        L_0x0032:
            java.lang.String r3 = "android.intent.action.DEVICE_STORAGE_OK"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0042
            goto L_0x0041
        L_0x003b:
            java.lang.String r1 = "android.intent.action.DEVICE_STORAGE_LOW"
            boolean r0 = r0.equals(r1)
        L_0x0041:
            r1 = r2
        L_0x0042:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L_0x0047:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r1)
            android.content.Context r1 = r5.eyd3OXAZgV()
            r2 = 0
            android.content.Intent r0 = r1.registerReceiver(r2, r0)
            if (r0 != 0) goto L_0x0069
            oOOO0O0O.o00o0Oo0.OooO0oo r0 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()
            java.lang.String r1 = oOOO0O0O.o00o0o.C2872Wja3o2vx62.TAG
            java.lang.String r2 = "getInitialState - null intent received"
            r0.eyd3OXAZgV(r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x007e
        L_0x0069:
            java.lang.String r1 = "status"
            r2 = -1
            int r0 = r0.getIntExtra(r1, r2)
            r1 = 2
            if (r0 == r1) goto L_0x0079
            r1 = 5
            if (r0 != r1) goto L_0x0077
            goto L_0x0079
        L_0x0077:
            r0 = 0
            goto L_0x007a
        L_0x0079:
            r0 = 1
        L_0x007a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L_0x007e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0o.C2864HISPj7KHQ7.DxDJysLV5r():java.lang.Object");
    }

    public final void OooO00o(Intent intent) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
                String action = intent.getAction();
                if (action != null) {
                    C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(C2872Wja3o2vx62.TAG, "Received ".concat(action));
                    switch (action.hashCode()) {
                        case -1886648615:
                            if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                R7N8DF4OVS(Boolean.FALSE);
                                return;
                            }
                            return;
                        case -54942926:
                            if (action.equals("android.os.action.DISCHARGING")) {
                                R7N8DF4OVS(Boolean.FALSE);
                                return;
                            }
                            return;
                        case 948344062:
                            if (action.equals("android.os.action.CHARGING")) {
                                R7N8DF4OVS(Boolean.TRUE);
                                return;
                            }
                            return;
                        case 1019184907:
                            if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                R7N8DF4OVS(Boolean.TRUE);
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                } else {
                    return;
                }
            default:
                C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
                if (intent.getAction() != null) {
                    C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                    String HISPj7KHQ72 = C2867OooO0OO.TAG;
                    BsUTWEAMAI.HISPj7KHQ7(HISPj7KHQ72, "Received " + intent.getAction());
                    String action2 = intent.getAction();
                    if (action2 != null) {
                        int hashCode = action2.hashCode();
                        if (hashCode != -1181163412) {
                            if (hashCode == -730838620 && action2.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                R7N8DF4OVS(Boolean.TRUE);
                                return;
                            }
                            return;
                        } else if (action2.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                            R7N8DF4OVS(Boolean.FALSE);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public final IntentFilter OyIbF7L6XB() {
        switch (this.HISPj7KHQ7) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.CHARGING");
                intentFilter.addAction("android.os.action.DISCHARGING");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.DEVICE_STORAGE_OK");
                intentFilter2.addAction("android.intent.action.DEVICE_STORAGE_LOW");
                return intentFilter2;
        }
    }
}
