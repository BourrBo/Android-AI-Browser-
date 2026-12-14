package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gp6 {
    public rm1 a;

    public abstract void a(zm1 zm1Var);

    public k82 b() {
        return this.a;
    }

    public final void c() {
        k82 k82VarB = b();
        if (k82VarB != null) {
            k82VarB.A(this);
        }
    }

    public void d(rm1 rm1Var) {
        this.a = rm1Var;
    }
}
