package oOOO0O0O.OoooO0;

import android.app.Notification;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;
import com.five_corp.ad.internal.n;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import oOOO0O0O.o000oOoO.C1652OooO00o;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOO0O0.BsUTWEAMAI;
import oOOO0O0O.o0OOOO.C4019HISPj7KHQ7;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;

/* renamed from: oOOO0O0O.OoooO0.Oooo0OO  reason: case insensitive filesystem */
public final class C0698Oooo0OO implements Runnable {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ C0698Oooo0OO(Object obj, int i, Parcelable parcelable, int i2) {
        this.o0000OO0 = i2;
        this.o0000OOo = obj;
        this.o0000OO = i;
        this.o0000OOO = parcelable;
    }

    public final void run() {
        C4023Wja3o2vx62 wja3o2vx62;
        C4023Wja3o2vx62 wja3o2vx622;
        C4023Wja3o2vx62 wja3o2vx623;
        switch (this.o0000OO0) {
            case 0:
                int i = this.o0000OO;
                ((TextView) this.o0000OOO).setTypeface((Typeface) this.o0000OOo, i);
                return;
            case 1:
                ((C1652OooO00o) this.o0000OOo).o0000OO0.onNavigationEvent(this.o0000OO, (Bundle) this.o0000OOO);
                return;
            case 2:
                ((SystemForegroundService) this.o0000OOo).o0000OO.notify(this.o0000OO, (Notification) this.o0000OOO);
                return;
            case 3:
                C4019HISPj7KHQ7 hISPj7KHQ7 = (C4019HISPj7KHQ7) this.o0000OOo;
                FileOutputStream fileOutputStream = hISPj7KHQ7.SJowARcXwM;
                if (fileOutputStream != null) {
                    wja3o2vx62 = new C4023Wja3o2vx62(true, (cWbN6pumKk) null, fileOutputStream);
                } else {
                    if (hISPj7KHQ7.cWbN6pumKk) {
                        wja3o2vx623 = new C4023Wja3o2vx62(false, new cWbN6pumKk(n.FILE_WRITER_ALREADY_CLOSED, (String) null, (Throwable) null), (Object) null);
                    } else {
                        String str = hISPj7KHQ7.Wja3o2vx62;
                        Wja3o2vx62 wja3o2vx624 = hISPj7KHQ7.eyd3OXAZgV;
                        wja3o2vx624.getClass();
                        try {
                            wja3o2vx622 = new C4023Wja3o2vx62(true, (cWbN6pumKk) null, new FileOutputStream(new File((File) wja3o2vx624.o0000OO, str), true));
                        } catch (FileNotFoundException e) {
                            wja3o2vx622 = new C4023Wja3o2vx62(false, new cWbN6pumKk(n.FIVE_DIRECTORY_OPEN_OUTPUT_STREAM_FILE_NOT_FOUND, (String) null, e), (Object) null);
                        }
                        if (!wja3o2vx622.o0000OO0) {
                            wja3o2vx623 = new C4023Wja3o2vx62(false, (cWbN6pumKk) wja3o2vx622.o0000OO, (Object) null);
                        } else {
                            FileOutputStream fileOutputStream2 = (FileOutputStream) wja3o2vx622.o0000OOO;
                            hISPj7KHQ7.SJowARcXwM = fileOutputStream2;
                            try {
                                fileOutputStream2.getChannel().truncate((long) hISPj7KHQ7.HISPj7KHQ7);
                                wja3o2vx62 = new C4023Wja3o2vx62(true, (cWbN6pumKk) null, hISPj7KHQ7.SJowARcXwM);
                            } catch (IOException e2) {
                                wja3o2vx62 = new C4023Wja3o2vx62(false, new cWbN6pumKk(n.FILE_WRITER_FILE_OUTPUT_STREAM_TRUNCATE_ERROR, (String) null, e2), (Object) null);
                            }
                        }
                    }
                    wja3o2vx62 = wja3o2vx623;
                }
                if (!wja3o2vx62.o0000OO0) {
                    hISPj7KHQ7.BsUTWEAMAI.Wja3o2vx62((cWbN6pumKk) wja3o2vx62.o0000OO);
                    hISPj7KHQ7.HISPj7KHQ7();
                    return;
                }
                try {
                    ((FileOutputStream) wja3o2vx62.o0000OOO).write((byte[]) this.o0000OOO, 0, this.o0000OO);
                    BsUTWEAMAI bsUTWEAMAI = hISPj7KHQ7.BsUTWEAMAI;
                    return;
                } catch (IOException unused) {
                    hISPj7KHQ7.BsUTWEAMAI.Wja3o2vx62(new cWbN6pumKk(n.FILE_WRITER_FILE_OUTPUT_STREAM_WRITE_ERROR, (String) null, (Throwable) null));
                    hISPj7KHQ7.HISPj7KHQ7();
                    return;
                }
            default:
                ((BottomSheetBehavior) this.o0000OOo).OoooOOO((View) this.o0000OOO, this.o0000OO, false);
                return;
        }
    }

    public /* synthetic */ C0698Oooo0OO(Object obj, Object obj2, int i, int i2) {
        this.o0000OO0 = i2;
        this.o0000OOo = obj;
        this.o0000OOO = obj2;
        this.o0000OO = i;
    }

    public C0698Oooo0OO(TextView textView, Typeface typeface, int i) {
        this.o0000OO0 = 0;
        this.o0000OOO = textView;
        this.o0000OOo = typeface;
        this.o0000OO = i;
    }
}
