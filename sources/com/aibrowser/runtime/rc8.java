package com.aibrowser.runtime;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rc8 {
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:65:0x0124  */
    /* JADX WARN: Code duplicated, block: B:66:0x0127  */
    /* JADX WARN: Code duplicated, block: B:68:0x012b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0135  */
    /* JADX WARN: Code duplicated, block: B:71:0x0137  */
    /* JADX WARN: Code duplicated, block: B:74:0x013c  */
    /* JADX WARN: Code duplicated, block: B:75:0x013f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0149  */
    /* JADX WARN: Code duplicated, block: B:80:0x014d  */
    /* JADX WARN: Code duplicated, block: B:83:0x015d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0192  */
    /* JADX WARN: Code duplicated, block: B:88:0x019f  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void a(final boolean z, final k82 k82Var, lq3 lq3Var, boolean z2, no0 no0Var, z92 z92Var, final int i, final int i2) {
        int i3;
        lq3 lq3Var2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        boolean z4;
        final no0 no0Var2;
        final lq3 lq3Var3;
        final boolean z5;
        s05 s05VarR;
        us0 us0Var;
        no0 no0Var3;
        int i7;
        ke6 ke6Var;
        z72 z72Var;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objK;
        z92Var.X(-1406741137);
        if ((i & 6) == 0) {
            i3 = (z92Var.g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var.h(k82Var) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                lq3Var2 = lq3Var;
                i3 |= z92Var.f(lq3Var2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z3 = z2;
                    if (z92Var.g(z3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    i3 |= 8192;
                }
                i6 = i3 | 196608;
                if ((74899 & i6) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z92Var.N(i6 & 1, z4)) {
                    z92Var.S();
                    if ((i & 1) != 0 || z92Var.x()) {
                        if (i8 != 0) {
                            lq3Var2 = iq3.k;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        us0Var = (us0) z92Var.j(ws0.a);
                        no0Var3 = us0Var.f0;
                        if (no0Var3 == null) {
                            long jD = ws0.d(us0Var, qo0.c);
                            long j = ps0.f;
                            vs0 vs0Var = qo0.a;
                            long jD2 = ws0.d(us0Var, vs0Var);
                            vs0 vs0Var2 = qo0.b;
                            no0Var3 = new no0(jD, j, jD2, j, ps0.b(0.38f, ws0.d(us0Var, vs0Var2)), j, ps0.b(0.38f, ws0.d(us0Var, vs0Var2)), ws0.d(us0Var, vs0Var), ws0.d(us0Var, qo0.f), ps0.b(0.38f, ws0.d(us0Var, vs0Var2)), ps0.b(0.38f, ws0.d(us0Var, qo0.e)), ps0.b(0.38f, ws0.d(us0Var, vs0Var2)));
                            us0Var.f0 = no0Var3;
                        }
                        i7 = i6 & (-57345);
                    } else {
                        z92Var.Q();
                        i7 = i6 & (-57345);
                        no0Var3 = no0Var;
                    }
                    z92Var.q();
                    float fFloor = (float) Math.floor(((wc1) z92Var.j(ay0.h)).m0(2.0f));
                    if (z) {
                        ke6Var = ke6.k;
                    } else {
                        ke6Var = ke6.l;
                    }
                    if (k82Var != null) {
                        z92Var.W(2066152950);
                        if ((i7 & 112) == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if ((i7 & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z6 | z7;
                        objK = z92Var.K();
                        if (z8 || objK == dx0.a) {
                            objK = new lt(k82Var, z, (byte) 2);
                            z92Var.g0(objK);
                        }
                        z72Var = (z72) objK;
                        z92Var.p(false);
                    } else {
                        z92Var.W(2066218639);
                        z92Var.p(false);
                        z72Var = null;
                    }
                    z72 z72Var2 = z72Var;
                    lq3 lq3Var4 = lq3Var2;
                    boolean z9 = z3;
                    c(ke6Var, z72Var2, new r06(fFloor, 0.0f, 2, 0, 26), new r06(fFloor, 0.0f, 0, 0, 30), lq3Var4, z9, no0Var3, z92Var, (i7 << 6) & 33546240);
                    lq3Var3 = lq3Var4;
                    z5 = z9;
                    no0Var2 = no0Var3;
                } else {
                    z92Var.Q();
                    no0Var2 = no0Var;
                    lq3Var3 = lq3Var2;
                    z5 = z3;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.oo0
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            rc8.a(z, k82Var, lq3Var3, z5, no0Var2, (z92) obj, hw2.z(i | 1), i2);
                            return nm6.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            z3 = z2;
            if ((i & 24576) == 0) {
                i3 |= 8192;
            }
            i6 = i3 | 196608;
            if ((74899 & i6) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z92Var.N(i6 & 1, z4)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        lq3Var2 = iq3.k;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    us0Var = (us0) z92Var.j(ws0.a);
                    no0Var3 = us0Var.f0;
                    if (no0Var3 == null) {
                        long jD3 = ws0.d(us0Var, qo0.c);
                        long j2 = ps0.f;
                        vs0 vs0Var3 = qo0.a;
                        long jD4 = ws0.d(us0Var, vs0Var3);
                        vs0 vs0Var4 = qo0.b;
                        no0Var3 = new no0(jD3, j2, jD4, j2, ps0.b(0.38f, ws0.d(us0Var, vs0Var4)), j2, ps0.b(0.38f, ws0.d(us0Var, vs0Var4)), ws0.d(us0Var, vs0Var3), ws0.d(us0Var, qo0.f), ps0.b(0.38f, ws0.d(us0Var, vs0Var4)), ps0.b(0.38f, ws0.d(us0Var, qo0.e)), ps0.b(0.38f, ws0.d(us0Var, vs0Var4)));
                        us0Var.f0 = no0Var3;
                    }
                    i7 = i6 & (-57345);
                } else {
                    if (i8 != 0) {
                        lq3Var2 = iq3.k;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    us0Var = (us0) z92Var.j(ws0.a);
                    no0Var3 = us0Var.f0;
                    if (no0Var3 == null) {
                        long jD5 = ws0.d(us0Var, qo0.c);
                        long j3 = ps0.f;
                        vs0 vs0Var5 = qo0.a;
                        long jD6 = ws0.d(us0Var, vs0Var5);
                        vs0 vs0Var6 = qo0.b;
                        no0Var3 = new no0(jD5, j3, jD6, j3, ps0.b(0.38f, ws0.d(us0Var, vs0Var6)), j3, ps0.b(0.38f, ws0.d(us0Var, vs0Var6)), ws0.d(us0Var, vs0Var5), ws0.d(us0Var, qo0.f), ps0.b(0.38f, ws0.d(us0Var, vs0Var6)), ps0.b(0.38f, ws0.d(us0Var, qo0.e)), ps0.b(0.38f, ws0.d(us0Var, vs0Var6)));
                        us0Var.f0 = no0Var3;
                    }
                    i7 = i6 & (-57345);
                }
                z92Var.q();
                float fFloor2 = (float) Math.floor(((wc1) z92Var.j(ay0.h)).m0(2.0f));
                if (z) {
                    ke6Var = ke6.k;
                } else {
                    ke6Var = ke6.l;
                }
                if (k82Var != null) {
                    z92Var.W(2066152950);
                    if ((i7 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if ((i7 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z6 | z7;
                    objK = z92Var.K();
                    if (z8) {
                        objK = new lt(k82Var, z, (byte) 2);
                        z92Var.g0(objK);
                    } else {
                        objK = new lt(k82Var, z, (byte) 2);
                        z92Var.g0(objK);
                    }
                    z72Var = (z72) objK;
                    z92Var.p(false);
                } else {
                    z92Var.W(2066218639);
                    z92Var.p(false);
                    z72Var = null;
                }
                z72 z72Var3 = z72Var;
                lq3 lq3Var5 = lq3Var2;
                boolean z10 = z3;
                c(ke6Var, z72Var3, new r06(fFloor2, 0.0f, 2, 0, 26), new r06(fFloor2, 0.0f, 0, 0, 30), lq3Var5, z10, no0Var3, z92Var, (i7 << 6) & 33546240);
                lq3Var3 = lq3Var5;
                z5 = z10;
                no0Var2 = no0Var3;
            } else {
                z92Var.Q();
                no0Var2 = no0Var;
                lq3Var3 = lq3Var2;
                z5 = z3;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.oo0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rc8.a(z, k82Var, lq3Var3, z5, no0Var2, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i3 |= 384;
        lq3Var2 = lq3Var;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                if (z92Var.g(z3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                i3 |= 8192;
            }
            i6 = i3 | 196608;
            if ((74899 & i6) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z92Var.N(i6 & 1, z4)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        lq3Var2 = iq3.k;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    us0Var = (us0) z92Var.j(ws0.a);
                    no0Var3 = us0Var.f0;
                    if (no0Var3 == null) {
                        long jD7 = ws0.d(us0Var, qo0.c);
                        long j4 = ps0.f;
                        vs0 vs0Var7 = qo0.a;
                        long jD8 = ws0.d(us0Var, vs0Var7);
                        vs0 vs0Var8 = qo0.b;
                        no0Var3 = new no0(jD7, j4, jD8, j4, ps0.b(0.38f, ws0.d(us0Var, vs0Var8)), j4, ps0.b(0.38f, ws0.d(us0Var, vs0Var8)), ws0.d(us0Var, vs0Var7), ws0.d(us0Var, qo0.f), ps0.b(0.38f, ws0.d(us0Var, vs0Var8)), ps0.b(0.38f, ws0.d(us0Var, qo0.e)), ps0.b(0.38f, ws0.d(us0Var, vs0Var8)));
                        us0Var.f0 = no0Var3;
                    }
                    i7 = i6 & (-57345);
                } else {
                    if (i8 != 0) {
                        lq3Var2 = iq3.k;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    us0Var = (us0) z92Var.j(ws0.a);
                    no0Var3 = us0Var.f0;
                    if (no0Var3 == null) {
                        long jD9 = ws0.d(us0Var, qo0.c);
                        long j5 = ps0.f;
                        vs0 vs0Var9 = qo0.a;
                        long jD10 = ws0.d(us0Var, vs0Var9);
                        vs0 vs0Var10 = qo0.b;
                        no0Var3 = new no0(jD9, j5, jD10, j5, ps0.b(0.38f, ws0.d(us0Var, vs0Var10)), j5, ps0.b(0.38f, ws0.d(us0Var, vs0Var10)), ws0.d(us0Var, vs0Var9), ws0.d(us0Var, qo0.f), ps0.b(0.38f, ws0.d(us0Var, vs0Var10)), ps0.b(0.38f, ws0.d(us0Var, qo0.e)), ps0.b(0.38f, ws0.d(us0Var, vs0Var10)));
                        us0Var.f0 = no0Var3;
                    }
                    i7 = i6 & (-57345);
                }
                z92Var.q();
                float fFloor3 = (float) Math.floor(((wc1) z92Var.j(ay0.h)).m0(2.0f));
                if (z) {
                    ke6Var = ke6.k;
                } else {
                    ke6Var = ke6.l;
                }
                if (k82Var != null) {
                    z92Var.W(2066152950);
                    if ((i7 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if ((i7 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z6 | z7;
                    objK = z92Var.K();
                    if (z8) {
                        objK = new lt(k82Var, z, (byte) 2);
                        z92Var.g0(objK);
                    } else {
                        objK = new lt(k82Var, z, (byte) 2);
                        z92Var.g0(objK);
                    }
                    z72Var = (z72) objK;
                    z92Var.p(false);
                } else {
                    z92Var.W(2066218639);
                    z92Var.p(false);
                    z72Var = null;
                }
                z72 z72Var4 = z72Var;
                lq3 lq3Var6 = lq3Var2;
                boolean z11 = z3;
                c(ke6Var, z72Var4, new r06(fFloor3, 0.0f, 2, 0, 26), new r06(fFloor3, 0.0f, 0, 0, 30), lq3Var6, z11, no0Var3, z92Var, (i7 << 6) & 33546240);
                lq3Var3 = lq3Var6;
                z5 = z11;
                no0Var2 = no0Var3;
            } else {
                z92Var.Q();
                no0Var2 = no0Var;
                lq3Var3 = lq3Var2;
                z5 = z3;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.oo0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rc8.a(z, k82Var, lq3Var3, z5, no0Var2, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i3 |= 3072;
        z3 = z2;
        if ((i & 24576) == 0) {
            i3 |= 8192;
        }
        i6 = i3 | 196608;
        if ((74899 & i6) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z92Var.N(i6 & 1, z4)) {
            z92Var.S();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    lq3Var2 = iq3.k;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                us0Var = (us0) z92Var.j(ws0.a);
                no0Var3 = us0Var.f0;
                if (no0Var3 == null) {
                    long jD11 = ws0.d(us0Var, qo0.c);
                    long j6 = ps0.f;
                    vs0 vs0Var11 = qo0.a;
                    long jD12 = ws0.d(us0Var, vs0Var11);
                    vs0 vs0Var12 = qo0.b;
                    no0Var3 = new no0(jD11, j6, jD12, j6, ps0.b(0.38f, ws0.d(us0Var, vs0Var12)), j6, ps0.b(0.38f, ws0.d(us0Var, vs0Var12)), ws0.d(us0Var, vs0Var11), ws0.d(us0Var, qo0.f), ps0.b(0.38f, ws0.d(us0Var, vs0Var12)), ps0.b(0.38f, ws0.d(us0Var, qo0.e)), ps0.b(0.38f, ws0.d(us0Var, vs0Var12)));
                    us0Var.f0 = no0Var3;
                }
                i7 = i6 & (-57345);
            } else {
                if (i8 != 0) {
                    lq3Var2 = iq3.k;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                us0Var = (us0) z92Var.j(ws0.a);
                no0Var3 = us0Var.f0;
                if (no0Var3 == null) {
                    long jD13 = ws0.d(us0Var, qo0.c);
                    long j7 = ps0.f;
                    vs0 vs0Var13 = qo0.a;
                    long jD14 = ws0.d(us0Var, vs0Var13);
                    vs0 vs0Var14 = qo0.b;
                    no0Var3 = new no0(jD13, j7, jD14, j7, ps0.b(0.38f, ws0.d(us0Var, vs0Var14)), j7, ps0.b(0.38f, ws0.d(us0Var, vs0Var14)), ws0.d(us0Var, vs0Var13), ws0.d(us0Var, qo0.f), ps0.b(0.38f, ws0.d(us0Var, vs0Var14)), ps0.b(0.38f, ws0.d(us0Var, qo0.e)), ps0.b(0.38f, ws0.d(us0Var, vs0Var14)));
                    us0Var.f0 = no0Var3;
                }
                i7 = i6 & (-57345);
            }
            z92Var.q();
            float fFloor4 = (float) Math.floor(((wc1) z92Var.j(ay0.h)).m0(2.0f));
            if (z) {
                ke6Var = ke6.k;
            } else {
                ke6Var = ke6.l;
            }
            if (k82Var != null) {
                z92Var.W(2066152950);
                if ((i7 & 112) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((i7 & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z6 | z7;
                objK = z92Var.K();
                if (z8) {
                    objK = new lt(k82Var, z, (byte) 2);
                    z92Var.g0(objK);
                } else {
                    objK = new lt(k82Var, z, (byte) 2);
                    z92Var.g0(objK);
                }
                z72Var = (z72) objK;
                z92Var.p(false);
            } else {
                z92Var.W(2066218639);
                z92Var.p(false);
                z72Var = null;
            }
            z72 z72Var5 = z72Var;
            lq3 lq3Var7 = lq3Var2;
            boolean z12 = z3;
            c(ke6Var, z72Var5, new r06(fFloor4, 0.0f, 2, 0, 26), new r06(fFloor4, 0.0f, 0, 0, 30), lq3Var7, z12, no0Var3, z92Var, (i7 << 6) & 33546240);
            lq3Var3 = lq3Var7;
            z5 = z12;
            no0Var2 = no0Var3;
        } else {
            z92Var.Q();
            no0Var2 = no0Var;
            lq3Var3 = lq3Var2;
            z5 = z3;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.oo0
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rc8.a(z, k82Var, lq3Var3, z5, no0Var2, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:112:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:114:0x01df  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:127:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:128:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:130:0x0200  */
    /* JADX WARN: Code duplicated, block: B:131:0x0203  */
    /* JADX WARN: Code duplicated, block: B:133:0x0207  */
    /* JADX WARN: Code duplicated, block: B:134:0x021a  */
    /* JADX WARN: Code duplicated, block: B:136:0x022f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0235  */
    /* JADX WARN: Code duplicated, block: B:140:0x0238  */
    /* JADX WARN: Code duplicated, block: B:142:0x023b  */
    /* JADX WARN: Code duplicated, block: B:143:0x023d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0241  */
    /* JADX WARN: Code duplicated, block: B:147:0x0248  */
    /* JADX WARN: Code duplicated, block: B:149:0x024f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0252  */
    /* JADX WARN: Code duplicated, block: B:153:0x0255  */
    /* JADX WARN: Code duplicated, block: B:154:0x0258  */
    /* JADX WARN: Code duplicated, block: B:156:0x025c  */
    /* JADX WARN: Code duplicated, block: B:157:0x025f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0263  */
    /* JADX WARN: Code duplicated, block: B:160:0x0276  */
    /* JADX WARN: Code duplicated, block: B:164:0x02d1  */
    public static final void b(boolean z, ke6 ke6Var, lq3 lq3Var, no0 no0Var, final r06 r06Var, final r06 r06Var2, z92 z92Var, int i) {
        int i2;
        lq3 lq3Var2;
        z92 z92Var2;
        float f;
        float f2;
        float f3;
        mz1 iv5Var;
        final mg6 mg6VarW;
        Object objK;
        wz7 wz7Var;
        ko0 ko0Var;
        long j;
        final uy5 uy5VarA;
        int iOrdinal;
        long j2;
        uy5 uy5VarE;
        ko0 ko0Var2;
        int iOrdinal2;
        long j3;
        uy5 uy5VarE2;
        boolean zF;
        final uy5 uy5Var;
        Object objK2;
        int iOrdinal3;
        int iOrdinal4;
        z92Var.X(-891330208);
        if ((i & 6) == 0) {
            i2 = (z92Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.d(ke6Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            lq3Var2 = lq3Var;
            i2 |= z92Var.f(lq3Var2) ? 256 : 128;
        } else {
            lq3Var2 = lq3Var;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.f(no0Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.h(r06Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= z92Var.h(r06Var2) ? 131072 : 65536;
        }
        if (z92Var.N(i2 & 1, (74899 & i2) != 74898)) {
            rg6 rg6VarQ0 = he.q0(ke6Var, null, z92Var, (i2 >> 3) & 14, 2);
            hi4 hi4Var = rg6VarQ0.d;
            g83 g83Var = rg6VarQ0.a;
            mz1 mz1VarA = vp2.A(qr3.k, z92Var);
            ji6 ji6Var = t60.M;
            ke6 ke6Var2 = (ke6) g83Var.g();
            z92Var.W(-768316570);
            int iOrdinal5 = ke6Var2.ordinal();
            float f4 = 0.0f;
            if (iOrdinal5 == 0) {
                f = 1.0f;
            } else if (iOrdinal5 != 1) {
                if (iOrdinal5 != 2) {
                    bv1.p();
                    return;
                }
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            z92Var.p(false);
            Float fValueOf = Float.valueOf(f);
            ke6 ke6Var3 = (ke6) hi4Var.getValue();
            z92Var.W(-768316570);
            int iOrdinal6 = ke6Var3.ordinal();
            if (iOrdinal6 == 0) {
                f2 = 1.0f;
            } else if (iOrdinal6 != 1) {
                if (iOrdinal6 != 2) {
                    bv1.p();
                    return;
                }
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            z92Var.p(false);
            Float fValueOf2 = Float.valueOf(f2);
            kg6 kg6VarF = rg6VarQ0.f();
            z92Var.W(1780794470);
            Object objA = kg6VarF.a();
            ke6 ke6Var4 = ke6.l;
            mz1 iv5Var2 = (objA != ke6Var4 && kg6VarF.c() == ke6Var4) ? new iv5(100) : mz1VarA;
            z92Var.p(false);
            final mg6 mg6VarW2 = he.w(rg6VarQ0, fValueOf, fValueOf2, iv5Var2, ji6Var, z92Var, 0);
            ke6 ke6Var5 = (ke6) g83Var.g();
            z92Var.W(1840054703);
            int iOrdinal7 = ke6Var5.ordinal();
            if (iOrdinal7 == 0 || iOrdinal7 == 1) {
                f3 = 0.0f;
            } else {
                if (iOrdinal7 != 2) {
                    bv1.p();
                    return;
                }
                f3 = 1.0f;
            }
            z92Var.p(false);
            Float fValueOf3 = Float.valueOf(f3);
            ke6 ke6Var6 = (ke6) hi4Var.getValue();
            z92Var.W(1840054703);
            int iOrdinal8 = ke6Var6.ordinal();
            if (iOrdinal8 != 0 && iOrdinal8 != 1) {
                if (iOrdinal8 != 2) {
                    bv1.p();
                    return;
                }
                f4 = 1.0f;
            }
            z92Var.p(false);
            Float fValueOf4 = Float.valueOf(f4);
            kg6 kg6VarF2 = rg6VarQ0.f();
            z92Var.W(630790831);
            if (kg6VarF2.a() == ke6Var4) {
                mz1VarA = b91.Q();
            } else {
                if (kg6VarF2.c() == ke6Var4) {
                    iv5Var = new iv5(100);
                }
                z92Var.p(false);
                mg6VarW = he.w(rg6VarQ0, fValueOf3, fValueOf4, iv5Var, ji6Var, z92Var, 0);
                z92Var2 = z92Var;
                objK = z92Var2.K();
                wz7Var = dx0.a;
                if (objK == wz7Var) {
                    objK = new ko0();
                    z92Var2.g0(objK);
                }
                ko0Var = (ko0) objK;
                no0Var.getClass();
                if (ke6Var == ke6Var4) {
                    j = no0Var.b;
                } else {
                    j = no0Var.a;
                }
                uy5VarA = ss5.a(j, no0.a(ke6Var, z92Var2), z92Var2);
                if (z) {
                    iOrdinal4 = ke6Var.ordinal();
                    if (iOrdinal4 == 0) {
                        j2 = no0Var.c;
                    } else if (iOrdinal4 != 1) {
                        if (iOrdinal4 != 2) {
                            bv1.p();
                            return;
                        }
                        j2 = no0Var.c;
                    } else {
                        j2 = no0Var.d;
                    }
                } else {
                    iOrdinal = ke6Var.ordinal();
                    if (iOrdinal != 0) {
                        j2 = no0Var.e;
                    } else if (iOrdinal != 1) {
                        j2 = no0Var.f;
                    } else {
                        if (iOrdinal == 2) {
                            bv1.p();
                            return;
                        }
                        j2 = no0Var.g;
                    }
                }
                if (z) {
                    z92Var2.W(496051715);
                    uy5VarE = ss5.a(j2, no0.a(ke6Var, z92Var2), z92Var2);
                    z92Var2.p(false);
                } else {
                    z92Var2.W(496141925);
                    uy5VarE = ip2.E(new ps0(j2), z92Var2);
                    z92Var2.p(false);
                }
                if (z) {
                    iOrdinal3 = ke6Var.ordinal();
                    if (iOrdinal3 == 0) {
                        ko0Var2 = ko0Var;
                        j3 = no0Var.h;
                    } else if (iOrdinal3 != 1) {
                        if (iOrdinal3 != 2) {
                            bv1.p();
                            return;
                        }
                        ko0Var2 = ko0Var;
                        j3 = no0Var.h;
                    } else {
                        ko0Var2 = ko0Var;
                        j3 = no0Var.i;
                    }
                } else {
                    ko0Var2 = ko0Var;
                    iOrdinal2 = ke6Var.ordinal();
                    if (iOrdinal2 != 0) {
                        j3 = no0Var.j;
                    } else if (iOrdinal2 != 1) {
                        j3 = no0Var.k;
                    } else {
                        if (iOrdinal2 == 2) {
                            bv1.p();
                            return;
                        }
                        j3 = no0Var.l;
                    }
                }
                if (z) {
                    z92Var2.W(633231558);
                    uy5VarE2 = ss5.a(j3, no0.a(ke6Var, z92Var2), z92Var2);
                    z92Var2.p(false);
                } else {
                    z92Var2.W(633321768);
                    uy5VarE2 = ip2.E(new ps0(j3), z92Var2);
                    z92Var2.p(false);
                }
                lq3 lq3VarY0 = qt5.o(lq3Var2).y0(new pt5(20.0f, 20.0f, 20.0f, 20.0f, false));
                zF = z92Var2.f(uy5VarE) | z92Var2.f(uy5VarE2) | z92Var2.h(r06Var2) | z92Var2.f(uy5VarA) | z92Var2.f(mg6VarW2) | z92Var2.f(mg6VarW) | z92Var2.h(r06Var);
                uy5Var = uy5VarE;
                objK2 = z92Var2.K();
                if (zF || objK2 == wz7Var) {
                    final uy5 uy5Var2 = uy5VarE2;
                    final ko0 ko0Var3 = ko0Var2;
                    k82 k82Var = new k82() { // from class: com.aibrowser.runtime.po0
                        @Override // com.aibrowser.runtime.k82
                        public final Object A(Object obj) {
                            float f5;
                            zm1 zm1Var = (zm1) obj;
                            long j4 = ((ps0) uy5Var.getValue()).a;
                            long j5 = ((ps0) uy5Var2.getValue()).a;
                            float fM0 = zm1Var.m0(2.0f);
                            r06 r06Var3 = r06Var2;
                            float f6 = r06Var3.a;
                            float f7 = f6 / 2.0f;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (zm1Var.h() >> 32));
                            int i3 = ps0.h;
                            boolean zA = pl6.a(j4, j5);
                            yy1 yy1Var = yy1.a;
                            if (zA) {
                                f5 = 0.0f;
                                zm1.x(zm1Var, j4, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fM0)) << 32) | (((long) Float.floatToRawIntBits(fM0)) & 4294967295L), yy1Var, 226);
                            } else {
                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
                                float f8 = fIntBitsToFloat - (f6 * 2.0f);
                                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f8)) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
                                float fMax = Math.max(0.0f, fM0 - f6);
                                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fMax)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
                                zm1Var = zm1Var;
                                f5 = 0.0f;
                                zm1.x(zm1Var, j4, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, yy1Var, 224);
                                float f9 = fIntBitsToFloat - f6;
                                float f10 = fM0 - f7;
                                zm1.x(zm1Var, j5, (((long) Float.floatToRawIntBits(f7)) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32), (((long) Float.floatToRawIntBits(f9)) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), r06Var3, 224);
                            }
                            long j6 = ((ps0) uy5VarA.getValue()).a;
                            float fFloatValue = ((Number) mg6VarW2.getValue()).floatValue();
                            float fFloatValue2 = ((Number) mg6VarW.getValue()).floatValue();
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (zm1Var.h() >> 32));
                            float fX = qu2.x(0.4f, 0.5f, fFloatValue2);
                            float fX2 = qu2.x(0.7f, 0.5f, fFloatValue2);
                            float fX3 = qu2.x(0.5f, 0.5f, fFloatValue2);
                            float fX4 = qu2.x(0.3f, 0.5f, fFloatValue2);
                            ko0 ko0Var4 = ko0Var3;
                            gh ghVar = ko0Var4.a;
                            zm1 zm1Var2 = zm1Var;
                            gh ghVar2 = ko0Var4.c;
                            ghVar.h();
                            Path path = ko0Var4.a.a;
                            path.moveTo(0.2f * fIntBitsToFloat2, fX3 * fIntBitsToFloat2);
                            path.lineTo(fX * fIntBitsToFloat2, fX2 * fIntBitsToFloat2);
                            path.lineTo(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fX4);
                            hh hhVar = ko0Var4.b;
                            PathMeasure pathMeasure = hhVar.a;
                            pathMeasure.setPath(path, false);
                            ghVar2.h();
                            hhVar.a(f5, pathMeasure.getLength() * fFloatValue, ghVar2);
                            zm1.I(zm1Var2, ghVar2, j6, r06Var, 52);
                            return nm6.a;
                        }
                    };
                    z92Var2.g0(k82Var);
                    objK2 = k82Var;
                }
                he.a(0, (k82) objK2, z92Var2, lq3VarY0);
            }
            iv5Var = mz1VarA;
            z92Var.p(false);
            mg6VarW = he.w(rg6VarQ0, fValueOf3, fValueOf4, iv5Var, ji6Var, z92Var, 0);
            z92Var2 = z92Var;
            objK = z92Var2.K();
            wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = new ko0();
                z92Var2.g0(objK);
            }
            ko0Var = (ko0) objK;
            no0Var.getClass();
            if (ke6Var == ke6Var4) {
                j = no0Var.b;
            } else {
                j = no0Var.a;
            }
            uy5VarA = ss5.a(j, no0.a(ke6Var, z92Var2), z92Var2);
            if (z) {
                iOrdinal4 = ke6Var.ordinal();
                if (iOrdinal4 == 0) {
                    j2 = no0Var.c;
                } else if (iOrdinal4 != 1) {
                    if (iOrdinal4 != 2) {
                        bv1.p();
                        return;
                    }
                    j2 = no0Var.c;
                } else {
                    j2 = no0Var.d;
                }
            } else {
                iOrdinal = ke6Var.ordinal();
                if (iOrdinal != 0) {
                    j2 = no0Var.e;
                } else if (iOrdinal != 1) {
                    j2 = no0Var.f;
                } else {
                    if (iOrdinal == 2) {
                        bv1.p();
                        return;
                    }
                    j2 = no0Var.g;
                }
            }
            if (z) {
                z92Var2.W(496051715);
                uy5VarE = ss5.a(j2, no0.a(ke6Var, z92Var2), z92Var2);
                z92Var2.p(false);
            } else {
                z92Var2.W(496141925);
                uy5VarE = ip2.E(new ps0(j2), z92Var2);
                z92Var2.p(false);
            }
            if (z) {
                iOrdinal3 = ke6Var.ordinal();
                if (iOrdinal3 == 0) {
                    ko0Var2 = ko0Var;
                    j3 = no0Var.h;
                } else if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        bv1.p();
                        return;
                    }
                    ko0Var2 = ko0Var;
                    j3 = no0Var.h;
                } else {
                    ko0Var2 = ko0Var;
                    j3 = no0Var.i;
                }
            } else {
                ko0Var2 = ko0Var;
                iOrdinal2 = ke6Var.ordinal();
                if (iOrdinal2 != 0) {
                    j3 = no0Var.j;
                } else if (iOrdinal2 != 1) {
                    j3 = no0Var.k;
                } else {
                    if (iOrdinal2 == 2) {
                        bv1.p();
                        return;
                    }
                    j3 = no0Var.l;
                }
            }
            if (z) {
                z92Var2.W(633231558);
                uy5VarE2 = ss5.a(j3, no0.a(ke6Var, z92Var2), z92Var2);
                z92Var2.p(false);
            } else {
                z92Var2.W(633321768);
                uy5VarE2 = ip2.E(new ps0(j3), z92Var2);
                z92Var2.p(false);
            }
            lq3 lq3VarY1 = qt5.o(lq3Var2).y0(new pt5(20.0f, 20.0f, 20.0f, 20.0f, false));
            zF = z92Var2.f(uy5VarE) | z92Var2.f(uy5VarE2) | z92Var2.h(r06Var2) | z92Var2.f(uy5VarA) | z92Var2.f(mg6VarW2) | z92Var2.f(mg6VarW) | z92Var2.h(r06Var);
            uy5Var = uy5VarE;
            objK2 = z92Var2.K();
            if (zF) {
                final uy5 uy5Var3 = uy5VarE2;
                final ko0 ko0Var4 = ko0Var2;
                k82 k82Var2 = new k82() { // from class: com.aibrowser.runtime.po0
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj) {
                        float f5;
                        zm1 zm1Var = (zm1) obj;
                        long j4 = ((ps0) uy5Var.getValue()).a;
                        long j5 = ((ps0) uy5Var3.getValue()).a;
                        float fM0 = zm1Var.m0(2.0f);
                        r06 r06Var3 = r06Var2;
                        float f6 = r06Var3.a;
                        float f7 = f6 / 2.0f;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (zm1Var.h() >> 32));
                        int i3 = ps0.h;
                        boolean zA = pl6.a(j4, j5);
                        yy1 yy1Var = yy1.a;
                        if (zA) {
                            f5 = 0.0f;
                            zm1.x(zm1Var, j4, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fM0)) << 32) | (((long) Float.floatToRawIntBits(fM0)) & 4294967295L), yy1Var, 226);
                        } else {
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
                            float f8 = fIntBitsToFloat - (f6 * 2.0f);
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f8)) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
                            float fMax = Math.max(0.0f, fM0 - f6);
                            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fMax)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
                            zm1Var = zm1Var;
                            f5 = 0.0f;
                            zm1.x(zm1Var, j4, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, yy1Var, 224);
                            float f9 = fIntBitsToFloat - f6;
                            float f10 = fM0 - f7;
                            zm1.x(zm1Var, j5, (((long) Float.floatToRawIntBits(f7)) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32), (((long) Float.floatToRawIntBits(f9)) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), r06Var3, 224);
                        }
                        long j6 = ((ps0) uy5VarA.getValue()).a;
                        float fFloatValue = ((Number) mg6VarW2.getValue()).floatValue();
                        float fFloatValue2 = ((Number) mg6VarW.getValue()).floatValue();
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (zm1Var.h() >> 32));
                        float fX = qu2.x(0.4f, 0.5f, fFloatValue2);
                        float fX2 = qu2.x(0.7f, 0.5f, fFloatValue2);
                        float fX3 = qu2.x(0.5f, 0.5f, fFloatValue2);
                        float fX4 = qu2.x(0.3f, 0.5f, fFloatValue2);
                        ko0 ko0Var5 = ko0Var4;
                        gh ghVar = ko0Var5.a;
                        zm1 zm1Var2 = zm1Var;
                        gh ghVar2 = ko0Var5.c;
                        ghVar.h();
                        Path path = ko0Var5.a.a;
                        path.moveTo(0.2f * fIntBitsToFloat2, fX3 * fIntBitsToFloat2);
                        path.lineTo(fX * fIntBitsToFloat2, fX2 * fIntBitsToFloat2);
                        path.lineTo(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fX4);
                        hh hhVar = ko0Var5.b;
                        PathMeasure pathMeasure = hhVar.a;
                        pathMeasure.setPath(path, false);
                        ghVar2.h();
                        hhVar.a(f5, pathMeasure.getLength() * fFloatValue, ghVar2);
                        zm1.I(zm1Var2, ghVar2, j6, r06Var, 52);
                        return nm6.a;
                    }
                };
                z92Var2.g0(k82Var2);
                objK2 = k82Var2;
            } else {
                final uy5 uy5Var4 = uy5VarE2;
                final ko0 ko0Var5 = ko0Var2;
                k82 k82Var3 = new k82() { // from class: com.aibrowser.runtime.po0
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj) {
                        float f5;
                        zm1 zm1Var = (zm1) obj;
                        long j4 = ((ps0) uy5Var.getValue()).a;
                        long j5 = ((ps0) uy5Var4.getValue()).a;
                        float fM0 = zm1Var.m0(2.0f);
                        r06 r06Var3 = r06Var2;
                        float f6 = r06Var3.a;
                        float f7 = f6 / 2.0f;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (zm1Var.h() >> 32));
                        int i3 = ps0.h;
                        boolean zA = pl6.a(j4, j5);
                        yy1 yy1Var = yy1.a;
                        if (zA) {
                            f5 = 0.0f;
                            zm1.x(zm1Var, j4, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fM0)) << 32) | (((long) Float.floatToRawIntBits(fM0)) & 4294967295L), yy1Var, 226);
                        } else {
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32);
                            float f8 = fIntBitsToFloat - (f6 * 2.0f);
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f8)) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
                            float fMax = Math.max(0.0f, fM0 - f6);
                            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fMax)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
                            zm1Var = zm1Var;
                            f5 = 0.0f;
                            zm1.x(zm1Var, j4, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, yy1Var, 224);
                            float f9 = fIntBitsToFloat - f6;
                            float f10 = fM0 - f7;
                            zm1.x(zm1Var, j5, (((long) Float.floatToRawIntBits(f7)) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32), (((long) Float.floatToRawIntBits(f9)) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), r06Var3, 224);
                        }
                        long j6 = ((ps0) uy5VarA.getValue()).a;
                        float fFloatValue = ((Number) mg6VarW2.getValue()).floatValue();
                        float fFloatValue2 = ((Number) mg6VarW.getValue()).floatValue();
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (zm1Var.h() >> 32));
                        float fX = qu2.x(0.4f, 0.5f, fFloatValue2);
                        float fX2 = qu2.x(0.7f, 0.5f, fFloatValue2);
                        float fX3 = qu2.x(0.5f, 0.5f, fFloatValue2);
                        float fX4 = qu2.x(0.3f, 0.5f, fFloatValue2);
                        ko0 ko0Var6 = ko0Var5;
                        gh ghVar = ko0Var6.a;
                        zm1 zm1Var2 = zm1Var;
                        gh ghVar2 = ko0Var6.c;
                        ghVar.h();
                        Path path = ko0Var6.a.a;
                        path.moveTo(0.2f * fIntBitsToFloat2, fX3 * fIntBitsToFloat2);
                        path.lineTo(fX * fIntBitsToFloat2, fX2 * fIntBitsToFloat2);
                        path.lineTo(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fX4);
                        hh hhVar = ko0Var6.b;
                        PathMeasure pathMeasure = hhVar.a;
                        pathMeasure.setPath(path, false);
                        ghVar2.h();
                        hhVar.a(f5, pathMeasure.getLength() * fFloatValue, ghVar2);
                        zm1.I(zm1Var2, ghVar2, j6, r06Var, 52);
                        return nm6.a;
                    }
                };
                z92Var2.g0(k82Var3);
                objK2 = k82Var3;
            }
            he.a(0, (k82) objK2, z92Var2, lq3VarY1);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new g30(z, ke6Var, lq3Var, no0Var, r06Var, r06Var2, i);
        }
    }

    public static final void c(ke6 ke6Var, z72 z72Var, r06 r06Var, r06 r06Var2, lq3 lq3Var, boolean z, no0 no0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-406243761);
        if ((i & 6) == 0) {
            i2 = (z92Var.d(ke6Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(z72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(r06Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.h(r06Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.f(lq3Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= z92Var.g(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= z92Var.f(no0Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= z92Var.f(null) ? 8388608 : 4194304;
        }
        if (z92Var.N(i2 & 1, (4793491 & i2) != 4793490)) {
            z92Var.S();
            if ((i & 1) != 0 && !z92Var.x()) {
                z92Var.Q();
            }
            z92Var.q();
            lq3 lq3Var2 = iq3.k;
            lq3 lq3VarW0 = z72Var != null ? pj6.w0(ke6Var, i75.a(false, qo0.d / 2.0f, 4), z, new l75(1), z72Var) : lq3Var2;
            if (z72Var != null) {
                fg2 fg2Var = po2.a;
                lq3Var2 = ap3.k;
            }
            lq3 lq3VarW = ds3.W(lq3Var.y0(lq3Var2).y0(lq3VarW0), 2.0f);
            int i3 = ((i2 >> 15) & 14) | ((i2 << 3) & 112) | ((i2 >> 9) & 7168);
            int i4 = i2 << 6;
            b(z, ke6Var, lq3VarW, no0Var, r06Var, r06Var2, z92Var, i3 | (57344 & i4) | (i4 & 458752));
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new nm0(ke6Var, z72Var, r06Var, r06Var2, lq3Var, z, no0Var, i);
        }
    }

    public static Rect d(List list, Matrix matrix) {
        Iterator it = list.iterator();
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (it.hasNext()) {
            Point point = (Point) it.next();
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        RectF rectF = new RectF(iMin, iMin2, iMax, iMax2);
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        Rect rect = new Rect();
        rectF.round(rect);
        return rect;
    }

    public static xd7 e(m17 m17Var) {
        if (m17Var.t()) {
            return m17Var.p().p();
        }
        return m17Var.o() ? m17Var.r().o() : m17Var.q();
    }

    public static List f(xd7 xd7Var) {
        double dSin = Math.sin(Math.toRadians(xd7Var.o()));
        double dCos = Math.cos(Math.toRadians(xd7Var.o()));
        Point point = new Point((int) (((double) xd7Var.q()) + (((double) xd7Var.s()) * dCos)), (int) ((((double) xd7Var.s()) * dSin) + ((double) xd7Var.r())));
        double d = point.x;
        double dP = ((double) xd7Var.p()) * dSin;
        double dP2 = (((double) xd7Var.p()) * dCos) + ((double) pointArr[1].y);
        Point point2 = pointArr[0];
        int i = point2.x;
        Point point3 = pointArr[2];
        int i2 = point3.x;
        Point point4 = pointArr[1];
        Point[] pointArr = {new Point(xd7Var.q(), xd7Var.r()), point, new Point((int) (d - dP), (int) dP2), new Point((i2 - point4.x) + i, (point3.y - point4.y) + point2.y)};
        return Arrays.asList(pointArr);
    }
}
