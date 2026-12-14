package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m43 extends o33 implements w25 {
    public final yy2 m;
    public final String n;
    public final Object o;
    public final l23 p;
    public final b73 q;
    public final b73 r;
    public final b73 s;
    public final b73 t;
    public final b73 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m43(yy2 yy2Var, String str, Object obj, l23 l23Var, fy2 fy2Var) {
        super(fy2Var);
        yy2Var.getClass();
        str.getClass();
        l23Var.getClass();
        fy2Var.getClass();
        this.m = yy2Var;
        this.n = str;
        this.o = obj;
        this.p = l23Var;
        b43 b43Var = new b43(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.q = hw2.t(fc3Var, b43Var);
        this.r = hw2.t(fc3Var, new b43(this, (byte) 1));
        this.s = hw2.t(fc3Var, new b43(this, (byte) 2));
        this.t = hw2.t(fc3Var, new b43(this, (byte) 3));
        this.u = hw2.t(fc3Var, new b43(this, (byte) 4));
    }

    @Override // com.aibrowser.runtime.r25
    public final yy2 D() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.r25
    public final Object H() {
        return this.o;
    }

    public final Member U() {
        yz2[] yz2VarArr = dz.a;
        l23 l23Var = this.p;
        l23Var.getClass();
        if (!dz.r.I(dz.a[41], l23Var)) {
            return null;
        }
        xw2 xw2Var = an8.d(l23Var).f;
        if (xw2Var == null) {
            return x();
        }
        return this.m.U(xw2Var.a, xw2Var.b);
    }

    public abstract d43 V();

    @Override // com.aibrowser.runtime.ey2
    public final k03 e() {
        return wd8.i(dz.b(this.p));
    }

    public final boolean equals(Object obj) {
        w25 w25VarC = uo6.c(obj);
        return w25VarC != null && qp2.o(this.m, w25VarC.D()) && qp2.o(this.p.b, w25VarC.getName()) && qp2.o(this.n, w25VarC.m()) && qp2.o(this.o, w25VarC.H());
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        return (List) this.r.getValue();
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        Annotation[] annotations;
        boolean zC = cn7.c(this);
        l23 l23Var = this.p;
        yy2 yy2Var = this.m;
        if (zC || yy2Var.a().isAnnotation()) {
            ArrayList arrayList = l23Var.m;
            ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(wd8.c((e13) it.next(), p15.d(yy2Var.a())));
            }
            return arrayList2;
        }
        if (!(yy2Var instanceof pz2)) {
            StringBuilder sb = new StringBuilder("Annotations are only supported for top-level properties for now: ");
            sb.append(yy2Var);
            bv1.o(sb, l23Var.b, this.n);
            return null;
        }
        l23Var.getClass();
        xw2 xw2Var = an8.d(l23Var).e;
        if (xw2Var == null) {
            return lq1.k;
        }
        Method methodU = yy2Var.U(xw2Var.a, xw2Var.b);
        if (methodU != null && (annotations = methodU.getAnnotations()) != null) {
            return uo6.t(ix.d1(annotations));
        }
        bv1.y("No synthetic method found: ", this);
        return null;
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return this.p.b;
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.d03
    public final List getTypeParameters() {
        return ((xj6) this.t.getValue()).a;
    }

    public final int hashCode() {
        return this.n.hashCode() + ps4.c(this.m.hashCode() * 31, this.p.b, 31);
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.zy2
    public final boolean i() {
        return false;
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return (a03) this.s.getValue();
    }

    @Override // com.aibrowser.runtime.w25
    public final String m() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.r25
    public final eq3 n() {
        yz2[] yz2VarArr = dz.a;
        l23 l23Var = this.p;
        l23Var.getClass();
        return (eq3) dz.p.y(dz.a[34], l23Var);
    }

    @Override // com.aibrowser.runtime.s25, com.aibrowser.runtime.r25
    public final List r() {
        return (List) this.q.getValue();
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return V().s();
    }

    public final String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        sr8.d(sb, this);
        sb.append(this instanceof jz2 ? "var " : "val ");
        sr8.g(sb, this);
        sr8.f(sb, this.p.b);
        sb.append(": ");
        sb.append(sr8.u(k(), false));
        return sb.toString();
    }

    @Override // com.aibrowser.runtime.j33
    public final GenericDeclaration w() {
        return uo8.b(this.m, this.n);
    }

    @Override // com.aibrowser.runtime.w25
    public final Field x() {
        return (Field) this.u.getValue();
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 y() {
        V().getClass();
        return null;
    }
}
