package com.moloco.sdk.acm.db;

import oOOO0O0O.o00OoOO0.C2486Oooo00O;

public final class BsUTWEAMAI extends C2486Oooo00O {
    public final /* synthetic */ int HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BsUTWEAMAI(androidx.room.BsUTWEAMAI bsUTWEAMAI, int i) {
        super(bsUTWEAMAI);
        this.HISPj7KHQ7 = i;
    }

    public final String eyd3OXAZgV() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return "DELETE FROM events";
            case 1:
                return "DELETE FROM sqlite_sequence WHERE name='events'";
            case 2:
                return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
            case 3:
                return "DELETE FROM SystemIdInfo where work_spec_id=?";
            case 4:
                return "DELETE from WorkProgress where work_spec_id=?";
            case 5:
                return "DELETE FROM WorkProgress";
            case 6:
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            case 7:
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            case 8:
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            case 9:
                return "UPDATE workspec SET generation=generation+1 WHERE id=?";
            case 10:
                return "DELETE FROM workspec WHERE id=?";
            case 11:
                return "UPDATE workspec SET state=? WHERE id=?";
            case 12:
                return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
            case 13:
                return "UPDATE workspec SET output=? WHERE id=?";
            case 14:
                return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
            case 15:
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            case 16:
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            case 17:
                return "DELETE FROM worktag WHERE work_spec_id=?";
            case 18:
                return "UPDATE all_documents SET last_opened = ? WHERE id = ?";
            case 19:
                return "UPDATE all_documents SET last_modified = ? WHERE id = ?";
            case 20:
                return "UPDATE all_documents SET is_favorite = ? WHERE id = ?";
            case 21:
                return "UPDATE all_documents SET isHighlighted = ? WHERE id = ?";
            case 22:
                return "DELETE FROM all_documents WHERE id = ?";
            default:
                return "UPDATE all_documents SET name = ? WHERE id = ?";
        }
    }
}
