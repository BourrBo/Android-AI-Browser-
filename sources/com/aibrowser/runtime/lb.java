package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lb implements bo3 {
    public final w30 a;
    public final w30 b;
    public final int c;

    public lb(w30 w30Var, w30 w30Var2, int i) {
        this.a = w30Var;
        this.b = w30Var2;
        this.c = i;
    }

    @Override // com.aibrowser.runtime.bo3
    public final int a(zn2 zn2Var, long j, int i) {
        int iA = this.b.a(0, zn2Var.b());
        return zn2Var.b + iA + (-this.a.a(0, i)) + this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lb)) {
            return false;
        }
        lb lbVar = (lb) obj;
        return this.a.equals(lbVar.a) && this.b.equals(lbVar.b) && this.c == lbVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l8.b(this.b.a, Float.hashCode(this.a.a) * 31, 31);
    }

    public final String toString() {
        return "Vertical(menuAlignment=" + this.a + ", anchorAlignment=" + this.b + ", offset=" + this.c + ')';
    }
}
