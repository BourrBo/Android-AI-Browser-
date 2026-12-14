package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ox4 {
    public final gc3 a;

    public ox4(z72 z72Var) {
        this.a = new gc3(z72Var);
    }

    public rx4 a(Object obj) {
        return new rx4(this, obj, obj == null, null, null, true);
    }

    public pp6 b() {
        return this.a;
    }

    public final rx4 c(k82 k82Var) {
        return new rx4(this, null, false, null, k82Var, false);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[PHI: r4
  0x0034: PHI (r4v2 com.aibrowser.runtime.pp6) = (r4v6 com.aibrowser.runtime.pp6), (r4v7 com.aibrowser.runtime.pp6) binds: [B:21:0x0040, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    public final pp6 d(rx4 rx4Var, pp6 pp6Var) {
        cy0 cy0Var;
        pp6 pp6Var2;
        pz5 pz5Var;
        ao1 ao1Var;
        pp6 pp6Var3 = null;
        pp6Var3 = null;
        pp6Var3 = null;
        pp6Var3 = null;
        pp6Var3 = null;
        pp6Var3 = null;
        if (pp6Var instanceof ao1) {
            if (rx4Var.e) {
                ao1Var = (ao1) pp6Var;
                ao1Var.a.setValue(rx4Var.a());
            }
        } else if (pp6Var instanceof pz5) {
            if ((rx4Var.b || rx4Var.f != null) && !rx4Var.e) {
                pz5Var = (pz5) pp6Var;
                if (qp2.o(rx4Var.a(), pz5Var.a)) {
                    pp6Var2 = cy0Var;
                    pp6Var2 = pz5Var;
                    pp6Var3 = pp6Var2;
                }
            }
        } else if (pp6Var instanceof cy0) {
            cy0Var = (cy0) pp6Var;
            if (rx4Var.d == cy0Var.a) {
                pp6Var2 = cy0Var;
                pp6Var2 = pz5Var;
                pp6Var3 = pp6Var2;
            }
        }
        if (pp6Var3 != null) {
            pp6Var3 = ao1Var;
            return pp6Var3;
        }
        if (!rx4Var.e) {
            k82 k82Var = rx4Var.d;
            if (k82Var != null) {
                pp6Var3 = ao1Var;
                return new cy0(k82Var);
            }
            pp6Var3 = ao1Var;
            return new pz5(rx4Var.a());
        }
        Object obj = rx4Var.f;
        yv5 yv5Var = rx4Var.c;
        if (yv5Var == null) {
            pp6Var3 = ao1Var;
            yv5Var = hq3.q;
        }
        pp6Var3 = ao1Var;
        return new ao1(new hi4(obj, yv5Var));
    }
}
