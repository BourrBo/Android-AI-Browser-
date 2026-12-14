package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gb6 {
    public static final gb6 c = new gb6(vp2.l(0), vp2.l(0));
    public final long a;
    public final long b;

    public gb6(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gb6)) {
            return false;
        }
        gb6 gb6Var = (gb6) obj;
        return qc6.a(this.a, gb6Var.a) && qc6.a(this.b, gb6Var.b);
    }

    public final int hashCode() {
        rc6[] rc6VarArr = qc6.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return ps4.m("TextIndent(firstLine=", qc6.d(this.a), ", restLine=", qc6.d(this.b), ")");
    }
}
