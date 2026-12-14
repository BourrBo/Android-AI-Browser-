package com.aibrowser.runtime;

import java.io.Serializable;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tq2 extends s25 implements y82, z72, k82, a82, b82, c82, d82, e82, f82, g82, h82, i82, j82, o82, l82, m82, n82, p82, q82, r82, s82, t82, u82, v82, ey2, u25 {
    public final oy2 m;
    public final List n;
    public final b73 o;
    public final b73 p;
    public final b73 q;
    public final b73 r;
    public final b73 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq2(oy2 oy2Var) {
        super(fy2.j);
        oy2Var.getClass();
        this.m = oy2Var;
        Object[] declaredMethods = hw2.m(oy2Var).getDeclaredMethods();
        declaredMethods.getClass();
        j31 j31Var = new j31((byte) 13);
        byte b = 1;
        if (declaredMethods.length != 0) {
            declaredMethods = Arrays.copyOf(declaredMethods, declaredMethods.length);
            if (declaredMethods.length > 1) {
                Arrays.sort(declaredMethods, j31Var);
            }
        }
        List listAsList = Arrays.asList(declaredMethods);
        listAsList.getClass();
        this.n = listAsList;
        sq2 sq2Var = new sq2(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.o = hw2.t(fc3Var, sq2Var);
        this.p = hw2.t(fc3Var, new sq2(this, b));
        this.q = hw2.t(fc3Var, new sq2(this, (byte) 2));
        this.r = hw2.t(fc3Var, new sq2(this, (byte) 3));
        this.s = hw2.t(fc3Var, new sq2(this, (byte) 4));
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return T(obj);
    }

    @Override // com.aibrowser.runtime.r25
    public final yy2 D() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        return T(obj, obj2, obj3, obj4);
    }

    @Override // com.aibrowser.runtime.r25
    public final Object H() {
        return null;
    }

    @Override // com.aibrowser.runtime.r82
    public final Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return T(obj, obj2, obj3, obj4, obj5);
    }

    @Override // com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        if (fy2Var.equals(fy2.j)) {
            return new tq2(this.m);
        }
        zu3.o("Constructors cannot have fake overrides: ", this);
        return null;
    }

    @Override // com.aibrowser.runtime.s82
    public final Object O(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        return T(obj, obj2, obj3, obj4, obj5, serializable);
    }

    @Override // com.aibrowser.runtime.u82
    public final Object P(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, z92 z92Var, Integer num) {
        return T(iq3.k, obj, bool, obj2, obj3, obj4, z92Var, num);
    }

    @Override // com.aibrowser.runtime.r25
    public final boolean Q() {
        int modifiers = hw2.m(this.m).getModifiers();
        c62 c62Var = uo6.a;
        return (Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers) || Modifier.isPrivate(modifiers)) ? false : true;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        return T(new Object[0]);
    }

    @Override // com.aibrowser.runtime.ey2
    public final k03 e() {
        int modifiers = hw2.m(this.m).getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return k03.k;
        }
        if (Modifier.isPrivate(modifiers)) {
            return k03.n;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        u25 u25VarB = uo6.b(obj);
        return u25VarB != null && qp2.o(this.m, u25VarB.D()) && "<init>".equals(u25VarB.getName()) && qp2.o(m(), u25VarB.m()) && qp2.o(null, u25VarB.H());
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        return T(obj, obj2, obj3);
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        return (List) this.q.getValue();
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.y82
    public final int getArity() {
        return this.n.size();
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return "<init>";
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.d03
    public final List getTypeParameters() {
        return lq1.k;
    }

    public final int hashCode() {
        return m().hashCode() + (((this.m.hashCode() * 31) + 1818100338) * 31);
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.zy2
    public final boolean i() {
        return false;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return T(obj, obj2);
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean j() {
        return false;
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return (a03) this.p.getValue();
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean l() {
        return false;
    }

    @Override // com.aibrowser.runtime.u25
    public final String m() {
        return (String) this.o.getValue();
    }

    @Override // com.aibrowser.runtime.r25
    public final eq3 n() {
        return eq3.FINAL;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean p() {
        return false;
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return (jk0) this.r.getValue();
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

    @Override // com.aibrowser.runtime.r25
    public final jk0 y() {
        return (jk0) this.s.getValue();
    }
}
