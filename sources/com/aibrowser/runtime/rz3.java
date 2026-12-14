package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rz3 {
    public static final pt3 a;

    static {
        pt3 pt3Var = u14.a;
        a = new pt3();
    }

    public static final void a(kq3 kq3Var, int i, int i2) {
        if (!(kq3Var instanceof ic1)) {
            b(kq3Var, i & kq3Var.m, i2);
            return;
        }
        ic1 ic1Var = (ic1) kq3Var;
        int i3 = ic1Var.y;
        b(kq3Var, i3 & i, i2);
        int i4 = (~i3) & i;
        for (kq3 kq3Var2 = ic1Var.z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
            a(kq3Var2, i4, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(kq3 kq3Var, int i, int i2) {
        if (i2 != 0 || kq3Var.T0()) {
            if ((i & 2) != 0 && (kq3Var instanceof z53)) {
                ip2.y((z53) kq3Var);
                if (i2 == 2) {
                    t60.O(kq3Var, 2).l1();
                }
            }
            if ((i & 128) != 0 && i2 != 2) {
                t60.Q(kq3Var).F();
            }
            if ((4194304 & i) != 0 && i2 != 2) {
                t60.Q(kq3Var).V(false);
            }
            if ((i & 256) != 0 && (kq3Var instanceof ib2)) {
                if (i2 == 1) {
                    i63 i63VarQ = t60.Q(kq3Var);
                    i63VarQ.b0(i63VarQ.Z + 1);
                } else if (i2 == 2) {
                    i63 i63VarQ2 = t60.Q(kq3Var);
                    i63VarQ2.b0(i63VarQ2.Z - 1);
                }
                if (i2 != 2) {
                    i63 i63VarQ3 = t60.Q(kq3Var);
                    if (i63VarQ3.Z != 0 && !i63VarQ3.p() && !i63VarQ3.q() && !i63VarQ3.Y) {
                        sd sdVar = (sd) l63.a(i63VarQ3);
                        gm2 gm2Var = (gm2) sdVar.d0.e;
                        if (i63VarQ3.Z > 0) {
                            ((nu3) gm2Var.k).b(i63VarQ3);
                            i63VarQ3.Y = true;
                        }
                        sdVar.E(null);
                    }
                }
            }
            if ((i & 4) != 0 && (kq3Var instanceof ym1)) {
                t60.D((ym1) kq3Var);
            }
            if ((i & 8) != 0 && (kq3Var instanceof km5)) {
                t60.Q(kq3Var).B = true;
            }
            if ((i & 64) != 0 && (kq3Var instanceof ii4)) {
                m63 m63Var = t60.Q((ii4) kq3Var).Q;
                m63Var.p.A = true;
                mj3 mj3Var = m63Var.q;
                if (mj3Var != null) {
                    mj3Var.z0();
                }
            }
            if ((i & 2048) != 0 && (kq3Var instanceof n32)) {
                n32 n32Var = (n32) kq3Var;
                cl0.g();
                n32Var.r(cl0.a);
                if (cl0.f()) {
                    lj8.a(n32Var);
                }
            }
            if ((i & 4096) != 0 && (kq3Var instanceof y22)) {
                y22 y22Var = (y22) kq3Var;
                f32 f32Var = ((k32) ((sd) t60.R(y22Var)).getFocusOwner()).d;
                if (f32Var.d.a(y22Var)) {
                    f32Var.a();
                }
            }
            if ((i & 2097152) != 0 && (kq3Var instanceof zk2) && i2 == 2) {
                ((zk2) kq3Var).p0();
            }
        }
    }

    public static final void c(kq3 kq3Var) {
        if (!kq3Var.x) {
            rl2.b("autoInvalidateUpdatedNode called on unattached node");
        }
        a(kq3Var, -1, 0);
    }

    public static final int d(jq3 jq3Var) {
        int i = jq3Var instanceof w53 ? 3 : 1;
        if (jq3Var instanceof xm1) {
            i |= 4;
        }
        if (jq3Var instanceof im5) {
            i |= 8;
        }
        if (jq3Var instanceof dp4) {
            i |= 16;
        }
        if (jq3Var instanceof pq3) {
            i |= 32;
        }
        if (jq3Var instanceof p44) {
            i |= 256;
        }
        if (jq3Var instanceof sl) {
            i |= 64;
        }
        return jq3Var instanceof o70 ? 524288 | i : i;
    }

    public static final int e(kq3 kq3Var) {
        int i = kq3Var.m;
        if (i != 0) {
            return i;
        }
        Class<?> cls = kq3Var.getClass();
        pt3 pt3Var = a;
        int iD = pt3Var.d(cls);
        if (iD >= 0) {
            return pt3Var.c[iD];
        }
        int i2 = kq3Var instanceof z53 ? 3 : 1;
        if (kq3Var instanceof ym1) {
            i2 |= 4;
        }
        if (kq3Var instanceof km5) {
            i2 |= 8;
        }
        if (kq3Var instanceof ep4) {
            i2 |= 16;
        }
        if (kq3Var instanceof oq3) {
            i2 |= 32;
        }
        if (kq3Var instanceof ii4) {
            i2 |= 64;
        }
        if (kq3Var instanceof m53) {
            i2 |= 4194432;
        } else if (kq3Var instanceof dm3) {
            i2 |= 128;
        }
        if (kq3Var instanceof ib2) {
            i2 |= 256;
        }
        if (kq3Var instanceof w32) {
            i2 |= 1024;
        }
        if (kq3Var instanceof n32) {
            i2 |= 2048;
        }
        if (kq3Var instanceof y22) {
            i2 |= 4096;
        }
        if (kq3Var instanceof s03) {
            i2 |= 8192;
        }
        if (kq3Var instanceof ld) {
            i2 |= 16384;
        }
        if (kq3Var instanceof ux0) {
            i2 |= 32768;
        }
        if (kq3Var instanceof dh6) {
            i2 |= 262144;
        }
        if (kq3Var instanceof o70) {
            i2 |= 524288;
        }
        if (kq3Var instanceof xm6) {
            i2 |= 1048576;
        }
        if (kq3Var instanceof zk2) {
            i2 |= 2097152;
        }
        if (kq3Var instanceof r93) {
            i2 |= 8388608;
        }
        pt3Var.g(i2, cls);
        return i2;
    }

    public static final int f(kq3 kq3Var) {
        if (!(kq3Var instanceof ic1)) {
            return e(kq3Var);
        }
        ic1 ic1Var = (ic1) kq3Var;
        int iF = ic1Var.y;
        for (kq3 kq3Var2 = ic1Var.z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
            iF |= f(kq3Var2);
        }
        return iF;
    }

    public static final boolean g(int i) {
        return ((i & 128) != 0) | ((i & 4194304) != 0);
    }
}
