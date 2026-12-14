package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kw7 {
    /* JADX WARN: Code duplicated, block: B:59:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:65:0x0103  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    public static x25 a(ix4 ix4Var, boolean z, boolean z2, Boolean bool, boolean z3, fr2 fr2Var, uo3 uo3Var) {
        ax2 ax2Var;
        x25 x25Var;
        gx4 gx4Var;
        iv4 iv4Var;
        ix4Var.getClass();
        qw5 qw5Var = ix4Var.c;
        uo3Var.getClass();
        iv4 iv4Var2 = iv4.INTERFACE;
        if (z) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + ix4Var + ')').toString());
            }
            if (ix4Var instanceof gx4) {
                gx4 gx4Var2 = (gx4) ix4Var;
                if (gx4Var2.g == iv4Var2) {
                    return qo8.a(fr2Var, gx4Var2.f.d(cv3.e("DefaultImpls")), uo3Var);
                }
            }
            if (bool.booleanValue() && (ix4Var instanceof hx4)) {
                ax2 ax2Var2 = qw5Var instanceof ax2 ? (ax2) qw5Var : null;
                iw2 iw2Var = ax2Var2 != null ? ax2Var2.l : null;
                if (iw2Var != null) {
                    String str = iw2Var.a;
                    if (str == null) {
                        iw2.a(10);
                        throw null;
                    }
                    String strReplace = str.replace('/', '.');
                    strReplace.getClass();
                    c62 c62Var = new c62(strReplace);
                    c62 c62VarB = c62Var.b();
                    cv3 cv3VarG = c62Var.a.g();
                    c62 c62Var2 = c62.c;
                    d62 d62Var = tj8.a(cv3VarG).a;
                    d62Var.c();
                    String strZ = q06.Z(d62Var.a, '.', '$');
                    if (!c62VarB.a.c()) {
                        strZ = c62VarB + '.' + strZ;
                    }
                    fr2 fr2VarV = fr2Var.v(strZ);
                    if (fr2VarV != null) {
                        return (x25) fr2VarV.l;
                    }
                    return null;
                }
            }
        }
        if (z2 && (ix4Var instanceof gx4)) {
            gx4 gx4Var3 = (gx4) ix4Var;
            if (gx4Var3.g == iv4.COMPANION_OBJECT && (gx4Var = gx4Var3.e) != null && ((iv4Var = gx4Var.g) == iv4.CLASS || iv4Var == iv4.ENUM_CLASS || (z3 && (iv4Var == iv4Var2 || iv4Var == iv4.ANNOTATION_CLASS)))) {
                qw5 qw5Var2 = gx4Var.c;
                n33 n33Var = qw5Var2 instanceof n33 ? (n33) qw5Var2 : null;
                if (n33Var != null) {
                    return n33Var.k;
                }
            } else if (ix4Var instanceof hx4) {
                ax2Var = (ax2) qw5Var;
                x25Var = ax2Var.m;
                if (x25Var == null) {
                    return qo8.a(fr2Var, ax2Var.a(), uo3Var);
                }
                return x25Var;
            }
        } else if ((ix4Var instanceof hx4) && (qw5Var instanceof ax2)) {
            ax2Var = (ax2) qw5Var;
            x25Var = ax2Var.m;
            if (x25Var == null) {
                return qo8.a(fr2Var, ax2Var.a(), uo3Var);
            }
            return x25Var;
        }
        return null;
    }

    public static final pn6 b(pn6 pn6Var, boolean z) {
        pn6Var.getClass();
        dc1 dc1VarI0 = pm8.I0(pn6Var, z);
        if (dc1VarI0 != null) {
            return dc1VarI0;
        }
        zr5 zr5VarC = c(pn6Var);
        return zr5VarC != null ? zr5VarC : pn6Var.s0(false);
    }

    public static final zr5 c(pn6 pn6Var) {
        gp2 gp2Var;
        zi6 zi6VarO0 = pn6Var.o0();
        gp2 gp2Var2 = zi6VarO0 instanceof gp2 ? (gp2) zi6VarO0 : null;
        if (gp2Var2 != null) {
            LinkedHashSet<s43> linkedHashSet = gp2Var2.l;
            ArrayList arrayList = new ArrayList(js0.p0(linkedHashSet, 10));
            boolean z = false;
            for (s43 s43VarB : linkedHashSet) {
                if (lk6.e(s43VarB)) {
                    s43VarB = b(s43VarB.r0(), false);
                    z = true;
                }
                arrayList.add(s43VarB);
            }
            if (z) {
                s43 s43VarB2 = gp2Var2.k;
                if (s43VarB2 == null) {
                    s43VarB2 = null;
                } else if (lk6.e(s43VarB2)) {
                    s43VarB2 = b(s43VarB2.r0(), false);
                }
                arrayList.isEmpty();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
                linkedHashSet2.hashCode();
                gp2Var = new gp2(linkedHashSet2);
                gp2Var.k = s43VarB2;
            } else {
                gp2Var = null;
            }
            if (gp2Var != null) {
                return gp2Var.a();
            }
        }
        return null;
    }

    public static final zr5 d(zr5 zr5Var, zr5 zr5Var2) {
        zr5Var.getClass();
        zr5Var2.getClass();
        return zo8.a(zr5Var) ? zr5Var : new g(zr5Var, zr5Var2);
    }
}
