package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class we3 extends j58 {
    public final gy2 a;
    public final Object b;
    public final j58 c;

    public we3(gy2 gy2Var, Object obj, j58 j58Var) {
        obj.getClass();
        j58Var.getClass();
        this.a = gy2Var;
        this.b = obj;
        this.c = j58Var;
    }

    @Override // com.aibrowser.runtime.j58
    public final Object a(gy2 gy2Var) {
        return gy2Var.equals(this.a) ? hw2.m(gy2Var).cast(this.b) : this.c.a(gy2Var);
    }

    @Override // com.aibrowser.runtime.j58
    public final j58 b(gy2 gy2Var, Object obj) {
        gy2 gy2Var2 = this.a;
        boolean zEquals = gy2Var.equals(gy2Var2);
        j58 j58Var = this.c;
        if (!zEquals) {
            j58 j58VarB = j58Var.b(gy2Var, null);
            if (j58VarB != j58Var) {
                this = new we3(gy2Var2, this.b, j58VarB);
            }
            j58Var = this;
        }
        return obj != null ? new we3(gy2Var, obj, j58Var) : j58Var;
    }

    public final String toString() {
        return is0.L0(is0.X0(hn5.Q(hn5.L(this, new hn2((byte) 14)))), null, "{", "}", new hn2((byte) 15), 25);
    }
}
