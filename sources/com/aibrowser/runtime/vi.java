package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vi implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ bj l;
    public final /* synthetic */ n66 m;

    public /* synthetic */ vi(bj bjVar, n66 n66Var, byte b) {
        this.k = b;
        this.l = bjVar;
        this.m = n66Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        byte b2 = 4;
        byte b3 = 2;
        n66 n66Var = this.m;
        bj bjVar = this.l;
        switch (b) {
            case 0:
                ui uiVar = bjVar.f;
                s6 s6Var = new s6(n66Var, b3);
                m15 m15Var = new m15();
                bjVar.e.d("dataBuilder", uiVar, new f8(m15Var, s6Var, b2));
                Object obj = m15Var.k;
                if (obj != null) {
                    return (m66) obj;
                }
                qp2.m0("result");
                throw null;
            case 1:
                ui uiVar2 = bjVar.g;
                vi viVar = new vi(bjVar, n66Var, b3);
                m15 m15Var2 = new m15();
                bjVar.e.d("positioner", uiVar2, new f8(m15Var2, viVar, b2));
                Object obj2 = m15Var2.k;
                if (obj2 != null) {
                    return (c15) obj2;
                }
                qp2.m0("result");
                throw null;
            default:
                Object objA = bjVar.c.a();
                o53 o53Var = (o53) (((o53) objA).s() ? objA : null);
                return o53Var == null ? c15.e : n66Var.H(o53Var).k(o53Var.R(0L));
        }
    }
}
