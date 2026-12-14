package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gg {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[RETURN] */
    public static final boolean a(w32 w32Var, p6 p6Var) {
        int iOrdinal = w32Var.j1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                w32 w32VarE = oj8.e(w32Var);
                if (w32VarE == null) {
                    lw.r("ActiveParent must have a focusedChild");
                    return false;
                }
                int iOrdinal2 = w32VarE.j1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        if (a(w32VarE, p6Var) || c(w32Var, w32VarE, 2, p6Var) || (w32VarE.g1().a && ((Boolean) p6Var.A(w32VarE)).booleanValue())) {
                            return true;
                        }
                        return false;
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            bv1.p();
                            return false;
                        }
                        lw.r("ActiveParent must have a focusedChild");
                        return false;
                    }
                }
                return c(w32Var, w32VarE, 2, p6Var);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    bv1.p();
                    return false;
                }
                if (!d(w32Var, p6Var)) {
                    if (!(w32Var.g1().a ? ((Boolean) p6Var.A(w32Var)).booleanValue() : false)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return d(w32Var, p6Var);
    }

    public static final boolean b(w32 w32Var, p6 p6Var) {
        int iOrdinal = w32Var.j1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                w32 w32VarE = oj8.e(w32Var);
                if (w32VarE != null) {
                    return b(w32VarE, p6Var) || c(w32Var, w32VarE, 1, p6Var);
                }
                lw.r("ActiveParent must have a focusedChild");
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return w32Var.g1().a ? ((Boolean) p6Var.A(w32Var)).booleanValue() : e(w32Var, p6Var);
                }
                bv1.p();
                return false;
            }
        }
        return e(w32Var, p6Var);
    }

    public static final boolean c(final w32 w32Var, final w32 w32Var2, final int i, final p6 p6Var) {
        if (f(w32Var, w32Var2, i, p6Var)) {
            return true;
        }
        final w32 w32VarF = ((k32) ((sd) t60.R(w32Var)).getFocusOwner()).f();
        Boolean bool = (Boolean) m98.b(w32Var, i, new k82() { // from class: com.aibrowser.runtime.y44
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                s30 s30Var = (s30) obj;
                w32 w32Var3 = w32Var;
                if (w32VarF != ((k32) ((sd) t60.R(w32Var3)).getFocusOwner()).f()) {
                    return Boolean.TRUE;
                }
                boolean zF = gg.f(w32Var3, w32Var2, i, p6Var);
                Boolean boolValueOf = Boolean.valueOf(zF);
                if (zF || !s30Var.a()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean d(w32 w32Var, p6 p6Var) {
        Object[] objArr = new w32[16];
        if (!w32Var.k.x) {
            rl2.b("visitChildren called on an unattached node");
        }
        nu3 nu3Var = new nu3(0, new kq3[16]);
        kq3 kq3Var = w32Var.k;
        kq3 kq3Var2 = kq3Var.p;
        if (kq3Var2 == null) {
            t60.i(nu3Var, kq3Var);
        } else {
            nu3Var.b(kq3Var2);
        }
        int i = 0;
        while (true) {
            int i2 = nu3Var.m;
            if (i2 == 0) {
                break;
            }
            kq3 kq3VarM = (kq3) nu3Var.k(i2 - 1);
            if ((kq3VarM.n & 1024) == 0) {
                t60.i(nu3Var, kq3VarM);
            } else {
                while (kq3VarM != null) {
                    if ((kq3VarM.m & 1024) != 0) {
                        nu3 nu3Var2 = null;
                        while (kq3VarM != null) {
                            if (kq3VarM instanceof w32) {
                                w32 w32Var2 = (w32) kq3VarM;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = w32Var2;
                                i = i3;
                            } else if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                int i4 = 0;
                                for (kq3 kq3Var3 = ((ic1) kq3VarM).z; kq3Var3 != null; kq3Var3 = kq3Var3.p) {
                                    if ((kq3Var3.m & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            kq3VarM = kq3Var3;
                                        } else {
                                            if (nu3Var2 == null) {
                                                nu3Var2 = new nu3(0, new kq3[16]);
                                            }
                                            if (kq3VarM != null) {
                                                nu3Var2.b(kq3VarM);
                                                kq3VarM = null;
                                            }
                                            nu3Var2.b(kq3Var3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            kq3VarM = t60.M(nu3Var2);
                        }
                        break;
                    }
                    kq3VarM = kq3VarM.p;
                }
            }
        }
        Arrays.sort(objArr, 0, i, j31.c);
        int i5 = i - 1;
        if (i5 < objArr.length) {
            while (i5 >= 0) {
                w32 w32Var3 = (w32) objArr[i5];
                if (oj8.f(w32Var3) && a(w32Var3, p6Var)) {
                    return true;
                }
                i5--;
            }
        }
        return false;
    }

    public static final boolean e(w32 w32Var, p6 p6Var) {
        Object[] objArr = new w32[16];
        if (!w32Var.k.x) {
            rl2.b("visitChildren called on an unattached node");
        }
        nu3 nu3Var = new nu3(0, new kq3[16]);
        kq3 kq3Var = w32Var.k;
        kq3 kq3Var2 = kq3Var.p;
        if (kq3Var2 == null) {
            t60.i(nu3Var, kq3Var);
        } else {
            nu3Var.b(kq3Var2);
        }
        int i = 0;
        while (true) {
            int i2 = nu3Var.m;
            if (i2 == 0) {
                break;
            }
            kq3 kq3VarM = (kq3) nu3Var.k(i2 - 1);
            if ((kq3VarM.n & 1024) == 0) {
                t60.i(nu3Var, kq3VarM);
            } else {
                while (kq3VarM != null) {
                    if ((kq3VarM.m & 1024) != 0) {
                        nu3 nu3Var2 = null;
                        while (kq3VarM != null) {
                            if (kq3VarM instanceof w32) {
                                w32 w32Var2 = (w32) kq3VarM;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = w32Var2;
                                i = i3;
                            } else if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                int i4 = 0;
                                for (kq3 kq3Var3 = ((ic1) kq3VarM).z; kq3Var3 != null; kq3Var3 = kq3Var3.p) {
                                    if ((kq3Var3.m & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            kq3VarM = kq3Var3;
                                        } else {
                                            if (nu3Var2 == null) {
                                                nu3Var2 = new nu3(0, new kq3[16]);
                                            }
                                            if (kq3VarM != null) {
                                                nu3Var2.b(kq3VarM);
                                                kq3VarM = null;
                                            }
                                            nu3Var2.b(kq3Var3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            kq3VarM = t60.M(nu3Var2);
                        }
                        break;
                    }
                    kq3VarM = kq3VarM.p;
                }
            }
        }
        Arrays.sort(objArr, 0, i, j31.c);
        for (int i5 = 0; i5 < i; i5++) {
            w32 w32Var3 = (w32) objArr[i5];
            if (oj8.f(w32Var3) && b(w32Var3, p6Var)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014a  */
    /* JADX WARN: Code duplicated, block: B:129:0x019a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0138 A[ADDED_TO_REGION, LOOP:6: B:92:0x0138->B:120:0x0185, LOOP_START, PHI: r13
  0x0138: PHI (r13v12 com.aibrowser.runtime.kq3) = (r13v7 com.aibrowser.runtime.kq3), (r13v13 com.aibrowser.runtime.kq3) binds: [B:91:0x0136, B:120:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x013a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0140  */
    /* JADX WARN: Code duplicated, block: B:97:0x0144  */
    public static final boolean f(w32 w32Var, w32 w32Var2, int i, p6 p6Var) {
        kq3 kq3Var;
        kq3 kq3Var2;
        i63 i63VarQ;
        jz3 jz3Var;
        kq3 kq3VarM;
        nu3 nu3Var;
        if (w32Var.j1() != s32.l) {
            lw.r("This function should only be used within a parent that has focus.");
            return false;
        }
        Object[] objArr = new w32[16];
        if (!w32Var.k.x) {
            rl2.b("visitChildren called on an unattached node");
        }
        nu3 nu3Var2 = new nu3(0, new kq3[16]);
        kq3 kq3Var3 = w32Var.k;
        kq3 kq3Var4 = kq3Var3.p;
        if (kq3Var4 == null) {
            t60.i(nu3Var2, kq3Var3);
        } else {
            nu3Var2.b(kq3Var4);
        }
        int i2 = 0;
        while (true) {
            int i3 = nu3Var2.m;
            kq3Var = null;
            if (i3 == 0) {
                break;
            }
            kq3 kq3VarM2 = (kq3) nu3Var2.k(i3 - 1);
            if ((kq3VarM2.n & 1024) == 0) {
                t60.i(nu3Var2, kq3VarM2);
            } else {
                while (kq3VarM2 != null) {
                    if ((kq3VarM2.m & 1024) != 0) {
                        nu3 nu3Var3 = null;
                        while (kq3VarM2 != null) {
                            if (kq3VarM2 instanceof w32) {
                                w32 w32Var3 = (w32) kq3VarM2;
                                int i4 = i2 + 1;
                                if (objArr.length < i4) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i4, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i2] = w32Var3;
                                i2 = i4;
                            } else if ((kq3VarM2.m & 1024) != 0 && (kq3VarM2 instanceof ic1)) {
                                int i5 = 0;
                                for (kq3 kq3Var5 = ((ic1) kq3VarM2).z; kq3Var5 != null; kq3Var5 = kq3Var5.p) {
                                    if ((kq3Var5.m & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            kq3VarM2 = kq3Var5;
                                        } else {
                                            if (nu3Var3 == null) {
                                                nu3Var3 = new nu3(0, new kq3[16]);
                                            }
                                            if (kq3VarM2 != null) {
                                                nu3Var3.b(kq3VarM2);
                                                kq3VarM2 = null;
                                            }
                                            nu3Var3.b(kq3Var5);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            kq3VarM2 = t60.M(nu3Var3);
                        }
                        break;
                    }
                    kq3VarM2 = kq3VarM2.p;
                }
            }
        }
        Arrays.sort(objArr, 0, i2, j31.c);
        if (i != 1) {
            if (i != 2) {
                lw.r("This function should only be used for 1-D focus search");
                return false;
            }
            yn2 yn2VarR = et2.R(0, i2);
            int i6 = yn2VarR.k;
            int i7 = yn2VarR.l;
            if (i6 <= i7) {
                boolean z = false;
                while (true) {
                    if (z) {
                        w32 w32Var4 = (w32) objArr[i7];
                        if (oj8.f(w32Var4) && a(w32Var4, p6Var)) {
                            return true;
                        }
                    }
                    if (qp2.o(objArr[i7], w32Var2)) {
                        z = true;
                    }
                    if (i7 == i6) {
                        break;
                    }
                    i7--;
                }
            }
            if (i != 1) {
                if (!w32Var.k.x) {
                    rl2.b("visitAncestors called on an unattached node");
                }
                kq3Var2 = w32Var.k.o;
                i63VarQ = t60.Q(w32Var);
                loop5: while (i63VarQ != null) {
                    if ((i63VarQ.P.f.n & 1024) != 0) {
                        while (kq3Var2 != null) {
                            if ((kq3Var2.m & 1024) != 0) {
                                kq3VarM = kq3Var2;
                                nu3Var = null;
                                while (kq3VarM != null) {
                                    if (kq3VarM instanceof w32) {
                                        kq3Var = kq3VarM;
                                        break loop5;
                                    }
                                    if ((kq3VarM.m & 1024) == 0) {
                                    }
                                    kq3VarM = t60.M(nu3Var);
                                }
                            }
                            kq3Var2 = kq3Var2.o;
                        }
                    }
                    i63VarQ = i63VarQ.u();
                    if (i63VarQ != null) {
                    }
                }
                if (kq3Var != null) {
                    return ((Boolean) p6Var.A(w32Var)).booleanValue();
                }
            }
            return false;
        }
        yn2 yn2VarR2 = et2.R(0, i2);
        int i8 = yn2VarR2.k;
        int i9 = yn2VarR2.l;
        if (i8 <= i9) {
            boolean z2 = false;
            while (true) {
                if (z2) {
                    w32 w32Var5 = (w32) objArr[i8];
                    if (oj8.f(w32Var5) && b(w32Var5, p6Var)) {
                        return true;
                    }
                }
                if (qp2.o(objArr[i8], w32Var2)) {
                    z2 = true;
                }
                if (i8 == i9) {
                    break;
                }
                i8++;
            }
        }
        if (i != 1 && w32Var.g1().a) {
            if (!w32Var.k.x) {
                rl2.b("visitAncestors called on an unattached node");
            }
            kq3Var2 = w32Var.k.o;
            i63VarQ = t60.Q(w32Var);
            loop5: while (i63VarQ != null) {
                if ((i63VarQ.P.f.n & 1024) != 0) {
                    while (kq3Var2 != null) {
                        if ((kq3Var2.m & 1024) != 0) {
                            kq3VarM = kq3Var2;
                            nu3Var = null;
                            while (kq3VarM != null) {
                                if (kq3VarM instanceof w32) {
                                    kq3Var = kq3VarM;
                                    break loop5;
                                }
                                if ((kq3VarM.m & 1024) == 0 && (kq3VarM instanceof ic1)) {
                                    int i10 = 0;
                                    for (kq3 kq3Var6 = ((ic1) kq3VarM).z; kq3Var6 != null; kq3Var6 = kq3Var6.p) {
                                        if ((kq3Var6.m & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                kq3VarM = kq3Var6;
                                            } else {
                                                if (nu3Var == null) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (kq3VarM != null) {
                                                    nu3Var.b(kq3VarM);
                                                    kq3VarM = null;
                                                }
                                                nu3Var.b(kq3Var6);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                kq3VarM = t60.M(nu3Var);
                            }
                        }
                        kq3Var2 = kq3Var2.o;
                    }
                }
                i63VarQ = i63VarQ.u();
                kq3Var2 = (i63VarQ != null || (jz3Var = i63VarQ.P) == null) ? null : jz3Var.e;
            }
            if (kq3Var != null) {
                return ((Boolean) p6Var.A(w32Var)).booleanValue();
            }
        }
        return false;
    }
}
