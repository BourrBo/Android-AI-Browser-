package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gg7 extends eg7 {
    @Override // com.aibrowser.runtime.eg7
    public final kg7 c() {
        boolean zG = ((hg7) this.l).g();
        kg7 kg7Var = this.l;
        if (!zG) {
            return (hg7) kg7Var;
        }
        ((hg7) kg7Var).zbb.d();
        return (hg7) super.c();
    }

    @Override // com.aibrowser.runtime.eg7
    public final nf7 d() {
        boolean zG = ((hg7) this.l).g();
        kg7 kg7Var = this.l;
        if (!zG) {
            return (hg7) kg7Var;
        }
        ((hg7) kg7Var).zbb.d();
        return (hg7) super.c();
    }

    @Override // com.aibrowser.runtime.eg7
    public final void f() {
        super.f();
        kg7 kg7Var = this.l;
        if (((hg7) kg7Var).zbb != ag7.c) {
            hg7 hg7Var = (hg7) kg7Var;
            hg7Var.zbb = hg7Var.zbb.clone();
        }
    }
}
