package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wa3 implements s93 {
    public final nb3 a;

    public wa3(nb3 nb3Var) {
        this.a = nb3Var;
    }

    @Override // com.aibrowser.runtime.s93
    public final int a() {
        return this.a.j().o;
    }

    @Override // com.aibrowser.runtime.s93
    public final int b() {
        return Math.min(a() - 1, ((gb3) is0.N0(this.a.j().l)).a);
    }

    @Override // com.aibrowser.runtime.s93
    public final int c() {
        int i;
        nb3 nb3Var = this.a;
        if (nb3Var.j().l.isEmpty()) {
            return 0;
        }
        int iA = pp8.a(nb3Var.j());
        int iA2 = op8.a(nb3Var.j());
        if (iA2 != 0 && (i = iA / iA2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // com.aibrowser.runtime.s93
    public final boolean d() {
        return !this.a.j().l.isEmpty();
    }

    @Override // com.aibrowser.runtime.s93
    public final int e() {
        return Math.max(0, this.a.h());
    }
}
