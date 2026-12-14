package com.aibrowser.runtime;

import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wd1 extends ud1 implements y82, z72, k82, a82, b82, c82, d82, e82, f82, g82, h82, i82, j82, o82, l82, m82, n82, p82, q82, r82, s82, t82, u82, v82, ey2, u25 {
    public static final /* synthetic */ yz2[] x = {new xu4(wd1.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0)};
    public final yy2 r;
    public final String s;
    public final Object t;
    public final a35 u;
    public final b73 v;
    public final b73 w;

    public wd1(yy2 yy2Var, String str, String str2, e92 e92Var, Object obj, fy2 fy2Var) {
        super(fy2Var);
        this.r = yy2Var;
        this.s = str2;
        this.t = obj;
        this.u = en7.a(e92Var, new h2((byte) 6, this, str, false));
        vd1 vd1Var = new vd1(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.v = hw2.t(fc3Var, vd1Var);
        this.w = hw2.t(fc3Var, new vd1(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return T(obj);
    }

    @Override // com.aibrowser.runtime.r25
    public final yy2 D() {
        return this.r;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        return T(obj, obj2, obj3, obj4);
    }

    @Override // com.aibrowser.runtime.r25
    public final Object H() {
        return this.t;
    }

    @Override // com.aibrowser.runtime.r82
    public final Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return T(obj, obj2, obj3, obj4, obj5);
    }

    @Override // com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new wd1(yy2Var, W(), fy2Var);
    }

    @Override // com.aibrowser.runtime.s82
    public final Object O(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        return T(obj, obj2, obj3, obj4, obj5, serializable);
    }

    @Override // com.aibrowser.runtime.u82
    public final Object P(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, z92 z92Var, Integer num) {
        return T(iq3.k, obj, bool, obj2, obj3, obj4, z92Var, num);
    }

    @Override // com.aibrowser.runtime.ud1
    public final cf1 V() {
        s43 s43VarK = W().k();
        s43VarK.getClass();
        return new cf1(s43VarK, new vd1(this, (byte) 2), false);
    }

    public final yk0 X(Constructor constructor, e92 e92Var, boolean z) {
        if (!z) {
            qp0 qp0Var = e92Var instanceof qp0 ? (qp0) e92Var : null;
            if (qp0Var != null && !vf1.e(qp0Var.e())) {
                uq3 uq3VarD0 = qp0Var.D0();
                uq3VarD0.getClass();
                if (!wl2.b(uq3VarD0) && !rf1.o(qp0Var.D0())) {
                    List listK = qp0Var.K();
                    listK.getClass();
                    if (!listK.isEmpty()) {
                        Iterator it = listK.iterator();
                        while (it.hasNext()) {
                            s43 type = ((up6) it.next()).getType();
                            type.getClass();
                            if (ll8.a(type)) {
                                return t25.e(this) ? new kk0(constructor, t25.c(this), (byte) 0) : new lk0(constructor, (byte) 0);
                            }
                        }
                    }
                }
            }
        }
        return t25.e(this) ? new kk0(constructor, t25.c(this), (byte) 1) : new lk0(constructor, (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    public final pk0 Y(Method method, boolean z) {
        Object objC;
        if (!t25.e(this)) {
            return new xk0((byte) 2, 6, method, false);
        }
        e73 e73VarQ = W().Q();
        if (e73VarQ != null) {
            s43 type = e73VarQ.getType();
            int i = wl2.a;
            pq0 pq0VarA = type.o0().A();
            if (pq0VarA != null ? wl2.a(pq0VarA) : false) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                Class cls = (Class) ix.K0(parameterTypes);
                if (cls == null || !cls.isInterface()) {
                    objC = t25.c(this);
                } else {
                    objC = this.t;
                }
            } else {
                objC = t25.c(this);
            }
        } else {
            objC = t25.c(this);
        }
        return new wk0(method, z, objC);
    }

    @Override // com.aibrowser.runtime.ud1
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final e92 W() {
        yz2 yz2Var = x[0];
        Object objA = this.u.a();
        objA.getClass();
        return (e92) objA;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        return T(new Object[0]);
    }

    public final boolean equals(Object obj) {
        u25 u25VarB = uo6.b(obj);
        return u25VarB != null && qp2.o(this.r, u25VarB.D()) && getName().equals(u25VarB.getName()) && qp2.o(this.s, u25VarB.m()) && qp2.o(this.t, u25VarB.H());
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        return T(obj, obj2, obj3);
    }

    @Override // com.aibrowser.runtime.y82
    public final int getArity() {
        jk0 jk0VarS = s();
        jk0VarS.getClass();
        return jk0VarS.a().size();
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        String strB = ((g91) W()).getName().b();
        strB.getClass();
        return strB;
    }

    public final int hashCode() {
        return this.s.hashCode() + ((getName().hashCode() + (this.r.hashCode() * 31)) * 31);
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.zy2
    public final boolean i() {
        return W().i();
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return T(obj, obj2);
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean j() {
        return this.k.i || W().j();
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean l() {
        return this.k.f || W().l();
    }

    @Override // com.aibrowser.runtime.u25
    public final String m() {
        return this.s;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean p() {
        return this.k.g || W().p();
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return (jk0) this.v.getValue();
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean t() {
        return this.k.h || W().t();
    }

    public final String toString() {
        return sr8.s(this);
    }

    @Override // com.aibrowser.runtime.j33
    public final GenericDeclaration w() {
        return uo8.b(this.r, this.s);
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 y() {
        return (jk0) this.w.getValue();
    }

    public /* synthetic */ wd1(yy2 yy2Var, e92 e92Var) {
        this(yy2Var, e92Var, fy2.j);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public wd1(yy2 yy2Var, e92 e92Var, fy2 fy2Var) {
        yy2Var.getClass();
        e92Var.getClass();
        fy2Var.getClass();
        String strB = ((g91) e92Var).getName().b();
        strB.getClass();
        this(yy2Var, strB, ua5.c(e92Var).a(), e92Var, dk0.k, fy2Var);
    }
}
