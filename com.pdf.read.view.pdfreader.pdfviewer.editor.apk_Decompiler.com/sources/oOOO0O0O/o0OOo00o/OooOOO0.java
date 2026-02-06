package oOOO0O0O.o0OOo00O;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class OooOOO0 extends SQLiteOpenHelper {
    private static final String CREATE_CONTEXTS_SQL_V1 = "CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)";
    private static final String CREATE_CONTEXT_BACKEND_PRIORITY_INDEX_V1 = "CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)";
    private static final String CREATE_EVENTS_SQL_V1 = "CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)";
    private static final String CREATE_EVENT_BACKEND_INDEX_V1 = "CREATE INDEX events_backend_id on events(context_id)";
    private static final String CREATE_EVENT_METADATA_SQL_V1 = "CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)";
    private static final String CREATE_GLOBAL_LOG_EVENT_STATE_TABLE = "CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)";
    private static final String CREATE_INITIAL_GLOBAL_LOG_EVENT_STATE_VALUE_SQL = ("INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")");
    private static final String CREATE_LOG_EVENT_DROPPED_TABLE = "CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))";
    private static final String CREATE_PAYLOADS_TABLE_V4 = "CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))";
    private static final String DROP_CONTEXTS_SQL = "DROP TABLE transport_contexts";
    private static final String DROP_EVENTS_SQL = "DROP TABLE events";
    private static final String DROP_EVENT_METADATA_SQL = "DROP TABLE event_metadata";
    private static final String DROP_GLOBAL_LOG_EVENT_STATE_SQL = "DROP TABLE IF EXISTS global_log_event_state";
    private static final String DROP_LOG_EVENT_DROPPED_SQL = "DROP TABLE IF EXISTS log_event_dropped";
    private static final String DROP_PAYLOADS_SQL = "DROP TABLE IF EXISTS event_payloads";
    private static final List<C4135OooOO0o> INCREMENTAL_MIGRATIONS;
    private static final C4135OooOO0o MIGRATE_TO_V1;
    private static final C4135OooOO0o MIGRATE_TO_V2;
    private static final C4135OooOO0o MIGRATE_TO_V3;
    private static final C4135OooOO0o MIGRATE_TO_V4;
    private static final C4135OooOO0o MIGRATE_TO_V6;
    private static final C4135OooOO0o MIGRATE_TO_V7;
    private static final C4135OooOO0o MIGRATION_TO_V5;
    public static final int o0000OO0 = 7;
    private boolean configured = false;
    private final int schemaVersion;

    static {
        OooOO0O oooOO0O = new OooOO0O(0);
        MIGRATE_TO_V1 = oooOO0O;
        OooOO0O oooOO0O2 = new OooOO0O(1);
        MIGRATE_TO_V2 = oooOO0O2;
        OooOO0O oooOO0O3 = new OooOO0O(2);
        MIGRATE_TO_V3 = oooOO0O3;
        OooOO0O oooOO0O4 = new OooOO0O(3);
        MIGRATE_TO_V4 = oooOO0O4;
        OooOO0O oooOO0O5 = new OooOO0O(4);
        MIGRATION_TO_V5 = oooOO0O5;
        OooOO0O oooOO0O6 = new OooOO0O(5);
        MIGRATE_TO_V6 = oooOO0O6;
        OooOO0O oooOO0O7 = new OooOO0O(6);
        MIGRATE_TO_V7 = oooOO0O7;
        INCREMENTAL_MIGRATIONS = Arrays.asList(new C4135OooOO0o[]{oooOO0O, oooOO0O2, oooOO0O3, oooOO0O4, oooOO0O5, oooOO0O6, oooOO0O7});
    }

    public OooOOO0(Context context, String str, int i) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.schemaVersion = i;
    }

    public static /* synthetic */ void Wja3o2vx62(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(DROP_LOG_EVENT_DROPPED_SQL);
        sQLiteDatabase.execSQL(DROP_GLOBAL_LOG_EVENT_STATE_SQL);
        sQLiteDatabase.execSQL(CREATE_LOG_EVENT_DROPPED_TABLE);
        sQLiteDatabase.execSQL(CREATE_GLOBAL_LOG_EVENT_STATE_TABLE);
        sQLiteDatabase.execSQL(CREATE_INITIAL_GLOBAL_LOG_EVENT_STATE_VALUE_SQL);
    }

    public static void eyd3OXAZgV(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        List<C4135OooOO0o> list = INCREMENTAL_MIGRATIONS;
        if (i2 <= list.size()) {
            while (i < i2) {
                INCREMENTAL_MIGRATIONS.get(i).HISPj7KHQ7(sQLiteDatabase);
                i++;
            }
            return;
        }
        StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "Migration from ", " to ", " was requested, but cannot be performed. Only ");
        BsUTWEAMAI.append(list.size());
        BsUTWEAMAI.append(" migrations are provided");
        throw new IllegalArgumentException(BsUTWEAMAI.toString());
    }

    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.configured = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        int i = this.schemaVersion;
        if (!this.configured) {
            onConfigure(sQLiteDatabase);
        }
        eyd3OXAZgV(sQLiteDatabase, 0, i);
    }

    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL(DROP_EVENTS_SQL);
        sQLiteDatabase.execSQL(DROP_EVENT_METADATA_SQL);
        sQLiteDatabase.execSQL(DROP_CONTEXTS_SQL);
        sQLiteDatabase.execSQL(DROP_PAYLOADS_SQL);
        sQLiteDatabase.execSQL(DROP_LOG_EVENT_DROPPED_SQL);
        sQLiteDatabase.execSQL(DROP_GLOBAL_LOG_EVENT_STATE_SQL);
        if (!this.configured) {
            onConfigure(sQLiteDatabase);
        }
        eyd3OXAZgV(sQLiteDatabase, 0, i2);
    }

    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (!this.configured) {
            onConfigure(sQLiteDatabase);
        }
    }

    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (!this.configured) {
            onConfigure(sQLiteDatabase);
        }
        eyd3OXAZgV(sQLiteDatabase, i, i2);
    }
}
