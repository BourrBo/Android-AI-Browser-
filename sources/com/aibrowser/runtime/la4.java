package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class la4 extends u10 {
    public ArrayList e;
    public final int f;
    public final int g;

    public la4(ki0 ki0Var, xh0 xh0Var) throws IOException {
        super(new nm2(ki0Var.F0(o91.b)));
        this.e = null;
        this.c = xh0Var;
        int iR0 = ki0Var.r0(ci0.n3, null, -1);
        this.f = iR0;
        if (iR0 == -1) {
            lw.u("/N entry missing in object stream");
            throw null;
        }
        if (iR0 < 0) {
            lw.u(ps4.h(iR0, "Illegal /N entry in object stream: "));
            throw null;
        }
        int iR1 = ki0Var.r0(ci0.G1, null, -1);
        this.g = iR1;
        if (iR1 == -1) {
            lw.u("/First entry missing in object stream");
            throw null;
        }
        if (iR1 >= 0) {
            return;
        }
        lw.u(ps4.h(iR1, "Illegal /First entry in object stream: "));
        throw null;
    }

    public final void w() throws IOException {
        mn5 mn5Var = this.b;
        try {
            TreeMap treeMap = new TreeMap();
            long position = mn5Var.getPosition();
            int i = this.g;
            long j = (position + ((long) i)) - 1;
            for (int i2 = 0; i2 < this.f && mn5Var.getPosition() < j; i2++) {
                treeMap.put(Integer.valueOf((int) q()), Long.valueOf(r()));
            }
            this.e = new ArrayList(treeMap.size());
            for (Map.Entry entry : treeMap.entrySet()) {
                int iIntValue = ((Integer) entry.getKey()).intValue();
                long position2 = mn5Var.getPosition();
                int i3 = iIntValue + i;
                if (i3 > 0 && position2 < i3) {
                    mn5Var.h(i3 - ((int) position2));
                }
                fi0 fi0Var = new fi0(l());
                fi0Var.m = 0;
                fi0Var.l = ((Long) entry.getValue()).longValue();
                this.e.add(fi0Var);
            }
        } finally {
            mn5Var.close();
        }
    }
}
