package com.aibrowser.runtime;

import java.io.Serializable;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tr2 extends or2 implements y82, z72, k82, a82, b82, c82, d82, e82, f82, g82, h82, i82, j82, o82, l82, m82, n82, p82, q82, r82, s82, t82, u82, v82, ey2, u25 {
    public final b73 p;
    public final b73 q;
    public final b73 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr2(yy2 yy2Var, Member member, Object obj, fy2 fy2Var) {
        super(yy2Var, member, obj, fy2Var);
        yy2Var.getClass();
        fy2Var.getClass();
        sr2 sr2Var = new sr2(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.p = hw2.t(fc3Var, sr2Var);
        this.q = hw2.t(fc3Var, new sr2(this, (byte) 1));
        this.r = hw2.t(fc3Var, new sr2(this, (byte) 2));
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return T(obj);
    }

    public abstract boolean E();

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        return T(obj, obj2, obj3, obj4);
    }

    @Override // com.aibrowser.runtime.r82
    public final Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return T(obj, obj2, obj3, obj4, obj5);
    }

    @Override // com.aibrowser.runtime.s82
    public final Object O(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        return T(obj, obj2, obj3, obj4, obj5, serializable);
    }

    @Override // com.aibrowser.runtime.u82
    public final Object P(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, z92 z92Var, Integer num) {
        return T(iq3.k, obj, bool, obj2, obj3, obj4, z92Var, num);
    }

    public abstract Type[] U();

    public abstract TypeVariable[] V();

    public abstract Class[] W();

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        return T(new Object[0]);
    }

    public final boolean equals(Object obj) {
        u25 u25VarB = uo6.b(obj);
        return u25VarB != null && qp2.o(this.m, u25VarB.D()) && qp2.o(getName(), u25VarB.getName()) && qp2.o(m(), u25VarB.m()) && qp2.o(this.o, u25VarB.H());
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        return T(obj, obj2, obj3);
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        return (List) this.q.getValue();
    }

    @Override // com.aibrowser.runtime.y82
    public final int getArity() {
        jk0 jk0VarS = s();
        jk0VarS.getClass();
        return jk0VarS.a().size();
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.d03
    public final List getTypeParameters() {
        return (List) this.r.getValue();
    }

    public final int hashCode() {
        return m().hashCode() + ((getName().hashCode() + (this.m.hashCode() * 31)) * 31);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return T(obj, obj2);
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean j() {
        return false;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean l() {
        return Modifier.isNative(this.n.getModifiers());
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean p() {
        if (this instanceof rr2) {
            return false;
        }
        Member member = this.n;
        if (Modifier.isStatic(member.getModifiers())) {
            return false;
        }
        zu3.o("Only Java constructors and static functions are supported for now: ", member);
        return false;
    }

    @Override // com.aibrowser.runtime.s25, com.aibrowser.runtime.r25
    public final List r() {
        return (List) this.p.getValue();
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean t() {
        return false;
    }

    public final String toString() {
        return sr8.s(this);
    }

    @Override // com.aibrowser.runtime.j33
    public final GenericDeclaration w() {
        return uo8.b(this.m, m());
    }
}
