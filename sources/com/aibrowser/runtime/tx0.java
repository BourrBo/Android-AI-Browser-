package com.aibrowser.runtime;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tx0 implements nx0 {
    public nk4 A;
    public tx0 B;
    public int C;
    public final d45 D;
    public final v35 E;
    public final z92 F;
    public byte G;
    public final ox0 k;
    public final kr l;
    public final AtomicReference m = new AtomicReference(null);
    public final Object n = new Object();
    public final gu3 o;
    public final bu5 p;
    public final du3 q;
    public final eu3 r;
    public final eu3 s;
    public final du3 t;
    public final an0 u;
    public final an0 v;
    public final du3 w;
    public du3 x;
    public boolean y;
    public gr5 z;

    public tx0(kr krVar, ox0 ox0Var) {
        this.k = ox0Var;
        this.l = krVar;
        eu3 eu3Var = new eu3();
        gu3 gu3Var = eu3Var.e;
        if (gu3Var == null) {
            gu3Var = new gu3(eu3Var);
            eu3Var.e = gu3Var;
        }
        gu3 gu3Var2 = gu3Var;
        this.o = gu3Var2;
        bu5 bu5Var = new bu5();
        if (ox0Var.d()) {
            bu5Var.u = new et3();
        }
        if (ox0Var.f()) {
            bu5Var.b();
        }
        this.p = bu5Var;
        this.q = ao2.m();
        this.r = new eu3();
        this.s = new eu3();
        this.t = ao2.m();
        an0 an0Var = new an0();
        this.u = an0Var;
        an0 an0Var2 = new an0();
        this.v = an0Var2;
        this.w = ao2.m();
        this.x = ao2.m();
        d45 d45Var = new d45((Object) ox0Var, (byte) 11);
        this.D = d45Var;
        this.E = new v35();
        z92 z92Var = new z92(krVar, ox0Var, du5.a(bu5Var), gu3Var2, an0Var, an0Var2, d45Var, this);
        ox0Var.p(z92Var);
        this.F = z92Var;
    }

    public final void A(o82 o82Var) {
        boolean zI = i();
        q();
        ox0 ox0Var = this.k;
        if (!zI) {
            ox0Var.a(this, o82Var);
            return;
        }
        z92 z92Var = this.F;
        z92Var.z = 0;
        z92Var.y = true;
        ox0Var.a(this, o82Var);
        if (z92Var.F || z92Var.z != 0) {
            ur4.a("Cannot disable reuse from root if it was caused by other groups");
        }
        z92Var.z = -1;
        z92Var.y = false;
    }

    public final void a() {
        this.m.set(null);
        this.u.s.S();
        this.v.s.S();
        gu3 gu3Var = this.o;
        if (gu3Var.k.g()) {
            return;
        }
        v35 v35Var = this.E;
        try {
            v35Var.g(gu3Var, this.F.y());
            v35Var.b();
        } finally {
            v35Var.a();
        }
    }

    public final void b(Object obj, boolean z) {
        Object objG = this.q.g(obj);
        if (objG == null) {
            return;
        }
        boolean z2 = objG instanceof eu3;
        eq2 eq2Var = eq2.k;
        eu3 eu3Var = this.r;
        eu3 eu3Var2 = this.s;
        du3 du3Var = this.w;
        if (!z2) {
            s05 s05Var = (s05) objG;
            if (ao2.x(du3Var, obj, s05Var) || s05Var.b(obj) == eq2Var) {
                return;
            }
            if (s05Var.g == null || z) {
                eu3Var.a(s05Var);
                return;
            } else {
                eu3Var2.a(s05Var);
                return;
            }
        }
        eu3 eu3Var3 = (eu3) objG;
        Object[] objArr = eu3Var3.b;
        long[] jArr = eu3Var3.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        s05 s05Var2 = (s05) objArr[(i << 3) + i3];
                        if (!ao2.x(du3Var, obj, s05Var2) && s05Var2.b(obj) != eq2Var) {
                            if (s05Var2.g == null || z) {
                                eu3Var.a(s05Var2);
                            } else {
                                eu3Var2.a(s05Var2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:220:0x0122 A[EDGE_INSN: B:220:0x0122->B:215:0x0122 BREAK  A[LOOP:13: B:63:0x0151->B:74:0x0185], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0185 A[LOOP:13: B:63:0x0151->B:74:0x0185, LOOP_END] */
    public final void c(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean zC;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean zG;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c2;
        long j8;
        int i;
        int i2;
        boolean z2 = set instanceof id5;
        du3 du3Var = this.t;
        Object obj = null;
        int i3 = 8;
        if (z2) {
            eu3 eu3Var = ((id5) set).k;
            Object[] objArr = eu3Var.b;
            long[] jArr9 = eu3Var.a;
            int length = jArr9.length - 2;
            if (length >= 0) {
                int i4 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr9[i4];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i4 << 3) + i6];
                                c2 = c3;
                                if (obj2 instanceof s05) {
                                    ((s05) obj2).b(obj);
                                } else {
                                    b(obj2, z);
                                    Object objG = du3Var.g(obj2);
                                    if (objG != null) {
                                        if (objG instanceof eu3) {
                                            eu3 eu3Var2 = (eu3) objG;
                                            Object[] objArr2 = eu3Var2.b;
                                            long[] jArr10 = eu3Var2.a;
                                            int length2 = jArr10.length - 2;
                                            if (length2 >= 0) {
                                                int i7 = i3;
                                                i = length;
                                                int i8 = 0;
                                                while (true) {
                                                    long j10 = jArr10[i8];
                                                    j8 = j9;
                                                    long[] jArr11 = jArr10;
                                                    if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                                        int i10 = 0;
                                                        while (i10 < i9) {
                                                            if ((j10 & 255) < 128) {
                                                                b((pd1) objArr2[(i8 << 3) + i10], z);
                                                            }
                                                            j10 >>= i7;
                                                            i10++;
                                                            jArr9 = jArr9;
                                                        }
                                                        jArr8 = jArr9;
                                                        if (i9 != i7) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr8 = jArr9;
                                                    }
                                                    if (i8 == length2) {
                                                        break;
                                                    }
                                                    i8++;
                                                    jArr10 = jArr11;
                                                    j9 = j8;
                                                    jArr9 = jArr8;
                                                    i7 = 8;
                                                }
                                            }
                                        } else {
                                            jArr8 = jArr9;
                                            j8 = j9;
                                            i = length;
                                            b((pd1) objG, z);
                                        }
                                    }
                                    i2 = 8;
                                }
                                jArr8 = jArr9;
                                j8 = j9;
                                i = length;
                                i2 = 8;
                            } else {
                                jArr8 = jArr9;
                                c2 = c3;
                                j8 = j9;
                                i = length;
                                i2 = i3;
                            }
                            j9 = j8 >> i2;
                            i6++;
                            length = i;
                            i3 = i2;
                            c3 = c2;
                            jArr9 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr9;
                        c = c3;
                        int i11 = length;
                        if (i5 != i3) {
                            break;
                        } else {
                            length = i11;
                        }
                    } else {
                        jArr7 = jArr9;
                        c = 7;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr9 = jArr7;
                    obj = null;
                    i3 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof s05) {
                    ((s05) obj3).b(null);
                } else {
                    b(obj3, z);
                    Object objG2 = du3Var.g(obj3);
                    if (objG2 != null) {
                        if (objG2 instanceof eu3) {
                            eu3 eu3Var3 = (eu3) objG2;
                            Object[] objArr3 = eu3Var3.b;
                            long[] jArr12 = eu3Var3.a;
                            int length3 = jArr12.length - 2;
                            if (length3 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j11 = jArr12[i12];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length3) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length3)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j11 & 255) < 128) {
                                                b((pd1) objArr3[(i12 << 3) + i14], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        } else if (i12 != length3) {
                                            break;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            }
                        } else {
                            b((pd1) objG2, z);
                        }
                    }
                }
            }
        }
        du3 du3Var2 = this.q;
        eu3 eu3Var4 = this.r;
        if (z) {
            eu3 eu3Var5 = this.s;
            if (eu3Var5.h()) {
                long[] jArr13 = du3Var2.a;
                int length4 = jArr13.length - 2;
                if (length4 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr13[i15];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i16 = 8 - ((~(i15 - length4)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & j2) < j) {
                                    int i18 = (i15 << 3) + i17;
                                    Object obj4 = du3Var2.b[i18];
                                    Object obj5 = du3Var2.c[i18];
                                    if (obj5 instanceof eu3) {
                                        eu3 eu3Var6 = (eu3) obj5;
                                        Object[] objArr4 = eu3Var6.b;
                                        long[] jArr14 = eu3Var6.a;
                                        int length5 = jArr14.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i19 = 0;
                                            while (true) {
                                                long j13 = jArr14[i19];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr15 = jArr14;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                    int i21 = 0;
                                                    while (i21 < i20) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr13;
                                                            int i22 = (i19 << 3) + i21;
                                                            j7 = j13;
                                                            s05 s05Var = (s05) objArr5[i22];
                                                            if (eu3Var5.c(s05Var) || eu3Var4.c(s05Var)) {
                                                                eu3Var6.m(i22);
                                                            }
                                                        } else {
                                                            jArr6 = jArr13;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        i21++;
                                                        jArr13 = jArr6;
                                                    }
                                                    jArr5 = jArr13;
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr13;
                                                }
                                                if (i19 == length5) {
                                                    break;
                                                }
                                                i19++;
                                                objArr4 = objArr5;
                                                jArr14 = jArr15;
                                                jArr13 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr13;
                                            j6 = j12;
                                        }
                                        zG = eu3Var6.g();
                                    } else {
                                        jArr5 = jArr13;
                                        j6 = j12;
                                        obj5.getClass();
                                        s05 s05Var2 = (s05) obj5;
                                        zG = eu3Var5.c(s05Var2) || eu3Var4.c(s05Var2);
                                    }
                                    if (zG) {
                                        du3Var2.m(i18);
                                    }
                                } else {
                                    jArr5 = jArr13;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i17++;
                                jArr13 = jArr5;
                            }
                            jArr4 = jArr13;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr13;
                        }
                        if (i15 == length4) {
                            break;
                        }
                        i15++;
                        jArr13 = jArr4;
                    }
                }
                eu3Var5.b();
                h();
                return;
            }
        }
        if (eu3Var4.h()) {
            long[] jArr16 = du3Var2.a;
            int length6 = jArr16.length - 2;
            if (length6 >= 0) {
                int i23 = 0;
                while (true) {
                    long j14 = jArr16[i23];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i24 = 8 - ((~(i23 - length6)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & j2) < j) {
                                int i26 = (i23 << 3) + i25;
                                Object obj6 = du3Var2.b[i26];
                                Object obj7 = du3Var2.c[i26];
                                if (obj7 instanceof eu3) {
                                    eu3 eu3Var7 = (eu3) obj7;
                                    Object[] objArr6 = eu3Var7.b;
                                    long[] jArr17 = eu3Var7.a;
                                    int length7 = jArr17.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i27 = 0;
                                        while (true) {
                                            long j15 = jArr17[i27];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr18 = jArr17;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i28 = 8 - ((~(i27 - length7)) >>> 31);
                                                int i29 = 0;
                                                while (i29 < i28) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr16;
                                                        int i30 = (i27 << 3) + i29;
                                                        j5 = j15;
                                                        if (eu3Var4.c((s05) objArr7[i30])) {
                                                            eu3Var7.m(i30);
                                                        }
                                                    } else {
                                                        jArr3 = jArr16;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i29++;
                                                    jArr16 = jArr3;
                                                }
                                                jArr2 = jArr16;
                                                if (i28 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr16;
                                            }
                                            if (i27 == length7) {
                                                break;
                                            }
                                            i27++;
                                            objArr6 = objArr7;
                                            jArr17 = jArr18;
                                            jArr16 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr16;
                                        j4 = j14;
                                    }
                                    zC = eu3Var7.g();
                                } else {
                                    jArr2 = jArr16;
                                    j4 = j14;
                                    obj7.getClass();
                                    zC = eu3Var4.c((s05) obj7);
                                }
                                if (zC) {
                                    du3Var2.m(i26);
                                }
                            } else {
                                jArr2 = jArr16;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i25++;
                            jArr16 = jArr2;
                        }
                        jArr = jArr16;
                        if (i24 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr16;
                    }
                    if (i23 == length6) {
                        break;
                    }
                    i23++;
                    jArr16 = jArr;
                }
            }
            h();
            eu3Var4.b();
        }
    }

    public final void d() {
        synchronized (this.n) {
            try {
                e(this.u);
                o();
            } catch (Throwable th) {
                try {
                    if (!this.o.k.g()) {
                        v35 v35Var = this.E;
                        try {
                            v35Var.g(this.o, this.F.y());
                            v35Var.b();
                        } finally {
                            v35Var.a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    a();
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:161:0x013e A[EDGE_INSN: B:161:0x013e->B:79:0x013e BREAK  A[LOOP:2: B:141:0x00f1->B:77:0x0134], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0134 A[Catch: all -> 0x0124, LOOP:2: B:141:0x00f1->B:77:0x0134, LOOP_END, TryCatch #3 {all -> 0x0124, blocks: (B:61:0x00f1, B:63:0x0100, B:65:0x010a, B:67:0x0110, B:69:0x0120, B:73:0x0129, B:79:0x013e, B:87:0x0160, B:90:0x0173, B:77:0x0134, B:82:0x0148, B:96:0x0191, B:98:0x019d), top: B:141:0x00f1 }] */
    public final void e(an0 an0Var) throws Throwable {
        v35 v35Var;
        long[] jArr;
        int i;
        long[] jArr2;
        v35 v35Var2;
        long j;
        char c;
        long j2;
        int i2;
        boolean zG;
        long j3;
        an0 an0Var2 = this.v;
        z92 z92Var = this.F;
        rx0 rx0VarY = z92Var.y();
        v35 v35Var3 = this.E;
        v35Var3.g(this.o, rx0VarY);
        try {
            if (an0Var.s.U()) {
                try {
                    if (an0Var2.s.U() && this.A == null) {
                        v35Var3.b();
                    }
                    return;
                } finally {
                    v35Var3.a();
                }
            }
            nk4 nk4Var = this.A;
            dw dwVarD = nk4Var != null ? nk4Var.d() : this.l;
            nk4 nk4Var2 = this.A;
            try {
                Trace.beginSection(dwVarD.equals(nk4Var2 != null ? nk4Var2.d() : null) ? "Compose:recordChanges" : "Compose:applyChanges");
                try {
                    nk4 nk4Var3 = this.A;
                    v35 v35VarE = nk4Var3 != null ? nk4Var3.e() : v35Var3;
                    bu5 bu5Var = this.p;
                    rx0 rx0VarY2 = z92Var.y();
                    eu5 eu5VarE = du5.a(bu5Var).e();
                    int i3 = 0;
                    try {
                        an0Var.n0(dwVarD, eu5VarE, v35VarE, rx0VarY2);
                        eu5VarE.e(true);
                        dwVarD.s();
                        Trace.endSection();
                        v35Var3.c();
                        v35Var3.d();
                        if (this.y) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.y = false;
                                du3 du3Var = this.q;
                                long[] jArr3 = du3Var.a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j4 = jArr3[i4];
                                        char c2 = 7;
                                        long j5 = -9187201950435737472L;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i5 = 8;
                                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                                            int i7 = i3;
                                            while (i7 < i6) {
                                                if ((j4 & 255) < 128) {
                                                    c = c2;
                                                    int i8 = (i4 << 3) + i7;
                                                    j2 = j5;
                                                    Object obj = du3Var.b[i8];
                                                    Object obj2 = du3Var.c[i8];
                                                    if (obj2 instanceof eu3) {
                                                        eu3 eu3Var = (eu3) obj2;
                                                        Object[] objArr = eu3Var.b;
                                                        long[] jArr4 = eu3Var.a;
                                                        int i9 = i5;
                                                        int length2 = jArr4.length - 2;
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        v35Var2 = v35Var3;
                                                        if (length2 >= 0) {
                                                            int i10 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j6 = jArr4[i10];
                                                                    j = j4;
                                                                    long[] jArr5 = jArr4;
                                                                    if ((((~j6) << c) & j6 & j2) == j2) {
                                                                        if (i10 != length2) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                        jArr4 = jArr5;
                                                                        j4 = j;
                                                                        i9 = 8;
                                                                    } else {
                                                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                                        for (int i12 = 0; i12 < i11; i12++) {
                                                                            if ((j6 & 255) < 128) {
                                                                                j3 = j6;
                                                                                int i13 = (i10 << 3) + i12;
                                                                                if (!((s05) objArr[i13]).a()) {
                                                                                    eu3Var.m(i13);
                                                                                }
                                                                            } else {
                                                                                j3 = j6;
                                                                            }
                                                                            j6 = j3 >> i9;
                                                                        }
                                                                        if (i11 != i9) {
                                                                            break;
                                                                        }
                                                                        if (i10 != length2) {
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                        jArr4 = jArr5;
                                                                        j4 = j;
                                                                        i9 = 8;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j = j4;
                                                        }
                                                        zG = eu3Var.g();
                                                    } else {
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        v35Var2 = v35Var3;
                                                        j = j4;
                                                        obj2.getClass();
                                                        zG = !((s05) obj2).a();
                                                    }
                                                    if (zG) {
                                                        du3Var.m(i8);
                                                    }
                                                    i2 = 8;
                                                } else {
                                                    i = i7;
                                                    jArr2 = jArr3;
                                                    v35Var2 = v35Var3;
                                                    j = j4;
                                                    c = c2;
                                                    j2 = j5;
                                                    i2 = i5;
                                                }
                                                j4 = j >> i2;
                                                i7 = i + 1;
                                                i5 = i2;
                                                c2 = c;
                                                j5 = j2;
                                                v35Var3 = v35Var2;
                                                jArr3 = jArr2;
                                            }
                                            jArr = jArr3;
                                            v35Var = v35Var3;
                                            if (i6 != i5) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr3;
                                            v35Var = v35Var3;
                                        }
                                        if (i4 == length) {
                                            break;
                                        }
                                        i4++;
                                        v35Var3 = v35Var;
                                        jArr3 = jArr;
                                        i3 = 0;
                                    }
                                } else {
                                    v35Var = v35Var3;
                                }
                                h();
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            v35Var = v35Var3;
                        }
                        try {
                            if (an0Var2.s.U() && this.A == null) {
                                v35Var.b();
                            }
                            return;
                        } finally {
                            v35Var.a();
                        }
                    } catch (Throwable th3) {
                        try {
                            eu5VarE.e(false);
                            throw th3;
                        } catch (Throwable th4) {
                            th = th4;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        try {
            if (an0Var2.s.U() && this.A == null) {
                v35Var3.b();
            }
            throw th;
        } finally {
            v35Var3.a();
        }
    }

    public final void f() {
        synchronized (this.n) {
            try {
                an0 an0Var = this.v;
                an0Var.getClass();
                if (!an0Var.s.U()) {
                    e(this.v);
                }
            } catch (Throwable th) {
                try {
                    if (!this.o.k.g()) {
                        v35 v35Var = this.E;
                        try {
                            v35Var.g(this.o, this.F.y());
                            v35Var.b();
                        } finally {
                            v35Var.a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    a();
                    throw th2;
                }
            }
        }
    }

    public final void g() {
        synchronized (this.n) {
            try {
                this.F.v = null;
                if (!this.o.k.g()) {
                    v35 v35Var = this.E;
                    try {
                        v35Var.g(this.o, this.F.y());
                        v35Var.b();
                        v35Var.a();
                    } catch (Throwable th) {
                        v35Var.a();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    if (!this.o.k.g()) {
                        v35 v35Var2 = this.E;
                        try {
                            v35Var2.g(this.o, this.F.y());
                            v35Var2.b();
                        } finally {
                            v35Var2.a();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    a();
                    throw th3;
                }
            }
        }
    }

    public final void h() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        long j4;
        char c2;
        long j5;
        long j6;
        int i3;
        boolean zG;
        int i4;
        int i5;
        du3 du3Var = this.t;
        long[] jArr3 = du3Var.a;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j9 = jArr3[i7];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i10 = (i7 << 3) + i9;
                            Object obj = du3Var.b[i10];
                            Object obj2 = du3Var.c[i10];
                            c2 = c3;
                            boolean z = obj2 instanceof eu3;
                            j5 = j8;
                            du3 du3Var2 = this.q;
                            if (z) {
                                eu3 eu3Var = (eu3) obj2;
                                Object[] objArr = eu3Var.b;
                                long[] jArr4 = eu3Var.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i11 = i6;
                                    j6 = j9;
                                    int i12 = 0;
                                    while (true) {
                                        long j10 = jArr4[i12];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j10 & j4) < 128) {
                                                    i4 = i14;
                                                    int i15 = (i12 << 3) + i4;
                                                    i5 = i9;
                                                    if (!du3Var2.c((pd1) objArr[i15])) {
                                                        eu3Var.m(i15);
                                                    }
                                                } else {
                                                    i4 = i14;
                                                    i5 = i9;
                                                }
                                                j10 >>= i11;
                                                i14 = i4 + 1;
                                                i9 = i5;
                                            }
                                            i2 = i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = i9;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        jArr3 = jArr2;
                                        length = i;
                                        i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    i2 = i9;
                                    j6 = j9;
                                }
                                zG = eu3Var.g();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j6 = j9;
                                obj2.getClass();
                                zG = !du3Var2.c((pd1) obj2);
                            }
                            if (zG) {
                                du3Var.m(i10);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            i2 = i9;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i3 = i6;
                        }
                        j9 = j6 >> i3;
                        i9 = i2 + 1;
                        i6 = i3;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i16 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i6 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        eu3 eu3Var2 = this.s;
        if (!eu3Var2.h()) {
            return;
        }
        Object[] objArr2 = eu3Var2.b;
        long[] jArr5 = eu3Var2.a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j11 = jArr5[i17];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j11 & j) < j3) {
                        int i20 = (i17 << 3) + i19;
                        if (((s05) objArr2[i20]).g == null) {
                            eu3Var2.m(i20);
                        }
                    }
                    j11 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final boolean i() {
        boolean z;
        synchronized (this.n) {
            z = true;
            if (this.G != 1) {
                z = false;
            }
            if (z) {
                this.G = (byte) 0;
            }
        }
        return z;
    }

    public final void j(o82 o82Var) {
        try {
            synchronized (this.n) {
                n();
                du3 du3Var = this.x;
                this.x = ao2.m();
                try {
                    z92 z92Var = this.F;
                    gr5 gr5Var = this.z;
                    if (!z92Var.e.s.U()) {
                        ix0.a("Expected applyChanges() to have been called");
                    }
                    z92Var.P = gr5Var;
                    try {
                        z92Var.n(du3Var, o82Var);
                        z92Var.P = null;
                    } catch (Throwable th) {
                        z92Var.P = null;
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.x = du3Var;
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                if (!this.o.k.g()) {
                    v35 v35Var = this.E;
                    try {
                        v35Var.g(this.o, this.F.y());
                        v35Var.b();
                    } finally {
                        v35Var.a();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                a();
                throw th4;
            }
        }
    }

    public final nk4 k(boolean z, o82 o82Var) {
        if (this.A != null) {
            ur4.b("A pausable composition is in progress");
        }
        nk4 nk4Var = new nk4(this, this.k, this.F, this.o, o82Var, z, this.l, this.n);
        this.A = nk4Var;
        return nk4Var;
    }

    public final void l() {
        synchronized (this.n) {
            try {
                if (this.A != null) {
                    ur4.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z = this.p.l == 0;
                if (!z || !this.o.k.g()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        v35 v35Var = this.E;
                        try {
                            v35Var.g(this.o, this.F.y());
                            if (!z) {
                                bu5 bu5Var = this.p;
                                v35 v35Var2 = this.E;
                                eu5 eu5VarE = bu5Var.e();
                                try {
                                    eu5VarE.m(eu5VarE.t, new wa0(v35Var2, eu5VarE, (byte) 24));
                                    eu5VarE.e(true);
                                    this.l.s();
                                    v35Var.c();
                                } catch (Throwable th) {
                                    eu5VarE.e(false);
                                    throw th;
                                }
                            }
                            v35Var.b();
                            v35Var.a();
                            Trace.endSection();
                        } catch (Throwable th2) {
                            v35Var.a();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                this.q.a();
                this.t.a();
                this.x.a();
                this.u.s.S();
                this.v.s.S();
                z92 z92Var = this.F;
                z92Var.E.clear();
                z92Var.s.clear();
                z92Var.e.s.S();
                z92Var.v = null;
                this.G = (byte) 1;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void m() {
        synchronized (this.n) {
            try {
                if (this.F.F) {
                    ur4.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.G != 3) {
                    this.G = (byte) 3;
                    an0 an0Var = this.F.L;
                    if (an0Var != null) {
                        e(an0Var);
                    }
                    boolean z = this.p.l == 0;
                    if (!z || !this.o.k.g()) {
                        v35 v35Var = this.E;
                        try {
                            v35Var.g(this.o, this.F.y());
                            if (!z) {
                                bu5 bu5Var = this.p;
                                v35 v35Var2 = this.E;
                                eu5 eu5VarE = bu5Var.e();
                                try {
                                    eu5VarE.m(eu5VarE.t, new i0(v35Var2, (byte) 4));
                                    eu5VarE.G();
                                    eu5VarE.e(true);
                                    this.l.f();
                                    this.l.s();
                                    v35Var.c();
                                } catch (Throwable th) {
                                    eu5VarE.e(false);
                                    throw th;
                                }
                            }
                            v35Var.b();
                            v35Var.a();
                        } catch (Throwable th2) {
                            v35Var.a();
                            throw th2;
                        }
                    }
                    this.w.a();
                    z92 z92Var = this.F;
                    z92Var.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        z92Var.b.u(z92Var);
                        z92Var.E.clear();
                        z92Var.s.clear();
                        z92Var.e.s.S();
                        z92Var.v = null;
                        z92Var.a.f();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.k.v(this);
    }

    public final void n() {
        Object obj = b91.b;
        AtomicReference atomicReference = this.m;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                ix0.b("pending composition has not been applied");
                lw.m();
                return;
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                ix0.b("corrupt pendingModifications drain: " + atomicReference);
                lw.m();
                return;
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.m;
        Object andSet = atomicReference.getAndSet(null);
        if (qp2.o(andSet, b91.b)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            if (this.A == null) {
                ix0.a("calling recordModificationsOf and applyChanges concurrently is not supported");
            }
        } else {
            ix0.b("corrupt pendingModifications drain: " + atomicReference);
            lw.m();
        }
    }

    public final void p() {
        sq1 sq1Var = sq1.k;
        AtomicReference atomicReference = this.m;
        Object andSet = atomicReference.getAndSet(sq1Var);
        if (qp2.o(andSet, b91.b) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            ix0.b("corrupt pendingModifications drain: " + atomicReference);
            lw.m();
            return;
        }
        for (Set set : (Set[]) andSet) {
            c(set, false);
        }
    }

    public final void q() {
        String str;
        byte b = this.G;
        if (b != 0) {
            if (b == 1) {
                str = "The composition should be activated before setting content.";
            } else if (b != 2) {
                str = b != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            ur4.b(str);
        }
        if (this.A == null) {
            return;
        }
        ur4.b("A pausable composition is in progress");
    }

    public final void r(ArrayList arrayList) {
        gu3 gu3Var = this.o;
        z92 z92Var = this.F;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((as3) ((gh4) arrayList.get(i)).k).b().equals(this)) {
                ix0.a("Check failed");
                break;
            }
        }
        try {
            z92Var.getClass();
            Trace.beginSection("Compose:insertMovableContent");
            try {
                try {
                    z92Var.A(arrayList);
                    z92Var.i();
                    Trace.endSection();
                } catch (Throwable th) {
                    z92Var.a();
                    throw th;
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (!gu3Var.k.g()) {
                    v35 v35Var = this.E;
                    try {
                        v35Var.g(gu3Var, z92Var.y());
                        v35Var.b();
                    } finally {
                        v35Var.a();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                a();
                throw th4;
            }
        }
    }

    public final eq2 s(s05 s05Var, Object obj) {
        tx0 tx0Var;
        int i = s05Var.b;
        if ((i & 2) != 0) {
            s05Var.b = i | 4;
        }
        t92 t92Var = s05Var.c;
        if (t92Var == null || !t92Var.a()) {
            return eq2.k;
        }
        bu5 bu5Var = this.p;
        bu5Var.getClass();
        t92 t92Var2 = s05Var.c;
        if (t92Var2 != null && bu5Var.f(b91.l(t92Var2))) {
            if (s05Var.d == null) {
                return eq2.k;
            }
            eq2 eq2VarT = t(s05Var, t92Var, obj);
            if (eq2VarT != eq2.k) {
                this.D.h();
            }
            return eq2VarT;
        }
        synchronized (this.n) {
            tx0Var = this.B;
        }
        if (tx0Var != null) {
            z92 z92Var = tx0Var.F;
            if (z92Var.F && z92Var.b0(s05Var, obj)) {
                return eq2.n;
            }
        }
        return eq2.k;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1 A[Catch: all -> 0x0044, LOOP:0: B:48:0x008a->B:60:0x00c1, LOOP_END, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9 A[Catch: all -> 0x0044, EDGE_INSN: B:64:0x00c9->B:65:0x00ce BREAK  A[LOOP:0: B:48:0x008a->B:60:0x00c1], TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00c9 A[SYNTHETIC] */
    public final eq2 t(s05 s05Var, t92 t92Var, Object obj) {
        synchronized (this.n) {
            try {
                tx0 tx0Var = this.B;
                tx0 tx0Var2 = null;
                if (tx0Var != null) {
                    bu5 bu5Var = this.p;
                    int i = this.C;
                    if (bu5Var.q) {
                        ix0.a("Writer is active");
                    }
                    if (i < 0 || i >= bu5Var.l) {
                        ix0.a("Invalid group index");
                    }
                    t92 t92VarL = b91.l(t92Var);
                    if (bu5Var.f(t92VarL)) {
                        int i2 = bu5Var.k[(i * 5) + 3] + i;
                        int i3 = t92VarL.a;
                        if (i > i3 || i3 >= i2) {
                            tx0Var = null;
                        }
                    } else {
                        tx0Var = null;
                    }
                    tx0Var2 = tx0Var;
                }
                if (tx0Var2 == null) {
                    z92 z92Var = this.F;
                    if (z92Var.F && z92Var.b0(s05Var, obj)) {
                        return eq2.n;
                    }
                    if (obj != null) {
                        boolean z = obj instanceof pd1;
                        du3 du3Var = this.x;
                        if (z) {
                            Object objG = du3Var.g(s05Var);
                            if (objG == null) {
                                ao2.i(this.x, s05Var, obj);
                                break;
                            }
                            if (objG instanceof eu3) {
                                eu3 eu3Var = (eu3) objG;
                                Object[] objArr = eu3Var.b;
                                long[] jArr = eu3Var.a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    ao2.i(this.x, s05Var, obj);
                                    break;
                                }
                                int i4 = 0;
                                loop0: while (true) {
                                    long j = jArr[i4];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                                        for (int i6 = 0; i6 < i5; i6++) {
                                            if ((255 & j) < 128 && objArr[(i4 << 3) + i6] == wz7.w) {
                                                break loop0;
                                            }
                                            j >>= 8;
                                        }
                                        if (i5 == 8) {
                                            if (i4 == length) {
                                                i4++;
                                            }
                                        }
                                        ao2.i(this.x, s05Var, obj);
                                        break;
                                    }
                                    if (i4 == length) {
                                        ao2.i(this.x, s05Var, obj);
                                        break;
                                    }
                                    i4++;
                                }
                            } else {
                                if (objG != wz7.w) {
                                    ao2.i(this.x, s05Var, obj);
                                    break;
                                }
                            }
                        } else {
                            du3Var.n(s05Var, wz7.w);
                        }
                    } else {
                        this.x.n(s05Var, wz7.w);
                    }
                }
                if (tx0Var2 != null) {
                    return tx0Var2.t(s05Var, t92Var, obj);
                }
                this.k.l(this);
                return this.F.F ? eq2.m : eq2.l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u(Object obj) {
        Object objG = this.q.g(obj);
        if (objG == null) {
            return;
        }
        boolean z = objG instanceof eu3;
        eq2 eq2Var = eq2.n;
        du3 du3Var = this.w;
        if (!z) {
            s05 s05Var = (s05) objG;
            if (s05Var.b(obj) != eq2Var || (obj instanceof pd1)) {
                return;
            }
            ao2.i(du3Var, obj, s05Var);
            return;
        }
        eu3 eu3Var = (eu3) objG;
        Object[] objArr = eu3Var.b;
        long[] jArr = eu3Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        s05 s05Var2 = (s05) objArr[(i << 3) + i3];
                        if (s05Var2.b(obj) == eq2Var && !(obj instanceof pd1)) {
                            ao2.i(du3Var, obj, s05Var2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b A[LOOP:0: B:7:0x001c->B:21:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[SYNTHETIC] */
    public final boolean v(Set set) {
        boolean z = set instanceof id5;
        du3 du3Var = this.t;
        du3 du3Var2 = this.q;
        if (z) {
            eu3 eu3Var = ((id5) set).k;
            Object[] objArr = eu3Var.b;
            long[] jArr = eu3Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (du3Var2.c(obj) || du3Var.c(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (du3Var2.c(obj2) || du3Var.c(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean w() {
        synchronized (this.n) {
            nk4 nk4Var = this.A;
            boolean z = false;
            if (nk4Var != null && !nk4Var.g()) {
                nk4Var.i();
                nk4Var.d().y();
                return false;
            }
            n();
            try {
                du3 du3Var = this.x;
                this.x = ao2.m();
                try {
                    z92 z92Var = this.F;
                    gr5 gr5Var = this.z;
                    n64 n64Var = z92Var.e.s;
                    if (!n64Var.U()) {
                        ix0.a("Expected applyChanges() to have been called");
                    }
                    if (du3Var.e > 0 || !z92Var.s.isEmpty()) {
                        z92Var.P = gr5Var;
                        try {
                            z92Var.n(du3Var, null);
                            z92Var.P = null;
                            z = !n64Var.U();
                        } catch (Throwable th) {
                            z92Var.P = null;
                            throw th;
                        }
                    }
                    if (!z) {
                        o();
                    }
                    return z;
                } catch (Throwable th2) {
                    this.x = du3Var;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.o.k.g()) {
                        v35 v35Var = this.E;
                        try {
                            v35Var.g(this.o, this.F.y());
                            v35Var.b();
                        } finally {
                            v35Var.a();
                        }
                    }
                    throw th3;
                } catch (Throwable th4) {
                    a();
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(id5 id5Var) {
        Object obj;
        while (true) {
            Object obj2 = this.m.get();
            if (obj2 == null || obj2.equals(b91.b)) {
                obj = id5Var;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, id5Var};
            } else {
                if (!(obj2 instanceof Object[])) {
                    zu3.s("corrupt pendingModifications: ", this.m);
                    return;
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = id5Var;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.m;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.n) {
                            o();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[LOOP:0: B:30:0x0077->B:45:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8 A[EDGE_INSN: B:52:0x00c8->B:46:0x00c8 BREAK  A[LOOP:0: B:30:0x0077->B:45:0x00c5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public final void y(Object obj) {
        s05 s05VarW;
        int i;
        boolean z;
        z92 z92Var = this.F;
        if (z92Var.A <= 0 && (s05VarW = z92Var.w()) != null) {
            int i2 = s05VarW.b | 1;
            s05VarW.b = i2;
            if ((i2 & 32) == 0) {
                pt3 pt3Var = s05VarW.f;
                if (pt3Var == null) {
                    pt3Var = new pt3();
                    s05VarW.f = pt3Var;
                }
                int i3 = s05VarW.e;
                int iC = pt3Var.c(obj);
                if (iC < 0) {
                    iC = ~iC;
                    i = -1;
                } else {
                    i = pt3Var.c[iC];
                }
                pt3Var.b[iC] = obj;
                pt3Var.c[iC] = i3;
                if (i == s05VarW.e) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.D.h();
            if (z) {
                return;
            }
            if (obj instanceof cz5) {
                ((cz5) obj).f(1);
            }
            ao2.i(this.q, obj, s05VarW);
            if (obj instanceof pd1) {
                pd1 pd1Var = (pd1) obj;
                od1 od1VarH = pd1Var.h();
                du3 du3Var = this.t;
                ao2.z(du3Var, obj);
                pt3 pt3Var2 = od1VarH.e;
                Object[] objArr = pt3Var2.b;
                long[] jArr = pt3Var2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    bz5 bz5Var = (bz5) objArr[(i4 << 3) + i7];
                                    if (bz5Var instanceof cz5) {
                                        ((cz5) bz5Var).f(1);
                                    }
                                    ao2.i(du3Var, bz5Var, obj);
                                }
                                j >>= i5;
                                i7++;
                                i5 = i5;
                            }
                            if (i6 != i5) {
                                break;
                            } else if (i4 != length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Object obj2 = od1VarH.f;
                du3 du3Var2 = s05VarW.g;
                if (du3Var2 == null) {
                    du3Var2 = new du3();
                    s05VarW.g = du3Var2;
                }
                du3Var2.n(pd1Var, obj2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x004f, LOOP:0: B:11:0x001f->B:23:0x0059, LOOP_END, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:20:0x0051, B:23:0x0059, B:24:0x005c), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[EDGE_INSN: B:31:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:11:0x001f->B:23:0x0059], SYNTHETIC] */
    public final void z(Object obj) {
        synchronized (this.n) {
            try {
                u(obj);
                Object objG = this.t.g(obj);
                if (objG != null) {
                    if (objG instanceof eu3) {
                        eu3 eu3Var = (eu3) objG;
                        Object[] objArr = eu3Var.b;
                        long[] jArr = eu3Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i != length) {
                                        break;
                                        break;
                                    }
                                    i++;
                                } else {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            u((pd1) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    } else if (i != length) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                    } else {
                        u((pd1) objG);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
