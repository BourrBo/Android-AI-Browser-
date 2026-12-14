package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class zb4 implements hi0 {
    private final vh0 k;

    public zb4() {
        this.k = new vh0();
    }

    @Override // com.aibrowser.runtime.hi0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public vh0 G() {
        return this.k;
    }

    public boolean d() {
        vh0 vh0Var = this.k;
        vh0Var.getClass();
        return vh0Var.g0(ci0.f0("Marked"), null, false);
    }

    public boolean e() {
        vh0 vh0Var = this.k;
        vh0Var.getClass();
        return vh0Var.g0(ci0.f0("Suspects"), null, false);
    }

    public void f(boolean z) {
        vh0 vh0Var = this.k;
        vh0Var.getClass();
        vh0Var.z0(ci0.f0("Marked"), z ? uh0.n : uh0.o);
    }

    public void g(boolean z) {
        vh0 vh0Var = this.k;
        vh0Var.getClass();
        vh0Var.z0(ci0.f0("Suspects"), uh0.o);
    }

    public void h(boolean z) {
        vh0 vh0Var = this.k;
        vh0Var.getClass();
        vh0Var.z0(ci0.f0(be4.m), z ? uh0.n : uh0.o);
    }

    public boolean i() {
        vh0 vh0Var = this.k;
        vh0Var.getClass();
        return vh0Var.g0(ci0.f0(be4.m), null, false);
    }

    public zb4(vh0 vh0Var) {
        this.k = vh0Var;
    }
}
