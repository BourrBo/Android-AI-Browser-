package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h03 {
    public static final h03 c;
    public static final h03 d;
    public final Map a;
    public final boolean b;

    static {
        mq1 mq1Var = mq1.k;
        c = new h03(mq1Var, false);
        d = new h03(mq1Var, true);
    }

    public h03(Map map, boolean z) {
        map.getClass();
        this.a = map;
        this.b = z;
    }

    public final h03 a(boolean z) {
        if (z == this.b) {
            return this;
        }
        Map map = this.a;
        if (!map.isEmpty() || z) {
            return (map.isEmpty() && z) ? d : new h03(map, z);
        }
        return c;
    }

    public final f03 b(a03 a03Var, j03 j03Var) {
        a03Var.getClass();
        j03Var.getClass();
        f03 f03VarD = d(a03Var, j03Var);
        boolean z = this.b;
        if (z) {
            a03 a03Var2 = f03VarD.b;
            return new f03(a03Var2 != null ? eo8.a(a03Var2, a03Var2) : null, f03VarD.a);
        }
        if (!z) {
            return f03VarD;
        }
        bv1.p();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0134  */
    /* JADX WARN: Code duplicated, block: B:102:0x0139  */
    /* JADX WARN: Code duplicated, block: B:106:0x0145  */
    /* JADX WARN: Code duplicated, block: B:83:0x0102  */
    /* JADX WARN: Code duplicated, block: B:89:0x0116  */
    /* JADX WARN: Code duplicated, block: B:92:0x0122  */
    /* JADX WARN: Code duplicated, block: B:93:0x0126  */
    /* JADX WARN: Code duplicated, block: B:98:0x0130  */
    public final f03 d(a03 a03Var, j03 j03Var) {
        d75 d75Var;
        boolean z;
        boolean z2;
        v0 v0Var;
        v0 v0Var2;
        v0 v0VarT;
        v0 v0VarO;
        Map map = this.a;
        if (map.isEmpty()) {
            return new f03(a03Var, j03Var);
        }
        boolean z3 = a03Var instanceof v0;
        v0 v0Var3 = z3 ? (v0) a03Var : null;
        v0 v0VarO2 = v0Var3 != null ? v0Var3.O() : null;
        v0 v0Var4 = z3 ? (v0) a03Var : null;
        v0 v0VarT2 = v0Var4 != null ? v0Var4.T() : null;
        if (v0VarO2 != null && v0VarT2 != null) {
            f03 f03VarD = d(v0VarO2, j03Var);
            a03 a03Var2 = f03VarD.b;
            v0 v0Var5 = a03Var2 instanceof v0 ? (v0) a03Var2 : null;
            if (v0Var5 != null && (v0VarO = v0Var5.O()) != null) {
                f03VarD = new f03(v0VarO, f03VarD.a);
            }
            f03 f03VarD2 = d(v0VarT2, j03Var);
            a03 a03Var3 = f03VarD2.b;
            v0 v0Var6 = a03Var3 instanceof v0 ? (v0) a03Var3 : null;
            if (v0Var6 != null && (v0VarT = v0Var6.T()) != null) {
                f03VarD2 = new f03(v0VarT, f03VarD2.a);
            }
            a03 a03Var4 = f03VarD2.b;
            a03 a03Var5 = f03VarD.b;
            return (a03Var4 == null || a03Var5 == null) ? f03.c : new f03(l98.a(a03Var5, a03Var4, ((v0) a03Var).F()), f03VarD.a);
        }
        vy2 vy2VarJ = a03Var.J();
        if (vy2VarJ == null) {
            return new f03(a03Var, j03Var);
        }
        f03 f03Var = (f03) map.get(vy2VarJ);
        if (f03Var == null) {
            if (!a03Var.I().isEmpty()) {
                List<f03> listI = a03Var.I();
                ArrayList arrayList = new ArrayList(js0.p0(listI, 10));
                for (f03 f03Var2 : listI) {
                    j03 j03Var2 = f03Var2.a;
                    a03 a03Var6 = f03Var2.b;
                    arrayList.add((a03Var6 == null || j03Var2 == null) ? f03.c : d(a03Var6, j03Var2));
                }
                boolean z4 = a03Var.z();
                List annotations = a03Var.getAnnotations();
                v0 v0Var7 = a03Var instanceof v0 ? (v0) a03Var : null;
                a03Var = ao8.d(vy2VarJ, arrayList, z4, annotations, v0Var7 != null ? v0Var7.f() : null);
            }
            return new f03(a03Var, j03Var);
        }
        a03 a03VarP = f03Var.b;
        j03 j03Var3 = f03Var.a;
        if (a03VarP == null || j03Var3 == null) {
            return f03Var;
        }
        j03 j03Var4 = j03.k;
        if (j03Var3 != j03Var4) {
            if (j03Var != j03Var4 && j03Var3 != j03Var) {
                lw.r("CONFLICTING_PROJECTION");
                return null;
            }
            j03Var = j03Var3;
        }
        if (a03Var instanceof w43) {
            w43 w43Var = (w43) a03Var;
            if (((!(w43Var instanceof v0) || ((v0) w43Var).O() == null) ? null : (n02) w43Var) == null) {
                if (a03VarP instanceof v0) {
                    v0 v0Var8 = (v0) a03VarP;
                    v0 v0VarO3 = v0Var8.O();
                    Boolean boolValueOf = v0VarO3 != null ? Boolean.valueOf(v0VarO3.z()) : null;
                    v0 v0VarT3 = v0Var8.T();
                    if (qp2.o(boolValueOf, v0VarT3 != null ? Boolean.valueOf(v0VarT3.z()) : null) || a03Var.z()) {
                        d75Var = (d75) a03VarP;
                        z = false;
                        if (a03Var.z()) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        v0 v0VarS = ((v0) d75Var).S(z2);
                        if (a03Var instanceof v0) {
                            v0Var = (v0) a03Var;
                        } else {
                            v0Var = null;
                        }
                        if (v0Var == null) {
                            if (d75Var instanceof v0) {
                            }
                            if (v0Var2 != null) {
                                z = true;
                            }
                        } else {
                            if (d75Var instanceof v0) {
                            }
                            if (v0Var2 != null) {
                                z = true;
                            }
                        }
                        a03VarP = v0VarS.P(z);
                    }
                } else {
                    d75Var = (d75) a03VarP;
                    z = false;
                    if (a03Var.z() || a03VarP.z()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v0 v0VarS2 = ((v0) d75Var).S(z2);
                    if (a03Var instanceof v0) {
                        v0Var = (v0) a03Var;
                    } else {
                        v0Var = null;
                    }
                    if (v0Var == null && v0Var.w()) {
                        z = true;
                    } else {
                        v0Var2 = d75Var instanceof v0 ? (v0) d75Var : null;
                        if (v0Var2 != null && v0Var2.w() && !a03Var.z()) {
                            z = true;
                        }
                    }
                    a03VarP = v0VarS2.P(z);
                }
                return new f03(a03VarP, j03Var);
            }
        }
        lw.p("'", a03Var, "' must be non flexible");
        return null;
    }
}
