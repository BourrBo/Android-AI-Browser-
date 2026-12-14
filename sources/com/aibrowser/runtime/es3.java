package com.aibrowser.runtime;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.google.ai.edge.litertlm.R;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class es3 implements t21, f65, yv5, dv0, at6, pz3, co4, n31, rq5 {
    public static final es3 l;
    public static final /* synthetic */ es3 m;
    public static final es3 n;
    public static final /* synthetic */ es3 o;
    public static final es3 p;
    public static final es3 q;
    public static final es3 r;
    public static final /* synthetic */ es3 s;
    public final /* synthetic */ byte k;

    static {
        boolean z = false;
        l = new es3((byte) 1, z);
        m = new es3((byte) 2, z);
        n = new es3((byte) 3, z);
        o = new es3((byte) 4, z);
        p = new es3((byte) 5, z);
        q = new es3((byte) 6, z);
        r = new es3((byte) 7, z);
        s = new es3((byte) 8, z);
    }

    public es3(byte b) {
        this.k = b;
        switch (b) {
            case 21:
                new ConcurrentHashMap();
                break;
            default:
                new rj3(16);
                long[] jArr = gd5.a;
                new du3();
                break;
        }
    }

    public static m76 n(z92 z92Var) {
        us0 us0Var = (us0) z92Var.j(ws0.a);
        m76 m76Var = us0Var.k0;
        if (m76Var == null) {
            z92Var.W(390452338);
            z92Var.p(false);
            m76Var = null;
        } else {
            long j = m76Var.Q;
            long j2 = m76Var.P;
            long j3 = m76Var.O;
            long j4 = m76Var.N;
            long j5 = m76Var.M;
            long j6 = m76Var.L;
            long j7 = m76Var.K;
            long j8 = m76Var.J;
            long j9 = m76Var.I;
            long j10 = m76Var.H;
            long j11 = m76Var.G;
            long j12 = m76Var.F;
            long j13 = m76Var.E;
            long j14 = m76Var.D;
            long j15 = m76Var.C;
            long j16 = m76Var.B;
            long j17 = m76Var.A;
            long j18 = m76Var.z;
            long j19 = m76Var.y;
            long j20 = m76Var.x;
            long j21 = m76Var.w;
            long j22 = m76Var.v;
            long j23 = m76Var.u;
            long j24 = m76Var.t;
            long j25 = m76Var.s;
            long j26 = m76Var.r;
            long j27 = m76Var.q;
            long j28 = m76Var.p;
            long j29 = m76Var.o;
            long j30 = m76Var.n;
            long j31 = m76Var.m;
            long j32 = m76Var.l;
            z92Var.W(390452339);
            dc6 dc6Var = (dc6) z92Var.j(ec6.a);
            if (!qp2.o(m76Var.k, dc6Var)) {
                long j33 = m76Var.a;
                long j34 = m76Var.b;
                long j35 = m76Var.c;
                long j36 = m76Var.d;
                long j37 = m76Var.e;
                dc6 dc6Var2 = dc6Var;
                long j38 = m76Var.f;
                long j39 = m76Var.g;
                long j40 = m76Var.h;
                long j41 = m76Var.i;
                long j42 = m76Var.j;
                p73 p73Var = new p73(m76Var, (byte) 23);
                if (dc6Var2 == null) {
                    dc6Var2 = (dc6) p73Var.a();
                }
                m76 m76Var2 = new m76(j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, dc6Var2, j32, j31, j30, j29, j28, j27, j26, j25, j24, j23, j22, j21, j20, j19, j18, j17, j16, j15, j14, j13, j12, j11, j10, j9, j8, j7, j6, j5, j4, j3, j2, j);
                us0Var.k0 = m76Var2;
                m76Var = m76Var2;
            }
            z92Var.p(false);
        }
        if (m76Var != null) {
            z92Var.W(-1788515437);
            z92Var.p(false);
            return m76Var;
        }
        z92Var.W(-1788321191);
        long jD = ws0.d(us0Var, rl3.w);
        long jD2 = ws0.d(us0Var, rl3.C);
        vs0 vs0Var = rl3.j;
        long jB = ps0.b(0.38f, ws0.d(us0Var, vs0Var));
        long jD3 = ws0.d(us0Var, rl3.q);
        long j43 = ps0.f;
        long jD4 = ws0.d(us0Var, rl3.h);
        long jD5 = ws0.d(us0Var, rl3.p);
        dc6 dc6Var3 = (dc6) z92Var.j(ec6.a);
        long jD6 = ws0.d(us0Var, rl3.z);
        long jD7 = ws0.d(us0Var, rl3.I);
        long jB2 = ps0.b(0.12f, ws0.d(us0Var, rl3.m));
        long jD8 = ws0.d(us0Var, rl3.t);
        long jD9 = ws0.d(us0Var, rl3.y);
        long jD10 = ws0.d(us0Var, rl3.H);
        long jB3 = ps0.b(0.38f, ws0.d(us0Var, rl3.l));
        long jD11 = ws0.d(us0Var, rl3.s);
        long jD12 = ws0.d(us0Var, rl3.B);
        long jD13 = ws0.d(us0Var, rl3.K);
        long jB4 = ps0.b(0.38f, ws0.d(us0Var, rl3.o));
        long jD14 = ws0.d(us0Var, rl3.v);
        long jD15 = ws0.d(us0Var, rl3.x);
        long jD16 = ws0.d(us0Var, rl3.G);
        long jB5 = ps0.b(0.38f, ws0.d(us0Var, rl3.k));
        long jD17 = ws0.d(us0Var, rl3.r);
        vs0 vs0Var2 = rl3.D;
        long jD18 = ws0.d(us0Var, vs0Var2);
        long jD19 = ws0.d(us0Var, vs0Var2);
        long jB6 = ps0.b(0.38f, ws0.d(us0Var, vs0Var));
        long jD20 = ws0.d(us0Var, vs0Var2);
        long jD21 = ws0.d(us0Var, rl3.A);
        long jD22 = ws0.d(us0Var, rl3.J);
        long jB7 = ps0.b(0.38f, ws0.d(us0Var, rl3.n));
        long jD23 = ws0.d(us0Var, rl3.u);
        vs0 vs0Var3 = rl3.E;
        long jD24 = ws0.d(us0Var, vs0Var3);
        long jD25 = ws0.d(us0Var, vs0Var3);
        long jB8 = ps0.b(0.38f, ws0.d(us0Var, vs0Var3));
        long jD26 = ws0.d(us0Var, vs0Var3);
        vs0 vs0Var4 = rl3.F;
        m76 m76Var3 = new m76(jD, jD2, jB, jD3, j43, j43, j43, j43, jD4, jD5, dc6Var3, jD6, jD7, jB2, jD8, jD9, jD10, jB3, jD11, jD12, jD13, jB4, jD14, jD15, jD16, jB5, jD17, jD18, jD19, jB6, jD20, jD21, jD22, jB7, jD23, jD24, jD25, jB8, jD26, ws0.d(us0Var, vs0Var4), ws0.d(us0Var, vs0Var4), ps0.b(0.38f, ws0.d(us0Var, vs0Var4)), ws0.d(us0Var, vs0Var4));
        us0Var.k0 = m76Var3;
        z92Var.p(false);
        return m76Var3;
    }

    public static Font p(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iS = s(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int iS2 = s(fontStyle, font2.getStyle());
            if (iS2 < iS) {
                font = font2;
                iS = iS2;
            }
        }
        return font;
    }

    public static int s(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // com.aibrowser.runtime.pz3
    public boolean a(gf2 gf2Var, i63 i63Var) {
        return false;
    }

    @Override // com.aibrowser.runtime.pz3
    public int b() {
        return 8;
    }

    @Override // com.aibrowser.runtime.rq5
    public e12 c(p16 p16Var) {
        return new ln3((Object) p16Var, (byte) 12);
    }

    @Override // com.aibrowser.runtime.pz3
    public boolean d(i63 i63Var) {
        hm5 hm5VarW = i63Var.w();
        boolean z = false;
        if (hm5VarW != null && hm5VarW.n) {
            z = true;
        }
        return !z;
    }

    @Override // com.aibrowser.runtime.pz3
    public void e(i63 i63Var, long j, gf2 gf2Var, int i, boolean z) {
        jz3 jz3Var = i63Var.P;
        qz3 qz3Var = jz3Var.d;
        tc3 tc3Var = qz3.e0;
        jz3Var.d.e1(qz3.k0, qz3Var.V0(j), gf2Var, 1, z);
    }

    @Override // com.aibrowser.runtime.pz3
    public boolean f(kq3 kq3Var) {
        return b91.G(ao2.g(t60.Q(kq3Var), false));
    }

    @Override // com.aibrowser.runtime.at6
    public int g() {
        return R.id.view_tree_view_model_store_owner;
    }

    @Override // com.aibrowser.runtime.pz3
    public boolean h(kq3 kq3Var) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0166  */
    /* JADX WARN: Code duplicated, block: B:102:0x0169  */
    /* JADX WARN: Code duplicated, block: B:104:0x018e  */
    /* JADX WARN: Code duplicated, block: B:107:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:108:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:114:0x020f  */
    /* JADX WARN: Code duplicated, block: B:117:0x021b  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00af  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:86:0x011c  */
    /* JADX WARN: Code duplicated, block: B:87:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0121  */
    /* JADX WARN: Code duplicated, block: B:89:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0126  */
    /* JADX WARN: Code duplicated, block: B:91:0x0129  */
    /* JADX WARN: Code duplicated, block: B:94:0x0133  */
    /* JADX WARN: Code duplicated, block: B:96:0x0143  */
    /* JADX WARN: Code duplicated, block: B:99:0x015e  */
    public void i(final boolean z, final boolean z2, final gt3 gt3Var, lq3 lq3Var, final m76 m76Var, final bq5 bq5Var, float f, float f2, z92 z92Var, final int i, final int i2) {
        lq3 lq3Var2;
        int i3;
        int i4;
        int i5;
        float f3;
        float f4;
        boolean z3;
        final lq3 lq3Var3;
        final float f5;
        final float f6;
        s05 s05VarR;
        lq3 lq3Var4;
        float f7;
        int i6;
        float f8;
        boolean zBooleanValue;
        long j;
        qr3 qr3Var;
        qx5 qx5VarA;
        uy5 uy5VarE;
        qx5 qx5VarA2;
        qr3 qr3Var2;
        float f9;
        int i7;
        uy5 uy5VarE2;
        long j2;
        float f10;
        z92Var.X(1035477640);
        int i8 = (z92Var.g(z) ? 4 : 2) | i | (z92Var.g(z2) ? 32 : 16) | (z92Var.f(gt3Var) ? 256 : 128);
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                lq3Var2 = lq3Var;
                i8 |= z92Var.f(lq3Var2) ? 2048 : 1024;
            }
            if (z92Var.f(m76Var)) {
                i3 = 16384;
            } else {
                i3 = 8192;
            }
            int i10 = i8 | i3;
            if (z92Var.f(bq5Var)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            i5 = i10 | i4;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    f3 = f;
                    int i11 = z92Var.c(f3) ? 1048576 : 524288;
                    i5 |= i11;
                } else {
                    f3 = f;
                }
                i5 |= i11;
            } else {
                f3 = f;
            }
            if ((12582912 & i) == 0) {
                if ((i2 & 128) == 0) {
                    f4 = f2;
                    int i12 = z92Var.c(f4) ? 8388608 : 4194304;
                    i5 |= i12;
                } else {
                    f4 = f2;
                }
                i5 |= i12;
            } else {
                f4 = f2;
            }
            if ((38347923 & i5) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z92Var.N(i5 & 1, z3)) {
                z92Var.S();
                if ((i & 1) != 0 || z92Var.x()) {
                    if (i9 != 0) {
                        lq3Var4 = iq3.k;
                    } else {
                        lq3Var4 = lq3Var2;
                    }
                    if ((i2 & 64) != 0) {
                        i5 &= -3670017;
                        f7 = 2.0f;
                    } else {
                        f7 = f3;
                    }
                    if ((i2 & 128) != 0) {
                        lq3 lq3Var5 = lq3Var4;
                        i6 = i5 & (-29360129);
                        lq3Var3 = lq3Var5;
                        f8 = f7;
                        f4 = 1.0f;
                    } else {
                        lq3 lq3Var6 = lq3Var4;
                        i6 = i5;
                        lq3Var3 = lq3Var6;
                        f8 = f7;
                    }
                } else {
                    z92Var.Q();
                    if ((i2 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        i5 &= -29360129;
                    }
                    i6 = i5;
                    lq3Var3 = lq3Var2;
                    f8 = f3;
                }
                z92Var.q();
                zBooleanValue = ((Boolean) ds3.F(gt3Var, z92Var, (i6 >> 6) & 14).getValue()).booleanValue();
                if (!z) {
                    j = m76Var.n;
                } else if (z2) {
                    j = m76Var.o;
                } else if (zBooleanValue) {
                    j = m76Var.l;
                } else {
                    j = m76Var.m;
                }
                qr3Var = qr3.n;
                qx5VarA = vp2.A(qr3Var, z92Var);
                if (z) {
                    z92Var.W(-1674507999);
                    uy5VarE = ss5.a(j, qx5VarA, z92Var);
                    z92Var.p(false);
                } else {
                    z92Var.W(-1674427244);
                    uy5VarE = ip2.E(new ps0(j), z92Var);
                    z92Var.p(false);
                }
                uy5 uy5Var = uy5VarE;
                qx5VarA2 = vp2.A(qr3.l, z92Var);
                if (z) {
                    z92Var.W(-1674245832);
                    if (zBooleanValue) {
                        f10 = f8;
                    } else {
                        f10 = f4;
                    }
                    qx5 qx5Var = el.a;
                    i7 = 0;
                    f9 = f4;
                    qr3Var2 = qr3Var;
                    uy5VarE2 = el.a(new vk1(f10), t60.O, qx5VarA2, null, "DpAnimation", z92Var, 0, 8);
                    z92Var.p(false);
                } else {
                    qr3Var2 = qr3Var;
                    f9 = f4;
                    i7 = 0;
                    z92Var.W(-1674063769);
                    uy5VarE2 = ip2.E(new vk1(f9), z92Var);
                    z92Var.p(false);
                }
                ku3 ku3VarE = ip2.E(t60.d(((vk1) uy5VarE2.getValue()).k, ((ps0) uy5Var.getValue()).a), z92Var);
                if (!z) {
                    j2 = m76Var.g;
                } else if (z2) {
                    j2 = m76Var.h;
                } else if (zBooleanValue) {
                    j2 = m76Var.e;
                } else {
                    j2 = m76Var.f;
                }
                uy5 uy5VarA = ss5.a(j2, vp2.A(qr3Var2, z92Var), z92Var);
                n60 n60Var = (n60) ku3VarE.getValue();
                g70.a(qp2.I(lq3Var3.y0(new m60(n60Var.a, n60Var.b, bq5Var)), new i50((Object) bq5Var, (Object) new e86(new bb3(uy5VarA, uy5.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 1)), (byte) 14)), z92Var, i7);
                f6 = f9;
                f5 = f8;
            } else {
                z92Var.Q();
                lq3Var3 = lq3Var2;
                f5 = f3;
                f6 = f4;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.i74
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.k.i(z, z2, gt3Var, lq3Var3, m76Var, bq5Var, f5, f6, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i8 |= 3072;
        lq3Var2 = lq3Var;
        if (z92Var.f(m76Var)) {
            i3 = 16384;
        } else {
            i3 = 8192;
        }
        int i13 = i8 | i3;
        if (z92Var.f(bq5Var)) {
            i4 = 131072;
        } else {
            i4 = 65536;
        }
        i5 = i13 | i4;
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                f3 = f;
                if (z92Var.c(f3)) {
                }
                i5 |= i11;
            } else {
                f3 = f;
            }
            i5 |= i11;
        } else {
            f3 = f;
        }
        if ((12582912 & i) == 0) {
            if ((i2 & 128) == 0) {
                f4 = f2;
                if (z92Var.c(f4)) {
                }
                i5 |= i12;
            } else {
                f4 = f2;
            }
            i5 |= i12;
        } else {
            f4 = f2;
        }
        if ((38347923 & i5) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z92Var.N(i5 & 1, z3)) {
            z92Var.S();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    lq3Var4 = iq3.k;
                } else {
                    lq3Var4 = lq3Var2;
                }
                if ((i2 & 64) != 0) {
                    i5 &= -3670017;
                    f7 = 2.0f;
                } else {
                    f7 = f3;
                }
                if ((i2 & 128) != 0) {
                    lq3 lq3Var7 = lq3Var4;
                    i6 = i5 & (-29360129);
                    lq3Var3 = lq3Var7;
                    f8 = f7;
                    f4 = 1.0f;
                } else {
                    lq3 lq3Var8 = lq3Var4;
                    i6 = i5;
                    lq3Var3 = lq3Var8;
                    f8 = f7;
                }
            } else {
                if (i9 != 0) {
                    lq3Var4 = iq3.k;
                } else {
                    lq3Var4 = lq3Var2;
                }
                if ((i2 & 64) != 0) {
                    i5 &= -3670017;
                    f7 = 2.0f;
                } else {
                    f7 = f3;
                }
                if ((i2 & 128) != 0) {
                    lq3 lq3Var9 = lq3Var4;
                    i6 = i5 & (-29360129);
                    lq3Var3 = lq3Var9;
                    f8 = f7;
                    f4 = 1.0f;
                } else {
                    lq3 lq3Var10 = lq3Var4;
                    i6 = i5;
                    lq3Var3 = lq3Var10;
                    f8 = f7;
                }
            }
            z92Var.q();
            zBooleanValue = ((Boolean) ds3.F(gt3Var, z92Var, (i6 >> 6) & 14).getValue()).booleanValue();
            if (!z) {
                j = m76Var.n;
            } else if (z2) {
                j = m76Var.o;
            } else if (zBooleanValue) {
                j = m76Var.l;
            } else {
                j = m76Var.m;
            }
            qr3Var = qr3.n;
            qx5VarA = vp2.A(qr3Var, z92Var);
            if (z) {
                z92Var.W(-1674507999);
                uy5VarE = ss5.a(j, qx5VarA, z92Var);
                z92Var.p(false);
            } else {
                z92Var.W(-1674427244);
                uy5VarE = ip2.E(new ps0(j), z92Var);
                z92Var.p(false);
            }
            uy5 uy5Var2 = uy5VarE;
            qx5VarA2 = vp2.A(qr3.l, z92Var);
            if (z) {
                z92Var.W(-1674245832);
                if (zBooleanValue) {
                    f10 = f8;
                } else {
                    f10 = f4;
                }
                qx5 qx5Var2 = el.a;
                i7 = 0;
                f9 = f4;
                qr3Var2 = qr3Var;
                uy5VarE2 = el.a(new vk1(f10), t60.O, qx5VarA2, null, "DpAnimation", z92Var, 0, 8);
                z92Var.p(false);
            } else {
                qr3Var2 = qr3Var;
                f9 = f4;
                i7 = 0;
                z92Var.W(-1674063769);
                uy5VarE2 = ip2.E(new vk1(f9), z92Var);
                z92Var.p(false);
            }
            ku3 ku3VarE2 = ip2.E(t60.d(((vk1) uy5VarE2.getValue()).k, ((ps0) uy5Var2.getValue()).a), z92Var);
            if (!z) {
                j2 = m76Var.g;
            } else if (z2) {
                j2 = m76Var.h;
            } else if (zBooleanValue) {
                j2 = m76Var.e;
            } else {
                j2 = m76Var.f;
            }
            uy5 uy5VarA2 = ss5.a(j2, vp2.A(qr3Var2, z92Var), z92Var);
            n60 n60Var2 = (n60) ku3VarE2.getValue();
            g70.a(qp2.I(lq3Var3.y0(new m60(n60Var2.a, n60Var2.b, bq5Var)), new i50((Object) bq5Var, (Object) new e86(new bb3(uy5VarA2, uy5.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 1)), (byte) 14)), z92Var, i7);
            f6 = f9;
            f5 = f8;
        } else {
            z92Var.Q();
            lq3Var3 = lq3Var2;
            f5 = f3;
            f6 = f4;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.i74
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.k.i(z, z2, gt3Var, lq3Var3, m76Var, bq5Var, f5, f6, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    @Override // com.aibrowser.runtime.yv5
    public boolean j(Object obj, Object obj2) {
        return obj == obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.dv0
    public Object k(x55 x55Var) {
        boolean z = false;
        Object[] objArr = 0;
        switch (this.k) {
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new es3(x55Var.N(ds3.class));
            case 22:
                return new hq3((byte) (objArr == true ? 1 : 0));
            case 23:
                sq0 sq0Var = new sq0();
                ia iaVar = new ia((byte) 2);
                ReferenceQueue referenceQueue = sq0Var.a;
                Set set = sq0Var.b;
                set.add(new sq7(sq0Var, referenceQueue, set, iaVar));
                Thread thread = new Thread(new j4((byte) 11, referenceQueue, set, z), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return sq0Var;
            default:
                return new oq5((Context) x55Var.y(Context.class));
        }
    }

    public void l(final String str, final o82 o82Var, final boolean z, final boolean z2, final st6 st6Var, final gt3 gt3Var, final boolean z3, final o82 o82Var2, final o82 o82Var3, final o82 o82Var4, final o82 o82Var5, final o82 o82Var6, final m76 m76Var, se4 se4Var, final mv0 mv0Var, z92 z92Var, final int i) {
        int i2;
        boolean z4;
        boolean z5;
        final se4 se4Var2;
        se4 ue4Var;
        int i3;
        mv0 mv0VarE0;
        z92Var.X(-1732281618);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(o82Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z4 = z;
            i2 |= z92Var.g(z4) ? 256 : 128;
        } else {
            z4 = z;
        }
        if ((i & 3072) == 0) {
            z5 = z2;
            i2 |= z92Var.g(z5) ? 2048 : 1024;
        } else {
            z5 = z2;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.f(st6Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= z92Var.f(gt3Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= z92Var.g(z3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= z92Var.h(o82Var2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= z92Var.h(o82Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= z92Var.h(o82Var4) ? 536870912 : 268435456;
        }
        int i4 = 14155776 | (z92Var.h(o82Var5) ? 4 : 2) | (z92Var.h(null) ? 32 : 16) | (z92Var.h(null) ? 256 : 128) | (z92Var.h(o82Var6) ? 2048 : 1024) | (z92Var.f(m76Var) ? 16384 : 8192) | 65536;
        if (z92Var.N(i2 & 1, ((i2 & 306783379) == 306783378 && (i4 & 4793491) == 4793490) ? false : true)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ue4Var = new ue4(16.0f, 16.0f, 16.0f, 16.0f);
                i3 = i4 & (-458753);
            } else {
                z92Var.Q();
                i3 = i4 & (-458753);
                ue4Var = se4Var;
            }
            z92Var.q();
            se4 se4Var3 = ue4Var;
            boolean z6 = ((i2 & 14) == 4) | ((i2 & 57344) == 16384);
            Object objK = z92Var.K();
            if (z6 || objK == dx0.a) {
                objK = st6Var.a(new an(str));
                z92Var.g0(objK);
            }
            String str2 = ((yf6) objK).a.l;
            x86 x86Var = new x86();
            if (o82Var2 == null) {
                z92Var.W(1927058812);
                z92Var.p(false);
                mv0VarE0 = null;
            } else {
                z92Var.W(1927058813);
                mv0VarE0 = ds3.e0(-1459717586, new k74(o82Var2), z92Var);
                z92Var.p(false);
            }
            int i5 = i2 >> 9;
            int i6 = i3 << 21;
            et2.a(str2, o82Var, x86Var, mv0VarE0, o82Var3, o82Var4, o82Var5, o82Var6, z5, z4, z3, gt3Var, se4Var3, m76Var, mv0Var, z92Var, ((i2 << 3) & 896) | 6 | (i5 & 458752) | (i5 & 3670016) | (i6 & 29360128) | (i6 & 234881024) | (i6 & 1879048192), (i5 & 7168) | (i2 & 896) | ((i3 >> 9) & 14) | ((i2 >> 6) & 112) | ((i2 >> 3) & 57344) | ((i3 << 6) & 3670016) | 12582912);
            se4Var2 = se4Var3;
        } else {
            z92Var.Q();
            se4Var2 = se4Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.j74
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(i | 1);
                    this.k.l(str, o82Var, z, z2, st6Var, gt3Var, z3, o82Var2, o82Var3, o82Var4, o82Var5, o82Var6, m76Var, se4Var2, mv0Var, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public lq3 m(lq3 lq3Var, x30 x30Var) {
        return lq3Var.y0(new d70(x30Var));
    }

    public Typeface o(Context context, List list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyQ = q((m52[]) list.get(0), contentResolver);
            if (fontFamilyQ == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyQ);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily fontFamilyQ2 = q((m52[]) list.get(i2), contentResolver);
                if (fontFamilyQ2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyQ2);
                }
            }
            return customFallbackBuilder.setStyle(p(fontFamilyQ, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    public FontFamily q(m52[] m52VarArr, ContentResolver contentResolver) {
        Font fontBuild;
        FontFamily.Builder builder = null;
        for (m52 m52Var : m52VarArr) {
            if (Objects.equals(m52Var.a.getScheme(), "systemfont")) {
                fontBuild = r(m52Var);
            } else {
                try {
                    Uri uri = m52Var.a;
                    String str = m52Var.e;
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                        fontBuild = null;
                    } else {
                        try {
                            Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(m52Var.c).setSlant(m52Var.d ? 1 : 0).setTtcIndex(m52Var.b);
                            if (!TextUtils.isEmpty(str)) {
                                ttcIndex.setFontVariationSettings(str);
                            }
                            fontBuild = ttcIndex.build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                    fontBuild = null;
                }
            }
            if (fontBuild != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontBuild);
                } else {
                    builder.addFont(fontBuild);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public Font r(m52 m52Var) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    public String toString() {
        switch (this.k) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return "ReferentialEqualityPolicy";
            case 18:
                int iHashCode = hashCode();
                rl3.u(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return ps4.m("CreationExtras.Key@", string, "<", f35.a.b(Bundle.class).C(), ">");
            case 19:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }

    public es3(Set set) {
        this.k = (byte) 0;
        new HashMap();
        new HashMap();
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ps4.w(it.next());
            throw null;
        }
    }

    public /* synthetic */ es3(byte b, boolean z) {
        this.k = b;
    }
}
