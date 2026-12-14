package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m98 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    public static xj6 a(ArrayList arrayList, xj6 xj6Var, d03 d03Var, ClassLoader classLoader) {
        d03 d03VarI;
        arrayList.getClass();
        ArrayList<c03> arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p23 p23Var = (p23) it.next();
            r25 r25Var = d03Var instanceof r25 ? (r25) d03Var : null;
            if (r25Var == null || (d03VarI = t25.i(r25Var)) == null) {
                d03VarI = d03Var;
            }
            String str = p23Var.b;
            j03 j03VarH = wd8.h(p23Var.d);
            dz.z.I(dz.a[52], p23Var);
            str.getClass();
            arrayList2.add(new c03(null, d03VarI, str, j03VarH));
        }
        kk2 kk2VarO1 = is0.o1(arrayList);
        int iT = il3.T(js0.p0(kk2VarO1, 10));
        if (iT < 16) {
            iT = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
        Iterator it2 = kk2VarO1.iterator();
        while (true) {
            x0 x0Var = (x0) it2;
            if (!((Iterator) x0Var.m).hasNext()) {
                break;
            }
            jk2 jk2Var = (jk2) x0Var.next();
            linkedHashMap.put(Integer.valueOf(((p23) jk2Var.b).c), arrayList2.get(jk2Var.a));
        }
        xj6 xj6Var2 = new xj6(arrayList2, linkedHashMap, xj6Var);
        int i = 0;
        for (c03 c03Var : arrayList2) {
            int i2 = i + 1;
            ArrayList arrayList3 = ((p23) arrayList.get(i)).e;
            ?? arrayList4 = new ArrayList(js0.p0(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList4.add(wd8.g((n23) it3.next(), classLoader, xj6Var2, null, 8));
            }
            if (arrayList4.isEmpty()) {
                arrayList4 = qp2.V(by5.b);
            }
            c03Var.getClass();
            c03Var.p = arrayList4;
            i = i2;
        }
        return xj6Var2;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a1 A[PHI: r0
  0x00a1: PHI (r0v11 int) = (r0v5 int), (r0v6 int), (r0v7 int), (r0v8 int) binds: [B:54:0x009f, B:57:0x00a4, B:60:0x00a8, B:63:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object b(w32 w32Var, int i, k82 k82Var) {
        int i2;
        int i3;
        Object objA;
        kq3 kq3VarM;
        r93 r93VarI1;
        jz3 jz3Var;
        if (!w32Var.k.x) {
            rl2.b("visitAncestors called on an unattached node");
        }
        kq3 kq3Var = w32Var.k.o;
        i63 i63VarQ = t60.Q(w32Var);
        loop0: while (true) {
            i2 = 0;
            i3 = 1;
            objA = null;
            if (i63VarQ == null) {
                kq3VarM = null;
                break;
            }
            if ((i63VarQ.P.f.n & 1024) != 0) {
                while (kq3Var != null) {
                    if ((kq3Var.m & 1024) != 0) {
                        kq3VarM = kq3Var;
                        nu3 nu3Var = null;
                        while (kq3VarM != null) {
                            if (kq3VarM instanceof w32) {
                                break loop0;
                            }
                            if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                int i4 = 0;
                                for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                    if ((kq3Var2.m & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            kq3VarM = kq3Var2;
                                        } else {
                                            if (nu3Var == null) {
                                                nu3Var = new nu3(0, new kq3[16]);
                                            }
                                            if (kq3VarM != null) {
                                                nu3Var.b(kq3VarM);
                                                kq3VarM = null;
                                            }
                                            nu3Var.b(kq3Var2);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            kq3VarM = t60.M(nu3Var);
                        }
                    }
                    kq3Var = kq3Var.o;
                }
            }
            i63VarQ = i63VarQ.u();
            kq3Var = (i63VarQ == null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
        }
        w32 w32Var2 = (w32) kq3VarM;
        if ((w32Var2 == null || !qp2.o(w32Var2.i1(), w32Var.i1())) && (r93VarI1 = w32Var.i1()) != null) {
            int i5 = 5;
            if (i == 5) {
                i3 = i5;
            } else {
                i5 = 6;
                if (i == 6) {
                    i3 = i5;
                } else {
                    i5 = 3;
                    if (i == 3) {
                        i3 = i5;
                    } else {
                        i5 = 4;
                        if (i == 4) {
                            i3 = i5;
                        } else if (i == 1) {
                            i3 = 2;
                        } else if (i != 2) {
                            lw.r("Unsupported direction for beyond bounds layout");
                        }
                    }
                }
            }
            if (r93VarI1.y.a() <= 0 || !r93VarI1.y.d() || !r93VarI1.x) {
                return k82Var.A(r93.B);
            }
            boolean zF1 = r93VarI1.f1(i3);
            s93 s93Var = r93VarI1.y;
            int iB = zF1 ? s93Var.b() : s93Var.e();
            m15 m15Var = new m15();
            q70 q70Var = r93VarI1.z;
            q70Var.getClass();
            n93 n93Var = new n93(iB, iB);
            q70Var.a.b(n93Var);
            m15Var.k = n93Var;
            int iC = r93VarI1.y.c() * 2;
            int iA = r93VarI1.y.a();
            if (iC > iA) {
                iC = iA;
            }
            while (objA == null && r93VarI1.e1((n93) m15Var.k, i3) && i2 < iC) {
                n93 n93Var2 = (n93) m15Var.k;
                int i6 = n93Var2.a;
                int i7 = n93Var2.b;
                if (r93VarI1.f1(i3)) {
                    i7++;
                } else {
                    i6--;
                }
                q70 q70Var2 = r93VarI1.z;
                q70Var2.getClass();
                n93 n93Var3 = new n93(i6, i7);
                q70Var2.a.b(n93Var3);
                r93VarI1.z.a.j((n93) m15Var.k);
                m15Var.k = n93Var3;
                i2++;
                t60.Q(r93VarI1).k();
                objA = k82Var.A(new q93(r93VarI1, m15Var, i3));
            }
            r93VarI1.z.a.j((n93) m15Var.k);
            t60.Q(r93VarI1).k();
            return objA;
        }
        return null;
    }
}
