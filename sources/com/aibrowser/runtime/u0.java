package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u0 implements au2, t91, kx0 {
    public final ArrayList a = new ArrayList();
    public boolean b;
    public final nt2 c;
    public final String d;
    public final vt2 e;

    public u0(nt2 nt2Var, String str) {
        this.c = nt2Var;
        this.d = str;
        this.e = nt2Var.a;
    }

    @Override // com.aibrowser.runtime.kx0
    public final byte A(et4 et4Var, int i) {
        return I(S(et4Var, i));
    }

    @Override // com.aibrowser.runtime.t91
    public final short B() {
        return P(U());
    }

    @Override // com.aibrowser.runtime.t91
    public final float C() {
        return L(U());
    }

    @Override // com.aibrowser.runtime.t91
    public final double D() {
        return K(U());
    }

    @Override // com.aibrowser.runtime.kx0
    public final t91 E(et4 et4Var, int i) {
        return M(S(et4Var, i), et4Var.i(i));
    }

    public abstract eu2 F(String str);

    public final eu2 G() {
        eu2 eu2VarF;
        String str = (String) is0.O0(this.a);
        return (str == null || (eu2VarF = F(str)) == null) ? T() : eu2VarF;
    }

    public final boolean H(Object obj) {
        String str = (String) obj;
        str.getClass();
        eu2 eu2VarF = F(str);
        if (!(eu2VarF instanceof ev2)) {
            StringBuilder sb = new StringBuilder("Expected ");
            g35 g35Var = f35.a;
            sb.append(g35Var.b(ev2.class).C());
            sb.append(", but had ");
            sb.append(g35Var.b(eu2VarF.getClass()).C());
            sb.append(" as the serialized body of boolean");
            throw new cu2(qm8.f(-1, sb.toString(), W(str), null, this.c.a.h ? qm8.i(-1, eu2VarF.toString()).toString() : null));
        }
        ev2 ev2Var = (ev2) eu2VarF;
        try {
            Boolean boolC = gu2.c(ev2Var);
            if (boolC != null) {
                return boolC.booleanValue();
            }
            X(ev2Var, "boolean", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(ev2Var, "boolean", str);
            throw null;
        }
    }

    public final byte I(Object obj) {
        String str = (String) obj;
        str.getClass();
        eu2 eu2VarF = F(str);
        if (!(eu2VarF instanceof ev2)) {
            StringBuilder sb = new StringBuilder("Expected ");
            g35 g35Var = f35.a;
            sb.append(g35Var.b(ev2.class).C());
            sb.append(", but had ");
            sb.append(g35Var.b(eu2VarF.getClass()).C());
            sb.append(" as the serialized body of byte");
            throw new cu2(qm8.f(-1, sb.toString(), W(str), null, this.c.a.h ? qm8.i(-1, eu2VarF.toString()).toString() : null));
        }
        ev2 ev2Var = (ev2) eu2VarF;
        try {
            long jI = gu2.i(ev2Var);
            Byte bValueOf = (-128 > jI || jI > 127) ? null : Byte.valueOf((byte) jI);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            X(ev2Var, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(ev2Var, "byte", str);
            throw null;
        }
    }

    public final char J(Object obj) {
        String str = (String) obj;
        str.getClass();
        eu2 eu2VarF = F(str);
        if (!(eu2VarF instanceof ev2)) {
            StringBuilder sb = new StringBuilder("Expected ");
            g35 g35Var = f35.a;
            sb.append(g35Var.b(ev2.class).C());
            sb.append(", but had ");
            sb.append(g35Var.b(eu2VarF.getClass()).C());
            sb.append(" as the serialized body of char");
            throw new cu2(qm8.f(-1, sb.toString(), W(str), null, this.c.a.h ? qm8.i(-1, eu2VarF.toString()).toString() : null));
        }
        ev2 ev2Var = (ev2) eu2VarF;
        try {
            String strA = ev2Var.a();
            strA.getClass();
            int length = strA.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strA.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            X(ev2Var, "char", str);
            throw null;
        }
    }

    public final double K(Object obj) {
        String str = (String) obj;
        str.getClass();
        eu2 eu2VarF = F(str);
        boolean z = eu2VarF instanceof ev2;
        nt2 nt2Var = this.c;
        if (!z) {
            StringBuilder sb = new StringBuilder("Expected ");
            g35 g35Var = f35.a;
            sb.append(g35Var.b(ev2.class).C());
            sb.append(", but had ");
            sb.append(g35Var.b(eu2VarF.getClass()).C());
            sb.append(" as the serialized body of double");
            throw new cu2(qm8.f(-1, sb.toString(), W(str), null, nt2Var.a.h ? qm8.i(-1, eu2VarF.toString()).toString() : null));
        }
        ev2 ev2Var = (ev2) eu2VarF;
        try {
            nl2 nl2Var = gu2.a;
            double d = Double.parseDouble(ev2Var.a());
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            throw new cu2(qm8.f(-1, qm8.k(Double.valueOf(d), str), null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", nt2Var.a.h ? qm8.i(-1, G().toString()).toString() : null));
        } catch (IllegalArgumentException unused) {
            X(ev2Var, "double", str);
            throw null;
        }
    }

    public final float L(Object obj) {
        String str = (String) obj;
        str.getClass();
        eu2 eu2VarF = F(str);
        boolean z = eu2VarF instanceof ev2;
        nt2 nt2Var = this.c;
        if (!z) {
            StringBuilder sb = new StringBuilder("Expected ");
            g35 g35Var = f35.a;
            sb.append(g35Var.b(ev2.class).C());
            sb.append(", but had ");
            sb.append(g35Var.b(eu2VarF.getClass()).C());
            sb.append(" as the serialized body of float");
            throw new cu2(qm8.f(-1, sb.toString(), W(str), null, nt2Var.a.h ? qm8.i(-1, eu2VarF.toString()).toString() : null));
        }
        ev2 ev2Var = (ev2) eu2VarF;
        try {
            nl2 nl2Var = gu2.a;
            float f = Float.parseFloat(ev2Var.a());
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            throw new cu2(qm8.f(-1, qm8.k(Float.valueOf(f), str), null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", nt2Var.a.h ? qm8.i(-1, G().toString()).toString() : null));
        } catch (IllegalArgumentException unused) {
            X(ev2Var, "float", str);
            throw null;
        }
    }

    public final t91 M(Object obj, nn5 nn5Var) {
        String str = (String) obj;
        str.getClass();
        nn5Var.getClass();
        if (!xz5.b(nn5Var)) {
            this.a.add(str);
            return this;
        }
        eu2 eu2VarF = F(str);
        String strA = nn5Var.a();
        boolean z = eu2VarF instanceof ev2;
        nt2 nt2Var = this.c;
        if (z) {
            return new bu2(hw2.d(nt2Var, ((ev2) eu2VarF).a()), nt2Var);
        }
        StringBuilder sb = new StringBuilder("Expected ");
        g35 g35Var = f35.a;
        sb.append(g35Var.b(ev2.class).C());
        sb.append(", but had ");
        sb.append(g35Var.b(eu2VarF.getClass()).C());
        throw new cu2(qm8.f(-1, ps4.n(sb, " as the serialized body of ", strA), W(str), null, nt2Var.a.h ? qm8.i(-1, eu2VarF.toString()).toString() : null));
    }

    public final int N(Object obj) {
        String str = (String) obj;
        str.getClass();
        eu2 eu2VarF = F(str);
        if (!(eu2VarF instanceof ev2)) {
            StringBuilder sb = new StringBuilder("Expected ");
            g35 g35Var = f35.a;
            sb.append(g35Var.b(ev2.class).C());
            sb.append(", but had ");
            sb.append(g35Var.b(eu2VarF.getClass()).C());
            sb.append(" as the serialized body of int");
            throw new cu2(qm8.f(-1, sb.toString(), W(str), null, this.c.a.h ? qm8.i(-1, eu2VarF.toString()).toString() : null));
        }
        ev2 ev2Var = (ev2) eu2VarF;
        try {
            long jI = gu2.i(ev2Var);
            Integer numValueOf = (-2147483648L > jI || jI > 2147483647L) ? null : Integer.valueOf((int) jI);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            X(ev2Var, "int", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(ev2Var, "int", str);
            throw null;
        }
    }

    public final long O(Object obj) {
        String str = (String) obj;
        str.getClass();
        eu2 eu2VarF = F(str);
        if (eu2VarF instanceof ev2) {
            ev2 ev2Var = (ev2) eu2VarF;
            try {
                return gu2.i(ev2Var);
            } catch (IllegalArgumentException unused) {
                X(ev2Var, "long", str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        g35 g35Var = f35.a;
        sb.append(g35Var.b(ev2.class).C());
        sb.append(", but had ");
        sb.append(g35Var.b(eu2VarF.getClass()).C());
        sb.append(" as the serialized body of long");
        throw new cu2(qm8.f(-1, sb.toString(), W(str), null, this.c.a.h ? qm8.i(-1, eu2VarF.toString()).toString() : null));
    }

    public final short P(Object obj) {
        String str = (String) obj;
        str.getClass();
        eu2 eu2VarF = F(str);
        if (!(eu2VarF instanceof ev2)) {
            StringBuilder sb = new StringBuilder("Expected ");
            g35 g35Var = f35.a;
            sb.append(g35Var.b(ev2.class).C());
            sb.append(", but had ");
            sb.append(g35Var.b(eu2VarF.getClass()).C());
            sb.append(" as the serialized body of short");
            throw new cu2(qm8.f(-1, sb.toString(), W(str), null, this.c.a.h ? qm8.i(-1, eu2VarF.toString()).toString() : null));
        }
        ev2 ev2Var = (ev2) eu2VarF;
        try {
            long jI = gu2.i(ev2Var);
            Short shValueOf = (-32768 > jI || jI > 32767) ? null : Short.valueOf((short) jI);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            X(ev2Var, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(ev2Var, "short", str);
            throw null;
        }
    }

    public final String Q(Object obj) {
        String str = (String) obj;
        str.getClass();
        eu2 eu2VarF = F(str);
        boolean z = eu2VarF instanceof ev2;
        nt2 nt2Var = this.c;
        if (z) {
            ev2 ev2Var = (ev2) eu2VarF;
            if (!(ev2Var instanceof ru2)) {
                throw new cu2(qm8.f(-1, ps4.l("Expected string value for a non-null key '", str, "', got null literal instead"), W(str), "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.", nt2Var.a.h ? qm8.i(-1, G().toString()).toString() : null));
            }
            ru2 ru2Var = (ru2) ev2Var;
            if (ru2Var.k) {
                return ru2Var.l;
            }
            throw new cu2(qm8.f(-1, ps4.l("String literal for value of key '", str, "' should be quoted"), W(str), "Use 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", nt2Var.a.h ? qm8.i(-1, G().toString()).toString() : null));
        }
        StringBuilder sb = new StringBuilder("Expected ");
        g35 g35Var = f35.a;
        sb.append(g35Var.b(ev2.class).C());
        sb.append(", but had ");
        sb.append(g35Var.b(eu2VarF.getClass()).C());
        sb.append(" as the serialized body of string");
        throw new cu2(qm8.f(-1, sb.toString(), W(str), null, nt2Var.a.h ? qm8.i(-1, eu2VarF.toString()).toString() : null));
    }

    public String R(nn5 nn5Var, int i) {
        nn5Var.getClass();
        return nn5Var.f(i);
    }

    public final String S(nn5 nn5Var, int i) {
        nn5Var.getClass();
        String strR = R(nn5Var, i);
        strR.getClass();
        return strR;
    }

    public abstract eu2 T();

    public final Object U() {
        ArrayList arrayList = this.a;
        Object objRemove = arrayList.remove(arrayList.size() - 1);
        this.b = true;
        return objRemove;
    }

    public final String V() {
        ArrayList arrayList = this.a;
        return arrayList.isEmpty() ? "$" : is0.L0(arrayList, ".", "$.", null, null, 60);
    }

    public final String W(String str) {
        str.getClass();
        return V() + '.' + str;
    }

    public final void X(ev2 ev2Var, String str, String str2) {
        throw new cu2(qm8.f(-1, "Failed to parse literal '" + ev2Var + "' as " + (q06.c0(str, "i", false) ? "an " : "a ").concat(str) + " value", W(str2), null, this.c.a.h ? qm8.i(-1, G().toString()).toString() : null));
    }

    @Override // com.aibrowser.runtime.t91
    public kx0 a(nn5 nn5Var) {
        nn5Var.getClass();
        eu2 eu2VarG = G();
        et2 et2VarH = nn5Var.h();
        boolean zO = qp2.o(et2VarH, s06.c);
        nt2 nt2Var = this.c;
        if (zO || (et2VarH instanceof mp4)) {
            String strA = nn5Var.a();
            if (eu2VarG instanceof pt2) {
                return new kv2(nt2Var, (pt2) eu2VarG);
            }
            StringBuilder sb = new StringBuilder("Expected ");
            g35 g35Var = f35.a;
            sb.append(g35Var.b(pt2.class).C());
            sb.append(", but had ");
            sb.append(g35Var.b(eu2VarG.getClass()).C());
            throw new cu2(qm8.f(-1, ps4.n(sb, " as the serialized body of ", strA), V(), null, nt2Var.a.h ? qm8.i(-1, eu2VarG.toString()).toString() : null));
        }
        if (!qp2.o(et2VarH, s06.d)) {
            String strA2 = nn5Var.a();
            if (eu2VarG instanceof yu2) {
                return new jv2(nt2Var, (yu2) eu2VarG, this.d, 8);
            }
            StringBuilder sb2 = new StringBuilder("Expected ");
            g35 g35Var2 = f35.a;
            sb2.append(g35Var2.b(yu2.class).C());
            sb2.append(", but had ");
            sb2.append(g35Var2.b(eu2VarG.getClass()).C());
            throw new cu2(qm8.f(-1, ps4.n(sb2, " as the serialized body of ", strA2), V(), null, nt2Var.a.h ? qm8.i(-1, eu2VarG.toString()).toString() : null));
        }
        nn5 nn5VarJ = qu2.j(nt2Var.b, nn5Var.i(0));
        et2 et2VarH2 = nn5VarJ.h();
        if (!(et2VarH2 instanceof it4) && !qp2.o(et2VarH2, sn5.b)) {
            throw qm8.b(nn5VarJ);
        }
        String strA3 = nn5Var.a();
        if (eu2VarG instanceof yu2) {
            return new lv2(nt2Var, (yu2) eu2VarG);
        }
        StringBuilder sb3 = new StringBuilder("Expected ");
        g35 g35Var3 = f35.a;
        sb3.append(g35Var3.b(yu2.class).C());
        sb3.append(", but had ");
        sb3.append(g35Var3.b(eu2VarG.getClass()).C());
        throw new cu2(qm8.f(-1, ps4.n(sb3, " as the serialized body of ", strA3), V(), null, nt2Var.a.h ? qm8.i(-1, eu2VarG.toString()).toString() : null));
    }

    @Override // com.aibrowser.runtime.kx0
    public final int b(nn5 nn5Var, int i) {
        nn5Var.getClass();
        return N(S(nn5Var, i));
    }

    @Override // com.aibrowser.runtime.t91
    public final boolean c() {
        return H(U());
    }

    @Override // com.aibrowser.runtime.t91
    public final char d() {
        return J(U());
    }

    @Override // com.aibrowser.runtime.kx0
    public final double e(et4 et4Var, int i) {
        return K(S(et4Var, i));
    }

    @Override // com.aibrowser.runtime.t91
    public final t91 f(nn5 nn5Var) {
        nn5Var.getClass();
        if (is0.O0(this.a) != null) {
            return M(U(), nn5Var);
        }
        return new gv2(this.c, T(), this.d).f(nn5Var);
    }

    @Override // com.aibrowser.runtime.au2
    public final eu2 g() {
        return G();
    }

    @Override // com.aibrowser.runtime.t91
    public final int h() {
        return N(U());
    }

    @Override // com.aibrowser.runtime.kx0
    public final lr0 i() {
        return this.c.b;
    }

    @Override // com.aibrowser.runtime.kx0
    public final String j(nn5 nn5Var, int i) {
        nn5Var.getClass();
        return Q(S(nn5Var, i));
    }

    @Override // com.aibrowser.runtime.kx0
    public final Object k(nn5 nn5Var, int i, zz2 zz2Var, Object obj) {
        nn5Var.getClass();
        this.a.add(S(nn5Var, i));
        Object objN = (zz2Var.d().c() || q()) ? n(zz2Var) : null;
        if (!this.b) {
            U();
        }
        this.b = false;
        return objN;
    }

    @Override // com.aibrowser.runtime.t91
    public final String m() {
        return Q(U());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0090  */
    @Override // com.aibrowser.runtime.t91
    public final Object n(zz2 zz2Var) {
        String strA;
        zz2Var.getClass();
        if (!(zz2Var instanceof k1)) {
            return zz2Var.b(this);
        }
        k1 k1Var = (k1) zz2Var;
        nn5 nn5VarD = k1Var.d();
        nt2 nt2Var = this.c;
        String strC = ql7.c(nt2Var, nn5VarD);
        eu2 eu2VarG = G();
        String strA2 = k1Var.d().a();
        if (!(eu2VarG instanceof yu2)) {
            StringBuilder sb = new StringBuilder("Expected ");
            g35 g35Var = f35.a;
            sb.append(g35Var.b(yu2.class).C());
            sb.append(", but had ");
            sb.append(g35Var.b(eu2VarG.getClass()).C());
            throw new cu2(qm8.f(-1, ps4.n(sb, " as the serialized body of ", strA2), V(), null, nt2Var.a.h ? qm8.i(-1, eu2VarG.toString()).toString() : null));
        }
        yu2 yu2Var = (yu2) eu2VarG;
        eu2 eu2Var = (eu2) yu2Var.get(strC);
        if (eu2Var != null) {
            ev2 ev2VarH = gu2.h(eu2Var);
            if (ev2VarH instanceof uu2) {
                strA = null;
            } else {
                strA = ev2VarH.a();
            }
        } else {
            strA = null;
        }
        try {
            return z88.d(nt2Var, strC, yu2Var, vl7.b((k1) zz2Var, this, strA));
        } catch (un5 e) {
            String message = e.getMessage();
            message.getClass();
            throw new cu2(qm8.f(-1, message, null, null, nt2Var.a.h ? qm8.i(-1, yu2Var.toString()).toString() : null));
        }
    }

    @Override // com.aibrowser.runtime.kx0
    public final Object o(nn5 nn5Var, int i, zz2 zz2Var, Object obj) {
        nn5Var.getClass();
        zz2Var.getClass();
        this.a.add(S(nn5Var, i));
        zz2Var.getClass();
        Object objN = n(zz2Var);
        if (!this.b) {
            U();
        }
        this.b = false;
        return objN;
    }

    @Override // com.aibrowser.runtime.t91
    public final long p() {
        return O(U());
    }

    @Override // com.aibrowser.runtime.t91
    public boolean q() {
        return !(G() instanceof uu2);
    }

    public void r(nn5 nn5Var) {
        nn5Var.getClass();
    }

    @Override // com.aibrowser.runtime.kx0
    public final float s(et4 et4Var, int i) {
        return L(S(et4Var, i));
    }

    @Override // com.aibrowser.runtime.kx0
    public final char t(et4 et4Var, int i) {
        return J(S(et4Var, i));
    }

    @Override // com.aibrowser.runtime.kx0
    public final short u(et4 et4Var, int i) {
        return P(S(et4Var, i));
    }

    @Override // com.aibrowser.runtime.t91
    public final int v(nn5 nn5Var) {
        nn5Var.getClass();
        String str = (String) U();
        str.getClass();
        eu2 eu2VarF = F(str);
        String strA = nn5Var.a();
        boolean z = eu2VarF instanceof ev2;
        nt2 nt2Var = this.c;
        if (z) {
            return b91.C(nn5Var, nt2Var, ((ev2) eu2VarF).a(), "");
        }
        StringBuilder sb = new StringBuilder("Expected ");
        g35 g35Var = f35.a;
        sb.append(g35Var.b(ev2.class).C());
        sb.append(", but had ");
        sb.append(g35Var.b(eu2VarF.getClass()).C());
        throw new cu2(qm8.f(-1, ps4.n(sb, " as the serialized body of ", strA), W(str), null, nt2Var.a.h ? qm8.i(-1, eu2VarF.toString()).toString() : null));
    }

    @Override // com.aibrowser.runtime.au2
    public final nt2 w() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.kx0
    public final long x(nn5 nn5Var, int i) {
        nn5Var.getClass();
        return O(S(nn5Var, i));
    }

    @Override // com.aibrowser.runtime.kx0
    public final boolean y(nn5 nn5Var, int i) {
        nn5Var.getClass();
        return H(S(nn5Var, i));
    }

    @Override // com.aibrowser.runtime.t91
    public final byte z() {
        return I(U());
    }
}
