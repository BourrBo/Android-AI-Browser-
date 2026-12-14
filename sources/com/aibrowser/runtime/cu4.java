package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cu4 extends m0 implements du4, en0 {
    public final rd0 o;

    public cu4(u21 u21Var, rd0 rd0Var) {
        super(u21Var, true);
        this.o = rd0Var;
    }

    @Override // com.aibrowser.runtime.kt2, com.aibrowser.runtime.bt2, com.aibrowser.runtime.en0
    public final void a(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new ct2(y(), null, this);
        }
        u(cancellationException);
    }

    @Override // com.aibrowser.runtime.en0
    public final Object c(g11 g11Var) {
        return this.o.c(g11Var);
    }

    @Override // com.aibrowser.runtime.en0
    public final d14 e() {
        return this.o.e();
    }

    @Override // com.aibrowser.runtime.en0
    public final Object f() {
        return this.o.f();
    }

    @Override // com.aibrowser.runtime.en0
    public final Object h(lt0 lt0Var) {
        rd0 rd0Var = this.o;
        rd0Var.getClass();
        return rd0.F(rd0Var, lt0Var);
    }

    @Override // com.aibrowser.runtime.dn5
    public final Object i(g11 g11Var, Object obj) {
        return this.o.i(g11Var, obj);
    }

    @Override // com.aibrowser.runtime.en0
    public final md0 iterator() {
        rd0 rd0Var = this.o;
        rd0Var.getClass();
        return new md0(rd0Var);
    }

    @Override // com.aibrowser.runtime.m0
    public final void j0(Throwable th, boolean z) {
        if (this.o.g(th, false) || z) {
            return;
        }
        be8.a(this.n, th);
    }

    @Override // com.aibrowser.runtime.m0
    public final void k0(Object obj) {
        this.o.d(null);
    }

    @Override // com.aibrowser.runtime.dn5
    public final Object l(Object obj) {
        return this.o.l(obj);
    }

    public final boolean m0(Throwable th) {
        return this.o.g(th, false);
    }

    public final void n0(kp3 kp3Var) {
        nv5 nv5Var;
        rd0 rd0Var = this.o;
        rd0Var.getClass();
        if (l8.p(rd0Var, kp3Var)) {
            return;
        }
        do {
            Object objectVolatile = mx.a.getObjectVolatile(rd0Var, rd0.w);
            nv5Var = td0.q;
            if (objectVolatile != nv5Var) {
                if (objectVolatile == td0.r) {
                    lw.r("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    lw.i("Another handler is already registered: ", objectVolatile);
                    return;
                }
            }
        } while (!l8.s(rd0Var, nv5Var, td0.r));
        kp3Var.A(rd0Var.q());
    }

    @Override // com.aibrowser.runtime.kt2
    public final void u(CancellationException cancellationException) {
        this.o.g(cancellationException, true);
        s(cancellationException);
    }
}
