package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rk5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rk5(byte b) {
        this.a = b;
    }

    public final qk5 a(ml5 ml5Var) {
        pk5 pk5VarB;
        pk5 pk5VarB2;
        pk5 pk5VarC;
        pk5 pk5VarB3;
        byte b = this.a;
        boolean z = true;
        q31 q31Var = q31.k;
        switch (b) {
            case 0:
                return new qk5(ml5Var.l().a(ml5Var.l().d()), ml5Var.i().a(ml5Var.i().c()), ml5Var.j() == q31Var);
            case 1:
                return nt7.e(new qk5(ml5Var.l().a(ml5Var.l().d()), ml5Var.i().a(ml5Var.i().c()), ml5Var.j() == q31Var), ml5Var);
            case 2:
                return nt7.a(ml5Var, pm8.v);
            case 3:
                return nt7.a(ml5Var, vj8.w);
            default:
                qk5 qk5VarE = ml5Var.e();
                if (qk5VarE == null) {
                    return nt7.a(ml5Var, pm8.v);
                }
                if (ml5Var.a()) {
                    pk5VarB = qk5VarE.c();
                    pk5VarB2 = nt7.b(ml5Var, ml5Var.l(), pk5VarB);
                    pk5VarB3 = qk5VarE.b();
                    pk5VarC = pk5VarB2;
                } else {
                    pk5VarB = qk5VarE.b();
                    pk5VarB2 = nt7.b(ml5Var, ml5Var.i(), pk5VarB);
                    pk5VarC = qk5VarE.c();
                    pk5VarB3 = pk5VarB2;
                }
                if (qp2.o(pk5VarB2, pk5VarB)) {
                    return qk5VarE;
                }
                if (ml5Var.j() != q31Var && (ml5Var.j() != q31.m || pk5VarC.a() <= pk5VarB3.a())) {
                    z = false;
                }
                return nt7.e(new qk5(pk5VarC, pk5VarB3, z), ml5Var);
        }
    }
}
