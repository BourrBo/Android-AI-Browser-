package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qt5 {
    public static final zy1 a = new zy1(ai1.l, 1.0f);
    public static final zy1 b;
    public static final zy1 c;
    public static final by6 d;
    public static final by6 e;
    public static final by6 f;
    public static final by6 g;

    static {
        ai1 ai1Var = ai1.k;
        b = new zy1(ai1Var, 1.0f);
        ai1 ai1Var2 = ai1.m;
        c = new zy1(ai1Var2, 1.0f);
        w30 w30Var = lr0.v;
        d = new by6(ai1Var, new i0(w30Var, (byte) 14), w30Var);
        w30 w30Var2 = lr0.u;
        e = new by6(ai1Var, new i0(w30Var2, (byte) 14), w30Var2);
        x30 x30Var = lr0.p;
        f = new by6(ai1Var2, new i0(x30Var, (byte) 15), x30Var);
        x30 x30Var2 = lr0.l;
        g = new by6(ai1Var2, new i0(x30Var2, (byte) 15), x30Var2);
    }

    public static final lq3 a(lq3 lq3Var, float f2, float f3) {
        return lq3Var.y0(new mn6(f2, f3));
    }

    public static lq3 b(float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i & 2) != 0) {
            f3 = Float.NaN;
        }
        return a(iq3.k, f2, f3);
    }

    public static final lq3 c(lq3 lq3Var, float f2) {
        return lq3Var.y0(f2 == 1.0f ? b : new zy1(ai1.k, f2));
    }

    public static final lq3 d(lq3 lq3Var, float f2) {
        return lq3Var.y0(new pt5(0.0f, f2, 0.0f, f2, 5));
    }

    public static final lq3 e(lq3 lq3Var, float f2, float f3) {
        return lq3Var.y0(new pt5(0.0f, f2, 0.0f, f3, 5));
    }

    public static lq3 f(lq3 lq3Var, float f2, int i) {
        if ((i & 1) != 0) {
            f2 = Float.NaN;
        }
        return e(lq3Var, f2, (i & 2) == 0 ? 320.0f : Float.NaN);
    }

    public static lq3 g(lq3 lq3Var, float f2, float f3, float f4, float f5, int i) {
        return lq3Var.y0(new pt5(f2, (i & 2) != 0 ? Float.NaN : f3, (i & 4) != 0 ? Float.NaN : f4, (i & 8) != 0 ? Float.NaN : f5, false));
    }

    public static final lq3 h(lq3 lq3Var, float f2) {
        return lq3Var.y0(new pt5(f2, f2, f2, f2, true));
    }

    public static final lq3 i(lq3 lq3Var, float f2, float f3) {
        return lq3Var.y0(new pt5(f2, f3, f2, f3, true));
    }

    public static final lq3 j(lq3 lq3Var, float f2, float f3, float f4, float f5) {
        return lq3Var.y0(new pt5(f2, f3, f4, f5, true));
    }

    public static lq3 k(lq3 lq3Var, float f2, float f3, float f4, int i) {
        if ((i & 2) != 0) {
            f3 = Float.NaN;
        }
        return j(lq3Var, f2, f3, f4, Float.NaN);
    }

    public static final lq3 l(float f2) {
        return new pt5(f2, 0.0f, f2, 0.0f, 10);
    }

    public static lq3 m(lq3 lq3Var, float f2, int i) {
        return lq3Var.y0(new pt5((i & 1) != 0 ? Float.NaN : 112.0f, 0.0f, (i & 2) != 0 ? Float.NaN : f2, 0.0f, 10));
    }

    public static lq3 n(lq3 lq3Var) {
        by6 by6Var;
        w30 w30Var = lr0.v;
        if (qp2.o(w30Var, w30Var)) {
            by6Var = d;
        } else if (qp2.o(w30Var, lr0.u)) {
            by6Var = e;
        } else {
            by6Var = new by6(ai1.k, new i0(w30Var, (byte) 14), w30Var);
        }
        return lq3Var.y0(by6Var);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static lq3 o(lq3 lq3Var) {
        by6 by6Var;
        x30 x30Var = lr0.p;
        if (x30Var.equals(x30Var)) {
            by6Var = f;
        } else if (x30Var.equals(lr0.l)) {
            by6Var = g;
        } else {
            by6Var = new by6(ai1.m, new i0(x30Var, (byte) 15), x30Var);
        }
        return lq3Var.y0(by6Var);
    }
}
