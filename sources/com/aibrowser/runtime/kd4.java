package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class kd4 extends md4 {
    public static final String l = "StructElem";

    public kd4(String str, md4 md4Var) {
        super(l);
        q0(str);
        o0(md4Var);
    }

    private Map<String, Object> O() {
        nd4 nd4VarQ = Q();
        if (nd4VarQ != null) {
            return nd4VarQ.B();
        }
        return null;
    }

    private nd4 Q() {
        md4 md4VarM = M();
        while (md4VarM instanceof kd4) {
            md4VarM = ((kd4) md4VarM).M();
        }
        if (md4VarM instanceof nd4) {
            return (nd4) md4VarM;
        }
        return null;
    }

    public void A(fc4 fc4Var) {
        e(fc4Var);
    }

    public void B(n94 n94Var) {
        ci0 ci0Var = ci0.o;
        th0 th0VarL0 = G().l0(ci0Var);
        if (!(th0VarL0 instanceof rh0)) {
            rh0 rh0Var = new rh0();
            rh0Var.f0(th0VarL0);
            rh0Var.f0(bi0.j0(N()));
            G().z0(ci0Var, rh0Var);
            return;
        }
        rh0 rh0Var2 = (rh0) th0VarL0;
        for (int i = 0; i < rh0Var2.k.size(); i++) {
            if (rh0Var2.j0(i).equals(n94Var.G())) {
                int i2 = i + 1;
                if (rh0Var2.g0(i2) instanceof bi0) {
                    rh0Var2.m0(i2, bi0.j0(N()));
                }
            }
        }
    }

    public String C() {
        return G().v0(ci0.r);
    }

    public String E() {
        return G().v0(ci0.x);
    }

    public v65<n94> F() {
        v65<n94> v65Var = new v65<>();
        th0 th0VarL0 = G().l0(ci0.o);
        if (th0VarL0 instanceof rh0) {
            n94 n94VarF = null;
            for (th0 th0Var : ((rh0) th0VarL0).k) {
                if (th0Var instanceof fi0) {
                    th0Var = ((fi0) th0Var).k;
                }
                if (th0Var instanceof vh0) {
                    n94VarF = n94.f((vh0) th0Var);
                    n94VarF.o(this);
                    v65Var.a(n94VarF, 0);
                } else if (th0Var instanceof bi0) {
                    v65Var.f(n94VarF, ((ei0) th0Var).h0());
                }
            }
        }
        if (th0VarL0 instanceof vh0) {
            n94 n94VarF2 = n94.f((vh0) th0VarL0);
            n94VarF2.o(this);
            v65Var.a(n94VarF2, 0);
        }
        return v65Var;
    }

    public v65<String> H() {
        ci0 ci0Var = ci0.g0;
        v65<String> v65Var = new v65<>();
        th0 th0VarL0 = G().l0(ci0Var);
        if (th0VarL0 instanceof ci0) {
            v65Var.a(((ci0) th0VarL0).k, 0);
        }
        if (th0VarL0 instanceof rh0) {
            String str = null;
            for (th0 th0Var : ((rh0) th0VarL0).k) {
                if (th0Var instanceof fi0) {
                    th0Var = ((fi0) th0Var).k;
                }
                if (th0Var instanceof ci0) {
                    str = ((ci0) th0Var).k;
                    v65Var.a(str, 0);
                } else if (th0Var instanceof bi0) {
                    v65Var.f(str, (int) ((bi0) th0Var).k);
                }
            }
        }
        return v65Var;
    }

    public String I() {
        return G().v0(ci0.m2);
    }

    public String J() {
        return G().v0(ci0.t1);
    }

    public String K() {
        return G().v0(ci0.I2);
    }

    public kc4 L() {
        th0 th0VarL0 = G().l0(ci0.W3);
        if (th0VarL0 instanceof vh0) {
            return new kc4((vh0) th0VarL0);
        }
        return null;
    }

    public md4 M() {
        th0 th0VarL0 = G().l0(ci0.K3);
        if (th0VarL0 instanceof vh0) {
            return md4.f((vh0) th0VarL0);
        }
        return null;
    }

    public int N() {
        return G().r0(ci0.e4, null, 0);
    }

    public String P() {
        String strR = R();
        if (O().containsKey(strR)) {
            Object obj = O().get(strR);
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return strR;
    }

    public String R() {
        return G().u0(ci0.t4);
    }

    public String T() {
        return G().v0(ci0.O4);
    }

    public void U() {
        p0(N() + 1);
    }

    public void V(bi0 bi0Var, Object obj) {
        n(bi0Var, obj);
    }

    public void W(bc4 bc4Var, Object obj) {
        p(bc4Var, obj);
    }

    public void Y(fc4 fc4Var, Object obj) {
        p(fc4Var, obj);
    }

    public void Z(n94 n94Var) {
        ci0 ci0Var = ci0.o;
        th0 th0VarL0 = G().l0(ci0Var);
        if (th0VarL0 instanceof rh0) {
            rh0 rh0Var = (rh0) th0VarL0;
            rh0Var.l0(n94Var.G());
            if (rh0Var.k.size() == 2 && rh0Var.h0(1, -1) == 0) {
                G().z0(ci0Var, rh0Var.j0(0));
            }
        } else {
            if (th0VarL0 instanceof fi0) {
                th0VarL0 = ((fi0) th0VarL0).k;
            }
            if (n94Var.G().equals(th0VarL0)) {
                G().w0(ci0Var);
            }
        }
        n94Var.o(null);
    }

    public void a0(String str) {
        if (str == null) {
            return;
        }
        ci0 ci0Var = ci0.g0;
        th0 th0VarL0 = G().l0(ci0Var);
        ci0 ci0VarF0 = ci0.f0(str);
        if (!(th0VarL0 instanceof rh0)) {
            if (th0VarL0 instanceof fi0) {
                th0VarL0 = ((fi0) th0VarL0).k;
            }
            if (ci0VarF0.equals(th0VarL0)) {
                G().w0(ci0Var);
                return;
            }
            return;
        }
        rh0 rh0Var = (rh0) th0VarL0;
        rh0Var.l0(ci0VarF0);
        if (rh0Var.k.size() == 2 && rh0Var.h0(1, -1) == 0) {
            G().z0(ci0Var, rh0Var.j0(0));
        }
    }

    public void d0(bi0 bi0Var) {
        q(bi0Var);
    }

    public void e0(bc4 bc4Var) {
        s(bc4Var);
    }

    public void f0(fc4 fc4Var) {
        s(fc4Var);
    }

    public void g0(String str) {
        G().D0(ci0.r, str);
    }

    public void h0(String str) {
        G().D0(ci0.x, str);
    }

    public void i0(v65<n94> v65Var) {
        ci0 ci0Var = ci0.o;
        if (v65Var.g() == 1 && v65Var.d(0) == 0) {
            n94 n94VarB = v65Var.b(0);
            n94VarB.o(this);
            G().A0(ci0Var, n94VarB);
            return;
        }
        rh0 rh0Var = new rh0();
        for (int i = 0; i < v65Var.g(); i++) {
            n94 n94VarB2 = v65Var.b(i);
            n94VarB2.o(this);
            int iD = v65Var.d(i);
            if (iD < 0) {
                lw.n("The revision number shall be > -1");
                return;
            } else {
                rh0Var.k.add(n94VarB2.G());
                rh0Var.f0(bi0.j0(iD));
            }
        }
        G().z0(ci0Var, rh0Var);
    }

    public void j0(v65<String> v65Var) {
        if (v65Var == null) {
            return;
        }
        ci0 ci0Var = ci0.g0;
        if (v65Var.g() == 1 && v65Var.d(0) == 0) {
            G().B0(ci0Var, v65Var.b(0));
            return;
        }
        rh0 rh0Var = new rh0();
        for (int i = 0; i < v65Var.g(); i++) {
            String strB = v65Var.b(i);
            int iD = v65Var.d(i);
            if (iD < 0) {
                lw.n("The revision number shall be > -1");
                return;
            } else {
                rh0Var.f0(ci0.f0(strB));
                rh0Var.f0(bi0.j0(iD));
            }
        }
        G().z0(ci0Var, rh0Var);
    }

    public void k0(String str) {
        G().D0(ci0.m2, str);
    }

    public void l0(String str) {
        G().D0(ci0.t1, str);
    }

    public void m0(String str) {
        G().D0(ci0.I2, str);
    }

    public void n0(kc4 kc4Var) {
        G().A0(ci0.W3, kc4Var);
    }

    public final void o0(md4 md4Var) {
        G().A0(ci0.K3, md4Var);
    }

    public void p0(int i) {
        if (i >= 0) {
            G().y0(ci0.e4, i);
        } else {
            lw.n("The revision number shall be > -1");
        }
    }

    public final void q0(String str) {
        G().B0(ci0.t4, str);
    }

    public void r0(String str) {
        G().D0(ci0.O4, str);
    }

    public void v(n94 n94Var) {
        rh0 rh0Var;
        ci0 ci0Var = ci0.o;
        n94Var.o(this);
        th0 th0VarL0 = G().l0(ci0Var);
        if (th0VarL0 instanceof rh0) {
            rh0Var = (rh0) th0VarL0;
        } else {
            rh0 rh0Var2 = new rh0();
            if (th0VarL0 != null) {
                rh0Var2.f0(th0VarL0);
                rh0Var2.f0(bi0.j0(0L));
            }
            rh0Var = rh0Var2;
        }
        G().z0(ci0Var, rh0Var);
        rh0Var.k.add(n94Var.G());
        rh0Var.f0(bi0.j0(N()));
    }

    public void x(String str) {
        rh0 rh0Var;
        if (str == null) {
            return;
        }
        ci0 ci0Var = ci0.g0;
        th0 th0VarL0 = G().l0(ci0Var);
        if (th0VarL0 instanceof rh0) {
            rh0Var = (rh0) th0VarL0;
        } else {
            rh0 rh0Var2 = new rh0();
            if (th0VarL0 != null) {
                rh0Var2.f0(th0VarL0);
                rh0Var2.f0(bi0.j0(0L));
            }
            rh0Var = rh0Var2;
        }
        G().z0(ci0Var, rh0Var);
        rh0Var.f0(ci0.f0(str));
        rh0Var.f0(bi0.j0(N()));
    }

    public void y(ac4 ac4Var) {
        if (ac4Var == null) {
            return;
        }
        c(bi0.j0(ac4Var.j()));
    }

    public void z(bc4 bc4Var) {
        e(bc4Var);
    }

    public kd4(vh0 vh0Var) {
        super(vh0Var);
    }
}
