package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ym7 {
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:27:0x0044  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:73:0x0108  */
    /* JADX WARN: Code duplicated, block: B:74:0x010b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0114  */
    /* JADX WARN: Code duplicated, block: B:82:0x0152  */
    /* JADX WARN: Code duplicated, block: B:85:0x0161  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public static final void a(final z72 z72Var, lq3 lq3Var, boolean z, hi2 hi2Var, bq5 bq5Var, final o82 o82Var, z92 z92Var, final int i, final int i2) {
        int i3;
        lq3 lq3Var2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        boolean z3;
        final hi2 hi2Var2;
        final lq3 lq3Var3;
        final boolean z4;
        final bq5 bq5Var2;
        s05 s05VarR;
        lq3 lq3Var4;
        long j;
        us0 us0Var;
        hi2 hi2Var3;
        long j2;
        long j3;
        long jB;
        long j4;
        int i7;
        bq5 bq5VarA;
        lq3 lq3Var5;
        boolean z5;
        int i8;
        z92Var.X(1413012038);
        if ((i & 6) == 0) {
            i3 = (z92Var.h(z72Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                lq3Var2 = lq3Var;
                i3 |= z92Var.f(lq3Var2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (z92Var.g(z2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    i3 |= 1024;
                }
                i6 = i3 | 24576;
                if ((196608 & i) == 0) {
                    i6 = 90112 | i3;
                }
                if ((1572864 & i) != 0) {
                    if (z92Var.h(o82Var)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i6 |= i8;
                }
                if ((599187 & i6) != 599186) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z92Var.N(i6 & 1, z3)) {
                    z92Var.S();
                    if ((i & 1) != 0 || z92Var.x()) {
                        if (i9 != 0) {
                            lq3Var4 = iq3.k;
                        } else {
                            lq3Var4 = lq3Var2;
                        }
                        boolean z6 = i4 == 0 ? z2 : true;
                        j = ((ps0) z92Var.j(e01.a)).a;
                        us0Var = (us0) z92Var.j(ws0.a);
                        hi2Var3 = us0Var.g0;
                        if (hi2Var3 == null) {
                            long j5 = ps0.f;
                            hi2Var3 = new hi2(j5, j, j5, ps0.b(0.38f, j));
                            j2 = j;
                            us0Var.g0 = hi2Var3;
                        } else {
                            j2 = j;
                        }
                        j3 = hi2Var3.b;
                        if (!pl6.a(j3, j2)) {
                            jB = ps0.b(0.38f, j2);
                            long j6 = hi2Var3.a;
                            long j7 = hi2Var3.c;
                            if (j2 != 16) {
                                j4 = j2;
                            } else {
                                j4 = j3;
                            }
                            if (jB == 16) {
                                jB = hi2Var3.d;
                            }
                            hi2Var3 = new hi2(j6, j4, j7, jB);
                        }
                        i7 = i6 & (-465921);
                        bq5VarA = hq5.a(he.O, z92Var);
                        lq3Var5 = lq3Var4;
                        hi2Var2 = hi2Var3;
                        z5 = z6;
                    } else {
                        z92Var.Q();
                        hi2Var2 = hi2Var;
                        i7 = i6 & (-465921);
                        lq3Var5 = lq3Var2;
                        z5 = z2;
                        bq5VarA = bq5Var;
                    }
                    z92Var.q();
                    int i10 = i7 << 3;
                    b(lq3Var5, z72Var, z5, bq5VarA, hi2Var2, o82Var, z92Var, ((i7 >> 3) & 14) | (i10 & 112) | (i7 & 896) | (i10 & 458752) | (i7 & 3670016));
                    bq5Var2 = bq5VarA;
                    z4 = z5;
                    lq3Var3 = lq3Var5;
                } else {
                    z92Var.Q();
                    hi2Var2 = hi2Var;
                    lq3Var3 = lq3Var2;
                    z4 = z2;
                    bq5Var2 = bq5Var;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ii2
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            ym7.a(z72Var, lq3Var3, z4, hi2Var2, bq5Var2, o82Var, (z92) obj, hw2.z(i | 1), i2);
                            return nm6.a;
                        }
                    };
                }
            }
            i3 |= 384;
            z2 = z;
            if ((i & 3072) == 0) {
                i3 |= 1024;
            }
            i6 = i3 | 24576;
            if ((196608 & i) == 0) {
                i6 = 90112 | i3;
            }
            if ((1572864 & i) != 0) {
                if (z92Var.h(o82Var)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i6 |= i8;
            }
            if ((599187 & i6) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z92Var.N(i6 & 1, z3)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if (i4 == 0) {
                    }
                    j = ((ps0) z92Var.j(e01.a)).a;
                    us0Var = (us0) z92Var.j(ws0.a);
                    hi2Var3 = us0Var.g0;
                    if (hi2Var3 == null) {
                        long j8 = ps0.f;
                        hi2Var3 = new hi2(j8, j, j8, ps0.b(0.38f, j));
                        j2 = j;
                        us0Var.g0 = hi2Var3;
                    } else {
                        j2 = j;
                    }
                    j3 = hi2Var3.b;
                    if (!pl6.a(j3, j2)) {
                        jB = ps0.b(0.38f, j2);
                        long j9 = hi2Var3.a;
                        long j10 = hi2Var3.c;
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jB == 16) {
                            jB = hi2Var3.d;
                        }
                        hi2Var3 = new hi2(j9, j4, j10, jB);
                    }
                    i7 = i6 & (-465921);
                    bq5VarA = hq5.a(he.O, z92Var);
                    lq3Var5 = lq3Var4;
                    hi2Var2 = hi2Var3;
                    z5 = z6;
                } else {
                    if (i9 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if (i4 == 0) {
                    }
                    j = ((ps0) z92Var.j(e01.a)).a;
                    us0Var = (us0) z92Var.j(ws0.a);
                    hi2Var3 = us0Var.g0;
                    if (hi2Var3 == null) {
                        long j11 = ps0.f;
                        hi2Var3 = new hi2(j11, j, j11, ps0.b(0.38f, j));
                        j2 = j;
                        us0Var.g0 = hi2Var3;
                    } else {
                        j2 = j;
                    }
                    j3 = hi2Var3.b;
                    if (!pl6.a(j3, j2)) {
                        jB = ps0.b(0.38f, j2);
                        long j12 = hi2Var3.a;
                        long j13 = hi2Var3.c;
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jB == 16) {
                            jB = hi2Var3.d;
                        }
                        hi2Var3 = new hi2(j12, j4, j13, jB);
                    }
                    i7 = i6 & (-465921);
                    bq5VarA = hq5.a(he.O, z92Var);
                    lq3Var5 = lq3Var4;
                    hi2Var2 = hi2Var3;
                    z5 = z6;
                }
                z92Var.q();
                int i11 = i7 << 3;
                b(lq3Var5, z72Var, z5, bq5VarA, hi2Var2, o82Var, z92Var, ((i7 >> 3) & 14) | (i11 & 112) | (i7 & 896) | (i11 & 458752) | (i7 & 3670016));
                bq5Var2 = bq5VarA;
                z4 = z5;
                lq3Var3 = lq3Var5;
            } else {
                z92Var.Q();
                hi2Var2 = hi2Var;
                lq3Var3 = lq3Var2;
                z4 = z2;
                bq5Var2 = bq5Var;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ii2
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ym7.a(z72Var, lq3Var3, z4, hi2Var2, bq5Var2, o82Var, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i3 |= 48;
        lq3Var2 = lq3Var;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (z92Var.g(z2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                i3 |= 1024;
            }
            i6 = i3 | 24576;
            if ((196608 & i) == 0) {
                i6 = 90112 | i3;
            }
            if ((1572864 & i) != 0) {
                if (z92Var.h(o82Var)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i6 |= i8;
            }
            if ((599187 & i6) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z92Var.N(i6 & 1, z3)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if (i4 == 0) {
                    }
                    j = ((ps0) z92Var.j(e01.a)).a;
                    us0Var = (us0) z92Var.j(ws0.a);
                    hi2Var3 = us0Var.g0;
                    if (hi2Var3 == null) {
                        long j14 = ps0.f;
                        hi2Var3 = new hi2(j14, j, j14, ps0.b(0.38f, j));
                        j2 = j;
                        us0Var.g0 = hi2Var3;
                    } else {
                        j2 = j;
                    }
                    j3 = hi2Var3.b;
                    if (!pl6.a(j3, j2)) {
                        jB = ps0.b(0.38f, j2);
                        long j15 = hi2Var3.a;
                        long j16 = hi2Var3.c;
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jB == 16) {
                            jB = hi2Var3.d;
                        }
                        hi2Var3 = new hi2(j15, j4, j16, jB);
                    }
                    i7 = i6 & (-465921);
                    bq5VarA = hq5.a(he.O, z92Var);
                    lq3Var5 = lq3Var4;
                    hi2Var2 = hi2Var3;
                    z5 = z6;
                } else {
                    if (i9 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if (i4 == 0) {
                    }
                    j = ((ps0) z92Var.j(e01.a)).a;
                    us0Var = (us0) z92Var.j(ws0.a);
                    hi2Var3 = us0Var.g0;
                    if (hi2Var3 == null) {
                        long j17 = ps0.f;
                        hi2Var3 = new hi2(j17, j, j17, ps0.b(0.38f, j));
                        j2 = j;
                        us0Var.g0 = hi2Var3;
                    } else {
                        j2 = j;
                    }
                    j3 = hi2Var3.b;
                    if (!pl6.a(j3, j2)) {
                        jB = ps0.b(0.38f, j2);
                        long j18 = hi2Var3.a;
                        long j19 = hi2Var3.c;
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jB == 16) {
                            jB = hi2Var3.d;
                        }
                        hi2Var3 = new hi2(j18, j4, j19, jB);
                    }
                    i7 = i6 & (-465921);
                    bq5VarA = hq5.a(he.O, z92Var);
                    lq3Var5 = lq3Var4;
                    hi2Var2 = hi2Var3;
                    z5 = z6;
                }
                z92Var.q();
                int i12 = i7 << 3;
                b(lq3Var5, z72Var, z5, bq5VarA, hi2Var2, o82Var, z92Var, ((i7 >> 3) & 14) | (i12 & 112) | (i7 & 896) | (i12 & 458752) | (i7 & 3670016));
                bq5Var2 = bq5VarA;
                z4 = z5;
                lq3Var3 = lq3Var5;
            } else {
                z92Var.Q();
                hi2Var2 = hi2Var;
                lq3Var3 = lq3Var2;
                z4 = z2;
                bq5Var2 = bq5Var;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ii2
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ym7.a(z72Var, lq3Var3, z4, hi2Var2, bq5Var2, o82Var, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            i3 |= 1024;
        }
        i6 = i3 | 24576;
        if ((196608 & i) == 0) {
            i6 = 90112 | i3;
        }
        if ((1572864 & i) != 0) {
            if (z92Var.h(o82Var)) {
                i8 = 1048576;
            } else {
                i8 = 524288;
            }
            i6 |= i8;
        }
        if ((599187 & i6) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z92Var.N(i6 & 1, z3)) {
            z92Var.S();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    lq3Var4 = iq3.k;
                } else {
                    lq3Var4 = lq3Var2;
                }
                if (i4 == 0) {
                }
                j = ((ps0) z92Var.j(e01.a)).a;
                us0Var = (us0) z92Var.j(ws0.a);
                hi2Var3 = us0Var.g0;
                if (hi2Var3 == null) {
                    long j110 = ps0.f;
                    hi2Var3 = new hi2(j110, j, j110, ps0.b(0.38f, j));
                    j2 = j;
                    us0Var.g0 = hi2Var3;
                } else {
                    j2 = j;
                }
                j3 = hi2Var3.b;
                if (!pl6.a(j3, j2)) {
                    jB = ps0.b(0.38f, j2);
                    long j111 = hi2Var3.a;
                    long j112 = hi2Var3.c;
                    if (j2 != 16) {
                        j4 = j2;
                    } else {
                        j4 = j3;
                    }
                    if (jB == 16) {
                        jB = hi2Var3.d;
                    }
                    hi2Var3 = new hi2(j111, j4, j112, jB);
                }
                i7 = i6 & (-465921);
                bq5VarA = hq5.a(he.O, z92Var);
                lq3Var5 = lq3Var4;
                hi2Var2 = hi2Var3;
                z5 = z6;
            } else {
                if (i9 != 0) {
                    lq3Var4 = iq3.k;
                } else {
                    lq3Var4 = lq3Var2;
                }
                if (i4 == 0) {
                }
                j = ((ps0) z92Var.j(e01.a)).a;
                us0Var = (us0) z92Var.j(ws0.a);
                hi2Var3 = us0Var.g0;
                if (hi2Var3 == null) {
                    long j113 = ps0.f;
                    hi2Var3 = new hi2(j113, j, j113, ps0.b(0.38f, j));
                    j2 = j;
                    us0Var.g0 = hi2Var3;
                } else {
                    j2 = j;
                }
                j3 = hi2Var3.b;
                if (!pl6.a(j3, j2)) {
                    jB = ps0.b(0.38f, j2);
                    long j114 = hi2Var3.a;
                    long j115 = hi2Var3.c;
                    if (j2 != 16) {
                        j4 = j2;
                    } else {
                        j4 = j3;
                    }
                    if (jB == 16) {
                        jB = hi2Var3.d;
                    }
                    hi2Var3 = new hi2(j114, j4, j115, jB);
                }
                i7 = i6 & (-465921);
                bq5VarA = hq5.a(he.O, z92Var);
                lq3Var5 = lq3Var4;
                hi2Var2 = hi2Var3;
                z5 = z6;
            }
            z92Var.q();
            int i13 = i7 << 3;
            b(lq3Var5, z72Var, z5, bq5VarA, hi2Var2, o82Var, z92Var, ((i7 >> 3) & 14) | (i13 & 112) | (i7 & 896) | (i13 & 458752) | (i7 & 3670016));
            bq5Var2 = bq5VarA;
            z4 = z5;
            lq3Var3 = lq3Var5;
        } else {
            z92Var.Q();
            hi2Var2 = hi2Var;
            lq3Var3 = lq3Var2;
            z4 = z2;
            bq5Var2 = bq5Var;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ii2
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ym7.a(z72Var, lq3Var3, z4, hi2Var2, bq5Var2, o82Var, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(lq3 lq3Var, z72 z72Var, boolean z, bq5 bq5Var, hi2 hi2Var, o82 o82Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-1134296466);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(z72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.f(bq5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.f(hi2Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= z92Var.f(null) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= z92Var.h(o82Var) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (z92Var.N(i3 & 1, (599187 & i3) != 599186)) {
            z92Var.W(977045485);
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new gt3();
                z92Var.g0(objK);
            }
            gt3 gt3Var = (gt3) objK;
            z92Var.p(false);
            fg2 fg2Var = po2.a;
            lq3 lq3VarY0 = lq3Var.y0(ap3.k);
            float f = he.P;
            long jC = he.c(he.Q + f + f, 40.0f);
            zy1 zy1Var = qt5.a;
            lq3 lq3VarQ = y75.q(qp2.w(y75.n(he.o(qt5.i(lq3VarY0, yk1.b(jC), yk1.a(jC)), bq5Var), z ? hi2Var.a : hi2Var.c, bq5Var), gt3Var, i75.a(false, 0.0f, 7), z, new l75(0), z72Var, 8));
            am3 am3VarC = g70.c(lr0.p, false);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarQ);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3VarC);
            qu2.M(wz7.o, z92Var, zl4VarL);
            tv0 tv0Var = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var);
            }
            qu2.M(wz7.n, z92Var, lq3VarD0);
            b91.f(e01.a.a(new ps0(z ? hi2Var.b : hi2Var.d)), o82Var, z92Var, ((i3 >> 15) & 112) | 8);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g30(lq3Var, z72Var, z, bq5Var, hi2Var, o82Var, i);
        }
    }

    public static dq0 c(Class cls) {
        int i = 0;
        while (cls.isArray()) {
            i++;
            cls = cls.getComponentType();
            cls.getClass();
        }
        if (!cls.isPrimitive()) {
            aq0 aq0VarA = p15.a(cls);
            String str = os2.a;
            aq0 aq0VarG = os2.g(aq0VarA.a());
            if (aq0VarG != null) {
                aq0VarA = aq0VarG;
            }
            return new dq0(aq0VarA, i);
        }
        if (cls.equals(Void.TYPE)) {
            c62 c62VarI = dy5.d.i();
            return new dq0(new aq0(c62VarI.b(), c62VarI.a.g()), i);
        }
        mt4 mt4VarC = cx2.b(cls.getName()).c();
        mt4VarC.getClass();
        if (i > 0) {
            c62 c62Var = (c62) mt4VarC.n.getValue();
            c62Var.getClass();
            return new dq0(new aq0(c62Var.b(), c62Var.a.g()), i - 1);
        }
        c62 c62Var2 = (c62) mt4VarC.m.getValue();
        c62Var2.getClass();
        return new dq0(new aq0(c62Var2.b(), c62Var2.a.g()), i);
    }

    public static void d(m33 m33Var, Annotation annotation) {
        Class clsM = hw2.m(hw2.j(annotation));
        k33 k33VarA = m33Var.a(p15.a(clsM), new o15(annotation));
        if (k33VarA != null) {
            e(k33VarA, annotation, clsM);
        }
    }

    public static void e(k33 k33Var, Annotation annotation, Class cls) {
        Method[] declaredMethods = cls.getDeclaredMethods();
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            try {
                Object objInvoke = method.invoke(annotation, null);
                objInvoke.getClass();
                cv3 cv3VarE = cv3.e(method.getName());
                Class<?> enclosingClass = objInvoke.getClass();
                if (enclosingClass.equals(Class.class)) {
                    k33Var.k(cv3VarE, c((Class) objInvoke));
                } else if (y25.a.contains(enclosingClass)) {
                    k33Var.h(cv3VarE, objInvoke);
                } else {
                    List list = p15.a;
                    if (Enum.class.isAssignableFrom(enclosingClass)) {
                        if (!enclosingClass.isEnum()) {
                            enclosingClass = enclosingClass.getEnclosingClass();
                        }
                        enclosingClass.getClass();
                        k33Var.n(cv3VarE, p15.a(enclosingClass), cv3.e(((Enum) objInvoke).name()));
                    } else if (Annotation.class.isAssignableFrom(enclosingClass)) {
                        Class<?>[] interfaces = enclosingClass.getInterfaces();
                        interfaces.getClass();
                        Class cls2 = (Class) ix.X0(interfaces);
                        cls2.getClass();
                        k33 k33VarF = k33Var.f(p15.a(cls2), cv3VarE);
                        if (k33VarF != null) {
                            e(k33VarF, (Annotation) objInvoke, cls2);
                        }
                    } else {
                        if (!enclosingClass.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + objInvoke);
                        }
                        l33 l33VarL = k33Var.l(cv3VarE);
                        if (l33VarL != null) {
                            Class<?> componentType = enclosingClass.getComponentType();
                            if (componentType.isEnum()) {
                                aq0 aq0VarA = p15.a(componentType);
                                for (Object obj : (Object[]) objInvoke) {
                                    obj.getClass();
                                    l33VarL.j(aq0VarA, cv3.e(((Enum) obj).name()));
                                }
                            } else if (componentType.equals(Class.class)) {
                                for (Object obj2 : (Object[]) objInvoke) {
                                    obj2.getClass();
                                    l33VarL.g(c((Class) obj2));
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                for (Object obj3 : (Object[]) objInvoke) {
                                    k33 k33VarI = l33VarL.i(p15.a(componentType));
                                    if (k33VarI != null) {
                                        obj3.getClass();
                                        e(k33VarI, (Annotation) obj3, componentType);
                                    }
                                }
                            } else {
                                for (Object obj4 : (Object[]) objInvoke) {
                                    l33VarL.e(obj4);
                                }
                            }
                            l33VarL.b();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        k33Var.b();
    }
}
