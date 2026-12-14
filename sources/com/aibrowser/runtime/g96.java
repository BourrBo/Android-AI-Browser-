package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g96 extends ic1 implements ux0, p44, ym1, km5 {
    public bg6 A;
    public ra6 B;
    public rb6 C;
    public boolean D;
    public final hi4 E;
    public final al F;
    public final yj3 G;
    public vx5 H;

    public g96(bg6 bg6Var, ra6 ra6Var, rb6 rb6Var, boolean z) {
        this.A = bg6Var;
        this.B = ra6Var;
        this.C = rb6Var;
        this.D = z;
        hi4 hi4VarA = ip2.A(new eo2(0L));
        this.E = hi4VarA;
        this.F = new al(new c34(r68.a(this.A, this.B, this.C, ((eo2) hi4VarA.getValue()).a)), ol5.b, new c34(ol5.c), 8);
        final byte b = 0;
        k82 k82Var = new k82(this) { // from class: com.aibrowser.runtime.f96
            public final /* synthetic */ g96 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                byte b2 = b;
                g96 g96Var = this.l;
                switch (b2) {
                    case 0:
                        return (c34) g96Var.F.d();
                    default:
                        yk1 yk1Var = (yk1) obj;
                        wc1 wc1Var = (wc1) t60.s(g96Var, ay0.h);
                        g96Var.E.setValue(new eo2((((long) wc1Var.B0(yk1.b(yk1Var.a))) << 32) | (((long) wc1Var.B0(yk1.a(yk1Var.a))) & 4294967295L)));
                        return nm6.a;
                }
            }
        };
        final byte b2 = 1;
        k82 k82Var2 = new k82(this) { // from class: com.aibrowser.runtime.f96
            public final /* synthetic */ g96 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                byte b3 = b2;
                g96 g96Var = this.l;
                switch (b3) {
                    case 0:
                        return (c34) g96Var.F.d();
                    default:
                        yk1 yk1Var = (yk1) obj;
                        wc1 wc1Var = (wc1) t60.s(g96Var, ay0.h);
                        g96Var.E.setValue(new eo2((((long) wc1Var.B0(yk1.b(yk1Var.a))) << 32) | (((long) wc1Var.B0(yk1.a(yk1Var.a))) & 4294967295L)));
                        return nm6.a;
                }
            }
        };
        qe0 qe0Var = qe0.s;
        tm5 tm5Var = zj3.a;
        yj3 yj3Var = new yj3(k82Var, k82Var2, qe0Var);
        e1(yj3Var);
        this.G = yj3Var;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        this.G.Q0(um5Var);
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        h1();
    }

    @Override // com.aibrowser.runtime.p44
    public final void d(qz3 qz3Var) {
        this.G.d(qz3Var);
    }

    public final void h1() {
        vx5 vx5Var = this.H;
        if (vx5Var != null) {
            vx5Var.a(null);
        }
        this.H = null;
        tm5 tm5Var = zj3.a;
        if (!this.D && (((c34) this.F.d()).a & 9223372034707292159L) != 9205357640488583168L) {
            qp2.U(S0(), null, g31.n, new sc((byte) 18, null, this), 1);
        }
        this.H = qp2.U(S0(), null, null, new r12((byte) 26, null, this), 3);
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        k63Var.b();
        this.G.n0(k63Var);
    }
}
