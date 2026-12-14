package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xe1 extends ud1 implements w25 {
    public final yy2 r;
    public final String s;
    public final String t;
    public final Object u;
    public final b73 v;
    public final a35 w;
    public static final /* synthetic */ yz2[] y = {new xu4(xe1.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", 0)};
    public static final sr8 x = new sr8(20);
    public static final Object z = new Object();

    public xe1(yy2 yy2Var, String str, String str2, su4 su4Var, Object obj, fy2 fy2Var) {
        super(fy2Var);
        this.r = yy2Var;
        this.s = str;
        this.t = str2;
        this.u = obj;
        this.v = hw2.t(fc3.k, new ie1(this, (byte) 0));
        this.w = en7.a(su4Var, new ie1(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.r25
    public final yy2 D() {
        return this.r;
    }

    @Override // com.aibrowser.runtime.r25
    public final Object H() {
        return this.u;
    }

    @Override // com.aibrowser.runtime.ud1
    public final cf1 V() {
        s43 s43VarK = W().k();
        s43VarK.getClass();
        return new cf1(s43VarK, cn7.c(this) ? null : new ie1(this, (byte) 2), false);
    }

    public final Member X() {
        if (!W().E()) {
            return null;
        }
        aq0 aq0Var = ua5.a;
        wn8 wn8VarB = ua5.b(W());
        if (wn8VarB instanceof gx2) {
            gx2 gx2Var = (gx2) wn8VarB;
            ev3 ev3Var = gx2Var.d;
            nx2 nx2Var = gx2Var.c;
            if ((nx2Var.l & 16) == 16) {
                lx2 lx2Var = nx2Var.q;
                int i = lx2Var.l;
                if ((i & 1) != 1 || (i & 2) != 2) {
                    return null;
                }
                return this.r.U(ev3Var.getString(lx2Var.m), ev3Var.getString(lx2Var.n));
            }
        }
        return x();
    }

    @Override // com.aibrowser.runtime.ud1
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final su4 W() {
        yz2 yz2Var = y[0];
        Object objA = this.w.a();
        objA.getClass();
        return (su4) objA;
    }

    public abstract le1 Z();

    public final boolean equals(Object obj) {
        w25 w25VarC = uo6.c(obj);
        return w25VarC != null && qp2.o(this.r, w25VarC.D()) && qp2.o(this.s, w25VarC.getName()) && qp2.o(this.t, w25VarC.m()) && qp2.o(this.u, w25VarC.H());
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return this.s;
    }

    public final int hashCode() {
        return this.t.hashCode() + ps4.c(this.r.hashCode() * 31, this.s, 31);
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.zy2
    public final boolean i() {
        return false;
    }

    @Override // com.aibrowser.runtime.w25
    public final String m() {
        return this.t;
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return Z().s();
    }

    public final String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        sr8.d(sb, this);
        sb.append(this instanceof jz2 ? "var " : "val ");
        sr8.g(sb, this);
        sr8.f(sb, this.s);
        sb.append(": ");
        sb.append(sr8.u(k(), false));
        return sb.toString();
    }

    @Override // com.aibrowser.runtime.j33
    public final GenericDeclaration w() {
        return uo8.b(this.r, this.t);
    }

    @Override // com.aibrowser.runtime.w25
    public final Field x() {
        return (Field) this.v.getValue();
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 y() {
        Z().getClass();
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public xe1(yy2 yy2Var, su4 su4Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        String strB = su4Var.getName().b();
        strB.getClass();
        this(yy2Var, strB, ua5.b(su4Var).a(), su4Var, dk0.k, fy2Var);
    }
}
