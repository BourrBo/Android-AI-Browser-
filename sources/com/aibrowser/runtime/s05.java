package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class s05 {
    public tx0 a;
    public int b;
    public t92 c;
    public o82 d;
    public int e;
    public pt3 f;
    public du3 g;

    public s05(tx0 tx0Var) {
        this.a = tx0Var;
    }

    public final boolean a() {
        if (this.a != null) {
            t92 t92Var = this.c;
            if (t92Var != null ? t92Var.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final eq2 b(Object obj) {
        eq2 eq2VarS;
        tx0 tx0Var = this.a;
        return (tx0Var == null || (eq2VarS = tx0Var.s(this, obj)) == null) ? eq2.k : eq2VarS;
    }

    public final void c() {
        tx0 tx0Var = this.a;
        if (tx0Var != null) {
            tx0Var.y = true;
            tx0Var.D.h();
        }
        this.a = null;
        this.f = null;
        this.g = null;
        this.d = null;
    }

    public final void d(boolean z) {
        int i = this.b;
        this.b = z ? i | 32 : i & (-33);
    }
}
