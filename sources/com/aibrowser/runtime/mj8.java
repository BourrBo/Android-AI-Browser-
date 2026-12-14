package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mj8 {
    public static final e41 a(w32 w32Var, int i) {
        int iOrdinal = w32Var.j1().ordinal();
        e41 e41Var = e41.k;
        if (iOrdinal != 0) {
            e41 e41Var2 = e41.l;
            if (iOrdinal == 1) {
                w32 w32VarE = oj8.e(w32Var);
                if (w32VarE == null) {
                    lw.n("ActiveParent with no focused child");
                    return null;
                }
                e41 e41VarA = a(w32VarE, i);
                e41 e41Var3 = e41VarA != e41Var ? e41VarA : null;
                if (e41Var3 != null) {
                    return e41Var3;
                }
                if (w32Var.A) {
                    return e41Var;
                }
                w32Var.A = true;
                try {
                    m32 m32VarG1 = w32Var.g1();
                    gl0 gl0Var = new gl0(i);
                    k32 k32Var = (k32) ((sd) t60.R(w32Var)).getFocusOwner();
                    w32 w32VarF = k32Var.f();
                    m32VarG1.k.A(gl0Var);
                    w32 w32VarF2 = k32Var.f();
                    if (gl0Var.b) {
                        o32 o32Var = o32.b;
                        return e41Var2;
                    }
                    if (w32VarF == w32VarF2 || w32VarF2 == null) {
                        return e41Var;
                    }
                    return o32.d == o32.c ? e41Var2 : e41.m;
                } finally {
                    w32Var.A = false;
                }
            }
            if (iOrdinal == 2) {
                return e41Var2;
            }
            if (iOrdinal != 3) {
                bv1.p();
                return null;
            }
        }
        return e41Var;
    }

    public static final e41 b(w32 w32Var, int i) {
        if (!w32Var.B) {
            w32Var.B = true;
            try {
                m32 m32VarG1 = w32Var.g1();
                gl0 gl0Var = new gl0(i);
                k32 k32Var = (k32) ((sd) t60.R(w32Var)).getFocusOwner();
                w32 w32VarF = k32Var.f();
                m32VarG1.j.A(gl0Var);
                w32 w32VarF2 = k32Var.f();
                boolean z = gl0Var.b;
                e41 e41Var = e41.l;
                if (z) {
                    o32 o32Var = o32.b;
                    return e41Var;
                }
                if (w32VarF != w32VarF2 && w32VarF2 != null) {
                    return o32.d == o32.c ? e41Var : e41.m;
                }
            } finally {
                w32Var.B = false;
            }
        }
        return e41.k;
    }

    public static final e41 c(w32 w32Var, int i) {
        kq3 kq3VarM;
        jz3 jz3Var;
        int iOrdinal = w32Var.j1().ordinal();
        e41 e41Var = e41.k;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                w32 w32VarE = oj8.e(w32Var);
                if (w32VarE != null) {
                    return a(w32VarE, i);
                }
                lw.n("ActiveParent with no focused child");
                return null;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    bv1.p();
                    return null;
                }
                if (!w32Var.k.x) {
                    rl2.b("visitAncestors called on an unattached node");
                }
                kq3 kq3Var = w32Var.k.o;
                i63 i63VarQ = t60.Q(w32Var);
                loop0: while (true) {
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
                                        int i2 = 0;
                                        for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                            if ((kq3Var2.m & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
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
                                        if (i2 == 1) {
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
                if (w32Var2 == null) {
                    return e41Var;
                }
                int iOrdinal2 = w32Var2.j1().ordinal();
                if (iOrdinal2 == 0) {
                    return b(w32Var2, i);
                }
                if (iOrdinal2 == 1) {
                    return c(w32Var2, i);
                }
                if (iOrdinal2 == 2) {
                    return e41.l;
                }
                if (iOrdinal2 != 3) {
                    bv1.p();
                    return null;
                }
                e41 e41VarC = c(w32Var2, i);
                e41 e41Var2 = e41VarC != e41Var ? e41VarC : null;
                return e41Var2 == null ? b(w32Var2, i) : e41Var2;
            }
        }
        return e41Var;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01b7 A[PHI: r16
  0x01b7: PHI (r16v2 com.aibrowser.runtime.nu3) = 
  (r16v1 com.aibrowser.runtime.nu3)
  (r16v1 com.aibrowser.runtime.nu3)
  (r16v1 com.aibrowser.runtime.nu3)
  (r16v4 com.aibrowser.runtime.nu3)
 binds: [B:95:0x0166, B:97:0x016c, B:99:0x0170, B:116:0x01ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:159:0x0255  */
    /* JADX WARN: Code duplicated, block: B:161:0x025c A[ADDED_TO_REGION, LOOP:9: B:161:0x025c->B:168:0x026e, LOOP_START, PHI: r14
  0x025c: PHI (r14v3 int) = (r14v2 int), (r14v4 int) binds: [B:160:0x025a, B:168:0x026e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:162:0x025e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0269 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x026b  */
    /* JADX WARN: Code duplicated, block: B:167:0x026d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0274  */
    /* JADX WARN: Code duplicated, block: B:172:0x027c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0288 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:213:0x01f1 A[SYNTHETIC] */
    public static final boolean d(w32 w32Var) {
        nu3 nu3Var;
        int i;
        w32 w32Var2;
        s32 s32Var;
        jz3 jz3Var;
        boolean z;
        jz3 jz3Var2;
        k32 k32Var = (k32) ((sd) t60.R(w32Var)).getFocusOwner();
        w32 w32VarF = k32Var.f();
        s32 s32VarJ1 = w32Var.j1();
        if (w32VarF == w32Var) {
            w32Var.f1(s32VarJ1, s32VarJ1);
            return true;
        }
        if ((w32VarF == null || w32VarF.y) && !w32Var.y && !((k32) ((sd) t60.R(w32Var)).getFocusOwner()).a.C()) {
            return false;
        }
        if (w32VarF != null) {
            nu3Var = new nu3(0, new w32[16]);
            if (!w32VarF.k.x) {
                rl2.b("visitAncestors called on an unattached node");
            }
            kq3 kq3Var = w32VarF.k.o;
            i63 i63VarQ = t60.Q(w32VarF);
            while (i63VarQ != null) {
                if ((i63VarQ.P.f.n & 1024) != 0) {
                    while (kq3Var != null) {
                        if ((kq3Var.m & 1024) != 0) {
                            kq3 kq3VarM = kq3Var;
                            nu3 nu3Var2 = null;
                            while (kq3VarM != null) {
                                if (kq3VarM instanceof w32) {
                                    nu3Var.b((w32) kq3VarM);
                                } else if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                    int i2 = 0;
                                    for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                                        if ((kq3Var2.m & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                kq3VarM = kq3Var2;
                                            } else {
                                                if (nu3Var2 == null) {
                                                    nu3Var2 = new nu3(0, new kq3[16]);
                                                }
                                                if (kq3VarM != null) {
                                                    nu3Var2.b(kq3VarM);
                                                    kq3VarM = null;
                                                }
                                                nu3Var2.b(kq3Var2);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                kq3VarM = t60.M(nu3Var2);
                            }
                        }
                        kq3Var = kq3Var.o;
                    }
                }
                i63VarQ = i63VarQ.u();
                kq3Var = (i63VarQ == null || (jz3Var2 = i63VarQ.P) == null) ? null : jz3Var2.e;
            }
        } else {
            nu3Var = null;
        }
        Object[] objArr = new w32[16];
        Object[] objArr2 = new w32[16];
        if (!w32Var.k.x) {
            rl2.b("visitAncestors called on an unattached node");
        }
        kq3 kq3Var3 = w32Var.k.o;
        i63 i63VarQ2 = t60.Q(w32Var);
        boolean z2 = true;
        int i3 = 0;
        int i4 = 0;
        while (i63VarQ2 != null) {
            if ((i63VarQ2.P.f.n & 1024) != 0) {
                while (kq3Var3 != null) {
                    if ((kq3Var3.m & 1024) != 0) {
                        kq3 kq3VarM2 = kq3Var3;
                        nu3 nu3Var3 = null;
                        while (kq3VarM2 != null) {
                            if (kq3VarM2 instanceof w32) {
                                w32 w32Var3 = (w32) kq3VarM2;
                                if (qp2.o(nu3Var != null ? Boolean.valueOf(nu3Var.j(w32Var3)) : null, Boolean.TRUE)) {
                                    int i5 = i3 + 1;
                                    if (objArr.length < i5) {
                                        int length = objArr.length;
                                        Object[] objArr3 = new Object[Math.max(i5, length * 2)];
                                        System.arraycopy(objArr, 0, objArr3, 0, length);
                                        objArr = objArr3;
                                    }
                                    objArr[i3] = w32Var3;
                                    i3 = i5;
                                } else {
                                    k32Var = k32Var;
                                    int i6 = i4 + 1;
                                    if (objArr2.length < i6) {
                                        int length2 = objArr2.length;
                                        Object[] objArr4 = new Object[Math.max(i6, length2 * 2)];
                                        System.arraycopy(objArr2, 0, objArr4, 0, length2);
                                        objArr2 = objArr4;
                                    }
                                    objArr2[i4] = w32Var3;
                                    i4 = i6;
                                }
                                if (w32Var3 == w32VarF) {
                                    z2 = false;
                                }
                                z = false;
                            } else {
                                k32Var = k32Var;
                                z = true;
                            }
                            if (z && (kq3VarM2.m & 1024) != 0 && (kq3VarM2 instanceof ic1)) {
                                int i7 = 0;
                                for (kq3 kq3Var4 = ((ic1) kq3VarM2).z; kq3Var4 != null; kq3Var4 = kq3Var4.p) {
                                    if ((kq3Var4.m & 1024) != 0) {
                                        int i8 = i7 + 1;
                                        if (i8 == 1) {
                                            kq3VarM2 = kq3Var4;
                                            i8 = i8;
                                        } else {
                                            nu3 nu3Var4 = nu3Var3 == null ? new nu3(0, new kq3[16]) : nu3Var3;
                                            if (kq3VarM2 != null) {
                                                nu3Var4.b(kq3VarM2);
                                                kq3VarM2 = null;
                                            }
                                            nu3Var4.b(kq3Var4);
                                            nu3Var3 = nu3Var4;
                                        }
                                        i7 = i8;
                                    }
                                }
                                if (i7 != 1) {
                                    kq3VarM2 = t60.M(nu3Var3);
                                }
                            } else {
                                kq3VarM2 = t60.M(nu3Var3);
                            }
                        }
                    }
                    kq3Var3 = kq3Var3.o;
                    k32Var = k32Var;
                }
            }
            k32 k32Var2 = k32Var;
            i63VarQ2 = i63VarQ2.u();
            kq3Var3 = (i63VarQ2 == null || (jz3Var = i63VarQ2.P) == null) ? null : jz3Var.e;
            k32Var = k32Var2;
        }
        k32 k32Var3 = k32Var;
        if (!z2 || w32VarF == null || e(w32VarF, false)) {
            fo2.z(w32Var, new s6(w32Var, (byte) 23));
            int iOrdinal = w32Var.j1().ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    ((k32) ((sd) t60.R(w32Var)).getFocusOwner()).i(w32Var);
                } else if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        bv1.p();
                        return false;
                    }
                    ((k32) ((sd) t60.R(w32Var)).getFocusOwner()).i(w32Var);
                }
            }
            s32 s32Var2 = s32.m;
            s32 s32Var3 = s32.k;
            if (z2 && w32VarF != null) {
                w32VarF.f1(s32Var3, s32Var2);
            }
            s32 s32Var4 = s32.l;
            if (nu3Var != null) {
                int i9 = nu3Var.m - 1;
                Object[] objArr5 = nu3Var.k;
                if (i9 < objArr5.length) {
                    while (i9 >= 0) {
                        w32 w32Var4 = (w32) objArr5[i9];
                        if (k32Var3.f() == w32Var) {
                            w32Var4.f1(s32Var4, s32Var2);
                            i9--;
                        }
                    }
                    i = i4 - 1;
                    if (i < objArr2.length) {
                        while (i >= 0) {
                            w32Var2 = (w32) objArr2[i];
                            if (k32Var3.f() == w32Var) {
                                if (w32Var2 == w32VarF) {
                                    s32Var = s32Var3;
                                } else {
                                    s32Var = s32Var2;
                                }
                                w32Var2.f1(s32Var, s32Var4);
                                i--;
                            }
                        }
                        if (k32Var3.f() == w32Var) {
                            w32Var.f1(s32VarJ1, s32Var3);
                            if (k32Var3.f() != w32Var) {
                                return true;
                            }
                        }
                    } else if (k32Var3.f() == w32Var) {
                        w32Var.f1(s32VarJ1, s32Var3);
                        if (k32Var3.f() != w32Var) {
                            return true;
                        }
                    }
                } else {
                    i = i4 - 1;
                    if (i < objArr2.length) {
                        while (i >= 0) {
                            w32Var2 = (w32) objArr2[i];
                            if (k32Var3.f() == w32Var) {
                                if (w32Var2 == w32VarF) {
                                    s32Var = s32Var3;
                                } else {
                                    s32Var = s32Var2;
                                }
                                w32Var2.f1(s32Var, s32Var4);
                                i--;
                            }
                        }
                        if (k32Var3.f() == w32Var) {
                            w32Var.f1(s32VarJ1, s32Var3);
                            if (k32Var3.f() != w32Var) {
                                return true;
                            }
                        }
                    } else if (k32Var3.f() == w32Var) {
                        w32Var.f1(s32VarJ1, s32Var3);
                        if (k32Var3.f() != w32Var) {
                            return true;
                        }
                    }
                }
            } else {
                i = i4 - 1;
                if (i < objArr2.length) {
                    while (i >= 0) {
                        w32Var2 = (w32) objArr2[i];
                        if (k32Var3.f() == w32Var) {
                            if (w32Var2 == w32VarF) {
                                s32Var = s32Var3;
                            } else {
                                s32Var = s32Var2;
                            }
                            w32Var2.f1(s32Var, s32Var4);
                            i--;
                        }
                    }
                    if (k32Var3.f() == w32Var) {
                        w32Var.f1(s32VarJ1, s32Var3);
                        if (k32Var3.f() != w32Var) {
                            return true;
                        }
                    }
                } else if (k32Var3.f() == w32Var) {
                    w32Var.f1(s32VarJ1, s32Var3);
                    if (k32Var3.f() != w32Var) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean e(w32 w32Var, boolean z) {
        int iOrdinal = w32Var.j1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                w32 w32VarE = oj8.e(w32Var);
                if (!(w32VarE != null ? e(w32VarE, z) : true)) {
                    return false;
                }
                w32Var.f1(s32.l, s32.m);
                return true;
            }
            if (iOrdinal == 2) {
                return z;
            }
            if (iOrdinal != 3) {
                bv1.p();
                return false;
            }
        }
        return true;
    }
}
