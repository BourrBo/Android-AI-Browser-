package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c43 extends o33 implements zy2, sz2 {
    /* JADX WARN: Illegal instructions before constructor call */
    public c43() {
        fy2 fy2Var = fy2.j;
        fy2Var.getClass();
        super(fy2Var);
    }

    @Override // com.aibrowser.runtime.r25
    public final yy2 D() {
        return V().m;
    }

    @Override // com.aibrowser.runtime.r25
    public final Object H() {
        return V().o;
    }

    @Override // com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        throw new IllegalStateException("Property accessors can only be copied by copying the corresponding property");
    }

    public m23 U() {
        return V().p.d;
    }

    public abstract m43 V();

    @Override // com.aibrowser.runtime.ey2
    public final k03 e() {
        qt6 qt6Var;
        k03 k03VarI;
        m23 m23VarU = U();
        return (m23VarU == null || (qt6Var = (qt6) dz.s.y(dz.a[44], m23VarU)) == null || (k03VarI = wd8.i(qt6Var)) == null) ? V().e() : k03VarI;
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        Annotation[] annotations;
        boolean zC = cn7.c(V());
        List list = lq1.k;
        if (zC) {
            return list;
        }
        Member memberB = s().b();
        List listD1 = null;
        Method method = memberB instanceof Method ? (Method) memberB : null;
        if (method != null && (annotations = method.getAnnotations()) != null) {
            listD1 = ix.d1(annotations);
        }
        if (listD1 != null) {
            list = listD1;
        }
        return uo6.t(list);
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.d03
    public final List getTypeParameters() {
        return V().getTypeParameters();
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.zy2
    public final boolean i() {
        return false;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean j() {
        m23 m23VarU = U();
        return m23VarU != null && dz.v.I(dz.a[48], m23VarU);
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean l() {
        m23 m23VarU = U();
        return m23VarU != null && dz.u.I(dz.a[47], m23VarU);
    }

    @Override // com.aibrowser.runtime.r25
    public final eq3 n() {
        eq3 eq3Var;
        m23 m23VarU = U();
        return (m23VarU == null || (eq3Var = (eq3) dz.t.y(dz.a[45], m23VarU)) == null) ? V().n() : eq3Var;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean p() {
        return false;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean t() {
        return false;
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 y() {
        return null;
    }
}
