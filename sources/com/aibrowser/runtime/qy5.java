package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qy5 implements rq5 {
    public final long k;
    public final long l;

    public qy5(long j, long j2) {
        this.k = j;
        this.l = j2;
        if (j < 0) {
            lw.h("stopTimeout(", j, " ms) cannot be negative");
            throw null;
        }
        if (j2 >= 0) {
            return;
        }
        lw.h("replayExpiration(", j2, " ms) cannot be negative");
        throw null;
    }

    @Override // com.aibrowser.runtime.rq5
    public final e12 c(p16 p16Var) {
        py5 py5Var = new py5(this, null);
        int i = k22.a;
        on0 on0Var = new on0(py5Var, p16Var, iq1.k, -2, kd0.k);
        byte b = 2;
        return t60.t(new x12(on0Var, new v51(b, null, b), (byte) 1));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qy5)) {
            return false;
        }
        qy5 qy5Var = (qy5) obj;
        return this.k == qy5Var.k && this.l == qy5Var.l;
    }

    public final int hashCode() {
        return Long.hashCode(this.l) + (Long.hashCode(this.k) * 31);
    }

    public final String toString() {
        df3 df3Var = new df3(2);
        long j = this.k;
        if (j > 0) {
            df3Var.add("stopTimeout=" + j + "ms");
        }
        long j2 = this.l;
        if (j2 < Long.MAX_VALUE) {
            df3Var.add("replayExpiration=" + j2 + "ms");
        }
        return l8.j(new StringBuilder("SharingStarted.WhileSubscribed("), is0.L0(qp2.t(df3Var), null, null, null, null, 63), ')');
    }
}
