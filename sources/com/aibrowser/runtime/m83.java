package com.aibrowser.runtime;

import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m83 extends up0 {
    public final q83 A;
    public final rd5 B;
    public final yl2 C;
    public final e93 D;
    public final k83 E;
    public final ai3 F;
    public final o q;
    public final a25 r;
    public final uq3 s;
    public final o t;
    public final o36 u;
    public final cq0 v;
    public final fq3 w;
    public final p4 x;
    public final boolean y;
    public final gg1 z;

    static {
        ix.f1(new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m83(o oVar, f91 f91Var, a25 a25Var, uq3 uq3Var) {
        super(((is2) oVar.l).a, f91Var, a25Var.e(), qe0.v(a25Var));
        oVar.getClass();
        f91Var.getClass();
        a25Var.getClass();
        this.q = oVar;
        this.r = a25Var;
        this.s = uq3Var;
        o oVarA = sd8.a(oVar, this, a25Var, 4);
        this.t = oVarA;
        ci3 ci3Var = ((is2) oVarA.l).a;
        this.u = new o36(new l83(this, (byte) 0));
        Class cls = a25Var.a;
        this.v = cls.isAnnotation() ? cq0.o : cls.isInterface() ? cq0.l : cls.isEnum() ? cq0.m : cq0.k;
        boolean zIsAnnotation = cls.isAnnotation();
        fq3 fq3Var = fq3.l;
        if (!zIsAnnotation && !cls.isEnum()) {
            Boolean boolB = wl8.b(cls);
            boolean zBooleanValue = boolB != null ? boolB.booleanValue() : false;
            Boolean boolB2 = wl8.b(cls);
            boolean z = (boolB2 != null ? boolB2.booleanValue() : false) || Modifier.isAbstract(cls.getModifiers()) || cls.isInterface();
            boolean zIsFinal = Modifier.isFinal(cls.getModifiers());
            fq3.k.getClass();
            if (zBooleanValue) {
                fq3Var = fq3.m;
            } else if (z) {
                fq3Var = fq3.o;
            } else if (!zIsFinal) {
                fq3Var = fq3.n;
            }
        }
        this.w = fq3Var;
        int modifiers = cls.getModifiers();
        this.x = Modifier.isPublic(modifiers) ? nt6.n : Modifier.isPrivate(modifiers) ? kt6.n : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? at2.n : zs2.n : ys2.n;
        Class<?> declaringClass = cls.getDeclaringClass();
        this.y = ((declaringClass != null ? new a25(declaringClass) : null) == null || Modifier.isStatic(cls.getModifiers())) ? false : true;
        this.z = new gg1(this);
        q83 q83Var = new q83(oVarA, this, a25Var, uq3Var != null, null);
        this.A = q83Var;
        qd5 qd5Var = rd5.d;
        m mVar = new m(this, (byte) 20);
        qd5Var.getClass();
        this.B = new rd5(this, ci3Var, mVar);
        this.C = new yl2(q83Var);
        this.D = new e93(oVarA, a25Var, this);
        this.E = kp8.a(oVarA, a25Var);
        this.F = new ai3(ci3Var, new l83(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.uq3
    public final Collection B() {
        return (List) this.A.q.a();
    }

    public final q83 B0() {
        return (q83) super.r0();
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean C() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3, com.aibrowser.runtime.k91
    public final uf1 e() {
        uf1 uf1Var = vf1.a;
        p4 p4Var = this.x;
        if (qp2.o(p4Var, uf1Var)) {
            Class<?> declaringClass = this.r.a.getDeclaringClass();
            if ((declaringClass != null ? new a25(declaringClass) : null) == null) {
                uf1 uf1Var2 = gr2.a;
                uf1Var2.getClass();
                return uf1Var2;
            }
        }
        return qa8.b(p4Var);
    }

    @Override // com.aibrowser.runtime.uq3
    public final cq0 f0() {
        return this.v;
    }

    @Override // com.aibrowser.runtime.vm
    public final wn getAnnotations() {
        return this.E;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean j() {
        return false;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean j0() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.qq0
    public final List l0() {
        return (List) this.F.a();
    }

    @Override // com.aibrowser.runtime.pq0
    public final zi6 m() {
        return this.z;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3
    public final fq3 n() {
        return this.w;
    }

    @Override // com.aibrowser.runtime.qq0
    public final boolean o() {
        return this.y;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 o0() {
        return this.D;
    }

    @Override // com.aibrowser.runtime.s, com.aibrowser.runtime.uq3
    public final um3 q0() {
        return this.C;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 r0() {
        return (q83) super.r0();
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 s0(x43 x43Var) {
        rd5 rd5Var = this.B;
        s sVar = rd5Var.a;
        int i = tf1.a;
        rf1.c(sVar).getClass();
        return (q83) ((um3) c48.a(rd5Var.c, rd5.e[0]));
    }

    @Override // com.aibrowser.runtime.uq3
    public final qp0 t0() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Lazy Java class ");
        int i = tf1.a;
        d62 d62VarF = rf1.f(this);
        d62VarF.getClass();
        sb.append(d62VarF);
        return sb.toString();
    }

    @Override // com.aibrowser.runtime.uq3
    public final lp6 u0() {
        return null;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean v0() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean w0() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean x0() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean y0() {
        return false;
    }
}
