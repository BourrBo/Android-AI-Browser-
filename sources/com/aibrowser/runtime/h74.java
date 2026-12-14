package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class h74 extends qu2 {
    public final y95 b;
    public final gh c;

    public h74(y95 y95Var) {
        gh ghVarA;
        this.b = y95Var;
        if (ao2.t(y95Var)) {
            ghVarA = null;
        } else {
            ghVarA = ih.a();
            gh.c(ghVarA, y95Var);
        }
        this.c = ghVarA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h74) {
            return this.b.equals(((h74) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // com.aibrowser.runtime.qu2
    public final c15 r() {
        y95 y95Var = this.b;
        return new c15(y95Var.a, y95Var.b, y95Var.c, y95Var.d);
    }
}
