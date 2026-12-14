package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rm2 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ sm2 l;

    public /* synthetic */ rm2(sm2 sm2Var, byte b) {
        this.k = b;
        this.l = sm2Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        sm2 sm2Var = this.l;
        dh6 dh6Var = (dh6) obj;
        switch (b) {
            case 0:
                dh6Var.getClass();
                sm2 sm2Var2 = (sm2) dh6Var;
                jv6 jv6Var = sm2Var.z;
                if (!qp2.o(sm2Var2.y, jv6Var)) {
                    sm2Var2.y = jv6Var;
                    sm2Var2.f1();
                }
                return ch6.l;
            default:
                dh6Var.getClass();
                sm2Var.y = ((sm2) dh6Var).z;
                return Boolean.FALSE;
        }
    }
}
