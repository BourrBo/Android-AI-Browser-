package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x11 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ uc3 l;

    public /* synthetic */ x11(uc3 uc3Var, byte b) {
        this.k = b;
        this.l = uc3Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        uc3 uc3Var = this.l;
        switch (b) {
            case 0:
                o53 o53Var = (o53) obj;
                qb6 qb6VarD = uc3Var.d();
                if (qb6VarD != null) {
                    qb6VarD.c = o53Var;
                }
                return nm6Var;
            case 1:
                hi4 hi4Var = uc3Var.t;
                bb6 bb6Var = (bb6) obj;
                String str = bb6Var.a.l;
                an anVar = uc3Var.j;
                if (!qp2.o(str, anVar != null ? anVar.l : null)) {
                    uc3Var.k.setValue(md2.k);
                    if (((Boolean) hi4Var.getValue()).booleanValue()) {
                        hi4Var.setValue(Boolean.FALSE);
                    } else {
                        uc3Var.s.setValue(Boolean.FALSE);
                    }
                }
                long j = zb6.b;
                uc3Var.f(j);
                uc3Var.e(j);
                uc3Var.u.A(bb6Var);
                s05 s05Var = uc3Var.b;
                tx0 tx0Var = s05Var.a;
                if (tx0Var != null) {
                    tx0Var.s(s05Var, null);
                }
                return nm6Var;
            case 2:
                uc3Var.r.b(((lj2) obj).a);
                return nm6Var;
            case 3:
                return Boolean.valueOf(uc3Var.r.b(((lj2) obj).a));
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                uc3Var.q.setValue(bool);
                return nm6Var;
        }
    }
}
