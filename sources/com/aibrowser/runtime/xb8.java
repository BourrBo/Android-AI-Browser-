package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xb8 {
    public static final int a = 9;
    public static final int b = 6;
    public static final int c = 10;
    public static final int d = 5;
    public static final int e = 15;

    public static final fw a(s43 s43Var) {
        ri6 ri6Var;
        ri6 ri6Var2;
        s43Var.getClass();
        if (s43Var.r0() instanceof k02) {
            fw fwVarA = a(dj8.a(s43Var));
            fw fwVarA2 = a(dj8.b(s43Var));
            return new fw(v98.c(yo8.a(dj8.a((s43) fwVarA.a), dj8.b((s43) fwVarA2.a)), s43Var), v98.c(yo8.a(dj8.a((s43) fwVarA.b), dj8.b((s43) fwVarA2.b)), s43Var));
        }
        zi6 zi6VarO0 = s43Var.o0();
        boolean z = true;
        if (s43Var.o0() instanceof am0) {
            zi6VarO0.getClass();
            zj6 zj6VarK = ((am0) zi6VarO0).K();
            s43 s43VarB = zj6VarK.b();
            s43VarB.getClass();
            s43 s43VarH = lk6.h(s43VarB, s43Var.p0());
            int iOrdinal = zj6VarK.a().ordinal();
            if (iOrdinal == 1) {
                return new fw(s43VarH, u98.e(s43Var).p());
            }
            if (iOrdinal == 2) {
                return new fw(lk6.h(u98.e(s43Var).o(), s43Var.p0()), s43VarH);
            }
            bv1.z("Only nontrivial projections should have been captured, not: ", zj6VarK);
            return null;
        }
        if (s43Var.m0().isEmpty() || s43Var.m0().size() != zi6VarO0.g().size()) {
            return new fw(s43Var, s43Var);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listM0 = s43Var.m0();
        List listG = zi6VarO0.g();
        listG.getClass();
        for (gh4 gh4Var : is0.p1(listM0, listG)) {
            zj6 zj6Var = (zj6) gh4Var.k;
            tj6 tj6Var = (tj6) gh4Var.l;
            tj6Var.getClass();
            yp6 yp6VarD = tj6Var.D();
            if (yp6VarD == null) {
                gk6.a(35);
                throw null;
            }
            if (zj6Var == null) {
                gk6.a(36);
                throw null;
            }
            gk6 gk6Var = gk6.b;
            int iOrdinal2 = (zj6Var.c() ? yp6.o : gk6.b(yp6VarD, zj6Var.a())).ordinal();
            if (iOrdinal2 == 0) {
                s43 s43VarB2 = zj6Var.b();
                s43VarB2.getClass();
                s43 s43VarB3 = zj6Var.b();
                s43VarB3.getClass();
                ri6Var2 = new ri6(tj6Var, s43VarB2, s43VarB3);
            } else if (iOrdinal2 == 1) {
                s43 s43VarB4 = zj6Var.b();
                s43VarB4.getClass();
                zr5 zr5VarP = tf1.e(tj6Var).p();
                zr5VarP.getClass();
                ri6Var2 = new ri6(tj6Var, s43VarB4, zr5VarP);
            } else {
                if (iOrdinal2 != 2) {
                    bv1.p();
                    return null;
                }
                zr5 zr5VarO = tf1.e(tj6Var).o();
                s43 s43VarB5 = zj6Var.b();
                s43VarB5.getClass();
                ri6Var2 = new ri6(tj6Var, zr5VarO, s43VarB5);
            }
            if (zj6Var.c()) {
                arrayList.add(ri6Var2);
                arrayList2.add(ri6Var2);
            } else {
                fw fwVarA3 = a(ri6Var2.b);
                s43 s43Var2 = (s43) fwVarA3.a;
                s43 s43Var3 = (s43) fwVarA3.b;
                fw fwVarA4 = a(ri6Var2.c);
                s43 s43Var4 = (s43) fwVarA4.a;
                s43 s43Var5 = (s43) fwVarA4.b;
                tj6 tj6Var2 = ri6Var2.a;
                ri6 ri6Var3 = new ri6(tj6Var2, s43Var3, s43Var4);
                ri6 ri6Var4 = new ri6(tj6Var2, s43Var2, s43Var5);
                arrayList.add(ri6Var3);
                arrayList2.add(ri6Var4);
            }
        }
        if (arrayList.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            ri6Var = (ri6) it.next();
            ri6Var.getClass();
        } while (u43.a.b(ri6Var.b, ri6Var.c));
        return new fw(z ? u98.e(s43Var).o() : b(s43Var, arrayList), b(s43Var, arrayList2));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    public static final s43 b(s43 s43Var, ArrayList arrayList) {
        jy5 jy5Var;
        s43Var.m0().size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ri6 ri6Var = (ri6) it.next();
            ri6Var.getClass();
            s43 s43Var2 = ri6Var.c;
            s43 s43Var3 = ri6Var.b;
            tj6 tj6Var = ri6Var.a;
            u43.a.b(s43Var3, s43Var2);
            if (qp2.o(s43Var3, s43Var2)) {
                jy5Var = new jy5(s43Var3);
            } else {
                yp6 yp6VarD = tj6Var.D();
                yp6 yp6Var = yp6.n;
                if (yp6VarD == yp6Var) {
                    jy5Var = new jy5(s43Var3);
                } else {
                    boolean zF = y23.F(s43Var3);
                    yp6 yp6Var2 = yp6.o;
                    yp6 yp6Var3 = yp6.m;
                    if (zF && tj6Var.D() != yp6Var) {
                        if (yp6Var2 == tj6Var.D()) {
                            yp6Var2 = yp6Var3;
                        }
                        jy5Var = new jy5(s43Var2, yp6Var2);
                    } else {
                        if (s43Var2 == null) {
                            y23.a(140);
                            throw null;
                        }
                        if (y23.y(s43Var2) && s43Var2.p0()) {
                            if (yp6Var == tj6Var.D()) {
                                yp6Var = yp6Var3;
                            }
                            jy5Var = new jy5(s43Var3, yp6Var);
                        } else {
                            if (yp6Var2 == tj6Var.D()) {
                                yp6Var2 = yp6Var3;
                            }
                            jy5Var = new jy5(s43Var2, yp6Var2);
                        }
                    }
                }
            }
            arrayList2.add(jy5Var);
        }
        return r98.d(s43Var, arrayList2, null, 6);
    }

    public static final void c(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }
}
