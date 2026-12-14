package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ds2 extends or2 implements vz2, w25 {
    public final b73 p;
    public final b73 q;
    public final b73 r;
    public final b73 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds2(yy2 yy2Var, Field field, Object obj, fy2 fy2Var) {
        super(yy2Var, field, obj, fy2Var);
        yy2Var.getClass();
        fy2Var.getClass();
        zr2 zr2Var = new zr2(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.p = hw2.t(fc3Var, zr2Var);
        this.q = hw2.t(fc3Var, new zr2(this, (byte) 1));
        this.r = hw2.t(fc3Var, new zr2(this, (byte) 2));
        this.s = hw2.t(fc3Var, new zr2(this, (byte) 3));
    }

    @Override // com.aibrowser.runtime.r25
    public r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new ds2(yy2Var, V(), this.o, fy2Var);
    }

    @Override // com.aibrowser.runtime.vz2, com.aibrowser.runtime.yz2
    /* JADX INFO: renamed from: U */
    public final cs2 b() {
        return (cs2) this.s.getValue();
    }

    public final Field V() {
        Member member = this.n;
        member.getClass();
        return (Field) member;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        return get();
    }

    public final boolean equals(Object obj) {
        w25 w25VarC = uo6.c(obj);
        return w25VarC != null && qp2.o(this.m, w25VarC.D()) && getName().equals(w25VarC.getName()) && m().equals(w25VarC.m()) && qp2.o(this.o, w25VarC.H());
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        return (List) this.q.getValue();
    }

    @Override // com.aibrowser.runtime.vz2
    public final Object get() {
        return b().T(new Object[0]);
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        String name = V().getName();
        name.getClass();
        return name;
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.d03
    public final List getTypeParameters() {
        return lq1.k;
    }

    public final int hashCode() {
        return m().hashCode() + ((getName().hashCode() + (this.m.hashCode() * 31)) * 31);
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return (a03) this.r.getValue();
    }

    @Override // com.aibrowser.runtime.w25
    public final String m() {
        return fr7.b(V());
    }

    @Override // com.aibrowser.runtime.or2, com.aibrowser.runtime.r25
    public final eq3 n() {
        return eq3.FINAL;
    }

    @Override // com.aibrowser.runtime.s25, com.aibrowser.runtime.r25
    public final List r() {
        return (List) this.p.getValue();
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return b().s();
    }

    public final String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        sr8.d(sb, this);
        sb.append(this instanceof jz2 ? "var " : "val ");
        sr8.g(sb, this);
        sr8.f(sb, getName());
        sb.append(": ");
        sb.append(sr8.u(k(), false));
        return sb.toString();
    }

    @Override // com.aibrowser.runtime.j33
    public final GenericDeclaration w() {
        return uo8.b(this.m, m());
    }

    @Override // com.aibrowser.runtime.w25
    public final Field x() {
        return V();
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 y() {
        b().getClass();
        return null;
    }
}
