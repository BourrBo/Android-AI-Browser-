package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class he1 extends v25 {
    public static final /* synthetic */ yz2[] q = {new xu4(he1.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0), new xu4(he1.class, "annotations", "getAnnotations()Ljava/util/List;", 0)};
    public final ud1 l;
    public final int m;
    public final qz2 n;
    public final a35 o;
    public final a35 p = en7.a(null, new fe1(this, 0));

    public he1(ud1 ud1Var, int i, qz2 qz2Var, z72 z72Var) {
        this.l = ud1Var;
        this.m = i;
        this.n = qz2Var;
        this.o = en7.a(null, z72Var);
    }

    @Override // com.aibrowser.runtime.rz2
    public final boolean E() {
        oh4 oh4VarW = w();
        return (oh4VarW instanceof up6) && ((up6) oh4VarW).t != null;
    }

    @Override // com.aibrowser.runtime.rz2
    public final boolean R() {
        oh4 oh4VarW = w();
        up6 up6Var = oh4VarW instanceof up6 ? (up6) oh4VarW : null;
        if (up6Var != null) {
            return tf1.a(up6Var);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.v25
    public final r25 a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.v25
    public final boolean f() {
        oh4 oh4VarW = w();
        up6 up6Var = oh4VarW instanceof up6 ? (up6) oh4VarW : null;
        return up6Var != null && up6Var.u0();
    }

    @Override // com.aibrowser.runtime.v25, com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        yz2 yz2Var = q[1];
        Object objA = this.p.a();
        objA.getClass();
        return (List) objA;
    }

    @Override // com.aibrowser.runtime.rz2
    public final int getIndex() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.rz2
    public final String getName() {
        oh4 oh4VarW = w();
        up6 up6Var = oh4VarW instanceof up6 ? (up6) oh4VarW : null;
        if (up6Var != null && !up6Var.q().A()) {
            cv3 name = up6Var.getName();
            name.getClass();
            if (!name.l) {
                return name.b();
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.rz2
    public final a03 getType() {
        s43 type = w().getType();
        type.getClass();
        cf1 cf1Var = new cf1(type, new fe1(this, (byte) 1), false);
        if (ge1.a[this.n.ordinal()] == 1) {
            return cf1Var;
        }
        ud1 ud1Var = this.l;
        a03 a03Var = ud1Var.k.b(ud1Var.getName(), ud1Var.getTypeParameters()).b(cf1Var, j03.k).b;
        if (a03Var != null) {
            return a03Var;
        }
        jx1.f(ud1Var.getName());
        throw null;
    }

    @Override // com.aibrowser.runtime.rz2
    public final qz2 h() {
        return this.n;
    }

    public final oh4 w() {
        yz2 yz2Var = q[0];
        Object objA = this.o.a();
        objA.getClass();
        return (oh4) objA;
    }
}
