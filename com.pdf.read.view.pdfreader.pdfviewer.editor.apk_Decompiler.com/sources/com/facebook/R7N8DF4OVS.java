package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.box.androidsdk.content.auth.OAuthActivity;
import com.box.androidsdk.content.utils.HISPj7KHQ7;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.Utility;
import oOOO0O0O.OooOoO0.C0466OooO0oO;
import oOOO0O0O.Oooo0o0.C0627OooOOoo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooOOO;
import oOOO0O0O.o00O00O.OooOOO0;
import oOOO0O0O.o00O00oO.C2010BsUTWEAMAI;
import oOOO0O0O.o00O00oO.C2014OooO00o;
import oOOO0O0O.o00o0o.C2862BsUTWEAMAI;
import oOOO0O0O.o0Oo0Oo.C4639OooOoO;
import oOOO0O0O.o0Oo0Oo.C4640OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS extends BroadcastReceiver {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ R7N8DF4OVS(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void onReceive(Context context, Intent intent) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
                if (AccessTokenManager.ACTION_CURRENT_ACCESS_TOKEN_CHANGED.equals(intent.getAction())) {
                    Utility.logd(AccessTokenTracker.TAG, "AccessTokenChanged");
                    ((AccessTokenTracker) this.Wja3o2vx62).HISPj7KHQ7((AccessToken) intent.getParcelableExtra(AccessTokenManager.EXTRA_OLD_ACCESS_TOKEN), (AccessToken) intent.getParcelableExtra(AccessTokenManager.EXTRA_NEW_ACCESS_TOKEN));
                    return;
                }
                return;
            case 1:
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
                if (AuthenticationTokenManager.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED.equals(intent.getAction())) {
                    Utility.logd(AuthenticationTokenTracker.TAG, "AuthenticationTokenChanged");
                    AuthenticationToken authenticationToken = (AuthenticationToken) intent.getParcelableExtra(AuthenticationTokenManager.EXTRA_OLD_AUTHENTICATION_TOKEN);
                    AuthenticationToken authenticationToken2 = (AuthenticationToken) intent.getParcelableExtra(AuthenticationTokenManager.EXTRA_NEW_AUTHENTICATION_TOKEN);
                    ((AuthenticationTokenTracker) this.Wja3o2vx62).HISPj7KHQ7();
                    return;
                }
                return;
            case 2:
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
                if (ProfileManager.ACTION_CURRENT_PROFILE_CHANGED.equals(intent.getAction())) {
                    Profile profile = (Profile) intent.getParcelableExtra(ProfileManager.EXTRA_OLD_PROFILE);
                    ((ProfileTracker) this.Wja3o2vx62).HISPj7KHQ7((Profile) intent.getParcelableExtra(ProfileManager.EXTRA_NEW_PROFILE));
                    return;
                }
                return;
            case 3:
                ((C0466OooO0oO) this.Wja3o2vx62).Wja3o2vx62();
                return;
            case 4:
                ((C0627OooOOoo) this.Wja3o2vx62).DxDJysLV5r();
                return;
            case 5:
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                int i = 0;
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (!(type == 4 || type == 5)) {
                                        if (type != 6) {
                                            i = type != 9 ? 8 : 7;
                                        }
                                        i = 5;
                                    }
                                }
                                i = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i = 3;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 14:
                                case 15:
                                case 17:
                                    i = 4;
                                    break;
                                case 13:
                                    break;
                                case 18:
                                    break;
                                case 20:
                                    if (C1919OooOo0o.HISPj7KHQ7 >= 29) {
                                        i = 9;
                                        break;
                                    }
                                    break;
                                default:
                                    i = 6;
                                    break;
                            }
                        } else {
                            i = 1;
                        }
                    } catch (SecurityException unused) {
                    }
                }
                int i2 = C1919OooOo0o.HISPj7KHQ7;
                OooOOO oooOOO = (OooOOO) this.Wja3o2vx62;
                if (i2 < 31 || i != 5) {
                    OooOOO.HISPj7KHQ7(oooOOO, i);
                    return;
                }
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    telephonyManager.getClass();
                    OooOOO0 oooOOO0 = new OooOOO0(oooOOO);
                    telephonyManager.registerTelephonyCallback(context.getMainExecutor(), oooOOO0);
                    telephonyManager.unregisterTelephonyCallback(oooOOO0);
                    return;
                } catch (RuntimeException unused2) {
                    OooOOO.HISPj7KHQ7(oooOOO, 5);
                    return;
                }
            case 6:
                if (!isInitialStickyBroadcast()) {
                    C2014OooO00o oooO00o = (C2014OooO00o) this.Wja3o2vx62;
                    oooO00o.BsUTWEAMAI(C2010BsUTWEAMAI.Wja3o2vx62(context, intent, oooO00o.audioAttributes, oooO00o.routedDevice));
                    return;
                }
                return;
            case 7:
                C8255OooO0o0.OooOOO0(context, "context");
                C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
                ((C2862BsUTWEAMAI) this.Wja3o2vx62).OooO00o(intent);
                return;
            case 8:
                if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE") && HISPj7KHQ7.DxDJysLV5r(context)) {
                    OAuthActivity oAuthActivity = (OAuthActivity) this.Wja3o2vx62;
                    if (oAuthActivity.R7N8DF4OVS()) {
                        oAuthActivity.cWbN6pumKk();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService("connectivity");
                int i3 = 0;
                if (connectivityManager2 != null) {
                    try {
                        NetworkInfo activeNetworkInfo2 = connectivityManager2.getActiveNetworkInfo();
                        if (activeNetworkInfo2 != null && activeNetworkInfo2.isConnected()) {
                            int type2 = activeNetworkInfo2.getType();
                            if (type2 != 0) {
                                if (type2 != 1) {
                                    if (!(type2 == 4 || type2 == 5)) {
                                        if (type2 != 6) {
                                            i3 = type2 != 9 ? 8 : 7;
                                        }
                                        i3 = 5;
                                    }
                                }
                                i3 = 2;
                            }
                            switch (activeNetworkInfo2.getSubtype()) {
                                case 1:
                                case 2:
                                    i3 = 3;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 14:
                                case 15:
                                case 17:
                                    i3 = 4;
                                    break;
                                case 13:
                                    break;
                                case 18:
                                    break;
                                case 20:
                                    if (C4650Oooo0o0.HISPj7KHQ7 >= 29) {
                                        i3 = 9;
                                        break;
                                    }
                                    break;
                                default:
                                    i3 = 6;
                                    break;
                            }
                        } else {
                            i3 = 1;
                        }
                    } catch (SecurityException unused3) {
                    }
                }
                int i4 = C4650Oooo0o0.HISPj7KHQ7;
                C4639OooOoO oooOoO = (C4639OooOoO) this.Wja3o2vx62;
                if (i4 < 31 || i3 != 5) {
                    C4639OooOoO.HISPj7KHQ7(oooOoO, i3);
                    return;
                }
                try {
                    TelephonyManager telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                    telephonyManager2.getClass();
                    C4640OooOoO0 oooOoO0 = new C4640OooOoO0(oooOoO);
                    telephonyManager2.registerTelephonyCallback(context.getMainExecutor(), oooOoO0);
                    telephonyManager2.unregisterTelephonyCallback(oooOoO0);
                    return;
                } catch (RuntimeException unused4) {
                    C4639OooOoO.HISPj7KHQ7(oooOoO, 5);
                    return;
                }
            default:
                if (intent == null || !"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                    C7543eyd3OXAZgV.OyIbF7L6XB("NetAvailabilityReceiver", "onReceive: intent was null or getAction() was mismatched", new Object[0]);
                    return;
                }
                boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
                zendesk.core.HISPj7KHQ7 hISPj7KHQ7 = (zendesk.core.HISPj7KHQ7) this.Wja3o2vx62;
                if (booleanExtra) {
                    hISPj7KHQ7.HISPj7KHQ7();
                    return;
                } else {
                    hISPj7KHQ7.Wja3o2vx62();
                    return;
                }
        }
    }
}
