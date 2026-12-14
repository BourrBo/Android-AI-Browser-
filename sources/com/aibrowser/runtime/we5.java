package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class we5 implements ux3 {
    public final hf5 k;
    public boolean l;

    public we5(hf5 hf5Var, boolean z) {
        this.k = hf5Var;
        this.l = z;
    }

    @Override // com.aibrowser.runtime.ux3
    public final long A0(int i, long j, long j2) {
        if (!this.l) {
            return 0L;
        }
        hf5 hf5Var = this.k;
        if (hf5Var.a.a()) {
            return 0L;
        }
        return hf5Var.i(hf5Var.e(hf5Var.a.d(hf5Var.e(hf5Var.h(j2)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.aibrowser.runtime.ux3
    public final Object k0(long j, long j2, g11 g11Var) throws Throwable {
        ve5 ve5Var;
        long jF;
        if (g11Var instanceof ve5) {
            ve5Var = (ve5) g11Var;
            int i = ve5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ve5Var.n = i - Integer.MIN_VALUE;
            } else {
                ve5Var = new ve5(this, (h11) g11Var);
            }
        } else {
            ve5Var = new ve5(this, (h11) g11Var);
        }
        Object objA = ve5Var.l;
        int i2 = ve5Var.n;
        if (i2 == 0) {
            et2.M(objA);
            jF = 0;
            if (this.l) {
                hf5 hf5Var = this.k;
                if (!hf5Var.i) {
                    ve5Var.k = j2;
                    ve5Var.n = 1;
                    objA = hf5Var.a(j2, ve5Var);
                    e31 e31Var = e31.k;
                    if (objA == e31Var) {
                        return e31Var;
                    }
                }
                jF = sq6.f(j2, jF);
            }
            return sq6.a(jF);
        }
        if (i2 != 1) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = ve5Var.k;
        et2.M(objA);
        jF = ((sq6) objA).j();
        jF = sq6.f(j2, jF);
        return sq6.a(jF);
    }
}
