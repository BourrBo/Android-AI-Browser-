package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class l20 implements w66 {
    public final mv0 a;
    public final wu3 b = new wu3();
    public final hi4 c = ip2.A(null);

    public l20(mv0 mv0Var) {
        this.a = mv0Var;
    }

    @Override // com.aibrowser.runtime.w66
    public final Object a(n66 n66Var, x26 x26Var) {
        Object objE = qp2.E(new yo2(qu3.k, this.b, new ub(this, new k20(n66Var), null, (byte) 3), null, (byte) 1), x26Var);
        return objE == e31.k ? objE : nm6.a;
    }

    public final void b(final z72 z72Var, z92 z92Var, final int i) {
        final z72 z72Var2;
        z92 z92Var2;
        z92Var.X(723898654);
        int i2 = (z92Var.f(this) ? 32 : 16) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            k20 k20Var = (k20) this.c.getValue();
            if (k20Var == null) {
                s05 s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82(this, z72Var, i, b) { // from class: com.aibrowser.runtime.j20
                        public final /* synthetic */ byte k;
                        public final /* synthetic */ l20 l;
                        public final /* synthetic */ z72 m;

                        {
                            this.k = b;
                            this.l = this;
                        }

                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = this.k;
                            nm6 nm6Var = nm6.a;
                            z72 z72Var3 = this.m;
                            l20 l20Var = this.l;
                            z92 z92Var3 = (z92) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    l20Var.b(z72Var3, z92Var3, hw2.z(7));
                                    break;
                                default:
                                    l20Var.b(z72Var3, z92Var3, hw2.z(7));
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    return;
                }
                return;
            }
            z72Var2 = z72Var;
            z92Var2 = z92Var;
            this.a.K(k20Var, k20Var.a, z72Var2, z92Var2, 384);
        } else {
            z72Var2 = z72Var;
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR2 = z92Var2.r();
        if (s05VarR2 != null) {
            s05VarR2.d = new o82(this, z72Var2, i, b2) { // from class: com.aibrowser.runtime.j20
                public final /* synthetic */ byte k;
                public final /* synthetic */ l20 l;
                public final /* synthetic */ z72 m;

                {
                    this.k = b2;
                    this.l = this;
                }

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.k;
                    nm6 nm6Var = nm6.a;
                    z72 z72Var3 = this.m;
                    l20 l20Var = this.l;
                    z92 z92Var3 = (z92) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            l20Var.b(z72Var3, z92Var3, hw2.z(7));
                            break;
                        default:
                            l20Var.b(z72Var3, z92Var3, hw2.z(7));
                            break;
                    }
                    return nm6Var;
                }
            };
        }
    }
}
