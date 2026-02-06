package com.facebook.login;

import android.content.DialogInterface;
import com.facebook.login.DeviceAuthDialog;
import java.util.Date;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class Wja3o2vx62 implements DialogInterface.OnClickListener {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ DeviceAuthDialog o0000OO0;
    public final /* synthetic */ DxDJysLV5r o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ Date o0000Oo;
    public final /* synthetic */ Date o0000Oo0;

    public /* synthetic */ Wja3o2vx62(DeviceAuthDialog deviceAuthDialog, String str, DxDJysLV5r dxDJysLV5r, String str2, Date date, Date date2) {
        this.o0000OO0 = deviceAuthDialog;
        this.o0000OO = str;
        this.o0000OOO = dxDJysLV5r;
        this.o0000OOo = str2;
        this.o0000Oo0 = date;
        this.o0000Oo = date2;
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        DeviceAuthDialog.Companion companion = DeviceAuthDialog.Companion;
        DeviceAuthDialog deviceAuthDialog = this.o0000OO0;
        C8255OooO0o0.OooOOO0(deviceAuthDialog, "this$0");
        String str = this.o0000OO;
        C8255OooO0o0.OooOOO0(str, "$userId");
        DxDJysLV5r dxDJysLV5r = this.o0000OOO;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "$permissions");
        String str2 = this.o0000OOo;
        C8255OooO0o0.OooOOO0(str2, "$accessToken");
        deviceAuthDialog.OyIbF7L6XB(str, dxDJysLV5r, str2, this.o0000Oo0, this.o0000Oo);
    }
}
