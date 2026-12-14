package com.aibrowser.runtime;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ua5 {
    public static final aq0 a;

    static {
        c62 c62Var = new c62("java.lang.Void");
        a = new aq0(c62Var.b(), c62Var.a.g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static sw2 a(e92 e92Var) {
        String strC = hw7.c(e92Var);
        if (strC == null) {
            if (e92Var instanceof vu4) {
                String strB = tf1.i(e92Var).getName().b();
                strB.getClass();
                strC = rv2.a(strB);
            } else if (e92Var instanceof zu4) {
                String strB2 = tf1.i(e92Var).getName().b();
                strB2.getClass();
                strC = "set".concat(rv2.b(strB2) ? strB2.substring(2) : tb8.a(strB2));
            } else {
                strC = ((g91) e92Var).getName().b();
                strC.getClass();
            }
        }
        return new sw2(new uw2(strC, tq8.a(e92Var, 1)));
    }

    public static wn8 b(su4 su4Var) {
        su4Var.getClass();
        su4 su4VarS0 = ((su4) rf1.r(su4Var)).s0();
        su4VarS0.getClass();
        if (su4VarS0 instanceof tg1) {
            tg1 tg1Var = (tg1) su4VarS0;
            gw4 gw4Var = tg1Var.K;
            pa2 pa2Var = tx2.d;
            pa2Var.getClass();
            nx2 nx2Var = (nx2) fm7.a(gw4Var, pa2Var);
            if (nx2Var != null) {
                return new gx2(su4VarS0, gw4Var, nx2Var, tg1Var.L, tg1Var.M);
            }
        } else if (su4VarS0 instanceof hs2) {
            hs2 hs2Var = (hs2) su4VarS0;
            qw5 qw5VarD = hs2Var.d();
            ta5 ta5Var = qw5VarD instanceof ta5 ? (ta5) qw5VarD : null;
            e25 e25Var = ta5Var != null ? ta5Var.k : null;
            if (e25Var instanceof g25) {
                return new ex2(((g25) e25Var).a);
            }
            if (!(e25Var instanceof j25)) {
                bv1.m("Incorrect resolution sequence for Java field ", su4VarS0, " (source = ", e25Var);
                return null;
            }
            Method method = ((j25) e25Var).a;
            zu4 zu4Var = hs2Var.H;
            qw5 qw5VarD2 = zu4Var != null ? zu4Var.d() : null;
            ta5 ta5Var2 = qw5VarD2 instanceof ta5 ? (ta5) qw5VarD2 : null;
            e25 e25Var2 = ta5Var2 != null ? ta5Var2.k : null;
            j25 j25Var = e25Var2 instanceof j25 ? (j25) e25Var2 : null;
            return new fx2(method, j25Var != null ? j25Var.a : null);
        }
        vu4 vu4VarB = su4VarS0.b();
        vu4VarB.getClass();
        sw2 sw2VarA = a(vu4VarB);
        zu4 zu4VarC = su4VarS0.c();
        return new hx2(sw2VarA, zu4VarC != null ? a(zu4VarC) : null);
    }

    public static cn8 c(e92 e92Var) {
        e92Var.getClass();
        e92 e92VarS0 = ((e92) rf1.r(e92Var)).s0();
        e92VarS0.getClass();
        if (e92VarS0 instanceof zf1) {
            mg1 mg1Var = (mg1) e92VarS0;
            d1 d1VarY = mg1Var.y();
            if (d1VarY instanceof zv4) {
                nw1 nw1Var = ux2.a;
                uw2 uw2VarC = ux2.c((zv4) d1VarY, mg1Var.L(), mg1Var.H());
                if (uw2VarC != null) {
                    return new sw2(uw2VarC);
                }
            }
            if (d1VarY instanceof mv4) {
                nw1 nw1Var2 = ux2.a;
                uw2 uw2VarA = ux2.a((mv4) d1VarY, mg1Var.L(), mg1Var.H());
                if (uw2VarA != null) {
                    f91 f91VarQ = e92Var.q();
                    f91VarQ.getClass();
                    return wl2.a(f91VarQ) ? new sw2(uw2VarA) : new rw2(uw2VarA);
                }
            }
            return a(e92VarS0);
        }
        if (e92VarS0 instanceof es2) {
            qw5 qw5VarD = ((es2) e92VarS0).d();
            ta5 ta5Var = qw5VarD instanceof ta5 ? (ta5) qw5VarD : null;
            e25 e25Var = ta5Var != null ? ta5Var.k : null;
            j25 j25Var = e25Var instanceof j25 ? (j25) e25Var : null;
            if (j25Var != null) {
                return new qw2(j25Var.a);
            }
            bv1.y("Incorrect resolution sequence for Java method ", e92VarS0);
            return null;
        }
        if (!(e92VarS0 instanceof ar2)) {
            return a(e92VarS0);
        }
        qw5 qw5VarD2 = ((ar2) e92VarS0).d();
        ta5 ta5Var2 = qw5VarD2 instanceof ta5 ? (ta5) qw5VarD2 : null;
        e25 e25Var2 = ta5Var2 != null ? ta5Var2.k : null;
        if (e25Var2 instanceof d25) {
            return new pw2(((d25) e25Var2).a);
        }
        if (e25Var2 instanceof a25) {
            Class cls = ((a25) e25Var2).a;
            if (cls.isAnnotation()) {
                return new ow2(cls);
            }
        }
        bv1.m("Incorrect resolution sequence for Java constructor ", e92VarS0, " (", e25Var2);
        return null;
    }
}
