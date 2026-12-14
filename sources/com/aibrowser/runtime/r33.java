package com.aibrowser.runtime;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r33 extends o33 implements y82, z72, k82, a82, b82, c82, d82, e82, f82, g82, h82, i82, j82, o82, l82, m82, n82, p82, q82, r82, s82, t82, u82, v82, ey2, u25 {
    public final yy2 m;
    public final String n;
    public final Object o;
    public final b73 p;
    public final b73 q;
    public final b73 r;
    public final b73 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r33(yy2 yy2Var, String str, Object obj, fy2 fy2Var) {
        super(fy2Var);
        yy2Var.getClass();
        str.getClass();
        fy2Var.getClass();
        this.m = yy2Var;
        this.n = str;
        this.o = obj;
        q33 q33Var = new q33(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.p = hw2.t(fc3Var, q33Var);
        this.q = hw2.t(fc3Var, new q33(this, (byte) 1));
        this.r = hw2.t(fc3Var, new q33(this, (byte) 2));
        this.s = hw2.t(fc3Var, new q33(this, (byte) 3));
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
        return this.o;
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

    public final yk0 U(Constructor constructor, boolean z) {
        List listG;
        if (!z && (this instanceof p33)) {
            p33 p33Var = (p33) this;
            if (p33Var.e() != k03.n && ((listG = p33Var.g()) == null || !listG.isEmpty())) {
                Iterator it = listG.iterator();
                while (it.hasNext()) {
                    gy2 gy2VarB = go8.b(((rz2) it.next()).getType());
                    if (gy2VarB.B() && !gy2VarB.equals(f35.a.b(b65.class))) {
                        return t25.e(this) ? new kk0(constructor, t25.c(this), (byte) 0) : new lk0(constructor, (byte) 0);
                    }
                }
            }
        }
        return t25.e(this) ? new kk0(constructor, t25.c(this), (byte) 1) : new lk0(constructor, (byte) 1);
    }

    public final pk0 V(Method method, boolean z) {
        if (!t25.e(this)) {
            return new xk0((byte) 2, 6, method, false);
        }
        yy2 yy2Var = this.m;
        if (yy2Var instanceof pz2) {
            return new wk0(method, z, t25.c(this));
        }
        StringBuilder sb = new StringBuilder("Only top-level functions are supported for now: ");
        sb.append(yy2Var);
        bv1.o(sb, getName(), this.n);
        return null;
    }

    public List W() {
        return lq1.k;
    }

    public n23 X() {
        return null;
    }

    public abstract xw2 Y();

    public xj6 Z() {
        yy2 yy2Var = this.m;
        yy2Var.getClass();
        return ((ky2) ((oy2) yy2Var).m.getValue()).d();
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        return T(new Object[0]);
    }

    public abstract List a0();

    public final boolean equals(Object obj) {
        u25 u25VarB = uo6.b(obj);
        return u25VarB != null && qp2.o(this.m, u25VarB.D()) && qp2.o(getName(), u25VarB.getName()) && qp2.o(this.n, u25VarB.m()) && qp2.o(this.o, u25VarB.H());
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
        Member memberB = s().b();
        AnnotatedElement annotatedElement = memberB instanceof AnnotatedElement ? (AnnotatedElement) memberB : null;
        if (annotatedElement == null) {
            return lq1.k;
        }
        Annotation[] annotations = annotatedElement.getAnnotations();
        annotations.getClass();
        return uo6.t(ix.d1(annotations));
    }

    @Override // com.aibrowser.runtime.y82
    public final int getArity() {
        jk0 jk0VarS = s();
        jk0VarS.getClass();
        return jk0VarS.a().size();
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.d03
    public final List getTypeParameters() {
        return Z().a;
    }

    public final int hashCode() {
        return this.n.hashCode() + ((getName().hashCode() + (this.m.hashCode() * 31)) * 31);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return T(obj, obj2);
    }

    @Override // com.aibrowser.runtime.u25
    public final String m() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.s25, com.aibrowser.runtime.r25
    public final List r() {
        return (List) this.p.getValue();
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return (jk0) this.r.getValue();
    }

    public final String toString() {
        return sr8.s(this);
    }

    @Override // com.aibrowser.runtime.j33
    public final GenericDeclaration w() {
        return uo8.b(this.m, this.n);
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 y() {
        return (jk0) this.s.getValue();
    }
}
