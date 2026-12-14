package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class o45 implements z72 {
    public final x72 k;
    public final z72 l;
    public final ew5 m;
    public final x n;

    public o45(x72 x72Var, z72 z72Var) {
        boolean z;
        boolean z2;
        this.k = x72Var;
        this.l = z72Var;
        ew5 ew5Var = new ew5(new tc3((byte) 24));
        ew5Var.e();
        this.m = ew5Var;
        x xVar = new x(1, this, o45.class, "observeReporter", "observeReporter(Lkotlin/jvm/functions/Function0;)V", 0, (byte) 3);
        this.n = xVar;
        synchronized (x72Var.c) {
            if (x72Var.f) {
                z = true;
            } else {
                x72Var.g.add(this);
                z = false;
            }
        }
        if (z) {
            a();
        }
        synchronized (x72Var.c) {
            z2 = x72Var.f;
        }
        if (z2) {
            return;
        }
        synchronized (x72Var.c) {
            if (!x72Var.f) {
                x72Var.d++;
            }
        }
        i15 i15Var = new i15();
        ew5Var.d(z72Var, xVar, new bl(i15Var, z72Var, (byte) 14));
        if (i15Var.k) {
            d();
        }
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        ew5 ew5Var = this.m;
        ew5Var.a();
        c44 c44Var = ew5Var.h;
        if (c44Var != null) {
            c44Var.a();
        }
        return nm6.a;
    }

    public final void d() {
        boolean z;
        int i;
        this.m.b(this.l);
        x72 x72Var = this.k;
        synchronized (x72Var.c) {
            z = x72Var.f;
        }
        if (!z) {
            x72 x72Var2 = this.k;
            synchronized (x72Var2.c) {
                if (!x72Var2.f && (i = x72Var2.d) > 0) {
                    int i2 = i - 1;
                    x72Var2.d = i2;
                    if (!x72Var2.e && i2 == 0) {
                        x72Var2.e = true;
                        x72Var2.a.execute(x72Var2.h);
                    }
                }
            }
        }
        ew5 ew5Var = this.m;
        ew5Var.a();
        c44 c44Var = ew5Var.h;
        if (c44Var != null) {
            c44Var.a();
        }
    }
}
