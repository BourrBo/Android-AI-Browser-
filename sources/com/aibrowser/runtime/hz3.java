package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hz3 {
    public kq3 a;
    public int b;
    public tt3 c;
    public tt3 d;
    public boolean e;
    public final /* synthetic */ jz3 f;

    public hz3(jz3 jz3Var, kq3 kq3Var, int i, tt3 tt3Var, tt3 tt3Var2, boolean z) {
        this.f = jz3Var;
        this.a = kq3Var;
        this.b = i;
        this.c = tt3Var;
        this.d = tt3Var2;
        this.e = z;
    }

    public final boolean a(int i, int i2) {
        jq3 jq3Var = (jq3) this.c.g(this.b + i);
        jq3 jq3Var2 = (jq3) this.d.g(this.b + i2);
        return qp2.o(jq3Var, jq3Var2) || jq3Var.getClass() == jq3Var2.getClass();
    }

    public final void b(tt3 tt3Var) {
        this.d = tt3Var;
    }

    public final void c(tt3 tt3Var) {
        this.c = tt3Var;
    }

    public final void d(kq3 kq3Var) {
        this.a = kq3Var;
    }

    public final void e(int i) {
        this.b = i;
    }

    public final void f(boolean z) {
        this.e = z;
    }
}
