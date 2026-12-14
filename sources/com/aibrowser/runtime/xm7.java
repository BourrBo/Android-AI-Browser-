package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xm7 {
    public static final void a(String str, z72 z72Var, String str2, boolean z, z72 z72Var2, z92 z92Var, int i) {
        String str3;
        int i2;
        z72 z72Var3;
        z92 z92Var2 = z92Var;
        z92Var2.X(-1302847906);
        if ((i & 6) == 0) {
            str3 = str;
            i2 = (z92Var2.f(str3) ? 4 : 2) | i;
        } else {
            str3 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            z72Var3 = z72Var;
            i2 |= z92Var2.h(z72Var3) ? 32 : 16;
        } else {
            z72Var3 = z72Var;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var2.f(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var2.g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var2.h(z72Var2) ? 16384 : 8192;
        }
        if (z92Var2.N(i2 & 1, (i2 & 9363) != 9362)) {
            lq3 lq3VarX = ds3.X(qt5.a, 8.0f, 10.0f);
            la5 la5VarA = ka5.a(ds3.f, lr0.v, z92Var2, 54);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarX);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, la5VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            int i3 = i2 >> 3;
            y75.l(z72Var3, null, false, null, null, null, ll7.b, z92Var2, (i3 & 14) | 805306368, 510);
            mb6.b(str3, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).g, z92Var, i2 & 14, 0, 131070);
            z92Var2 = z92Var;
            y75.l(z72Var2, null, z, null, null, null, ds3.e0(-1296350730, new vh5(str2, (byte) 1), z92Var2), z92Var2, ((i2 >> 12) & 14) | 805306368 | (i3 & 896), 506);
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new bu(str, z72Var, str2, z, z72Var2, i);
        }
    }

    public static final void b(z72 z72Var, k82 k82Var, cf2 cf2Var, z92 z92Var, int i) {
        cf2 cf2Var2;
        int i2;
        cf2 cf2Var3;
        z72Var.getClass();
        k82Var.getClass();
        z92Var.X(-105541445);
        int i3 = i | (z92Var.h(z72Var) ? 4 : 2) | (z92Var.h(k82Var) ? 32 : 16) | 128;
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-897);
                    cf2Var3 = (cf2) vp2.B(f35.a.b(cf2.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
                }
            } else {
                z92Var.Q();
                i2 = i3 & (-897);
                cf2Var3 = cf2Var;
            }
            z92Var.q();
            tb3 tb3VarA = vb3.a(cf2Var3.c, z92Var);
            boolean zH = z92Var.h(cf2Var3);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                m8 m8Var = new m8(1, cf2Var3, cf2.class, "delete", "delete$history(J)V", 0, (byte) 17);
                z92Var.g0(m8Var);
                objK = m8Var;
            }
            k82 k82Var2 = (k82) ((zy2) objK);
            boolean zH2 = z92Var.h(cf2Var3);
            Object objK2 = z92Var.K();
            if (zH2 || objK2 == wz7Var) {
                objK2 = new n8(0, cf2Var3, cf2.class, "clear", "clear$history()V", 0, (byte) 21);
                z92Var.g0(objK2);
            }
            d(tb3VarA, z72Var, k82Var, k82Var2, (z72) ((zy2) objK2), z92Var, (i2 << 3) & 1008);
            cf2Var2 = cf2Var3;
        } else {
            z92Var.Q();
            cf2Var2 = cf2Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 11, i, z72Var, k82Var, cf2Var2);
        }
    }

    public static final void c(final af2 af2Var, final k82 k82Var, final k82 k82Var2, z92 z92Var, int i) {
        boolean z;
        z92Var.X(-2083170197);
        int i2 = i | (z92Var.h(af2Var) ? 4 : 2) | (z92Var.h(k82Var) ? 32 : 16) | (z92Var.h(k82Var2) ? 256 : 128);
        final byte b = 0;
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            lq3 lq3VarX = ds3.X(qt5.a, 16.0f, 10.0f);
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var, 48);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarX);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, la5VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            boolean zH = ((i2 & 112) == 32) | z92Var.h(af2Var);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                objK = new z72() { // from class: com.aibrowser.runtime.bf2
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b2 = b;
                        nm6 nm6Var = nm6.a;
                        af2 af2Var2 = af2Var;
                        k82 k82Var3 = k82Var;
                        switch (b2) {
                            case 0:
                                k82Var3.A(af2Var2.b);
                                break;
                            default:
                                k82Var3.A(Long.valueOf(af2Var2.a));
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK);
            }
            y75.l((z72) objK, new y63(1.0f, true), false, null, null, null, ds3.e0(1750951530, new z50(af2Var, (byte) 2), z92Var), z92Var, 805306368, 508);
            boolean zH2 = z92Var.h(af2Var) | ((i2 & 896) == 256);
            Object objK2 = z92Var.K();
            if (zH2 || objK2 == wz7Var) {
                z = true;
                final char c = 1 == true ? 1 : 0;
                objK2 = new z72() { // from class: com.aibrowser.runtime.bf2
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b2 = c;
                        nm6 nm6Var = nm6.a;
                        af2 af2Var2 = af2Var;
                        k82 k82Var3 = k82Var2;
                        switch (b2) {
                            case 0:
                                k82Var3.A(af2Var2.b);
                                break;
                            default:
                                k82Var3.A(Long.valueOf(af2Var2.a));
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK2);
            } else {
                z = true;
            }
            y75.l((z72) objK2, null, false, null, null, null, ll7.a, z92Var, 805306368, 510);
            z92Var.p(z);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 10, i, af2Var, k82Var, k82Var2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v18 */
    public static final void d(tb3 tb3Var, z72 z72Var, k82 k82Var, k82 k82Var2, z72 z72Var2, z92 z92Var, int i) {
        int i2;
        z92 z92Var2;
        ?? r10;
        z92 z92Var3;
        tb3 tb3Var2 = tb3Var;
        z92 z92Var4 = z92Var;
        v30 v30Var = lr0.y;
        z92Var4.X(188721819);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var4.f(tb3Var2) : z92Var4.h(tb3Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var4.h(z72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var4.h(k82Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var4.h(k82Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var4.h(z72Var2) ? 16384 : 8192;
        }
        if (z92Var4.N(i2 & 1, (i2 & 9363) != 9362)) {
            zy1 zy1Var = qt5.c;
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var4, 0);
            int iHashCode = Long.hashCode(z92Var4.T);
            zl4 zl4VarL = z92Var4.l();
            lq3 lq3VarD0 = he.d0(z92Var4, zy1Var);
            xw0.c.getClass();
            z92Var4.Z();
            if (z92Var4.S) {
                z92Var4.k(i63.c0);
            } else {
                z92Var4.j0();
            }
            qu2.M(wz7.p, z92Var4, gt0VarA);
            qu2.M(wz7.o, z92Var4, zl4VarL);
            qu2.M(wz7.q, z92Var4, Integer.valueOf(iHashCode));
            qu2.F(z92Var4);
            qu2.M(wz7.n, z92Var4, lq3VarD0);
            boolean z = true;
            a(ao2.B(R.string.history_title, z92Var4), z72Var, ao2.B(R.string.history_clear, z92Var4), tb3Var2.b() > 0, z72Var2, z92Var4, 57456 & i2);
            if (tb3Var2.c().a instanceof kg3) {
                z92Var4.W(595169188);
                ou4.a(ds3.W(new dg2(v30Var), 32.0f), 0L, 0.0f, 0L, 0, 0.0f, z92Var, 0, 62);
                z92 z92Var5 = z92Var;
                z92Var5.p(false);
                z92Var3 = z92Var5;
            } else {
                boolean z2 = tb3Var2.c().a instanceof jg3;
                Object obj = dx0.a;
                if (z2) {
                    z92Var4.W(595175078);
                    boolean zH = z92Var4.h(tb3Var2);
                    Object objK = z92Var4.K();
                    if (zH || objK == obj) {
                        r10 = 0;
                        n8 n8Var = new n8(0, tb3Var, tb3.class, "retry", "retry()V", 0, (byte) 22);
                        tb3Var2 = tb3Var;
                        z92Var4.g0(n8Var);
                        objK = n8Var;
                    } else {
                        r10 = 0;
                    }
                    e((z72) ((zy2) objK), z92Var4, r10);
                    z92Var4.p(r10);
                    z = true;
                    z92Var3 = z92Var4;
                } else if (tb3Var2.b() == 0) {
                    z92Var4.W(595177546);
                    z = true;
                    mb6.b(ao2.B(R.string.history_empty, z92Var4), ds3.W(new dg2(v30Var), 32.0f), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var4.j(bl6.a)).j, z92Var, 0, 0, 131068);
                    z92 z92Var6 = z92Var;
                    z92Var6.p(false);
                    z92Var3 = z92Var6;
                } else {
                    z = true;
                    z92Var4.W(595185659);
                    boolean zH2 = z92Var4.h(tb3Var2) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
                    Object objK2 = z92Var4.K();
                    if (zH2 || objK2 == obj) {
                        objK2 = new u50(tb3Var2, k82Var, k82Var2, (byte) 2);
                        z92Var4.g0(objK2);
                    }
                    qu2.b(zy1Var, null, null, null, null, null, false, null, (k82) objK2, z92Var, 6, 510);
                    z92 z92Var7 = z92Var;
                    z92Var7.p(false);
                    z92Var3 = z92Var7;
                }
            }
            z92Var3.p(z);
            z92Var2 = z92Var3;
        } else {
            z92Var4.Q();
            z92Var2 = z92Var4;
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new sa0(tb3Var2, z72Var, k82Var, k82Var2, z72Var2, i);
        }
    }

    public static final void e(z72 z72Var, z92 z92Var, int i) {
        z92 z92Var2 = z92Var;
        z92Var2.X(-1857158765);
        int i2 = i | (z92Var2.h(z72Var) ? 4 : 2);
        if (z92Var2.N(i2 & 1, (i2 & 3) != 2)) {
            lq3 lq3VarW = ds3.W(qt5.a, 32.0f);
            gt0 gt0VarA = et0.a(ds3.c, lr0.y, z92Var2, 48);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarW);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, gt0VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            mb6.b(ao2.B(R.string.history_load_failed, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            z92Var2 = z92Var;
            y75.l(z72Var, null, false, null, null, null, ll7.c, z92Var2, (i2 & 14) | 805306368, 510);
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new j8(z72Var, i, (byte) 5);
        }
    }

    public static f15 f(Context context, AttributeSet attributeSet, int i, int i2) {
        f15 f15Var = new f15();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iy4.a, i, i2);
        f15Var.a = typedArrayObtainStyledAttributes.getInt(0, 1);
        f15Var.b = typedArrayObtainStyledAttributes.getInt(10, 1);
        f15Var.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        f15Var.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return f15Var;
    }
}
