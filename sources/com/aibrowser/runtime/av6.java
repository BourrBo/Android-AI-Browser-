package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class av6 implements ao3 {
    public final t30 a;

    public av6(t30 t30Var) {
        this.a = t30Var;
    }

    @Override // com.aibrowser.runtime.ao3
    public final int a(zn2 zn2Var, long j, int i, p53 p53Var) {
        int i2 = (int) (j >> 32);
        if (i >= i2) {
            return Math.round((1.0f + (p53Var == p53.k ? 0.0f : -0.0f)) * ((i2 - i) / 2.0f));
        }
        return et2.o(this.a.a(i, i2, p53Var), 0, i2 - i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof av6) && this.a.equals(((av6) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (Float.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.a + ", margin=0)";
    }
}
