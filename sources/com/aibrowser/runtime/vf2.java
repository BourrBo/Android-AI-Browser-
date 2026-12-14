package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vf2 implements z72 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ cg2 l;
    public final /* synthetic */ k82 m;

    public /* synthetic */ vf2(k82 k82Var, cg2 cg2Var) {
        this.m = k82Var;
        this.l = cg2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        k82 k82Var = this.m;
        cg2 cg2Var = this.l;
        switch (b) {
            case 0:
                k82Var.A(cg2Var.e((String) cg2Var.d.k.getValue()));
                break;
            default:
                k82Var.getClass();
                String string = j06.K0((String) cg2Var.d.k.getValue()).toString();
                if (string.length() > 0) {
                    qp2.U(b91.D(cg2Var), null, null, new ag2(cg2Var, string, null, (byte) 1), 3);
                }
                kg5.n.getClass();
                k82Var.A(wz7.f(string));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ vf2(cg2 cg2Var, k82 k82Var) {
        this.l = cg2Var;
        this.m = k82Var;
    }
}
