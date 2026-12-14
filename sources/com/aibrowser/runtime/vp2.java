package com.aibrowser.runtime;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vp2 {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;
    public static final /* synthetic */ int c = 0;

    public static final qx5 A(qr3 qr3Var, z92 z92Var) {
        pr3 pr3Var = (pr3) z92Var.j(ql3.a);
        int iOrdinal = qr3Var.ordinal();
        if (iOrdinal == 0) {
            pr3Var.getClass();
            qx5 qx5Var = pr3.b;
            qx5Var.getClass();
            return qx5Var;
        }
        if (iOrdinal == 1) {
            pr3Var.getClass();
            qx5 qx5Var2 = pr3.c;
            qx5Var2.getClass();
            return qx5Var2;
        }
        if (iOrdinal == 2) {
            pr3Var.getClass();
            qx5 qx5Var3 = pr3.d;
            qx5Var3.getClass();
            return qx5Var3;
        }
        if (iOrdinal == 3) {
            pr3Var.getClass();
            qx5 qx5Var4 = pr3.e;
            qx5Var4.getClass();
            return qx5Var4;
        }
        if (iOrdinal == 4) {
            pr3Var.getClass();
            qx5 qx5Var5 = pr3.f;
            qx5Var5.getClass();
            return qx5Var5;
        }
        if (iOrdinal != 5) {
            lw.q();
            return null;
        }
        pr3Var.getClass();
        qx5 qx5Var6 = pr3.g;
        qx5Var6.getClass();
        return qx5Var6;
    }

    public static final gs6 B(gy2 gy2Var, ns6 ns6Var, ks6 ks6Var, o31 o31Var, z92 z92Var) {
        if (ks6Var == null) {
            ks6Var = hq2.z(ns6Var);
        }
        ks6Var.getClass();
        o31Var.getClass();
        ms6 ms6VarF = ns6Var.f();
        ms6VarF.getClass();
        u51 u51Var = new u51(ms6VarF, ks6Var, o31Var);
        gy2Var.getClass();
        String strQ = gy2Var.q();
        if (strQ != null) {
            return u51Var.t(gy2Var, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strQ));
        }
        lw.n("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public static Object C(o82 o82Var, Object obj, g11 g11Var) {
        o82Var.getClass();
        u21 context = g11Var.getContext();
        Object tp2Var = context == iq1.k ? new tp2(g11Var) : new up2(g11Var, context);
        pj6.S(2, o82Var);
        return o82Var.invoke(obj, tp2Var);
    }

    public static void D(int i, int i2) {
        String strB;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strB = be8.b("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    lw.n(ps4.h(i2, "negative size: "));
                    return;
                }
                strB = be8.b("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strB);
        }
    }

    public static void E(int i, int i2, int i3) {
        String strF;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strF = F(i, "start index", i3);
            } else {
                strF = (i2 < 0 || i2 > i3) ? F(i2, "end index", i3) : be8.b("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strF);
        }
    }

    public static String F(int i, String str, int i2) {
        if (i < 0) {
            return be8.b("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return be8.b("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        lw.n(ps4.h(i2, "negative size: "));
        return null;
    }

    public static final void a(z92 z92Var, lq3 lq3Var) {
        f70 f70Var = f70.f;
        int iHashCode = Long.hashCode(z92Var.T);
        lq3 lq3VarD0 = he.d0(z92Var, lq3Var);
        zl4 zl4VarL = z92Var.l();
        xw0.c.getClass();
        z92Var.Z();
        if (z92Var.S) {
            z92Var.k(i63.c0);
        } else {
            z92Var.j0();
        }
        qu2.M(wz7.p, z92Var, f70Var);
        qu2.M(wz7.o, z92Var, zl4VarL);
        qu2.F(z92Var);
        qu2.M(wz7.n, z92Var, lq3VarD0);
        qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
        z92Var.p(true);
    }

    public static y16 b() {
        return new y16(null);
    }

    public static final void c(int i, int i2) {
        if (i < 0 || i >= i2) {
            lw.f(ps4.g(i, i2, "index: ", ", size: "));
        }
    }

    public static void d(String str, Object obj) {
        if (obj != null) {
            return;
        }
        zu3.f(str);
    }

    public static final void e(int i, int i2) {
        if (i < 0 || i > i2) {
            lw.f(ps4.g(i, i2, "index: ", ", size: "));
        }
    }

    public static final void f(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            bv1.g(i3, ps4.q("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            lw.n(ps4.g(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static g11 g(g11 g11Var, g11 g11Var2, o82 o82Var) {
        o82Var.getClass();
        if (o82Var instanceof s10) {
            return ((s10) o82Var).create(g11Var, g11Var2);
        }
        u21 context = g11Var2.getContext();
        return context == iq1.k ? new rp2(g11Var2, g11Var, o82Var) : new sp2(g11Var2, context, o82Var, g11Var);
    }

    public static final int h(int i, y93 y93Var, Object obj) {
        int iD;
        return (obj == null || y93Var.a() == 0 || (i < y93Var.a() && obj.equals(y93Var.b(i))) || (iD = y93Var.d(obj)) == -1) ? i : iD;
    }

    public static final long i(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static final int j(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                lw.n("Step is zero.");
                return 0;
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    public static final long k(double d) {
        return t((float) d, 4294967296L);
    }

    public static final long l(int i) {
        return t(i, 4294967296L);
    }

    public static g11 n(g11 g11Var) {
        g11<Object> g11VarIntercepted;
        g11Var.getClass();
        h11 h11Var = g11Var instanceof h11 ? (h11) g11Var : null;
        return (h11Var == null || (g11VarIntercepted = h11Var.intercepted()) == null) ? g11Var : g11VarIntercepted;
    }

    public static final boolean o(i63 i63Var) {
        if (i63Var.r == null) {
            return false;
        }
        i63 i63VarU = i63Var.u();
        return (i63VarU != null ? i63VarU.r : null) == null || i63Var.Q.b;
    }

    public static gn5 p(o82 o82Var) {
        gn5 gn5Var = new gn5();
        gn5Var.b(g(gn5Var, gn5Var, o82Var));
        return gn5Var;
    }

    public static bm3 q(ia5 ia5Var, int i, int i2, int i3, int i4, int i5, cm3 cm3Var, List list, um4[] um4VarArr, int i6) {
        int i7;
        float f;
        int i8;
        int i9;
        int i10;
        List list2 = list;
        long j = i5;
        int[] iArr = new int[i6];
        int iMax = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int iMin = 0;
        float f2 = 0.0f;
        while (i11 < i6) {
            vl3 vl3Var = (vl3) list2.get(i11);
            float fU = ip2.u(ip2.r(vl3Var));
            if (fU > 0.0f) {
                f2 += fU;
                i12++;
                i8 = i11;
            } else {
                int i14 = i3 - i13;
                um4 um4VarF = um4VarArr[i11];
                if (um4VarF == null) {
                    if (i3 == Integer.MAX_VALUE) {
                        i8 = i11;
                        i9 = i12;
                        i10 = Integer.MAX_VALUE;
                    } else {
                        i8 = i11;
                        i9 = i12;
                        i10 = i14 < 0 ? 0 : i14;
                    }
                    um4VarF = vl3Var.F(ia5Var.b(0, i10, i4, false));
                } else {
                    i8 = i11;
                    i9 = i12;
                }
                um4 um4Var = um4VarF;
                int iJ = ia5Var.j(um4Var);
                int iF = ia5Var.f(um4Var);
                iArr[i8] = iJ;
                int i15 = i14 - iJ;
                if (i15 < 0) {
                    i15 = 0;
                }
                iMin = Math.min(i5, i15);
                i13 += iJ + iMin;
                iMax = Math.max(iMax, iF);
                um4VarArr[i8] = um4Var;
                i12 = i9;
            }
            i11 = i8 + 1;
            j = j;
        }
        long j2 = j;
        int i16 = i12;
        if (i16 == 0) {
            i13 -= iMin;
            i7 = 0;
        } else {
            long j3 = ((long) (i16 - 1)) * j2;
            long jRound = ((long) ((i3 != Integer.MAX_VALUE ? i3 : i) - i13)) - j3;
            if (jRound < 0) {
                jRound = 0;
            }
            float f3 = jRound / f2;
            for (int i17 = 0; i17 < i6; i17++) {
                jRound -= (long) Math.round(ip2.u(ip2.r((vl3) list2.get(i17))) * f3);
            }
            int i18 = iMax;
            int i19 = 0;
            int i20 = 0;
            while (i19 < i6) {
                if (um4VarArr[i19] == null) {
                    vl3 vl3Var2 = (vl3) list2.get(i19);
                    ja5 ja5VarR = ip2.r(vl3Var2);
                    float fU2 = ip2.u(ja5VarR);
                    if (fU2 <= 0.0f) {
                        pl2.b("All weights <= 0 should have placeables");
                    }
                    f = f3;
                    int iSignum = Long.signum(jRound);
                    jRound -= (long) iSignum;
                    int iMax2 = Math.max(0, Math.round(fU2 * f) + iSignum);
                    um4 um4VarF2 = vl3Var2.F(ia5Var.b((!(ja5VarR != null ? ja5VarR.b : true) || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i4, true));
                    int iJ2 = ia5Var.j(um4VarF2);
                    int iF2 = ia5Var.f(um4VarF2);
                    iArr[i19] = iJ2;
                    i20 += iJ2;
                    int iMax3 = Math.max(i18, iF2);
                    um4VarArr[i19] = um4VarF2;
                    i18 = iMax3;
                } else {
                    f = f3;
                }
                i19++;
                list2 = list;
                f3 = f;
            }
            i7 = (int) (((long) i20) + j3);
            int i21 = i3 - i13;
            if (i7 < 0) {
                i7 = 0;
            }
            if (i7 > i21) {
                i7 = i21;
            }
            iMax = i18;
        }
        int i22 = i7 + i13;
        if (i22 < 0) {
            i22 = 0;
        }
        int iMax4 = Math.max(i22, i);
        int iMax5 = Math.max(iMax, Math.max(i2, 0));
        int[] iArr2 = new int[i6];
        ia5Var.e(iMax4, cm3Var, iArr, iArr2);
        return ia5Var.h(um4VarArr, cm3Var, iArr2, iMax4, iMax5);
    }

    public static MappedByteBuffer r(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static void s(bb6 bb6Var, f76 f76Var, pb6 pb6Var, o53 o53Var, kb6 kb6Var, boolean z, k34 k34Var) {
        c15 c15VarB;
        if (z) {
            int i = k34Var.i(zb6.f(bb6Var.b));
            p73 p73Var = new p73(f76Var, (byte) 24);
            String str = g86.a;
            if (i < pb6Var.a.a.l.length()) {
                c15VarB = pb6Var.b(i);
            } else {
                c15VarB = i != 0 ? pb6Var.b(i - 1) : new c15(0.0f, 0.0f, 1.0f, (int) (((eo2) p73Var.a()).a & 4294967295L));
            }
            float f = c15VarB.b;
            float f2 = c15VarB.a;
            long jR = o53Var.R((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
            kb6Var.b(fo2.c((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jR & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jR >> 32)))) << 32), (((long) Float.floatToRawIntBits(c15VarB.c - f2)) << 32) | (((long) Float.floatToRawIntBits(c15VarB.d - f)) & 4294967295L)));
        }
    }

    public static final long t(float f, long j) {
        long jFloatToRawIntBits = j | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        rc6[] rc6VarArr = qc6.b;
        return jFloatToRawIntBits;
    }

    public static final Object u(rd3 rd3Var, cd3 cd3Var, o82 o82Var, x26 x26Var) {
        Object objE;
        if (cd3Var != cd3.l) {
            return (rd3Var.i != cd3.k && (objE = qp2.E(new cl(rd3Var, cd3Var, o82Var, null, (byte) 2), x26Var)) == e31.k) ? objE : nm6.a;
        }
        lw.n("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        return null;
    }

    public static final cp2 z(nn5 nn5Var) {
        String strA0 = q06.a0(nn5Var.a(), "?", "");
        if (qp2.o(nn5Var.h(), sn5.b)) {
            return nn5Var.c() ? cp2.E : cp2.D;
        }
        if (strA0.equals("kotlin.Int")) {
            return nn5Var.c() ? cp2.l : cp2.k;
        }
        if (strA0.equals("kotlin.Boolean")) {
            return nn5Var.c() ? cp2.n : cp2.m;
        }
        if (strA0.equals("kotlin.Double")) {
            return nn5Var.c() ? cp2.p : cp2.o;
        }
        if (strA0.equals("kotlin.Float")) {
            return nn5Var.c() ? cp2.r : cp2.q;
        }
        if (strA0.equals("kotlin.Long")) {
            return nn5Var.c() ? cp2.t : cp2.s;
        }
        if (strA0.equals("kotlin.String")) {
            return nn5Var.c() ? cp2.v : cp2.u;
        }
        if (strA0.equals("kotlin.IntArray")) {
            return cp2.w;
        }
        if (strA0.equals("kotlin.DoubleArray")) {
            return cp2.y;
        }
        if (strA0.equals("kotlin.BooleanArray")) {
            return cp2.x;
        }
        if (strA0.equals("kotlin.FloatArray")) {
            return cp2.z;
        }
        if (strA0.equals("kotlin.LongArray")) {
            return cp2.A;
        }
        if (strA0.equals("kotlin.Array")) {
            return cp2.B;
        }
        return q06.c0(strA0, "kotlin.collections.ArrayList", false) ? cp2.C : cp2.F;
    }

    public abstract void m();

    public abstract void v(boolean z);

    public abstract void w(boolean z);

    public abstract void x();

    public abstract void y();
}
