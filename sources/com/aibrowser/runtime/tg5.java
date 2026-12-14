package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tg5 {
    public final int a;
    public final int b;
    public final long c;
    public final Long d;
    public final List e;

    public tg5(int i, int i2, long j, Long l, List list) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = l;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tg5)) {
            return false;
        }
        tg5 tg5Var = (tg5) obj;
        return this.a == tg5Var.a && this.b == tg5Var.b && this.c == tg5Var.c && qp2.o(this.d, tg5Var.d) && qp2.o(this.e, tg5Var.e);
    }

    public final int hashCode() {
        int iG = gt2.g(this.c, ps4.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
        Long l = this.d;
        return this.e.hashCode() + ((iG + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbQ = ps4.q("SearchHealthSummary(sampleCount=", this.a, ", successfulCount=", this.b, ", medianLatencyMillis=");
        sbQ.append(this.c);
        sbQ.append(", lastRecordedAt=");
        sbQ.append(this.d);
        sbQ.append(", recentOutcomes=");
        sbQ.append(this.e);
        sbQ.append(")");
        return sbQ.toString();
    }

    public /* synthetic */ tg5() {
        this(0, 0, 0L, null, lq1.k);
    }
}
