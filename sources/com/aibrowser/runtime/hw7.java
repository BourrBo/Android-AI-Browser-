package com.aibrowser.runtime;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hw7 {
    public static final boolean a(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    public static final String c(e92 e92Var) {
        cv3 cv3Var;
        ck0 ck0VarD = y23.A(e92Var) ? d(e92Var) : null;
        if (ck0VarD != null) {
            ck0 ck0VarI = tf1.i(ck0VarD);
            if (ck0VarI instanceof su4) {
                y23.A(ck0VarI);
                ck0 ck0VarB = tf1.b(tf1.i(ck0VarI), th.C);
                if (ck0VarB != null && (cv3Var = (cv3) te0.a.get(tf1.g(ck0VarB))) != null) {
                    return cv3Var.b();
                }
            } else if (ck0VarI instanceof ur5) {
                int i = re0.l;
                LinkedHashMap linkedHashMap = ix5.i;
                String strB = tq8.b((ur5) ck0VarI);
                cv3 cv3Var2 = strB == null ? null : (cv3) linkedHashMap.get(strB);
                if (cv3Var2 != null) {
                    return cv3Var2.b();
                }
            }
        }
        return null;
    }

    public static final ck0 d(ck0 ck0Var) {
        ck0Var.getClass();
        if (!ix5.j.contains(ck0Var.getName()) && !te0.d.contains(tf1.i(ck0Var).getName())) {
            return null;
        }
        if ((ck0Var instanceof su4) || (ck0Var instanceof qu4)) {
            return tf1.b(ck0Var, hb3.M);
        }
        if (ck0Var instanceof ur5) {
            return tf1.b(ck0Var, hb3.N);
        }
        return null;
    }

    public static final ck0 e(ck0 ck0Var) {
        ck0Var.getClass();
        ck0 ck0VarD = d(ck0Var);
        if (ck0VarD != null) {
            return ck0VarD;
        }
        int i = se0.l;
        cv3 name = ck0Var.getName();
        name.getClass();
        if (ix5.e.contains(name)) {
            return tf1.b(ck0Var, hb3.O);
        }
        return null;
    }

    public static final boolean f(uq3 uq3Var, ck0 ck0Var) {
        uq3Var.getClass();
        ck0Var.getClass();
        f91 f91VarQ = ck0Var.q();
        f91VarQ.getClass();
        zr5 zr5VarZ = ((uq3) f91VarQ).Z();
        zr5VarZ.getClass();
        for (uq3 uq3VarI = rf1.i(uq3Var); uq3VarI != null; uq3VarI = rf1.i(uq3VarI)) {
            if (!(uq3VarI instanceof m83)) {
                zr5 zr5VarZ2 = uq3VarI.Z();
                if (zr5VarZ2 == null) {
                    bv1.n("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"subtype", "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure", "findCorrespondingSupertype"});
                    return false;
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                pn6 pn6VarG = null;
                arrayDeque.add(new s16(zr5VarZ2, null));
                zi6 zi6VarO0 = zr5VarZ.o0();
                while (!arrayDeque.isEmpty()) {
                    s16 s16Var = (s16) arrayDeque.poll();
                    s43 s43VarF = s16Var.a;
                    zi6 zi6VarO1 = s43VarF.o0();
                    if (zi6VarO1 == null) {
                        f98.a(3);
                        throw null;
                    }
                    if (zi6VarO0 == null) {
                        f98.a(4);
                        throw null;
                    }
                    if (zi6VarO1.equals(zi6VarO0)) {
                        boolean zP0 = s43VarF.p0();
                        for (s16 s16Var2 = s16Var.b; s16Var2 != null; s16Var2 = s16Var2.b) {
                            s43 s43Var = s16Var2.a;
                            List listM0 = s43Var.m0();
                            yp6 yp6Var = yp6.m;
                            nb5 nb5Var = bj6.b;
                            if (listM0 != null && listM0.isEmpty()) {
                                s43VarF = new gk6(nb5Var.a(s43Var.o0(), s43Var.m0())).f(s43VarF, yp6Var);
                                break;
                            }
                            Iterator it = listM0.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    s43VarF = new gk6(nb5Var.a(s43Var.o0(), s43Var.m0())).f(s43VarF, yp6Var);
                                    break;
                                }
                                if (((zj6) it.next()).a() != yp6Var) {
                                    s43VarF = (s43) xb8.a(new gk6(ac8.d(nb5Var.a(s43Var.o0(), s43Var.m0()))).f(s43VarF, yp6Var)).b;
                                    break;
                                }
                            }
                            zP0 = zP0 || s43Var.p0();
                        }
                        zi6 zi6VarO2 = s43VarF.o0();
                        if (zi6VarO2 == null) {
                            f98.a(3);
                            throw null;
                        }
                        if (zi6VarO2.equals(zi6VarO0)) {
                            pn6VarG = lk6.g(s43VarF, zP0);
                            break;
                        }
                        throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + sa8.b(zi6VarO2) + ", \n\nsupertype: " + sa8.b(zi6VarO0) + " \n" + zi6VarO2.equals(zi6VarO0));
                    }
                    for (s43 s43Var2 : zi6VarO1.d()) {
                        s43Var2.getClass();
                        arrayDeque.add(new s16(s43Var2, s16Var));
                    }
                }
                if (pn6VarG != null) {
                    return !y23.A(uq3VarI);
                }
            }
        }
        return false;
    }

    public static final String g(byte b) {
        char[] cArr = gg.a;
        return new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]});
    }

    public static final String h(int i) {
        if (i == 0) {
            return sb4.R0;
        }
        char[] cArr = gg.a;
        int i2 = 0;
        char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
        while (i2 < 8 && cArr2[i2] == '0') {
            i2++;
        }
        return q06.Q(cArr2, i2, 8);
    }
}
