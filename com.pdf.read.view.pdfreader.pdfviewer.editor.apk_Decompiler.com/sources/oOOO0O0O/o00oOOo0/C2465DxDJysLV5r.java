package oOOO0O0O.o00OoOO0;

import android.content.Context;
import android.content.Intent;
import androidx.room.RoomDatabase$JournalMode;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import oOOO0O0O.o00Ooo0O.C2620Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2626R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

/* renamed from: oOOO0O0O.o00OoOO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2465DxDJysLV5r {
    public final List BsUTWEAMAI;
    public final C2478OooOo0o DxDJysLV5r;
    public final Context HISPj7KHQ7;
    public final boolean OooO;
    public final Intent OooO00o;
    public final boolean OooO0O0;
    public final boolean OooO0OO;
    public final String OooO0Oo;
    public final Callable OooO0o;
    public final File OooO0o0;
    public final List OooO0oO;
    public final List OooO0oo;
    public final C2620Wja3o2vx62 OooOO0;
    public final C9869SJowARcXwM OooOO0O;
    public final boolean OooOO0o;
    public final Executor OyIbF7L6XB;
    public final boolean R7N8DF4OVS;
    public final Executor SJowARcXwM;
    public final String Wja3o2vx62;
    public final RoomDatabase$JournalMode cWbN6pumKk;
    public final C2626R7N8DF4OVS eyd3OXAZgV;
    private final Set<Integer> migrationNotRequiredFrom;
    private boolean useTempTrackingTable;

    public C2465DxDJysLV5r(Context context, String str, C2626R7N8DF4OVS r7n8df4ovs, C2478OooOo0o oooOo0o, List list, boolean z, RoomDatabase$JournalMode roomDatabase$JournalMode, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, Set set, String str2, File file, Callable callable, List list2, List list3, boolean z4, C2620Wja3o2vx62 wja3o2vx62, C9869SJowARcXwM sJowARcXwM) {
        RoomDatabase$JournalMode roomDatabase$JournalMode2 = roomDatabase$JournalMode;
        Executor executor3 = executor;
        Executor executor4 = executor2;
        Intent intent2 = intent;
        List list4 = list2;
        List list5 = list3;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oooOo0o, "migrationContainer");
        C8255OooO0o0.OooOOO0(roomDatabase$JournalMode2, "journalMode");
        C8255OooO0o0.OooOOO0(executor3, "queryExecutor");
        C8255OooO0o0.OooOOO0(executor4, "transactionExecutor");
        C8255OooO0o0.OooOOO0(list4, "typeConverters");
        C8255OooO0o0.OooOOO0(list5, "autoMigrationSpecs");
        this.HISPj7KHQ7 = context;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = r7n8df4ovs;
        this.DxDJysLV5r = oooOo0o;
        this.BsUTWEAMAI = list;
        this.R7N8DF4OVS = z;
        this.cWbN6pumKk = roomDatabase$JournalMode2;
        this.SJowARcXwM = executor3;
        this.OyIbF7L6XB = executor4;
        this.OooO00o = intent2;
        this.OooO0O0 = z2;
        this.OooO0OO = z3;
        this.migrationNotRequiredFrom = set;
        this.OooO0Oo = str2;
        this.OooO0o0 = file;
        this.OooO0o = callable;
        this.OooO0oO = list4;
        this.OooO0oo = list5;
        this.OooO = z4;
        this.OooOO0 = wja3o2vx62;
        this.OooOO0O = sJowARcXwM;
        this.OooOO0o = intent2 != null;
        this.useTempTrackingTable = true;
    }

    public static C2465DxDJysLV5r HISPj7KHQ7(C2465DxDJysLV5r dxDJysLV5r, ArrayList arrayList) {
        C2465DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        Set<Integer> set = dxDJysLV5r2.migrationNotRequiredFrom;
        Context context = dxDJysLV5r2.HISPj7KHQ7;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C2478OooOo0o oooOo0o = dxDJysLV5r2.DxDJysLV5r;
        C2478OooOo0o oooOo0o2 = oooOo0o;
        C8255OooO0o0.OooOOO0(oooOo0o, "migrationContainer");
        RoomDatabase$JournalMode roomDatabase$JournalMode = dxDJysLV5r2.cWbN6pumKk;
        RoomDatabase$JournalMode roomDatabase$JournalMode2 = roomDatabase$JournalMode;
        C8255OooO0o0.OooOOO0(roomDatabase$JournalMode, "journalMode");
        Executor executor = dxDJysLV5r2.SJowARcXwM;
        Executor executor2 = executor;
        C8255OooO0o0.OooOOO0(executor, "queryExecutor");
        Executor executor3 = dxDJysLV5r2.OyIbF7L6XB;
        Executor executor4 = executor3;
        C8255OooO0o0.OooOOO0(executor3, "transactionExecutor");
        List list = dxDJysLV5r2.OooO0oO;
        List list2 = list;
        C8255OooO0o0.OooOOO0(list, "typeConverters");
        List list3 = dxDJysLV5r2.OooO0oo;
        List list4 = list3;
        C8255OooO0o0.OooOOO0(list3, "autoMigrationSpecs");
        return new C2465DxDJysLV5r(context2, dxDJysLV5r2.Wja3o2vx62, dxDJysLV5r2.eyd3OXAZgV, oooOo0o2, arrayList, dxDJysLV5r2.R7N8DF4OVS, roomDatabase$JournalMode2, executor2, executor4, dxDJysLV5r2.OooO00o, dxDJysLV5r2.OooO0O0, dxDJysLV5r2.OooO0OO, set, dxDJysLV5r2.OooO0Oo, dxDJysLV5r2.OooO0o0, dxDJysLV5r2.OooO0o, list2, list4, dxDJysLV5r2.OooO, dxDJysLV5r2.OooOO0, dxDJysLV5r2.OooOO0O);
    }

    public final void DxDJysLV5r(boolean z) {
        this.useTempTrackingTable = z;
    }

    public final Set Wja3o2vx62() {
        return this.migrationNotRequiredFrom;
    }

    public final boolean eyd3OXAZgV() {
        return this.useTempTrackingTable;
    }
}
