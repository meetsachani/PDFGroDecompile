package oOOO0O0O.oO000o0o;

import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.net.Uri;
import android.widget.RemoteViews;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import kotlin.Unit;
import oOOO0O0O.o000OOO.C1427OooOO0o;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO000o0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7238HISPj7KHQ7 {
    @Nullable
    private RemoteViews collapsedRemoteView;
    @Nullable
    private RemoteViews extendedRemoteView;
    @NotNull
    private final String mChannelId;
    @NotNull
    private final Context mContext;

    public C7238HISPj7KHQ7(Context context, String str) {
        C8255OooO0o0.OooOOO0(context, "mContext");
        this.mContext = context;
        this.mChannelId = str;
    }

    public static void HISPj7KHQ7(C7238HISPj7KHQ7 hISPj7KHQ7, RemoteViews remoteViews, int i, int i2, int i3) {
        Context context = hISPj7KHQ7.mContext;
        C8255OooO0o0.OooOOO0(context, "<this>");
        Intent intent = new Intent(context, SplashActivity.class);
        intent.putExtra(C3607eyd3OXAZgV.OooOo0o(R.string.key_is_from, context), C3607eyd3OXAZgV.OooOo0o(R.string.key_open_from_sticky_notification, context));
        intent.putExtra(C3607eyd3OXAZgV.OooOo0o(R.string.key_internal_redirection, hISPj7KHQ7.mContext), "true");
        intent.putExtra(C3607eyd3OXAZgV.OooOo0o(R.string.key_internal_external_value, hISPj7KHQ7.mContext), C3607eyd3OXAZgV.OooOo0o(i3, hISPj7KHQ7.mContext));
        intent.setFlags(268468224);
        remoteViews.setOnClickPendingIntent(i2, PendingIntent.getActivity(context, i, intent, 201326592));
    }

    public final void BsUTWEAMAI() {
        try {
            if (C8252OooO0OO.OooOOoo(this.mContext)) {
                C1427OooOO0o Wja3o2vx62 = Wja3o2vx62();
                C8368OooOo0o.Oooo00o(this.mContext).notify(this.mContext.getResources().getInteger(R.integer.sn_notification_id), Wja3o2vx62 != null ? Wja3o2vx62.Wja3o2vx62() : null);
            }
        } catch (Exception unused) {
        }
    }

    public final void DxDJysLV5r(RemoteViews remoteViews) {
        remoteViews.setTextViewText(R.id.snTextHome, C3607eyd3OXAZgV.OooOo0o(R.string.sn_home, this.mContext));
        remoteViews.setTextViewText(R.id.snTextRecent, C3607eyd3OXAZgV.OooOo0o(R.string.sn_recent, this.mContext));
        remoteViews.setTextViewText(R.id.snTextFav, C3607eyd3OXAZgV.OooOo0o(R.string.sn_fav, this.mContext));
        remoteViews.setTextViewText(R.id.snTextTools, C3607eyd3OXAZgV.OooOo0o(R.string.sn_tools, this.mContext));
        HISPj7KHQ7(this, remoteViews, 1, R.id.snButtonhome, R.string.key_redirect_home);
        HISPj7KHQ7(this, remoteViews, 2, R.id.snButtonRecent, R.string.key_redirect_recent);
        HISPj7KHQ7(this, remoteViews, 3, R.id.snButtonFav, R.string.key_redirect_favorites);
        HISPj7KHQ7(this, remoteViews, 4, R.id.snButtonTools, R.string.key_redirect_tool);
    }

    public final C1427OooOO0o Wja3o2vx62() {
        try {
            if (this.extendedRemoteView == null) {
                RemoteViews remoteViews = new RemoteViews(this.mContext.getPackageName(), R.layout.sticky_notification_big_layout);
                this.extendedRemoteView = remoteViews;
                DxDJysLV5r(remoteViews);
            }
            if (this.collapsedRemoteView == null) {
                RemoteViews remoteViews2 = new RemoteViews(this.mContext.getPackageName(), R.layout.sticky_notification_small_layout);
                this.collapsedRemoteView = remoteViews2;
                DxDJysLV5r(remoteViews2);
            }
            C1427OooOO0o oooOO0o = new C1427OooOO0o(this.mContext, this.mChannelId);
            oooOO0o.BsUTWEAMAI = C1427OooOO0o.eyd3OXAZgV(C3607eyd3OXAZgV.OooOo0o(R.string.sn_app_name, this.mContext));
            oooOO0o.R7N8DF4OVS = C1427OooOO0o.eyd3OXAZgV(C3607eyd3OXAZgV.OooOo0o(R.string.sn_app_name, this.mContext));
            oooOO0o.OooOO0 = this.extendedRemoteView;
            oooOO0o.OooO = this.collapsedRemoteView;
            oooOO0o.OooOOO0.icon = 2131231505;
            oooOO0o.OooO00o = 1;
            oooOO0o.DxDJysLV5r(16, false);
            oooOO0o.DxDJysLV5r(8, true);
            oooOO0o.BsUTWEAMAI((Uri) null);
            return oooOO0o;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void eyd3OXAZgV() {
        Context context = this.mContext;
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.sn_notification_channel_id, context);
        String OooOo0o2 = C3607eyd3OXAZgV.OooOo0o(R.string.sn_notification_channel_name, this.mContext);
        C8255OooO0o0.OooOOO0(context, "<this>");
        if (DeviceExtKt.SJowARcXwM()) {
            NotificationChannel notificationChannel = new NotificationChannel(OooOo0o, OooOo0o2, 3);
            C8255OooO0o0.OooOOO0(notificationChannel, "$this$buildNotificationChannel");
            notificationChannel.setSound(Uri.EMPTY, new AudioAttributes.Builder().setUsage(5).setContentType(1).build());
            notificationChannel.setDescription(C3607eyd3OXAZgV.OooOo0o(R.string.sn_notification_channel_description, this.mContext));
            Unit unit = Unit.INSTANCE;
            C8368OooOo0o.Oooo00o(context).createNotificationChannel(notificationChannel);
        }
    }
}
