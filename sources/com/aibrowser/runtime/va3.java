package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class va3 extends kq3 implements km5 {
    public c74 A;
    public boolean B;
    public vd5 C;
    public final sa3 D = new sa3(this, (byte) 0);
    public sa3 E;
    public z72 y;
    public oa3 z;

    public va3(z72 z72Var, oa3 oa3Var, c74 c74Var, boolean z) {
        this.y = z72Var;
        this.z = oa3Var;
        this.A = c74Var;
        this.B = z;
        e1();
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        yz2[] yz2VarArr;
        sm5.r(um5Var);
        um5Var.a(rm5.P, this.D);
        c74 c74Var = this.A;
        vd5 vd5Var = this.C;
        if (c74Var == c74.k) {
            if (vd5Var == null) {
                qp2.m0("scrollAxisRange");
                throw null;
            }
            tm5 tm5Var = rm5.w;
            yz2VarArr = sm5.a;
            yz2 yz2Var = yz2VarArr[13];
            tm5Var.getClass();
            um5Var.a(tm5Var, vd5Var);
        } else {
            if (vd5Var == null) {
                qp2.m0("scrollAxisRange");
                throw null;
            }
            tm5 tm5Var2 = rm5.v;
            yz2VarArr = sm5.a;
            yz2 yz2Var2 = yz2VarArr[12];
            tm5Var2.getClass();
            um5Var.a(tm5Var2, vd5Var);
        }
        sa3 sa3Var = this.E;
        if (sa3Var != null) {
            um5Var.a(gm5.f, new q2(null, sa3Var));
        }
        um5Var.a(gm5.C, new q2(null, new b6(new ta3(this, (byte) 2), (byte) 24)));
        fs0 fs0VarE = this.z.e();
        tm5 tm5Var3 = rm5.f;
        yz2 yz2Var3 = yz2VarArr[24];
        tm5Var3.getClass();
        um5Var.a(tm5Var3, fs0VarE);
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    public final void e1() {
        this.C = new vd5(new ta3(this, (byte) 0), new ta3(this, (byte) 1));
        this.E = this.B ? new sa3(this, (byte) 1) : null;
    }
}
