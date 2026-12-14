package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w76 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ d86 l;

    public /* synthetic */ w76(d86 d86Var, byte b) {
        this.k = b;
        this.l = d86Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        byte b2 = 1;
        nc6 nc6Var = nc6.m;
        g11 g11Var = null;
        nm6 nm6Var = nm6.a;
        d86 d86Var = this.l;
        switch (b) {
            case 0:
                qp2.U(d86Var.S0(), null, null, new z76(d86Var, g11Var, b2), 3);
                return Boolean.TRUE;
            case 1:
                d86Var.P = (hv6) t60.s(d86Var, ay0.u);
                d86Var.C.i = d86Var.j1();
                if (d86Var.j1() && d86Var.Q == null) {
                    d86Var.Q = qp2.U(d86Var.S0(), null, null, new z76(d86Var, g11Var, (byte) 4), 3);
                } else if (!d86Var.j1()) {
                    vx5 vx5Var = d86Var.Q;
                    if (vx5Var != null) {
                        vx5Var.a(null);
                    }
                    d86Var.Q = null;
                }
                return nm6Var;
            case 2:
                t60.N(d86Var);
                return nm6Var;
            case 3:
                t60.N(d86Var);
                return nm6Var;
            case 4:
                ms7.a(d86Var);
                return null;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ms7.a(d86Var);
                return u76.a;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                qp2.U(d86Var.S0(), null, null, new z76(d86Var, g11Var, (byte) 2), 3);
                return Boolean.TRUE;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return d86Var.A.a.d().m.toString();
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                if (d86Var.j1()) {
                    ((mc1) d86Var.l1()).b();
                } else {
                    b42 b42Var = d86Var.L;
                    if (b42Var.x) {
                        b42Var.F.l1(7);
                    }
                }
                return Boolean.TRUE;
            case lo8.a /* 9 */:
                if (!d86Var.j1()) {
                    b42 b42Var2 = d86Var.L;
                    if (b42Var2.x) {
                        b42Var2.F.l1(7);
                    }
                }
                d86Var.C.z(nc6Var);
                return Boolean.TRUE;
            case lo8.b /* 10 */:
                qp2.U(d86Var.S0(), null, null, new z76(d86Var, g11Var, (byte) 0), 3);
                return Boolean.TRUE;
            case 11:
                if (d86Var.T != null) {
                    ((mc1) d86Var.l1()).b();
                } else {
                    d86Var.m1(true);
                }
                return nm6Var;
            default:
                d86Var.C.z(nc6Var);
                return nm6Var;
        }
    }
}
