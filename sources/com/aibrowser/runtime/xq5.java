package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xq5 {
    public final k82 a;
    public final ac c;
    public mz1 b = uq5.a;
    public mz1 d = b91.Q();
    public mz1 e = b91.Q();

    public xq5(z72 z72Var, z72 z72Var2, yq5 yq5Var, k82 k82Var) {
        this.a = k82Var;
        this.c = new ac(yq5Var, new i8(z72Var, (byte) 9), z72Var2, new p73(this, (byte) 19), k82Var);
    }

    public static Object a(xq5 xq5Var, yq5 yq5Var, mz1 mz1Var, x26 x26Var) {
        Object objB = xq5Var.c.b(yq5Var, qu3.k, new wq5(xq5Var, xq5Var.c.j.g(), mz1Var, null), x26Var);
        return objB == e31.k ? objB : nm6.a;
    }

    public final Object b(x26 x26Var) {
        Object objA;
        k82 k82Var = this.a;
        yq5 yq5Var = yq5.l;
        return (((Boolean) k82Var.A(yq5Var)).booleanValue() && (objA = a(this, yq5Var, this.d, x26Var)) == e31.k) ? objA : nm6.a;
    }

    public final Object c(x26 x26Var) {
        Object objA;
        k82 k82Var = this.a;
        yq5 yq5Var = yq5.k;
        return (((Boolean) k82Var.A(yq5Var)).booleanValue() && (objA = a(this, yq5Var, this.e, x26Var)) == e31.k) ? objA : nm6.a;
    }

    public final boolean d() {
        return this.c.g.getValue() != yq5.k;
    }

    public final Object e(x26 x26Var) {
        Object objA;
        k82 k82Var = this.a;
        yq5 yq5Var = yq5.m;
        return (((Boolean) k82Var.A(yq5Var)).booleanValue() && (objA = a(this, yq5Var, this.e, x26Var)) == e31.k) ? objA : nm6.a;
    }

    public final Object f(x26 x26Var) {
        Object objA;
        Map map = this.c.d().a;
        yq5 yq5Var = yq5.m;
        if (!map.containsKey(yq5Var)) {
            yq5Var = yq5.l;
        }
        return (((Boolean) this.a.A(yq5Var)).booleanValue() && (objA = a(this, yq5Var, this.d, x26Var)) == e31.k) ? objA : nm6.a;
    }
}
