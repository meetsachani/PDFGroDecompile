package oOOO0O0O.o0OOOOOo;

import android.graphics.PointF;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.PermissionEventType;
import io.grpc.ChannelLogger$ChannelLogLevel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0000oO.BsUTWEAMAI;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;
import oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oOOOOo00.HISPj7KHQ7;
import oOOO0O0O.oOo0000O.C9627Oooo0o0;
import oOOO0O0O.oOo0000O.C9684o000Ooo;
import oOOO0O0O.oOo0000O.o00000;
import oOOO0O0O.oOo0000O.o000000;
import oOOO0O0O.oOo0000O.o00000O;
import oOOO0O0O.oOo0000O.oo0o0Oo;
import org.slf4j.ILoggerFactory;

/* renamed from: oOOO0O0O.o0OOOOOo.Wja3o2vx62  reason: case insensitive filesystem */
public class C4023Wja3o2vx62 implements BsUTWEAMAI, ILoggerFactory, C9684o000Ooo {
    public Object o0000OO;
    public boolean o0000OO0;
    public Object o0000OOO;

    public C4023Wja3o2vx62(boolean z, cWbN6pumKk cwbn6pumkk, Object obj) {
        this.o0000OO0 = z;
        this.o0000OO = cwbn6pumkk;
        this.o0000OOO = obj;
    }

    public synchronized HISPj7KHQ7 BsUTWEAMAI(String str) {
        oOOO0O0O.oOOOOo0O.HISPj7KHQ7 hISPj7KHQ7;
        hISPj7KHQ7 = (oOOO0O0O.oOOOOo0O.HISPj7KHQ7) ((HashMap) this.o0000OO).get(str);
        if (hISPj7KHQ7 == null) {
            hISPj7KHQ7 = new oOOO0O0O.oOOOOo0O.HISPj7KHQ7(str, (LinkedBlockingQueue) this.o0000OOO, this.o0000OO0);
            ((HashMap) this.o0000OO).put(str, hISPj7KHQ7);
        }
        return hISPj7KHQ7;
    }

    public boolean HISPj7KHQ7(View view) {
        C4023Wja3o2vx62 wja3o2vx62 = (C4023Wja3o2vx62) this.o0000OOO;
        return wja3o2vx62 != null ? wja3o2vx62.HISPj7KHQ7(view) : oOOO0O0O.oO000Oo.HISPj7KHQ7.HISPj7KHQ7(view, (PointF) this.o0000OO, this.o0000OO0);
    }

    public void OooO00o() {
        PermissionEventType permissionEventType = DeviceExtKt.BsUTWEAMAI() ? PermissionEventType.MANAGE_EXTERNAL_STORAGE : PermissionEventType.WRITE_EXTERNAL_STORAGE;
        HomeActivity homeActivity = (HomeActivity) this.o0000OO;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0oO(homeActivity, R.string.screen_home, permissionEventType, false);
        if (this.o0000OO0) {
            HomeActivity.OooOo0O(homeActivity);
        }
    }

    public void OooO0OO() {
    }

    public void OooO0Oo() {
        C5505OooOOO0.OoooOoO(this.o0000OO0, "transportShutdown() must be called before transportTerminated().");
        o00000O o00000o = (o00000O) this.o0000OOO;
        C7555OooO0OO OooOOOo = o00000o.channelLogger;
        ChannelLogger$ChannelLogLevel channelLogger$ChannelLogLevel = ChannelLogger$ChannelLogLevel.INFO;
        C9627Oooo0o0 oooo0o0 = (C9627Oooo0o0) this.o0000OO;
        OooOOOo.Wja3o2vx62(channelLogger$ChannelLogLevel, "{0} Terminated", oooo0o0.Wja3o2vx62());
        o000000 o000000 = (o000000) oooo0o0;
        o00000o.channelz.R7N8DF4OVS(o000000);
        o00000O.OooOOoo(o00000o, o000000, false);
        Iterator it2 = o00000o.transportFilters.iterator();
        if (!it2.hasNext()) {
            o00000o.syncContext.execute(new o00000(this, 1));
            return;
        }
        C2371HISPj7KHQ7.OooOo00(it2.next());
        oooo0o0.eyd3OXAZgV();
        throw null;
    }

    public void OooO0o(boolean z) {
        PermissionEventType permissionEventType = DeviceExtKt.BsUTWEAMAI() ? PermissionEventType.MANAGE_EXTERNAL_STORAGE : PermissionEventType.WRITE_EXTERNAL_STORAGE;
        HomeActivity homeActivity = (HomeActivity) this.o0000OO;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0oO(homeActivity, R.string.screen_home, permissionEventType, true);
        Function0 function0 = (Function0) this.o0000OOO;
        if (function0 != null) {
            function0.invoke();
        }
        if (this.o0000OO0) {
            HomeActivity.OooOo0O(homeActivity);
        }
    }

    public void OooO0oO(C7622o0000oO o0000oo) {
        o00000O o00000o = (o00000O) this.o0000OOO;
        o00000o.channelLogger.Wja3o2vx62(ChannelLogger$ChannelLogLevel.INFO, "{0} SHUTDOWN with {1}", ((C9627Oooo0o0) this.o0000OO).Wja3o2vx62(), o00000O.OooOooO(o0000oo));
        this.o0000OO0 = true;
        o00000o.syncContext.execute(new oo0o0Oo(1, this, o0000oo));
    }

    public C7616eyd3OXAZgV OyIbF7L6XB(C7616eyd3OXAZgV eyd3oxazgv) {
        Iterator it2 = ((o00000O) this.o0000OOO).transportFilters.iterator();
        if (!it2.hasNext()) {
            return eyd3oxazgv;
        }
        C2371HISPj7KHQ7.OooOo00(it2.next());
        throw null;
    }

    public void R7N8DF4OVS() {
        o00000O o00000o = (o00000O) this.o0000OOO;
        o00000o.channelLogger.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.INFO, "READY");
        o00000o.syncContext.execute(new o00000(this, 0));
    }

    public void SJowARcXwM(boolean z) {
        o00000O.OooOOoo((o00000O) this.o0000OOO, (o000000) ((C9627Oooo0o0) this.o0000OO), z);
    }

    public boolean Wja3o2vx62(View view) {
        C4023Wja3o2vx62 wja3o2vx62 = (C4023Wja3o2vx62) this.o0000OOO;
        return wja3o2vx62 != null ? wja3o2vx62.Wja3o2vx62(view) : oOOO0O0O.oO000Oo.HISPj7KHQ7.Wja3o2vx62(view, (PointF) this.o0000OO);
    }
}
