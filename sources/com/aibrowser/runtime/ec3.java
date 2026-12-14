package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ec3 extends uq3 {
    public final uq3 k;
    public final gk6 l;
    public gk6 m;
    public ArrayList n;
    public ArrayList o;
    public iq0 p;

    public ec3(uq3 uq3Var, gk6 gk6Var) {
        this.k = uq3Var;
        this.l = gk6Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    public static /* synthetic */ void z0(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10 || i == 13 || i == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10 || i == 13 || i == 23) ? 3 : 2];
        if (i == 2) {
            objArr[0] = "typeArguments";
        } else if (i == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i == 8) {
            objArr[0] = "typeArguments";
        } else if (i == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i) {
            case 2:
            case 3:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.b /* 10 */:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case lo8.a /* 9 */:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case lo8.c /* 12 */:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case xb8.e /* 15 */:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10) {
            objArr[2] = "getMemberScope";
        } else if (i == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 5 && i != 6 && i != 8 && i != 10 && i != 13 && i != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    public final gk6 A0() {
        if (this.m == null) {
            gk6 gk6Var = this.l;
            if (gk6Var.a.e()) {
                this.m = gk6Var;
            } else {
                List listG = this.k.m().g();
                ArrayList arrayList = new ArrayList(listG.size());
                this.n = arrayList;
                this.m = qf8.b(listG, gk6Var.a, this, arrayList);
                ArrayList arrayList2 = this.n;
                arrayList2.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (!((tj6) obj).X()) {
                        arrayList3.add(obj);
                    }
                }
                this.o = arrayList3;
            }
        }
        return this.m;
    }

    @Override // com.aibrowser.runtime.uq3
    public final Collection B() {
        Collection<qp0> collectionB = this.k.B();
        ArrayList arrayList = new ArrayList(collectionB.size());
        for (qp0 qp0Var : collectionB) {
            qp0Var.getClass();
            f92 f92VarY0 = qp0Var.y0(gk6.b);
            f92VarY0.o = qp0Var.s0();
            f92VarY0.p(qp0Var.n());
            f92VarY0.f(qp0Var.e());
            f92VarY0.m(qp0Var.h());
            f92VarY0.w = false;
            arrayList.add(((qp0) f92VarY0.H.v0(f92VarY0)).g(A0()));
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean C() {
        return this.k.C();
    }

    @Override // com.aibrowser.runtime.uq3
    public final List R() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        z0(17);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.pq0
    public final zr5 Z() {
        ui6 ui6VarB0;
        List listD = lk6.d(m().g());
        wn annotations = getAnnotations();
        if (annotations.isEmpty()) {
            ui6.l.getClass();
            ui6VarB0 = ui6.m;
        } else {
            d14 d14Var = ui6.l;
            List listV = qp2.V(new zn(annotations));
            d14Var.getClass();
            ui6VarB0 = d14.B0(listV);
        }
        return yo8.d(r0(), ui6VarB0, m(), listD, false);
    }

    @Override // com.aibrowser.runtime.h91
    public final qw5 d() {
        return qw5.h;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3, com.aibrowser.runtime.k91
    public final uf1 e() {
        uf1 uf1VarE = this.k.e();
        if (uf1VarE != null) {
            return uf1VarE;
        }
        z0(27);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3
    public final cq0 f0() {
        cq0 cq0VarF0 = this.k.f0();
        if (cq0VarF0 != null) {
            return cq0VarF0;
        }
        z0(25);
        throw null;
    }

    @Override // com.aibrowser.runtime.q16
    public final h91 g(gk6 gk6Var) {
        if (gk6Var != null) {
            ek6 ek6Var = gk6Var.a;
            return ek6Var.e() ? this : new ec3(this, gk6.e(ek6Var, A0().a));
        }
        z0(23);
        throw null;
    }

    @Override // com.aibrowser.runtime.vm
    public final wn getAnnotations() {
        wn annotations = this.k.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        z0(19);
        throw null;
    }

    @Override // com.aibrowser.runtime.f91
    public final cv3 getName() {
        cv3 name = this.k.getName();
        if (name != null) {
            return name;
        }
        z0(20);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean j() {
        return this.k.j();
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean j0() {
        return this.k.j0();
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 k0(ek6 ek6Var) {
        tf1.h(rf1.c(this));
        return m0(ek6Var, x43.a);
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean l() {
        return this.k.l();
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.qq0
    public final List l0() {
        A0();
        ArrayList arrayList = this.o;
        if (arrayList != null) {
            return arrayList;
        }
        z0(30);
        throw null;
    }

    @Override // com.aibrowser.runtime.pq0
    public final zi6 m() {
        zi6 zi6VarM = this.k.m();
        if (this.l.a.e()) {
            if (zi6VarM != null) {
                return zi6VarM;
            }
            z0(0);
            throw null;
        }
        iq0 iq0Var = this.p;
        if (iq0Var != null) {
            return iq0Var;
        }
        gk6 gk6VarA0 = A0();
        Collection collectionD = zi6VarM.d();
        ArrayList arrayList = new ArrayList(collectionD.size());
        Iterator it = collectionD.iterator();
        while (it.hasNext()) {
            arrayList.add(gk6VarA0.h((s43) it.next(), yp6.m));
        }
        iq0 iq0Var2 = new iq0(this, this.n, arrayList, ci3.e);
        this.p = iq0Var2;
        return iq0Var2;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 m0(ek6 ek6Var, x43 x43Var) {
        um3 um3VarM0 = this.k.m0(ek6Var, x43Var);
        if (!this.l.a.e()) {
            return new r16(um3VarM0, A0());
        }
        if (um3VarM0 != null) {
            return um3VarM0;
        }
        z0(7);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3
    public final fq3 n() {
        fq3 fq3VarN = this.k.n();
        if (fq3VarN != null) {
            return fq3VarN;
        }
        z0(26);
        throw null;
    }

    @Override // com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: n0 */
    public final uq3 s0() {
        uq3 uq3VarS0 = this.k.s0();
        if (uq3VarS0 != null) {
            return uq3VarS0;
        }
        z0(21);
        throw null;
    }

    @Override // com.aibrowser.runtime.qq0
    public final boolean o() {
        return this.k.o();
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 o0() {
        um3 um3VarO0 = this.k.o0();
        if (um3VarO0 != null) {
            return um3VarO0;
        }
        z0(15);
        throw null;
    }

    @Override // com.aibrowser.runtime.f91
    public final f91 q() {
        f91 f91VarQ = this.k.q();
        if (f91VarQ != null) {
            return f91VarQ;
        }
        z0(22);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 q0() {
        um3 um3VarQ0 = this.k.q0();
        if (um3VarQ0 != null) {
            return um3VarQ0;
        }
        z0(28);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 r0() {
        tf1.h(rf1.c(this.k));
        return s0(x43.a);
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 s0(x43 x43Var) {
        um3 um3VarS0 = this.k.s0(x43Var);
        if (!this.l.a.e()) {
            return new r16(um3VarS0, A0());
        }
        if (um3VarS0 != null) {
            return um3VarS0;
        }
        z0(14);
        throw null;
    }

    @Override // com.aibrowser.runtime.uq3
    public final qp0 t0() {
        return this.k.t0();
    }

    @Override // com.aibrowser.runtime.uq3
    public final lp6 u0() {
        lp6 lp6VarU0 = this.k.u0();
        if (lp6VarU0 == null) {
            return null;
        }
        boolean z = lp6VarU0 instanceof vl2;
        yp6 yp6Var = yp6.m;
        gk6 gk6Var = this.l;
        if (z) {
            vl2 vl2Var = (vl2) lp6VarU0;
            cv3 cv3Var = vl2Var.a;
            zr5 zr5Var = (zr5) vl2Var.b;
            if (zr5Var != null && !gk6Var.a.e()) {
                zr5Var = (zr5) A0().h(zr5Var, yp6Var);
            }
            return new vl2(cv3Var, zr5Var);
        }
        if (!(lp6VarU0 instanceof cs3)) {
            bv1.p();
            return null;
        }
        ArrayList<gh4> arrayList = ((cs3) lp6VarU0).a;
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        for (gh4 gh4Var : arrayList) {
            cv3 cv3Var2 = (cv3) gh4Var.k;
            zr5 zr5Var2 = (zr5) ((d75) gh4Var.l);
            if (zr5Var2 != null && !gk6Var.a.e()) {
                zr5Var2 = (zr5) A0().h(zr5Var2, yp6Var);
            }
            arrayList2.add(new gh4(cv3Var2, zr5Var2));
        }
        return new cs3(arrayList2);
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean v0() {
        return this.k.v0();
    }

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.L(this, obj);
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean w0() {
        return this.k.w0();
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean x0() {
        return this.k.x0();
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean y0() {
        return this.k.y0();
    }
}
