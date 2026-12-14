package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mf1 implements of1 {
    public static final mf1 c;
    public static final mf1 d;
    public static final mf1 e;
    public final pf1 a;
    public final o36 b = new o36(new d2(this, (byte) 15));

    static {
        pf1 pf1Var = new pf1();
        sq1 sq1Var = sq1.k;
        pf1Var.b(sq1Var);
        pf1Var.a = true;
        new mf1(pf1Var);
        pf1 pf1Var2 = new pf1();
        pf1Var2.c(false);
        pf1Var2.a = true;
        new mf1(pf1Var2);
        pf1 pf1Var3 = new pf1();
        pf1Var3.c(false);
        pf1Var3.b(sq1Var);
        pf1Var3.a = true;
        new mf1(pf1Var3);
        pf1 pf1Var4 = new pf1();
        pf1Var4.c(false);
        pf1Var4.b(sq1Var);
        pf1Var4.e(true);
        pf1Var4.a = true;
        new mf1(pf1Var4);
        pf1 pf1Var5 = new pf1();
        pf1Var5.b(sq1Var);
        rq0 rq0Var = rq0.c;
        pf1Var5.g(rq0Var);
        zh4 zh4Var = zh4.l;
        pf1Var5.j(zh4Var);
        pf1Var5.a = true;
        new mf1(pf1Var5);
        pf1 pf1Var6 = new pf1();
        pf1Var6.c(false);
        pf1Var6.b(sq1Var);
        pf1Var6.g(rq0Var);
        pf1Var6.k(true);
        pf1Var6.j(zh4.m);
        pf1Var6.i(true);
        pf1Var6.h(true);
        pf1Var6.e(true);
        pf1Var6.a(true);
        pf1Var6.a = true;
        new mf1(pf1Var6);
        pf1 pf1Var7 = new pf1();
        pf1Var7.b(nf1.l);
        pf1Var7.a = true;
        c = new mf1(pf1Var7);
        pf1 pf1Var8 = new pf1();
        pf1Var8.b(nf1.m);
        pf1Var8.a = true;
        new mf1(pf1Var8);
        pf1 pf1Var9 = new pf1();
        pf1Var9.g(rq0Var);
        pf1Var9.j(zh4Var);
        pf1Var9.a = true;
        d = new mf1(pf1Var9);
        pf1 pf1Var10 = new pf1();
        pf1Var10.f(true);
        pf1Var10.g(rq0.b);
        pf1Var10.b(nf1.m);
        pf1Var10.a = true;
        e = new mf1(pf1Var10);
        pf1 pf1Var11 = new pf1();
        pf1Var11.d(j45.l);
        pf1Var11.b(nf1.m);
        pf1Var11.a = true;
        new mf1(pf1Var11);
    }

    public mf1(pf1 pf1Var) {
        this.a = pf1Var;
    }

    public static void O(StringBuilder sb) {
        int length = sb.length();
        if (length == 0 || sb.charAt(length - 1) != ' ') {
            sb.append(' ');
        }
    }

    public static boolean a0(s43 s43Var) {
        if (!xj8.h(s43Var)) {
            return false;
        }
        List listM0 = s43Var.m0();
        if (listM0 != null && listM0.isEmpty()) {
            return true;
        }
        Iterator it = listM0.iterator();
        while (it.hasNext()) {
            if (((zj6) it.next()).c()) {
                return false;
            }
        }
        return true;
    }

    public static fq3 m(km3 km3Var) {
        boolean z = km3Var instanceof uq3;
        fq3 fq3Var = fq3.o;
        cq0 cq0Var = cq0.l;
        fq3 fq3Var2 = fq3.l;
        if (z) {
            return ((uq3) km3Var).f0() == cq0Var ? fq3Var : fq3Var2;
        }
        f91 f91VarQ = km3Var.q();
        uq3 uq3Var = f91VarQ instanceof uq3 ? (uq3) f91VarQ : null;
        if (uq3Var == null || !(km3Var instanceof ck0)) {
            return fq3Var2;
        }
        ck0 ck0Var = (ck0) km3Var;
        Collection collectionR = ck0Var.r();
        collectionR.getClass();
        boolean zIsEmpty = collectionR.isEmpty();
        fq3 fq3Var3 = fq3.n;
        if (!zIsEmpty && uq3Var.n() != fq3Var2) {
            return fq3Var3;
        }
        if (uq3Var.f0() != cq0Var || qp2.o(ck0Var.e(), vf1.a)) {
            return fq3Var2;
        }
        return ck0Var.n() == fq3Var ? fq3Var : fq3Var3;
    }

    public final void A(ck0 ck0Var, StringBuilder sb) {
        String str;
        pf1 pf1Var = this.a;
        if (pf1Var.u().contains(nf1.MEMBER_KIND) && pf1Var.D() && ck0Var.h() != 1) {
            sb.append("/*");
            int iH = ck0Var.h();
            if (iH == 1) {
                str = "DECLARATION";
            } else if (iH == 2) {
                str = "FAKE_OVERRIDE";
            } else if (iH == 3) {
                str = "DELEGATION";
            } else {
                if (iH != 4) {
                    throw null;
                }
                str = "SYNTHESIZED";
            }
            sb.append(tb8.d(str));
            sb.append("*/ ");
        }
    }

    public final void B(km3 km3Var, StringBuilder sb) {
        E(sb, km3Var.l(), "external");
        pf1 pf1Var = this.a;
        boolean z = false;
        E(sb, pf1Var.u().contains(nf1.EXPECT) && km3Var.C(), "expect");
        if (pf1Var.u().contains(nf1.ACTUAL) && km3Var.j0()) {
            z = true;
        }
        E(sb, z, "actual");
    }

    public final void C(fq3 fq3Var, StringBuilder sb, fq3 fq3Var2) {
        pf1 pf1Var = this.a;
        ba1 ba1Var = pf1Var.p;
        yz2 yz2Var = pf1.Z[14];
        ba1Var.getClass();
        yz2Var.getClass();
        if (((Boolean) ba1Var.l).booleanValue() || fq3Var != fq3Var2) {
            E(sb, pf1Var.u().contains(nf1.MODALITY), tb8.d(fq3Var.name()));
        }
    }

    public final void D(ck0 ck0Var, StringBuilder sb) {
        if (rf1.q(ck0Var) && ck0Var.n() == fq3.l) {
            return;
        }
        if (this.a.v() == w74.k && ck0Var.n() == fq3.n && !ck0Var.r().isEmpty()) {
            return;
        }
        fq3 fq3VarN = ck0Var.n();
        fq3VarN.getClass();
        C(fq3VarN, sb, m(ck0Var));
    }

    public final void E(StringBuilder sb, boolean z, String str) {
        if (z) {
            sb.append(z(str));
            sb.append(" ");
        }
    }

    public final String F(cv3 cv3Var, boolean z) {
        String strL = l(nr8.b(cv3Var));
        pf1 pf1Var = this.a;
        return (pf1Var.n() && pf1Var.B() == j45.l && z) ? ps4.l("<b>", strL, "</b>") : strL;
    }

    public final void G(f91 f91Var, StringBuilder sb, boolean z) {
        cv3 name = f91Var.getName();
        name.getClass();
        sb.append(F(name, z));
    }

    public final void H(StringBuilder sb, s43 s43Var) throws IOException {
        pn6 pn6VarR0 = s43Var.r0();
        g gVar = pn6VarR0 instanceof g ? (g) pn6VarR0 : null;
        if (gVar == null) {
            I(sb, s43Var);
            return;
        }
        zr5 zr5Var = gVar.m;
        zr5 zr5Var2 = gVar.l;
        pf1 pf1Var = this.a;
        ba1 ba1Var = pf1Var.R;
        yz2[] yz2VarArr = pf1.Z;
        yz2 yz2Var = yz2VarArr[42];
        ba1Var.getClass();
        yz2Var.getClass();
        boolean zBooleanValue = ((Boolean) ba1Var.l).booleanValue();
        h45 h45Var = j45.l;
        if (zBooleanValue) {
            I(sb, zr5Var2);
            ba1 ba1Var2 = pf1Var.S;
            yz2 yz2Var2 = yz2VarArr[43];
            ba1Var2.getClass();
            yz2Var2.getClass();
            if (((Boolean) ba1Var2.l).booleanValue()) {
                if (pf1Var.B() == h45Var) {
                    sb.append("<font color=\"808080\"><i>");
                }
                sb.append(" /* ");
                sb.append("from: ");
                I(sb, zr5Var);
                sb.append(" */");
                if (pf1Var.B() == h45Var) {
                    sb.append("</i></font>");
                    return;
                }
                return;
            }
            return;
        }
        I(sb, zr5Var);
        ba1 ba1Var3 = pf1Var.Q;
        yz2 yz2Var3 = yz2VarArr[41];
        ba1Var3.getClass();
        yz2Var3.getClass();
        if (((Boolean) ba1Var3.l).booleanValue()) {
            if (pf1Var.B() == h45Var) {
                sb.append("<font color=\"808080\"><i>");
            }
            sb.append(" /* ");
            sb.append("= ");
            I(sb, zr5Var2);
            sb.append(" */");
            if (pf1Var.B() == h45Var) {
                sb.append("</i></font>");
            }
        }
    }

    public final void I(StringBuilder sb, s43 s43Var) throws IOException {
        cv3 cv3VarC;
        String strL;
        pf1 pf1Var = this.a;
        if ((s43Var instanceof ic3) && pf1Var.p()) {
            ai3 ai3Var = ((ic3) s43Var).n;
            if (ai3Var.m == bi3.k || ai3Var.m == bi3.l) {
                sb.append("<Not computed yet>");
                return;
            }
        }
        pn6 pn6VarR0 = s43Var.r0();
        if (pn6VarR0 instanceof k02) {
            sb.append(((k02) pn6VarR0).w0(this, this));
            return;
        }
        if (!(pn6VarR0 instanceof zr5)) {
            bv1.p();
            return;
        }
        zr5 zr5Var = (zr5) pn6VarR0;
        if (zr5Var.equals(lk6.b) || zr5Var.o0() == lk6.a.l) {
            sb.append("???");
            return;
        }
        zi6 zi6VarO0 = zr5Var.o0();
        if ((zi6VarO0 instanceof uu1) && ((uu1) zi6VarO0).k == vu1.t) {
            ba1 ba1Var = pf1Var.t;
            yz2 yz2Var = pf1.Z[18];
            ba1Var.getClass();
            yz2Var.getClass();
            if (!((Boolean) ba1Var.l).booleanValue()) {
                sb.append("???");
                return;
            }
            zi6 zi6VarO1 = zr5Var.o0();
            zi6VarO1.getClass();
            sb.append(v(((uu1) zi6VarO1).l[0]));
            return;
        }
        if (zo8.a(zr5Var)) {
            u(sb, zr5Var);
            return;
        }
        if (!a0(zr5Var)) {
            u(sb, zr5Var);
            return;
        }
        int length = sb.length();
        ((mf1) this.b.getValue()).p(sb, zr5Var, null);
        boolean z = sb.length() != length;
        s43 s43VarF = xj8.f(zr5Var);
        List listD = xj8.d(zr5Var);
        boolean zI = xj8.i(zr5Var);
        boolean zP0 = zr5Var.p0();
        boolean z2 = zP0 || (z && s43VarF != null);
        if (z2) {
            if (zI) {
                sb.insert(length, '(');
            } else {
                if (z) {
                    rl3.P(j06.p0(sb));
                    if (sb.charAt(sb.length() - 2) != ')') {
                        sb.insert(sb.length() - 1, "()");
                    }
                }
                sb.append("(");
            }
        }
        E(sb, zI, "suspend");
        if (!listD.isEmpty()) {
            sb.append("context(");
            Iterator it = listD.subList(0, listD.size() - 1).iterator();
            while (it.hasNext()) {
                H(sb, (s43) it.next());
                sb.append(", ");
            }
            H(sb, (s43) is0.N0(listD));
            sb.append(") ");
        }
        if (s43VarF != null) {
            boolean z3 = (a0(s43VarF) && !s43VarF.p0()) || xj8.i(s43VarF) || !s43VarF.getAnnotations().isEmpty() || (s43VarF instanceof dc1);
            if (z3) {
                sb.append("(");
            }
            H(sb, s43VarF);
            if (z3) {
                sb.append(")");
            }
            sb.append(".");
        }
        sb.append("(");
        if (!xj8.h(zr5Var) || zr5Var.getAnnotations().H(dy5.p) == null || zr5Var.m0().size() > 1) {
            int i = 0;
            for (zj6 zj6Var : xj8.g(zr5Var)) {
                int i2 = i + 1;
                if (i > 0) {
                    sb.append(", ");
                }
                ba1 ba1Var2 = pf1Var.U;
                yz2 yz2Var2 = pf1.Z[45];
                ba1Var2.getClass();
                yz2Var2.getClass();
                if (((Boolean) ba1Var2.l).booleanValue()) {
                    s43 s43VarB = zj6Var.b();
                    s43VarB.getClass();
                    cv3VarC = xj8.c(s43VarB);
                } else {
                    cv3VarC = null;
                }
                if (cv3VarC != null) {
                    sb.append(F(cv3VarC, false));
                    sb.append(": ");
                }
                zj6Var.getClass();
                StringBuilder sb2 = new StringBuilder();
                is0.K0(qp2.V(zj6Var), sb2, ", ", null, null, new kf1(this, (byte) 0), 60);
                sb.append(sb2.toString());
                i = i2;
            }
        } else {
            sb.append("???");
        }
        sb.append(") ");
        int iOrdinal = pf1Var.B().ordinal();
        if (iOrdinal == 0) {
            strL = l("->");
        } else {
            if (iOrdinal != 1) {
                bv1.p();
                return;
            }
            strL = "&rarr;";
        }
        sb.append(strL);
        sb.append(" ");
        xj8.h(zr5Var);
        s43 s43VarB2 = ((zj6) is0.N0(zr5Var.m0())).b();
        s43VarB2.getClass();
        H(sb, s43VarB2);
        if (z2) {
            sb.append(")");
        }
        if (zP0) {
            sb.append("?");
        }
    }

    public final void J(ck0 ck0Var, StringBuilder sb) {
        pf1 pf1Var = this.a;
        if (!pf1Var.u().contains(nf1.OVERRIDE) || ck0Var.r().isEmpty() || pf1Var.v() == w74.l) {
            return;
        }
        E(sb, true, "override");
        if (pf1Var.D()) {
            sb.append("/*");
            sb.append(ck0Var.r().size());
            sb.append("*/ ");
        }
    }

    public final void K(StringBuilder sb, oz5 oz5Var) {
        oz5 oz5Var2 = (oz5) oz5Var.n;
        qq0 qq0Var = (qq0) oz5Var.l;
        if (oz5Var2 != null) {
            K(sb, oz5Var2);
            sb.append('.');
            cv3 name = qq0Var.getName();
            name.getClass();
            sb.append(F(name, false));
        } else {
            zi6 zi6VarM = qq0Var.m();
            zi6VarM.getClass();
            sb.append(R(zi6VarM));
        }
        sb.append(Q((List) oz5Var.m));
    }

    public final void L(su4 su4Var, StringBuilder sb) {
        pf1 pf1Var = this.a;
        if (!pf1Var.A()) {
            if (!pf1Var.z()) {
                List listA0 = su4Var.a0();
                listA0.getClass();
                t(sb, listA0);
                if (pf1Var.u().contains(nf1.ANNOTATIONS)) {
                    p(sb, su4Var, null);
                    by1 by1VarY = su4Var.Y();
                    if (by1VarY != null) {
                        p(sb, by1VarY, rn.FIELD);
                    }
                    by1 by1VarV = su4Var.V();
                    if (by1VarV != null) {
                        p(sb, by1VarV, rn.PROPERTY_DELEGATE_FIELD);
                    }
                    if (pf1Var.w() == ru4.l) {
                        vu4 vu4VarB = su4Var.b();
                        if (vu4VarB != null) {
                            p(sb, vu4VarB, rn.PROPERTY_GETTER);
                        }
                        zu4 zu4VarC = su4Var.c();
                        if (zu4VarC != null) {
                            p(sb, zu4VarC, rn.PROPERTY_SETTER);
                            List listK = zu4VarC.K();
                            listK.getClass();
                            up6 up6Var = (up6) is0.Z0(listK);
                            up6Var.getClass();
                            p(sb, up6Var, rn.SETTER_PARAMETER);
                        }
                    }
                }
                uf1 uf1VarE = su4Var.e();
                uf1VarE.getClass();
                Y(uf1VarE, sb);
                E(sb, pf1Var.u().contains(nf1.CONST) && su4Var.x(), "const");
                B(su4Var, sb);
                D(su4Var, sb);
                J(su4Var, sb);
                E(sb, pf1Var.u().contains(nf1.LATEINIT) && su4Var.b0(), "lateinit");
                A(su4Var, sb);
            }
            V(su4Var, sb, false);
            List typeParameters = su4Var.getTypeParameters();
            typeParameters.getClass();
            U(sb, typeParameters, true);
            M(su4Var, sb);
        }
        G(su4Var, sb, true);
        sb.append(": ");
        s43 type = su4Var.getType();
        type.getClass();
        sb.append(P(type));
        N(su4Var, sb);
        y(su4Var, sb);
        List typeParameters2 = su4Var.getTypeParameters();
        typeParameters2.getClass();
        Z(sb, typeParameters2);
    }

    public final void M(ak0 ak0Var, StringBuilder sb) {
        e73 e73VarU = ak0Var.U();
        if (e73VarU != null) {
            p(sb, e73VarU, rn.RECEIVER);
            s43 type = e73VarU.getType();
            type.getClass();
            sb.append(x(type, false));
            sb.append(".");
        }
    }

    public final void N(ak0 ak0Var, StringBuilder sb) {
        e73 e73VarU;
        ba1 ba1Var = this.a.F;
        yz2 yz2Var = pf1.Z[30];
        ba1Var.getClass();
        yz2Var.getClass();
        if (((Boolean) ba1Var.l).booleanValue() && (e73VarU = ak0Var.U()) != null) {
            sb.append(" on ");
            s43 type = e73VarU.getType();
            type.getClass();
            sb.append(P(type));
        }
    }

    public final String P(s43 s43Var) {
        s43Var.getClass();
        StringBuilder sb = new StringBuilder();
        ba1 ba1Var = this.a.y;
        yz2 yz2Var = pf1.Z[23];
        ba1Var.getClass();
        yz2Var.getClass();
        H(sb, (s43) ((k82) ba1Var.l).A(s43Var));
        return sb.toString();
    }

    public final String Q(List list) throws IOException {
        list.getClass();
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(l("<"));
        is0.K0(list, sb, ", ", null, null, new kf1(this, (byte) 0), 60);
        sb.append(l(">"));
        return sb.toString();
    }

    public final String R(zi6 zi6Var) {
        zi6Var.getClass();
        pq0 pq0VarA = zi6Var.A();
        if ((pq0VarA instanceof tj6) || (pq0VarA instanceof uq3) || (pq0VarA instanceof vg1)) {
            pq0VarA.getClass();
            return xu1.f(pq0VarA) ? pq0VarA.m().toString() : this.a.o().b(pq0VarA, this);
        }
        if (pq0VarA == null) {
            return zi6Var instanceof gp2 ? ((gp2) zi6Var).b(th.O) : zi6Var.toString();
        }
        zu3.s("Unexpected classifier: ", pq0VarA.getClass());
        return null;
    }

    public final void S(tj6 tj6Var, StringBuilder sb, boolean z) {
        if (z) {
            sb.append(l("<"));
        }
        if (this.a.D()) {
            sb.append("/*");
            sb.append(tj6Var.getIndex());
            sb.append("*/ ");
        }
        E(sb, tj6Var.z(), "reified");
        String str = tj6Var.D().k;
        boolean z2 = true;
        E(sb, str.length() > 0, str);
        p(sb, tj6Var, null);
        G(tj6Var, sb, z);
        int size = tj6Var.getUpperBounds().size();
        if ((size > 1 && !z) || size == 1) {
            s43 s43Var = (s43) tj6Var.getUpperBounds().iterator().next();
            if (s43Var == null) {
                y23.a(141);
                throw null;
            }
            if (!y23.y(s43Var) || !s43Var.p0()) {
                sb.append(" : ");
                sb.append(P(s43Var));
            }
        } else if (z) {
            for (s43 s43Var2 : tj6Var.getUpperBounds()) {
                if (s43Var2 == null) {
                    y23.a(141);
                    throw null;
                }
                if (!y23.y(s43Var2) || !s43Var2.p0()) {
                    if (z2) {
                        sb.append(" : ");
                    } else {
                        sb.append(" & ");
                    }
                    sb.append(P(s43Var2));
                    z2 = false;
                }
            }
        }
        if (z) {
            sb.append(l(">"));
        }
    }

    public final void T(StringBuilder sb, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            S((tj6) it.next(), sb, false);
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
    }

    public final void U(StringBuilder sb, List list, boolean z) {
        if (this.a.E() || list.isEmpty()) {
            return;
        }
        sb.append(l("<"));
        T(sb, list);
        sb.append(l(">"));
        if (z) {
            sb.append(" ");
        }
    }

    public final void V(wp6 wp6Var, StringBuilder sb, boolean z) {
        if (z || !(wp6Var instanceof up6)) {
            sb.append(z(wp6Var.T() ? "var" : "val"));
            sb.append(" ");
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0066  */
    public final void W(up6 up6Var, boolean z, StringBuilder sb, boolean z2) {
        boolean z3;
        if (z2) {
            sb.append(z("value-parameter"));
            sb.append(" ");
        }
        pf1 pf1Var = this.a;
        if (pf1Var.D()) {
            sb.append("/*");
            sb.append(up6Var.p);
            sb.append("*/ ");
        }
        p(sb, up6Var, null);
        E(sb, up6Var.r, "crossinline");
        E(sb, up6Var.s, "noinline");
        ba1 ba1Var = pf1Var.r;
        yz2[] yz2VarArr = pf1.Z;
        yz2 yz2Var = yz2VarArr[16];
        ba1Var.getClass();
        yz2Var.getClass();
        if (((Boolean) ba1Var.l).booleanValue()) {
            ak0 ak0VarQ = up6Var.q();
            qp0 qp0Var = ak0VarQ instanceof qp0 ? (qp0) ak0VarQ : null;
            if (qp0Var == null || !qp0Var.N) {
                z3 = false;
            } else {
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3) {
            ba1 ba1Var2 = pf1Var.s;
            yz2 yz2Var2 = yz2VarArr[17];
            ba1Var2.getClass();
            yz2Var2.getClass();
            E(sb, ((Boolean) ba1Var2.l).booleanValue(), "actual");
        }
        s43 type = up6Var.getType();
        type.getClass();
        s43 s43Var = up6Var.t;
        s43 s43Var2 = s43Var == null ? type : s43Var;
        E(sb, s43Var != null, "vararg");
        if (z3 || (z2 && !pf1Var.A())) {
            V(up6Var, sb, z3);
        }
        if (z) {
            G(up6Var, sb, z2);
            sb.append(": ");
        }
        sb.append(P(s43Var2));
        y(up6Var, sb);
        if (pf1Var.D() && s43Var != null) {
            sb.append(" /*");
            sb.append(P(type));
            sb.append("*/");
        }
        if (pf1Var.q() != null) {
            if (pf1Var.p() ? up6Var.u0() : tf1.a(up6Var)) {
                StringBuilder sb2 = new StringBuilder(" = ");
                k82 k82VarQ = pf1Var.q();
                k82VarQ.getClass();
                sb2.append((String) k82VarQ.A(up6Var));
                sb.append(sb2.toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public final void X(StringBuilder sb, List list, boolean z) {
        boolean z2;
        pf1 pf1Var = this.a;
        ba1 ba1Var = pf1Var.E;
        yz2 yz2Var = pf1.Z[29];
        ba1Var.getClass();
        yz2Var.getClass();
        int iOrdinal = ((zh4) ba1Var.l).ordinal();
        if (iOrdinal == 0) {
            z2 = true;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    bv1.p();
                    return;
                }
            } else if (!z) {
                z2 = true;
            }
            z2 = false;
        }
        int size = list.size();
        pf1Var.C().getClass();
        sb.append("(");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            up6 up6Var = (up6) it.next();
            pf1Var.C().getClass();
            up6Var.getClass();
            W(up6Var, z2, sb, false);
            pf1Var.C().getClass();
            if (i != size - 1) {
                sb.append(", ");
            }
            i = i2;
        }
        pf1Var.C().getClass();
        sb.append(")");
    }

    public final boolean Y(uf1 uf1Var, StringBuilder sb) {
        pf1 pf1Var = this.a;
        if (!pf1Var.u().contains(nf1.VISIBILITY)) {
            return false;
        }
        ba1 ba1Var = pf1Var.n;
        yz2 yz2Var = pf1.Z[12];
        ba1Var.getClass();
        yz2Var.getClass();
        if (((Boolean) ba1Var.l).booleanValue()) {
            uf1Var = vf1.g(uf1Var.a.l());
        }
        if (!pf1Var.x() && qp2.o(uf1Var, vf1.j)) {
            return false;
        }
        sb.append(z(uf1Var.a.d()));
        sb.append(" ");
        return true;
    }

    public final void Z(StringBuilder sb, List list) {
        if (this.a.E()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tj6 tj6Var = (tj6) it.next();
            List upperBounds = tj6Var.getUpperBounds();
            upperBounds.getClass();
            for (s43 s43Var : is0.A0(1, upperBounds)) {
                cv3 name = tj6Var.getName();
                name.getClass();
                StringBuilder sb2 = new StringBuilder(F(name, false));
                sb2.append(" : ");
                s43Var.getClass();
                sb2.append(P(s43Var));
                arrayList.add(sb2.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb.append(" ");
        sb.append(z("where"));
        sb.append(" ");
        is0.K0(arrayList, sb, ", ", null, null, null, 124);
    }

    @Override // com.aibrowser.runtime.of1
    public final void a(boolean z) {
        this.a.a(true);
    }

    @Override // com.aibrowser.runtime.of1
    public final void b(Set set) {
        set.getClass();
        this.a.b(set);
    }

    @Override // com.aibrowser.runtime.of1
    public final void c(boolean z) {
        this.a.c(false);
    }

    @Override // com.aibrowser.runtime.of1
    public final void d(j45 j45Var) {
        this.a.d(j45Var);
    }

    @Override // com.aibrowser.runtime.of1
    public final void e(boolean z) {
        this.a.e(true);
    }

    @Override // com.aibrowser.runtime.of1
    public final void f(boolean z) {
        this.a.f(true);
    }

    @Override // com.aibrowser.runtime.of1
    public final void g(rq0 rq0Var) {
        this.a.g(rq0Var);
    }

    @Override // com.aibrowser.runtime.of1
    public final void h(boolean z) {
        this.a.h(true);
    }

    @Override // com.aibrowser.runtime.of1
    public final void i(boolean z) {
        this.a.i(true);
    }

    @Override // com.aibrowser.runtime.of1
    public final void j(zh4 zh4Var) {
        this.a.j(zh4Var);
    }

    @Override // com.aibrowser.runtime.of1
    public final void k(boolean z) {
        this.a.k(true);
    }

    public final String l(String str) {
        return this.a.B().a(str);
    }

    public final String n(f91 f91Var) {
        f91 f91VarQ;
        String str;
        StringBuilder sb = new StringBuilder();
        f91Var.w(new u95(this, (byte) 19), sb);
        pf1 pf1Var = this.a;
        ba1 ba1Var = pf1Var.c;
        yz2[] yz2VarArr = pf1.Z;
        yz2VarArr[1].getClass();
        if (((Boolean) ba1Var.l).booleanValue() && !(f91Var instanceof ie4) && !(f91Var instanceof rb3) && (f91VarQ = f91Var.q()) != null && !(f91VarQ instanceof xq3)) {
            sb.append(" ");
            int iOrdinal = pf1Var.B().ordinal();
            if (iOrdinal == 0) {
                str = "defined in";
            } else {
                if (iOrdinal != 1) {
                    bv1.p();
                    return null;
                }
                str = "<i>defined in</i>";
            }
            sb.append(str);
            sb.append(" ");
            d62 d62VarF = rf1.f(f91VarQ);
            d62VarF.getClass();
            sb.append(d62VarF.c() ? "root package" : l(jn7.c(d62.f(d62VarF))));
            ba1 ba1Var2 = pf1Var.d;
            yz2VarArr[2].getClass();
            if (((Boolean) ba1Var2.l).booleanValue() && (f91VarQ instanceof ie4) && (f91Var instanceof h91)) {
                ((h91) f91Var).d().getClass();
            }
        }
        return sb.toString();
    }

    public final String o(jn jnVar, rn rnVar) throws IOException {
        qp0 qp0VarT0;
        List listK;
        jnVar.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append('@');
        if (rnVar != null) {
            sb.append(rnVar.k + ':');
        }
        s43 type = jnVar.getType();
        sb.append(P(type));
        pf1 pf1Var = this.a;
        if (pf1Var.m().k) {
            Map mapF = jnVar.f();
            ba1 ba1Var = pf1Var.I;
            yz2 yz2Var = pf1.Z[33];
            ba1Var.getClass();
            yz2Var.getClass();
            List list = null;
            uq3 uq3VarD = ((Boolean) ba1Var.l).booleanValue() ? tf1.d(jnVar) : null;
            if (uq3VarD != null && (qp0VarT0 = uq3VarD.t0()) != null && (listK = qp0VarT0.K()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listK) {
                    if (((up6) obj).u0()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((up6) it.next()).getName());
                }
                list = arrayList2;
            }
            if (list == null) {
                list = lq1.k;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (!mapF.containsKey((cv3) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(js0.p0(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((cv3) it2.next()).b() + " = ...");
            }
            Set<Map.Entry> setEntrySet = mapF.entrySet();
            ArrayList arrayList5 = new ArrayList(js0.p0(setEntrySet, 10));
            for (Map.Entry entry : setEntrySet) {
                cv3 cv3Var = (cv3) entry.getKey();
                rz0 rz0Var = (rz0) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(cv3Var.b());
                sb2.append(" = ");
                sb2.append(!list.contains(cv3Var) ? s(rz0Var) : "...");
                arrayList5.add(sb2.toString());
            }
            List listC1 = is0.c1(is0.T0(arrayList4, arrayList5));
            if (pf1Var.m().l || !listC1.isEmpty()) {
                is0.K0(listC1, sb, ", ", "(", ")", null, 112);
            }
        }
        if (pf1Var.D() && (zo8.a(type) || (type.o0().A() instanceof m04))) {
            sb.append(" /* annotation class not found */");
        }
        return sb.toString();
    }

    public final void p(StringBuilder sb, vm vmVar, rn rnVar) {
        Set setS;
        pf1 pf1Var = this.a;
        if (pf1Var.u().contains(nf1.ANNOTATIONS)) {
            if (vmVar instanceof s43) {
                setS = pf1Var.s();
            } else {
                ba1 ba1Var = pf1Var.K;
                yz2 yz2Var = pf1.Z[35];
                ba1Var.getClass();
                yz2Var.getClass();
                setS = (Set) ba1Var.l;
            }
            ba1 ba1Var2 = pf1Var.M;
            yz2 yz2Var2 = pf1.Z[37];
            ba1Var2.getClass();
            yz2Var2.getClass();
            k82 k82Var = (k82) ba1Var2.l;
            for (jn jnVar : vmVar.getAnnotations()) {
                if (!is0.y0(setS, jnVar.e()) && !qp2.o(jnVar.e(), dy5.r) && (k82Var == null || ((Boolean) k82Var.A(jnVar)).booleanValue())) {
                    sb.append(o(jnVar, rnVar));
                    ba1 ba1Var3 = pf1Var.J;
                    yz2 yz2Var3 = pf1.Z[34];
                    ba1Var3.getClass();
                    yz2Var3.getClass();
                    if (((Boolean) ba1Var3.l).booleanValue()) {
                        sb.append('\n');
                    } else {
                        sb.append(" ");
                    }
                }
            }
        }
    }

    public final void r(qq0 qq0Var, StringBuilder sb) {
        List listL0 = qq0Var.l0();
        listL0.getClass();
        List listG = qq0Var.m().g();
        listG.getClass();
        if (this.a.D() && qq0Var.o() && listG.size() > listL0.size()) {
            sb.append(" /*captured type parameters: ");
            T(sb, listG.subList(listL0.size(), listG.size()));
            sb.append("*/");
        }
    }

    public final String s(rz0 rz0Var) {
        ba1 ba1Var = this.a.v;
        yz2 yz2Var = pf1.Z[20];
        ba1Var.getClass();
        yz2Var.getClass();
        k82 k82Var = (k82) ba1Var.l;
        if (k82Var != null) {
            return (String) k82Var.A(rz0Var);
        }
        if (rz0Var instanceof hx) {
            Iterable iterable = (Iterable) ((hx) rz0Var).a;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strS = s((rz0) it.next());
                if (strS != null) {
                    arrayList.add(strS);
                }
            }
            return is0.L0(arrayList, ", ", "{", "}", null, 56);
        }
        if (rz0Var instanceof un) {
            return j06.w0("@", o((jn) ((un) rz0Var).a, null));
        }
        if (!(rz0Var instanceof sy2)) {
            return rz0Var.toString();
        }
        ry2 ry2Var = (ry2) ((sy2) rz0Var).a;
        if (ry2Var instanceof py2) {
            return ((py2) ry2Var).a + "::class";
        }
        if (!(ry2Var instanceof qy2)) {
            bv1.p();
            return null;
        }
        dq0 dq0Var = ((qy2) ry2Var).a;
        String strF = dq0Var.a.a().a.a;
        int i = dq0Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            strF = ps4.f('>', "kotlin.Array<", strF);
        }
        return strF + "::class";
    }

    public final void t(StringBuilder sb, List list) {
        if (list.isEmpty()) {
            return;
        }
        sb.append("context(");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            s43 type = ((e73) it.next()).getType();
            type.getClass();
            sb.append(x(type, true));
            if (i == list.size() - 1) {
                sb.append(") ");
            } else {
                sb.append(", ");
            }
            i = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0074  */
    public final void u(StringBuilder sb, zr5 zr5Var) {
        ba1 ba1Var;
        p(sb, zr5Var, null);
        if (zo8.a(zr5Var)) {
            boolean z = zr5Var instanceof tu1;
            pf1 pf1Var = this.a;
            if (z && ((tu1) zr5Var).n.l) {
                ba1 ba1Var2 = pf1Var.W;
                yz2 yz2Var = pf1.Z[47];
                ba1Var2.getClass();
                yz2Var.getClass();
                if (((Boolean) ba1Var2.l).booleanValue()) {
                    xu1 xu1Var = xu1.a;
                    if (z) {
                        boolean z2 = ((tu1) zr5Var).n.l;
                    }
                    zi6 zi6VarO0 = zr5Var.o0();
                    zi6VarO0.getClass();
                    sb.append(v(((uu1) zi6VarO0).l[0]));
                } else {
                    if (z) {
                        ba1Var = pf1Var.Y;
                        yz2 yz2Var2 = pf1.Z[49];
                        ba1Var.getClass();
                        yz2Var2.getClass();
                        if (((Boolean) ba1Var.l).booleanValue()) {
                            sb.append(zr5Var.o0().toString());
                        } else {
                            sb.append(((tu1) zr5Var).r);
                        }
                    } else {
                        sb.append(zr5Var.o0().toString());
                    }
                    sb.append(Q(zr5Var.m0()));
                }
            } else {
                if (z) {
                    ba1Var = pf1Var.Y;
                    yz2 yz2Var3 = pf1.Z[49];
                    ba1Var.getClass();
                    yz2Var3.getClass();
                    if (((Boolean) ba1Var.l).booleanValue()) {
                        sb.append(((tu1) zr5Var).r);
                    } else {
                        sb.append(zr5Var.o0().toString());
                    }
                } else {
                    sb.append(zr5Var.o0().toString());
                }
                sb.append(Q(zr5Var.m0()));
            }
        } else {
            zi6 zi6VarO1 = zr5Var.o0();
            pq0 pq0VarA = zr5Var.o0().A();
            oz5 oz5VarB = o98.b(zr5Var, pq0VarA instanceof qq0 ? (qq0) pq0VarA : null, 0);
            if (oz5VarB == null) {
                sb.append(R(zi6VarO1));
                sb.append(Q(zr5Var.m0()));
            } else {
                K(sb, oz5VarB);
            }
        }
        if (zr5Var.p0()) {
            sb.append("?");
        }
        if (zr5Var instanceof dc1) {
            sb.append(" & Any");
        }
    }

    public final String v(String str) {
        int iOrdinal = this.a.B().ordinal();
        if (iOrdinal == 0) {
            return str;
        }
        if (iOrdinal == 1) {
            return ps4.l("<font color=red><b>", str, "</b></font>");
        }
        bv1.p();
        return null;
    }

    public final String w(String str, String str2, y23 y23Var) {
        str.getClass();
        str2.getClass();
        byte b = 0;
        if (jn7.e(str, str2)) {
            return q06.c0(str2, "(", false) ? ps4.l("(", str, ")!") : str.concat("!");
        }
        String strB = jn7.b(str, str2, new jf1(this, y23Var, b), new jf1(this, y23Var, (byte) 1), new m8(1, this, mf1.class, "escape", "escape(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 14));
        if (strB != null) {
            return strB;
        }
        return "(" + str + ".." + str2 + ')';
    }

    public final String x(s43 s43Var, boolean z) {
        String strP = P(s43Var);
        return ((!a0(s43Var) || lk6.e(s43Var)) && !(s43Var instanceof dc1) && (!z || s43Var.getAnnotations().isEmpty())) ? strP : ps4.f(')', "(", strP);
    }

    public final void y(wp6 wp6Var, StringBuilder sb) {
        rz0 rz0VarI;
        String strS;
        ba1 ba1Var = this.a.u;
        yz2 yz2Var = pf1.Z[19];
        ba1Var.getClass();
        yz2Var.getClass();
        if (!((Boolean) ba1Var.l).booleanValue() || (rz0VarI = wp6Var.I()) == null || (strS = s(rz0VarI)) == null) {
            return;
        }
        sb.append(" = ");
        sb.append(l(strS));
    }

    public final String z(String str) {
        pf1 pf1Var = this.a;
        int iOrdinal = pf1Var.B().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                bv1.p();
                return null;
            }
            if (!pf1Var.n()) {
                return ps4.l("<b>", str, "</b>");
            }
        }
        return str;
    }
}
