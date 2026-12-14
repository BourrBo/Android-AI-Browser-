package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hg1 extends s implements f91 {
    public final f91 A;
    public final zh3 B;
    public final ai3 C;
    public final zh3 D;
    public final gx4 E;
    public final wn F;
    public final jv4 o;
    public final y30 p;
    public final qw5 q;
    public final aq0 r;
    public final fq3 s;
    public final uf1 t;
    public final cq0 u;
    public final xf1 v;
    public final vm3 w;
    public final gg1 x;
    public final rd5 y;
    public final o z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public hg1(xf1 xf1Var, jv4 jv4Var, ev3 ev3Var, y30 y30Var, qw5 qw5Var) {
        cq0 cq0Var;
        vm3 nz5Var;
        super(xf1Var.a.a, or8.a(ev3Var, jv4Var.o).f());
        xf1Var.getClass();
        jv4Var.getClass();
        ev3Var.getClass();
        qw5Var.getClass();
        this.o = jv4Var;
        this.p = y30Var;
        this.q = qw5Var;
        this.r = or8.a(ev3Var, jv4Var.o);
        this.s = pc2.j((bw4) d02.e.d(jv4Var.n));
        this.t = gm7.a((fx4) d02.d.d(jv4Var.n));
        iv4 iv4Var = (iv4) d02.f.d(jv4Var.n);
        int i = iv4Var == null ? -1 : jx4.b[iv4Var.ordinal()];
        cq0 cq0Var2 = cq0.m;
        cq0 cq0Var3 = cq0.k;
        switch (i) {
            case 1:
            default:
                cq0Var = cq0Var3;
                break;
            case 2:
                cq0Var3 = cq0.l;
                cq0Var = cq0Var3;
                break;
            case 3:
                cq0Var = cq0Var2;
                break;
            case 4:
                cq0Var3 = cq0.n;
                cq0Var = cq0Var3;
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                cq0Var3 = cq0.o;
                cq0Var = cq0Var3;
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                cq0Var3 = cq0.p;
                cq0Var = cq0Var3;
                break;
        }
        this.u = cq0Var;
        List list = jv4Var.q;
        list.getClass();
        xw4 xw4Var = jv4Var.K;
        xw4Var.getClass();
        ri1 ri1Var = new ri1(xw4Var);
        cr6 cr6Var = cr6.b;
        ex4 ex4Var = jv4Var.M;
        ex4Var.getClass();
        xf1 xf1VarA = xf1Var.a(this, list, ev3Var, ri1Var, cb8.b(ex4Var), y30Var);
        wf1 wf1Var = xf1VarA.a;
        ci3 ci3Var = wf1Var.a;
        this.v = xf1VarA;
        boolean zBooleanValue = d02.m.d(jv4Var.n).booleanValue();
        byte b = 0;
        if (cq0Var == cq0Var2) {
            nz5Var = new nz5(ci3Var, this, zBooleanValue || qp2.o(wf1Var.s.I(), Boolean.TRUE));
        } else {
            nz5Var = tm3.b;
        }
        this.w = nz5Var;
        this.x = new gg1(this);
        qd5 qd5Var = rd5.d;
        ((bz3) wf1Var.q).getClass();
        m8 m8Var = new m8(1, this, fg1.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lkotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;)V", 0, (byte) 15);
        qd5Var.getClass();
        ci3Var.getClass();
        this.y = new rd5(this, ci3Var, m8Var);
        this.z = cq0Var == cq0Var2 ? new o(this) : null;
        f91 f91Var = xf1Var.c;
        this.A = f91Var;
        this.B = new zh3(ci3Var, new bg1(this, b));
        this.C = new ai3(ci3Var, new bg1(this, (byte) 1));
        new zh3(ci3Var, new bg1(this, (byte) 2));
        ci3Var.a(new bg1(this, (byte) 3));
        this.D = new zh3(ci3Var, new bg1(this, (byte) 4));
        ev3 ev3Var2 = xf1VarA.b;
        ri1 ri1Var2 = xf1VarA.d;
        hg1 hg1Var = f91Var instanceof hg1 ? (hg1) f91Var : null;
        this.E = new gx4(jv4Var, ev3Var2, ri1Var2, qw5Var, hg1Var != null ? hg1Var.E : null);
        this.F = !d02.c.d(jv4Var.n).booleanValue() ? pm8.m : new zz3(ci3Var, new bg1(this, (byte) 5));
    }

    @Override // com.aibrowser.runtime.uq3
    public final Collection B() {
        return (Collection) this.C.a();
    }

    public final fg1 B0() {
        ((bz3) this.v.a.q).getClass();
        rd5 rd5Var = this.y;
        rd5Var.getClass();
        s sVar = rd5Var.a;
        int i = tf1.a;
        rf1.c(sVar).getClass();
        return (fg1) ((um3) c48.a(rd5Var.c, rd5.e[0]));
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean C() {
        return d02.j.d(this.o.n).booleanValue();
    }

    public final zr5 C0(cv3 cv3Var) {
        Iterator it = B0().e(cv3Var, ez3.q).iterator();
        boolean z = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next = it.next();
            su4 su4Var = (su4) next;
            if (su4Var.U() == null && su4Var.a0().isEmpty()) {
                if (!z) {
                    z = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        su4 su4Var2 = (su4) obj;
        return (zr5) (su4Var2 != null ? su4Var2.getType() : null);
    }

    @Override // com.aibrowser.runtime.uq3
    public final List R() {
        xf1 xf1Var = this.v;
        List listB = hm7.b(this.o, xf1Var.d);
        ArrayList arrayList = new ArrayList(js0.p0(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new e73(p0(), new x01(this, xf1Var.h.m((rw4) it.next()), (cv3) null), pm8.m));
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.h91
    public final qw5 d() {
        return this.q;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3, com.aibrowser.runtime.k91
    public final uf1 e() {
        return this.t;
    }

    @Override // com.aibrowser.runtime.uq3
    public final cq0 f0() {
        return this.u;
    }

    @Override // com.aibrowser.runtime.vm
    public final wn getAnnotations() {
        return this.F;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean j() {
        if (!d02.k.d(this.o.n).booleanValue()) {
            return false;
        }
        y30 y30Var = this.p;
        int i = y30Var.b;
        if (i >= 1) {
            if (i > 1) {
                return false;
            }
            int i2 = y30Var.c;
            if (i2 >= 4 && (i2 > 4 || y30Var.d > 1)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean j0() {
        return false;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean l() {
        return d02.i.d(this.o.n).booleanValue();
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.qq0
    public final List l0() {
        return this.v.h.c();
    }

    @Override // com.aibrowser.runtime.pq0
    public final zi6 m() {
        return this.x;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3
    public final fq3 n() {
        return this.s;
    }

    @Override // com.aibrowser.runtime.qq0
    public final boolean o() {
        return d02.g.d(this.o.n).booleanValue();
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 o0() {
        return this.w;
    }

    @Override // com.aibrowser.runtime.f91
    public final f91 q() {
        return this.A;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 s0(x43 x43Var) {
        rd5 rd5Var = this.y;
        s sVar = rd5Var.a;
        int i = tf1.a;
        rf1.c(sVar).getClass();
        return (um3) c48.a(rd5Var.c, rd5.e[0]);
    }

    @Override // com.aibrowser.runtime.uq3
    public final qp0 t0() {
        return (qp0) this.B.a();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("deserialized ");
        sb.append(C() ? "expect " : "");
        sb.append("class ");
        sb.append(getName());
        return sb.toString();
    }

    @Override // com.aibrowser.runtime.uq3
    public final lp6 u0() {
        return (lp6) this.D.a();
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean v0() {
        return d02.f.d(this.o.n) == iv4.COMPANION_OBJECT;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean w0() {
        return d02.h.d(this.o.n).booleanValue();
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean x0() {
        return d02.l.d(this.o.n).booleanValue();
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean y0() {
        return d02.k.d(this.o.n).booleanValue() && this.p.a(1, 4, 2);
    }
}
