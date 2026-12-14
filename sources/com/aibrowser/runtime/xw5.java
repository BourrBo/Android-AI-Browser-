package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xw5 {
    public static final long a = vp2.l(14);
    public static final long b = vp2.l(0);
    public static final long c = ps0.f;
    public static final db6 d;

    static {
        long j = ps0.b;
        d = j != 16 ? new ct0(j) : cb6.a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0047 A[PHI: r15
  0x0047: PHI (r15v8 com.aibrowser.runtime.w10) = 
  (r15v1 com.aibrowser.runtime.w10)
  (r15v1 com.aibrowser.runtime.w10)
  (r15v1 com.aibrowser.runtime.w10)
  (r15v2 com.aibrowser.runtime.w10)
  (r15v9 com.aibrowser.runtime.w10)
 binds: [B:63:0x00ea, B:57:0x00d6, B:52:0x00c7, B:47:0x00b8, B:13:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0108  */
    /* JADX WARN: Code duplicated, block: B:85:0x012f  */
    public static final ww5 a(ww5 ww5Var, long j, ed0 ed0Var, float f, long j2, k52 k52Var, i52 i52Var, j52 j52Var, h42 h42Var, String str, long j3, w10 w10Var, eb6 eb6Var, qh3 qh3Var, long j4, d76 d76Var, yp5 yp5Var, io4 io4Var, an1 an1Var) {
        w10 w10Var2;
        yp5 yp5Var2;
        io4 io4Var2;
        an1 an1Var2;
        long j5;
        db6 ct0Var;
        j52 j52Var2 = j52Var;
        h42 h42Var2 = h42Var;
        String str2 = str;
        long j6 = j3;
        rc6[] rc6VarArr = qc6.b;
        long j7 = j2 & 1095216660480L;
        if (j7 != 0 && !qc6.a(j2, ww5Var.b)) {
            w10Var2 = w10Var;
            yp5Var2 = yp5Var;
            io4Var2 = io4Var;
            an1Var2 = an1Var;
        } else if (ed0Var != null || j == 16) {
            if ((i52Var != null || i52Var.equals(ww5Var.d)) && ((k52Var == null || k52Var.equals(ww5Var.c)) && ((h42Var2 == null || h42Var2 == ww5Var.f) && (((j6 & 1095216660480L) == 0 || qc6.a(j6, ww5Var.h)) && ((d76Var == null || d76Var.equals(ww5Var.m)) && qp2.o(ed0Var, ww5Var.a.b()) && ((ed0Var == null || f == ww5Var.a.c()) && ((j52Var2 == null || j52Var2.equals(ww5Var.e)) && (str2 == null || str2.equals(ww5Var.g))))))))) {
                if (w10Var != null) {
                    w10Var2 = w10Var;
                    if (w10Var2.equals(ww5Var.i)) {
                    }
                } else {
                    w10Var2 = w10Var;
                }
                if (eb6Var != null || eb6Var.equals(ww5Var.j)) {
                    if (qh3Var != null || qh3Var.equals(ww5Var.k)) {
                        if (j4 != 16) {
                            j5 = ww5Var.l;
                            int i = ps0.h;
                            if (pl6.a(j4, j5)) {
                            }
                            io4Var2 = io4Var;
                            an1Var2 = an1Var;
                        }
                        yp5Var2 = yp5Var;
                        if (yp5Var2 != null || yp5Var2.equals(ww5Var.n)) {
                            io4Var2 = io4Var;
                            if (io4Var2 != null || io4Var2.equals(ww5Var.o)) {
                                an1Var2 = an1Var;
                                if (an1Var2 != null || an1Var2.equals(ww5Var.p)) {
                                    return ww5Var;
                                }
                            }
                        } else {
                            io4Var2 = io4Var;
                        }
                        an1Var2 = an1Var;
                    }
                }
            } else {
                w10Var2 = w10Var;
            }
            yp5Var2 = yp5Var;
            io4Var2 = io4Var;
            an1Var2 = an1Var;
        } else {
            long jA = ww5Var.a.a();
            int i2 = ps0.h;
            if (pl6.a(j, jA)) {
                if (i52Var != null) {
                    if (w10Var != null) {
                        w10Var2 = w10Var;
                        if (w10Var2.equals(ww5Var.i)) {
                            yp5Var2 = yp5Var;
                            io4Var2 = io4Var;
                            an1Var2 = an1Var;
                        }
                    } else {
                        w10Var2 = w10Var;
                    }
                    if (eb6Var != null) {
                    }
                    if (qh3Var != null) {
                    }
                    if (j4 != 16) {
                        j5 = ww5Var.l;
                        int i3 = ps0.h;
                        if (pl6.a(j4, j5)) {
                            yp5Var2 = yp5Var;
                        }
                        io4Var2 = io4Var;
                        an1Var2 = an1Var;
                    }
                    yp5Var2 = yp5Var;
                    if (yp5Var2 != null) {
                    }
                    io4Var2 = io4Var;
                    if (io4Var2 != null) {
                    }
                    an1Var2 = an1Var;
                    if (an1Var2 != null) {
                    }
                    return ww5Var;
                }
                if (w10Var != null) {
                    w10Var2 = w10Var;
                    if (w10Var2.equals(ww5Var.i)) {
                        yp5Var2 = yp5Var;
                        io4Var2 = io4Var;
                        an1Var2 = an1Var;
                    }
                } else {
                    w10Var2 = w10Var;
                }
                if (eb6Var != null) {
                }
                if (qh3Var != null) {
                }
                if (j4 != 16) {
                    j5 = ww5Var.l;
                    int i4 = ps0.h;
                    if (pl6.a(j4, j5)) {
                        yp5Var2 = yp5Var;
                    }
                    io4Var2 = io4Var;
                    an1Var2 = an1Var;
                }
                yp5Var2 = yp5Var;
                if (yp5Var2 != null) {
                }
                io4Var2 = io4Var;
                if (io4Var2 != null) {
                }
                an1Var2 = an1Var;
                if (an1Var2 != null) {
                }
                return ww5Var;
            }
            w10Var2 = w10Var;
            yp5Var2 = yp5Var;
            io4Var2 = io4Var;
            an1Var2 = an1Var;
        }
        cb6 cb6Var = cb6.a;
        if (ed0Var != null) {
            if (ed0Var instanceof lw5) {
                long jZ = ip2.z(f, ((lw5) ed0Var).a);
                if (jZ != 16) {
                    ct0Var = new ct0(jZ);
                } else {
                    ct0Var = cb6Var;
                }
            } else {
                if (!(ed0Var instanceof wp5)) {
                    lw.q();
                    return null;
                }
                ct0Var = new gd0((wp5) ed0Var, f);
            }
        } else if (j != 16) {
            ct0Var = new ct0(j);
        } else {
            ct0Var = cb6Var;
        }
        db6 db6Var = ww5Var.a;
        db6Var.getClass();
        boolean z = ct0Var instanceof gd0;
        if (z && (db6Var instanceof gd0)) {
            gd0 gd0Var = (gd0) ct0Var;
            wp5 wp5Var = gd0Var.a;
            float f2 = gd0Var.b;
            if (Float.isNaN(f2)) {
                f2 = ((gd0) db6Var).b;
            }
            ct0Var = new gd0(wp5Var, f2);
        } else if ((!z || (db6Var instanceof gd0)) && ((!z && (db6Var instanceof gd0)) || ct0Var.equals(cb6Var))) {
            ct0Var = db6Var;
        }
        if (h42Var2 == null) {
            h42Var2 = ww5Var.f;
        }
        long j8 = j7 == 0 ? ww5Var.b : j2;
        k52 k52Var2 = k52Var == null ? ww5Var.c : k52Var;
        i52 i52Var2 = i52Var == null ? ww5Var.d : i52Var;
        if (j52Var2 == null) {
            j52Var2 = ww5Var.e;
        }
        if (str2 == null) {
            str2 = ww5Var.g;
        }
        if ((j6 & 1095216660480L) == 0) {
            j6 = ww5Var.h;
        }
        if (w10Var2 == null) {
            w10Var2 = ww5Var.i;
        }
        eb6 eb6Var2 = eb6Var == null ? ww5Var.j : eb6Var;
        long j9 = j8;
        qh3 qh3Var2 = qh3Var == null ? ww5Var.k : qh3Var;
        long j10 = j4 != 16 ? j4 : ww5Var.l;
        d76 d76Var2 = d76Var == null ? ww5Var.m : d76Var;
        yp5 yp5Var3 = yp5Var2 == null ? ww5Var.n : yp5Var2;
        io4 io4Var3 = ww5Var.o;
        if (io4Var3 == null) {
            io4Var3 = io4Var2;
        }
        if (an1Var2 == null) {
            an1Var2 = ww5Var.p;
        }
        return new ww5(ct0Var, j9, k52Var2, i52Var2, j52Var2, h42Var2, str2, j6, w10Var2, eb6Var2, qh3Var2, j10, d76Var2, yp5Var3, io4Var3, an1Var2);
    }

    public static final Object b(Object obj, Object obj2, float f) {
        return ((double) f) < 0.5d ? obj : obj2;
    }

    public static final long c(float f, long j, long j2) {
        rc6[] rc6VarArr = qc6.b;
        long j3 = j & 1095216660480L;
        if (j3 != 0) {
            long j4 = 1095216660480L & j2;
            if (j4 != 0) {
                if (j3 == 0 || j4 == 0) {
                    tl2.a("Cannot perform operation for Unspecified type.");
                }
                if (!rc6.a(qc6.b(j), qc6.b(j2))) {
                    tl2.a("Cannot perform operation for " + rc6.b(qc6.b(j)) + " and " + rc6.b(qc6.b(j2)));
                }
                return vp2.t(qu2.x(qc6.c(j), qc6.c(j2), f), j3);
            }
        }
        return ((qc6) b(new qc6(j), new qc6(j2), f)).a;
    }
}
