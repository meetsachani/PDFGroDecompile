package com.ping.comed.collect;

import com.ping.comed.collect.ImmutableMapEntry;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

/* renamed from: com.ping.comed.collect.OooOoo0  reason: case insensitive filesystem */
public class C6979OooOoo0 {
    public ImmutableMapEntry.TerminalEntry[] HISPj7KHQ7 = new ImmutableMapEntry.TerminalEntry[4];
    public int Wja3o2vx62 = 0;

    public void DxDJysLV5r(Map map) {
        int size = map.size() + this.Wja3o2vx62;
        ImmutableMapEntry.TerminalEntry[] terminalEntryArr = this.HISPj7KHQ7;
        if (size > terminalEntryArr.length) {
            this.HISPj7KHQ7 = (ImmutableMapEntry.TerminalEntry[]) C9850o000Ooo.R7N8DF4OVS(C9850o000Ooo.OooO0Oo(terminalEntryArr.length, size), terminalEntryArr);
        }
        for (Map.Entry eyd3OXAZgV : map.entrySet()) {
            eyd3OXAZgV(eyd3OXAZgV);
        }
    }

    public ImmutableMap HISPj7KHQ7() {
        int i = this.Wja3o2vx62;
        return i != 0 ? i != 1 ? new RegularImmutableMap(i, this.HISPj7KHQ7) : ImmutableMap.of(this.HISPj7KHQ7[0].getKey(), this.HISPj7KHQ7[0].getValue()) : ImmutableMap.of();
    }

    public C6979OooOoo0 Wja3o2vx62(Object obj, Object obj2) {
        int i = this.Wja3o2vx62 + 1;
        ImmutableMapEntry.TerminalEntry[] terminalEntryArr = this.HISPj7KHQ7;
        if (i > terminalEntryArr.length) {
            this.HISPj7KHQ7 = (ImmutableMapEntry.TerminalEntry[]) C9850o000Ooo.R7N8DF4OVS(C9850o000Ooo.OooO0Oo(terminalEntryArr.length, i), terminalEntryArr);
        }
        ImmutableMapEntry.TerminalEntry entryOf = ImmutableMap.entryOf(obj, obj2);
        ImmutableMapEntry.TerminalEntry[] terminalEntryArr2 = this.HISPj7KHQ7;
        int i2 = this.Wja3o2vx62;
        this.Wja3o2vx62 = i2 + 1;
        terminalEntryArr2[i2] = entryOf;
        return this;
    }

    public void eyd3OXAZgV(Map.Entry entry) {
        Wja3o2vx62(entry.getKey(), entry.getValue());
    }
}
