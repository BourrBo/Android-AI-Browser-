package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fo8 {
    public static final boolean a(a03 a03Var, a03 a03Var2) {
        a03Var.getClass();
        a03Var2.getClass();
        if (v36.a) {
            return u98.h(((cf1) a03Var).l, ((cf1) a03Var2).l);
        }
        pm8 pm8Var = pm8.u;
        xi6 xi6Var = new xi6(false, false, false, pm8Var, k2.b, l2.a);
        v0 v0Var = (v0) a03Var;
        v0 v0Var2 = (v0) a03Var2;
        if (v0Var == v0Var2) {
            return true;
        }
        o82 o82VarO = pm8Var.O();
        Boolean bool = o82VarO != null ? (Boolean) o82VarO.invoke(v0Var, v0Var2) : null;
        return bool != null ? bool.booleanValue() : qe0.l.j(xi6Var, pm8Var, v0Var, v0Var2);
    }
}
