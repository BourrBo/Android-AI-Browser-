package com.aibrowser.runtime;

import android.view.ViewStructure;
import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c98 {
    public static int a(ViewStructure viewStructure) {
        return viewStructure.addChildCount(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r11 >= r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r10 <= r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r9 >= r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r8 <= r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r21 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r21 != 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r21 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        r1 = r11 - r19.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r21 != 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        r1 = r19.a - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        if (r21 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        r1 = r9 - r19.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r21 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        r1 = r19.b - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        if (r1 >= 0.0f) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r21 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
    
        r11 = r11 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r21 != 4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        r11 = r2 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        if (r21 != 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        r11 = r9 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007f, code lost:
    
        if (r21 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        r11 = r6 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0087, code lost:
    
        if (r11 >= 1.0f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        if (r1 >= r11) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0090, code lost:
    
        com.aibrowser.runtime.lw.r("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0093, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0094, code lost:
    
        com.aibrowser.runtime.lw.r("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0097, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0098, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean b(com.aibrowser.runtime.c15 r18, com.aibrowser.runtime.c15 r19, com.aibrowser.runtime.c15 r20, int r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            boolean r4 = c(r3, r2, r0)
            float r5 = r2.b
            float r6 = r2.d
            float r7 = r2.a
            float r2 = r2.c
            float r8 = r0.d
            float r9 = r0.b
            float r10 = r0.c
            float r11 = r0.a
            r12 = 0
            if (r4 != 0) goto L9c
            boolean r0 = c(r3, r1, r0)
            if (r0 != 0) goto L27
            goto L9c
        L27:
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r13 = 6
            r14 = 5
            r15 = 4
            r18 = 1
            r0 = 3
            if (r3 != r0) goto L36
            int r16 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r16 < 0) goto L98
            goto L4a
        L36:
            if (r3 != r15) goto L3d
            int r16 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r16 > 0) goto L98
            goto L4a
        L3d:
            if (r3 != r14) goto L44
            int r16 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r16 < 0) goto L98
            goto L4a
        L44:
            if (r3 != r13) goto L99
            int r16 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r16 > 0) goto L98
        L4a:
            if (r3 != r0) goto L4d
            goto L4f
        L4d:
            if (r3 != r15) goto L50
        L4f:
            return r18
        L50:
            if (r3 != r0) goto L57
            float r1 = r1.c
            float r1 = r11 - r1
            goto L69
        L57:
            if (r3 != r15) goto L5d
            float r1 = r1.a
            float r1 = r1 - r10
            goto L69
        L5d:
            if (r3 != r14) goto L64
            float r1 = r1.d
            float r1 = r9 - r1
            goto L69
        L64:
            if (r3 != r13) goto L94
            float r1 = r1.b
            float r1 = r1 - r8
        L69:
            r16 = 0
            int r17 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r17 >= 0) goto L71
            r1 = r16
        L71:
            if (r3 != r0) goto L75
            float r11 = r11 - r7
            goto L83
        L75:
            if (r3 != r15) goto L7a
            float r11 = r2 - r10
            goto L83
        L7a:
            if (r3 != r14) goto L7f
            float r11 = r9 - r5
            goto L83
        L7f:
            if (r3 != r13) goto L90
            float r11 = r6 - r8
        L83:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 >= 0) goto L8a
            r11 = r0
        L8a:
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L8f
            return r18
        L8f:
            return r12
        L90:
            com.aibrowser.runtime.lw.r(r4)
            return r12
        L94:
            com.aibrowser.runtime.lw.r(r4)
            return r12
        L98:
            return r18
        L99:
            com.aibrowser.runtime.lw.r(r4)
        L9c:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.c98.b(com.aibrowser.runtime.c15, com.aibrowser.runtime.c15, com.aibrowser.runtime.c15, int):boolean");
    }

    public static final boolean c(int i, c15 c15Var, c15 c15Var2) {
        if (i == 3 || i == 4) {
            return c15Var.d > c15Var2.b && c15Var.b < c15Var2.d;
        }
        if (i == 5 || i == 6) {
            return c15Var.c > c15Var2.a && c15Var.a < c15Var2.c;
        }
        lw.r("This function should only be used for 2-D focus search");
        return false;
    }

    public static final void d(w32 w32Var, nu3 nu3Var) {
        if (!w32Var.k.x) {
            rl2.b("visitChildren called on an unattached node");
        }
        nu3 nu3Var2 = new nu3(0, new kq3[16]);
        kq3 kq3Var = w32Var.k;
        kq3 kq3Var2 = kq3Var.p;
        if (kq3Var2 == null) {
            t60.i(nu3Var2, kq3Var);
        } else {
            nu3Var2.b(kq3Var2);
        }
        while (true) {
            int i = nu3Var2.m;
            if (i == 0) {
                return;
            }
            kq3 kq3VarM = (kq3) nu3Var2.k(i - 1);
            if ((kq3VarM.n & 1024) == 0) {
                t60.i(nu3Var2, kq3VarM);
            } else {
                while (kq3VarM != null) {
                    if ((kq3VarM.m & 1024) != 0) {
                        nu3 nu3Var3 = null;
                        while (kq3VarM != null) {
                            if (kq3VarM instanceof w32) {
                                w32 w32Var2 = (w32) kq3VarM;
                                if (w32Var2.x && !t60.Q(w32Var2).a0) {
                                    if (w32Var2.g1().a) {
                                        nu3Var.b(w32Var2);
                                    } else {
                                        d(w32Var2, nu3Var);
                                    }
                                }
                            } else if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                int i2 = 0;
                                for (kq3 kq3Var3 = ((ic1) kq3VarM).z; kq3Var3 != null; kq3Var3 = kq3Var3.p) {
                                    if ((kq3Var3.m & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            kq3VarM = kq3Var3;
                                        } else {
                                            if (nu3Var3 == null) {
                                                nu3Var3 = new nu3(0, new kq3[16]);
                                            }
                                            if (kq3VarM != null) {
                                                nu3Var3.b(kq3VarM);
                                                kq3VarM = null;
                                            }
                                            nu3Var3.b(kq3Var3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            kq3VarM = t60.M(nu3Var3);
                        }
                        break;
                    }
                    kq3VarM = kq3VarM.p;
                }
            }
        }
    }

    public static final w32 e(nu3 nu3Var, c15 c15Var, int i) {
        c15 c15VarJ;
        w32 w32Var = null;
        if (i == 3) {
            c15VarJ = c15Var.j((c15Var.c - c15Var.a) + 1.0f, 0.0f);
        } else if (i == 4) {
            c15VarJ = c15Var.j(-((c15Var.c - c15Var.a) + 1.0f), 0.0f);
        } else if (i == 5) {
            c15VarJ = c15Var.j(0.0f, (c15Var.d - c15Var.b) + 1.0f);
        } else {
            if (i != 6) {
                lw.r("This function should only be used for 2-D focus search");
                return null;
            }
            c15VarJ = c15Var.j(0.0f, -((c15Var.d - c15Var.b) + 1.0f));
        }
        Object[] objArr = nu3Var.k;
        int i2 = nu3Var.m;
        for (int i3 = 0; i3 < i2; i3++) {
            w32 w32Var2 = (w32) objArr[i3];
            if (oj8.f(w32Var2)) {
                c15 c15VarC = oj8.c(w32Var2);
                if (j(c15VarC, c15VarJ, c15Var, i)) {
                    w32Var = w32Var2;
                    c15VarJ = c15VarC;
                }
            }
        }
        return w32Var;
    }

    public static final boolean f(w32 w32Var, int i, k82 k82Var) {
        c15 c15Var;
        nu3 nu3Var = new nu3(0, new w32[16]);
        d(w32Var, nu3Var);
        int i2 = nu3Var.m;
        if (i2 <= 1) {
            w32 w32Var2 = (w32) (i2 == 0 ? null : nu3Var.k[0]);
            if (w32Var2 != null) {
                return ((Boolean) k82Var.A(w32Var2)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                c15 c15VarC = oj8.c(w32Var);
                float f = c15VarC.a;
                float f2 = c15VarC.b;
                c15Var = new c15(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    lw.r("This function should only be used for 2-D focus search");
                    return false;
                }
                c15 c15VarC2 = oj8.c(w32Var);
                float f3 = c15VarC2.c;
                float f4 = c15VarC2.d;
                c15Var = new c15(f3, f4, f3, f4);
            }
            w32 w32VarE = e(nu3Var, c15Var, i);
            if (w32VarE != null) {
                return ((Boolean) k82Var.A(w32VarE)).booleanValue();
            }
        }
        return false;
    }

    public static final boolean g(final int i, final p6 p6Var, final w32 w32Var, final c15 c15Var) {
        if (n(i, p6Var, w32Var, c15Var)) {
            return true;
        }
        final w32 w32VarF = ((k32) ((sd) t60.R(w32Var)).getFocusOwner()).f();
        Boolean bool = (Boolean) m98.b(w32Var, i, new k82() { // from class: com.aibrowser.runtime.ii6
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                s30 s30Var = (s30) obj;
                w32 w32Var2 = w32Var;
                if (w32VarF != ((k32) ((sd) t60.R(w32Var2)).getFocusOwner()).f()) {
                    return Boolean.TRUE;
                }
                boolean zN = c98.n(i, p6Var, w32Var2, c15Var);
                Boolean boolValueOf = Boolean.valueOf(zN);
                if (zN || !s30Var.a()) {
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

    public static AutofillValue h(String str) {
        return AutofillValue.forText(d98.c(str));
    }

    public static AutofillValue i(boolean z) {
        return AutofillValue.forToggle(z);
    }

    public static final boolean j(c15 c15Var, c15 c15Var2, c15 c15Var3, int i) {
        if (!k(i, c15Var, c15Var3)) {
            return false;
        }
        if (k(i, c15Var2, c15Var3) && !b(c15Var3, c15Var, c15Var2, i)) {
            return !b(c15Var3, c15Var2, c15Var, i) && l(i, c15Var3, c15Var) < l(i, c15Var3, c15Var2);
        }
        return true;
    }

    public static final boolean k(int i, c15 c15Var, c15 c15Var2) {
        if (i == 3) {
            float f = c15Var2.c;
            float f2 = c15Var2.a;
            float f3 = c15Var.c;
            return (f > f3 || f2 >= f3) && f2 > c15Var.a;
        }
        if (i == 4) {
            float f4 = c15Var2.a;
            float f5 = c15Var2.c;
            float f6 = c15Var.a;
            return (f4 < f6 || f5 <= f6) && f5 < c15Var.c;
        }
        if (i == 5) {
            float f7 = c15Var2.d;
            float f8 = c15Var2.b;
            float f9 = c15Var.d;
            return (f7 > f9 || f8 >= f9) && f8 > c15Var.b;
        }
        if (i != 6) {
            lw.r("This function should only be used for 2-D focus search");
            return false;
        }
        float f10 = c15Var2.b;
        float f11 = c15Var2.d;
        float f12 = c15Var.b;
        return (f10 < f12 || f11 <= f12) && f11 < c15Var.d;
    }

    public static final long l(int i, c15 c15Var, c15 c15Var2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        if (i == 3) {
            f = c15Var.a;
            f2 = c15Var2.c;
        } else if (i == 4) {
            f = c15Var2.a;
            f2 = c15Var.c;
        } else if (i == 5) {
            f = c15Var.b;
            f2 = c15Var2.d;
        } else {
            if (i != 6) {
                lw.r("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = c15Var2.b;
            f2 = c15Var.d;
        }
        float f6 = f - f2;
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        long j = (long) f6;
        if (i == 3 || i == 4) {
            float f7 = c15Var.b;
            f3 = ((c15Var.d - f7) / 2.0f) + f7;
            f4 = c15Var2.b;
            f5 = c15Var2.d;
        } else {
            if (i != 5 && i != 6) {
                lw.r("This function should only be used for 2-D focus search");
                return 0L;
            }
            float f8 = c15Var.a;
            f3 = ((c15Var.c - f8) / 2.0f) + f8;
            f4 = c15Var2.a;
            f5 = c15Var2.c;
        }
        long j2 = (long) (f3 - (((f5 - f4) / 2.0f) + f4));
        return (j2 * j2) + (13 * j * j);
    }

    public static ViewStructure m(ViewStructure viewStructure, int i) {
        return viewStructure.newChild(i);
    }

    public static final boolean n(int i, p6 p6Var, w32 w32Var, c15 c15Var) {
        w32 w32VarE;
        nu3 nu3Var = new nu3(0, new w32[16]);
        if (!w32Var.k.x) {
            rl2.b("visitChildren called on an unattached node");
        }
        nu3 nu3Var2 = new nu3(0, new kq3[16]);
        kq3 kq3Var = w32Var.k;
        kq3 kq3Var2 = kq3Var.p;
        if (kq3Var2 == null) {
            t60.i(nu3Var2, kq3Var);
        } else {
            nu3Var2.b(kq3Var2);
        }
        while (true) {
            int i2 = nu3Var2.m;
            if (i2 == 0) {
                break;
            }
            kq3 kq3VarM = (kq3) nu3Var2.k(i2 - 1);
            if ((kq3VarM.n & 1024) == 0) {
                t60.i(nu3Var2, kq3VarM);
            } else {
                while (kq3VarM != null) {
                    if ((kq3VarM.m & 1024) != 0) {
                        nu3 nu3Var3 = null;
                        while (kq3VarM != null) {
                            if (kq3VarM instanceof w32) {
                                w32 w32Var2 = (w32) kq3VarM;
                                if (w32Var2.x) {
                                    nu3Var.b(w32Var2);
                                }
                            } else if ((kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                                int i3 = 0;
                                for (kq3 kq3Var3 = ((ic1) kq3VarM).z; kq3Var3 != null; kq3Var3 = kq3Var3.p) {
                                    if ((kq3Var3.m & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            kq3VarM = kq3Var3;
                                        } else {
                                            if (nu3Var3 == null) {
                                                nu3Var3 = new nu3(0, new kq3[16]);
                                            }
                                            if (kq3VarM != null) {
                                                nu3Var3.b(kq3VarM);
                                                kq3VarM = null;
                                            }
                                            nu3Var3.b(kq3Var3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            kq3VarM = t60.M(nu3Var3);
                        }
                        break;
                    }
                    kq3VarM = kq3VarM.p;
                }
            }
        }
        while (nu3Var.m != 0 && (w32VarE = e(nu3Var, c15Var, i)) != null) {
            if (w32VarE.g1().a) {
                return ((Boolean) p6Var.A(w32VarE)).booleanValue();
            }
            if (g(i, p6Var, w32VarE, c15Var)) {
                return true;
            }
            nu3Var.j(w32VarE);
        }
        return false;
    }

    public static CharSequence o(AutofillValue autofillValue) {
        return autofillValue.getTextValue();
    }

    public static final Boolean p(int i, p6 p6Var, w32 w32Var, c15 c15Var) {
        int iOrdinal = w32Var.j1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                w32 w32VarE = oj8.e(w32Var);
                if (w32VarE == null) {
                    lw.r("ActiveParent must have a focusedChild");
                    return null;
                }
                int iOrdinal2 = w32VarE.j1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolP = p(i, p6Var, w32VarE, c15Var);
                        if (!qp2.o(boolP, Boolean.FALSE)) {
                            return boolP;
                        }
                        if (c15Var == null) {
                            if (w32VarE.j1() != s32.l) {
                                lw.r("Searching for active node in inactive hierarchy");
                                return null;
                            }
                            w32 w32VarB = oj8.b(w32VarE);
                            if (w32VarB == null) {
                                lw.r("ActiveParent must have a focusedChild");
                                return null;
                            }
                            c15Var = oj8.c(w32VarB);
                        }
                        return Boolean.valueOf(g(i, p6Var, w32Var, c15Var));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            bv1.p();
                            return null;
                        }
                        lw.r("ActiveParent must have a focusedChild");
                        return null;
                    }
                }
                if (c15Var == null) {
                    c15Var = oj8.c(w32VarE);
                }
                return Boolean.valueOf(g(i, p6Var, w32Var, c15Var));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    bv1.p();
                    return null;
                }
                if (w32Var.g1().a) {
                    return (Boolean) p6Var.A(w32Var);
                }
                return c15Var == null ? Boolean.valueOf(f(w32Var, i, p6Var)) : Boolean.valueOf(n(i, p6Var, w32Var, c15Var));
            }
        }
        return Boolean.valueOf(f(w32Var, i, p6Var));
    }
}
