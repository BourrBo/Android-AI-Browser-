package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q00 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ q00(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        int i;
        c15 c15VarR;
        c15 c15VarR2;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj = this.n;
        Object obj2 = this.m;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                ((r00) obj3).a();
                ky kyVar = (ky) ((s00) obj2).c;
                int i2 = ((k15) obj).k;
                do {
                    i = kyVar.get();
                } while (!kyVar.compareAndSet(i, ((i >>> 27) & 15) == i2 ? i - 1 : i));
                return nm6Var;
            case 1:
                nb3 nb3Var = (nb3) obj2;
                ya3 ya3Var = (ya3) ((pd1) obj3).getValue();
                return new ab3(nb3Var, ya3Var, (h83) obj, new ht3((yn2) ((ea3) nb3Var.e.e).getValue(), ya3Var));
            case 2:
                qz3 qz3Var = (qz3) obj2;
                i15 i15Var = (i15) obj;
                p65 p65Var = qz3.g0;
                ((k82) obj3).A(p65Var);
                boolean zO = qp2.o(qz3Var.T, p65Var.y);
                boolean z = qz3Var.W != p65Var.z;
                qu2 qu2VarA = p65Var.y.a(p65Var.B, p65Var.E, p65Var.D);
                p65Var.H = qu2VarA;
                boolean zO2 = qp2.o(qz3Var.V, qu2VarA != null ? qu2VarA.r() : null);
                i15Var.k = !zO2;
                if (!zO || z || !zO2) {
                    qz3Var.T = p65Var.y;
                    qz3Var.W = p65Var.z;
                    qu2 qu2Var = p65Var.H;
                    c15 c15Var = c15.e;
                    if (qu2Var == null || (c15VarR = qu2Var.r()) == null) {
                        c15VarR = c15Var;
                    }
                    qz3Var.V = c15VarR;
                    qu2 qu2Var2 = p65Var.H;
                    if (qu2Var2 != null && (c15VarR2 = qu2Var2.r()) != null) {
                        zn2 zn2VarA = ao2.A(c15VarR2);
                        c15Var = new c15(zn2VarA.a, zn2VarA.b, zn2VarA.c, zn2VarA.d);
                    }
                    qz3Var.U = c15Var;
                    if (qz3Var.X && (z || (qz3Var.W && !zO))) {
                        qz3Var.E.G();
                    }
                }
                qz3Var.X = true;
                return nm6Var;
            default:
                k0 k0Var = (k0) obj3;
                k0Var.removeOnAttachStateChangeListener((vf) obj2);
                fo2.v(k0Var).a.remove((zu3) obj);
                return nm6Var;
        }
    }
}
