package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gj3 extends um4 implements or3, r84, cm3 {
    public static final tc3 C = new tc3((byte) 1);
    public static final tc3 D = new tc3((byte) 2);
    public ew3 A;
    public du3 B;
    public ej3 p;
    public k82 q;
    public o82 r;
    public k82 s;
    public wm4 t;
    public du3 u;
    public boolean v;
    public du3 w;
    public boolean x;
    public boolean y;
    public final hj3 z = new hj3(this, 0);

    public static void H0(qz3 qz3Var) {
        j63 j63Var;
        qz3 qz3Var2 = qz3Var.F;
        i63 i63Var = qz3Var.E;
        if (!qp2.o(qz3Var2 != null ? qz3Var2.E : null, i63Var)) {
            i63Var.Q.p.H.g();
            return;
        }
        hb hbVarK = i63Var.Q.p.k();
        if (hbVarK == null || (j63Var = ((zl3) hbVarK).H) == null) {
            return;
        }
        j63Var.g();
    }

    @Override // com.aibrowser.runtime.cm3
    public final bm3 A(int i, int i2, Map map, k82 k82Var, k82 k82Var2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            rl2.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new fj3(i, i2, map, k82Var, k82Var2, this);
    }

    public abstract bm3 A0();

    public abstract gj3 D0();

    public abstract long E0();

    public final ej3 F0() {
        ej3 ej3Var = this.p;
        if (ej3Var != null) {
            return ej3Var;
        }
        ej3 ej3Var2 = new ej3(this);
        this.p = ej3Var2;
        return ej3Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I0(eu3 eu3Var) {
        i63 i63Var;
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
                    if ((255 & j) < 128 && (i63Var = (i63) ((xt6) objArr[(i << 3) + i3]).get()) != null) {
                        if (i0()) {
                            i63Var.T(false);
                        } else {
                            i63Var.V(false);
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

    @Override // com.aibrowser.runtime.or3
    public final void L(boolean z) {
        gj3 gj3VarD0 = D0();
        i63 i63VarZ0 = gj3VarD0 != null ? gj3VarD0.z0() : null;
        if (qp2.o(i63VarZ0, z0())) {
            this.v = z;
            return;
        }
        if ((i63VarZ0 != null ? i63VarZ0.Q.d : null) != e63.m) {
            if ((i63VarZ0 != null ? i63VarZ0.Q.d : null) != e63.n) {
                return;
            }
        }
        this.v = z;
    }

    public abstract void L0();

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:1: B:14:0x0033->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:1: B:14:0x0033->B:24:0x006a], SYNTHETIC] */
    public final void M0() {
        ew3 ew3Var = this.A;
        if (ew3Var != null) {
            int i = ew3Var.a;
            for (int i2 = 0; i2 < i; i2++) {
                ((kg2[]) ew3Var.b)[i2] = null;
                ((float[]) ew3Var.c)[i2] = Float.NaN;
                ((byte[]) ew3Var.d)[i2] = 0;
            }
            ew3Var.a = 0;
        }
        du3 du3Var = this.B;
        if (du3Var == null) {
            return;
        }
        Object[] objArr = du3Var.c;
        long[] jArr = du3Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            I0((eu3) objArr[(i3 << 3) + i5]);
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        du3Var.a();
    }

    @Override // com.aibrowser.runtime.um4
    public final int W(cb cbVar) {
        int iP0;
        if (!y0() || (iP0 = p0(cbVar)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        boolean z = cbVar instanceof hr6;
        long j = this.o;
        return iP0 + ((int) (z ? j >> 32 : 4294967295L & j));
    }

    @Override // com.aibrowser.runtime.jp2
    public boolean i0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void n0(i63 i63Var, kg2 kg2Var) {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        char c2;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        du3 du3Var = this.B;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i5 = 8;
        if (du3Var != null) {
            Object[] objArr = du3Var.c;
            long[] jArr3 = du3Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                long j8 = 128;
                while (true) {
                    long j9 = jArr3[i6];
                    j2 = 255;
                    if ((((~j9) << c3) & j9 & j7) != j7) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j9 & 255) < j8) {
                                c2 = c3;
                                eu3 eu3Var = (eu3) objArr[(i6 << 3) + i8];
                                j5 = j7;
                                Object[] objArr2 = eu3Var.b;
                                long[] jArr4 = eu3Var.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j6 = j8;
                                    int i9 = 0;
                                    int i10 = i5;
                                    while (true) {
                                        int i11 = length2;
                                        long j10 = jArr4[i9];
                                        jArr2 = jArr3;
                                        j4 = j9;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i12 = 8 - ((~(i9 - i11)) >>> 31);
                                            int i13 = 0;
                                            while (i13 < i12) {
                                                if ((j10 & 255) < j6) {
                                                    int i14 = (i9 << 3) + i13;
                                                    i63 i63Var2 = (i63) ((xt6) objArr2[i14]).get();
                                                    i3 = i13;
                                                    if (i63Var2 != null) {
                                                        boolean zI = i63Var2.I();
                                                        i4 = i8;
                                                        if (zI) {
                                                        }
                                                    } else {
                                                        i4 = i8;
                                                    }
                                                    eu3Var.m(i14);
                                                } else {
                                                    i3 = i13;
                                                    i4 = i8;
                                                }
                                                j10 >>= i10;
                                                i13 = i3 + 1;
                                                i8 = i4;
                                            }
                                            i = i8;
                                            if (i12 != i10) {
                                                break;
                                            }
                                        } else {
                                            i = i8;
                                        }
                                        length2 = i11;
                                        if (i9 == length2) {
                                            break;
                                        }
                                        i9++;
                                        jArr3 = jArr2;
                                        j9 = j4;
                                        i8 = i;
                                        i10 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j4 = j9;
                                    i = i8;
                                    j6 = j8;
                                }
                                i2 = 8;
                            } else {
                                jArr2 = jArr3;
                                j4 = j9;
                                i = i8;
                                c2 = c3;
                                j5 = j7;
                                j6 = j8;
                                i2 = i5;
                            }
                            i5 = i2;
                            j9 = j4 >> i2;
                            c3 = c2;
                            j7 = j5;
                            j8 = j6;
                            i8 = i + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                        if (i7 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c3 = c;
                    j7 = j;
                    j8 = j3;
                    jArr3 = jArr;
                    i5 = 8;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 255;
                j3 = 128;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 255;
            j3 = 128;
        }
        du3 du3Var2 = this.B;
        if (du3Var2 != null) {
            long[] jArr5 = du3Var2.a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i15 = 0;
                while (true) {
                    long j11 = jArr5[i15];
                    if ((((~j11) << c) & j11 & j) != j) {
                        int i16 = 8 - ((~(i15 - length3)) >>> 31);
                        for (int i17 = 0; i17 < i16; i17++) {
                            if ((j11 & j2) < j3) {
                                int i18 = (i15 << 3) + i17;
                                if (((eu3) du3Var2.c[i18]).g()) {
                                    du3Var2.m(i18);
                                }
                            }
                            j11 >>= 8;
                        }
                        if (i16 != 8) {
                            break;
                        }
                    }
                    if (i15 == length3) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
        }
        du3 du3Var3 = this.B;
        if (du3Var3 == null) {
            du3Var3 = new du3();
            this.B = du3Var3;
        }
        Object objG = du3Var3.g(kg2Var);
        if (objG == null) {
            objG = new eu3();
            du3Var3.n(kg2Var, objG);
        }
        ((eu3) objG).k(new xt6(i63Var));
    }

    public abstract int p0(cb cbVar);

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0(final wm4 wm4Var, final long j, final long j2) {
        boolean z;
        char c;
        long j3;
        long j4;
        long j5;
        i63 i63Var;
        boolean z2;
        int i;
        char c2;
        long j6;
        s84 snapshotObserver;
        du3 du3Var = this.B;
        ew3 ew3Var = this.A;
        if (ew3Var == null) {
            ew3Var = new ew3();
            this.A = ew3Var;
        }
        ew3 ew3Var2 = ew3Var;
        q84 q84Var = z0().x;
        if (q84Var != null && (snapshotObserver = ((sd) q84Var).getSnapshotObserver()) != null) {
            snapshotObserver.a.d(wm4Var, C, new z72() { // from class: com.aibrowser.runtime.dj3
                @Override // com.aibrowser.runtime.z72
                public final Object a() {
                    gj3 gj3Var = this.k;
                    gj3Var.F0().k = false;
                    gj3Var.F0().l = j;
                    gj3Var.F0().m = j2;
                    k82 k82VarG = wm4Var.k.g();
                    if (k82VarG != null) {
                        k82VarG.A(gj3Var.F0());
                    }
                    return nm6.a;
                }
            });
        }
        boolean zI0 = i0();
        eu3 eu3Var = (eu3) ew3Var2.e;
        eu3 eu3Var2 = (eu3) ew3Var2.f;
        int i2 = ew3Var2.a;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = ((byte[]) ew3Var2.d)[i3];
            if (b == 3) {
                kg2 kg2Var = ((kg2[]) ew3Var2.b)[i3];
                kg2Var.getClass();
                eu3Var2.k(kg2Var);
            } else if (b != 0 && du3Var != null) {
                kg2 kg2Var2 = ((kg2[]) ew3Var2.b)[i3];
                kg2Var2.getClass();
                eu3 eu3Var3 = (eu3) du3Var.l(kg2Var2);
                if (eu3Var3 != null) {
                    eu3Var.j(eu3Var3);
                }
            }
        }
        int i4 = ew3Var2.a;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = (byte[]) ew3Var2.d;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                kg2[] kg2VarArr = (kg2[]) ew3Var2.b;
                kg2VarArr[i6 - i5] = kg2VarArr[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = ew3Var2.a;
        for (int i8 = i7 - i5; i8 < i7; i8++) {
            ((kg2[]) ew3Var2.b)[i8] = null;
        }
        ew3Var2.a -= i5;
        gj3 gj3VarD0 = D0();
        Object[] objArr = eu3Var2.b;
        long[] jArr = eu3Var2.a;
        int length = jArr.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            j4 = 128;
            int i10 = 0;
            while (true) {
                long j8 = jArr[i10];
                j5 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            kg2 kg2Var3 = (kg2) objArr[(i10 << 3) + i12];
                            j6 = j7;
                            gj3 gj3Var = gj3VarD0 == null ? this : gj3VarD0;
                            i = i9;
                            gj3 gj3Var2 = gj3Var;
                            while (true) {
                                ew3 ew3Var3 = gj3Var2.A;
                                if (ew3Var3 != null) {
                                    z2 = zI0;
                                    if (ix.s0(kg2Var3, (kg2[]) ew3Var3.b)) {
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                                z2 = zI0;
                                gj3 gj3VarD1 = gj3Var2.D0();
                                if (gj3VarD1 == null) {
                                    break;
                                }
                                gj3Var2 = gj3VarD1;
                                zI0 = z2;
                            }
                            du3 du3Var2 = gj3Var2.B;
                            eu3 eu3Var4 = du3Var2 != null ? (eu3) du3Var2.l(kg2Var3) : null;
                            if (eu3Var4 != null) {
                                gj3Var.I0(eu3Var4);
                            }
                        } else {
                            z2 = zI0;
                            i = i9;
                            c2 = c3;
                            j6 = j7;
                        }
                        j8 >>= i;
                        i12++;
                        c3 = c2;
                        j7 = j6;
                        i9 = i;
                        zI0 = z2;
                    }
                    z = zI0;
                    c = c3;
                    j3 = j7;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    z = zI0;
                    c = c3;
                    j3 = j7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j7 = j3;
                zI0 = z;
                i9 = 8;
            }
        } else {
            z = zI0;
            c = 7;
            j3 = -9187201950435737472L;
            j4 = 128;
            j5 = 255;
        }
        eu3Var2.b();
        Object[] objArr2 = eu3Var.b;
        long[] jArr2 = eu3Var.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j9 = jArr2[i13];
                if ((((~j9) << c) & j9 & j3) != j3) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j9 & j5) < j4 && (i63Var = (i63) ((xt6) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (z) {
                                i63Var.T(false);
                            } else {
                                i63Var.V(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        eu3Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x011f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0123  */
    /* JADX WARN: Code duplicated, block: B:69:0x012a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0132  */
    /* JADX WARN: Code duplicated, block: B:72:0x0135  */
    public final void s0(bm3 bm3Var) {
        long j;
        char c;
        long j2;
        long j3;
        ej3 ej3Var;
        du3 du3Var;
        long[] jArr;
        Object[] objArr;
        int i;
        long[] jArr2;
        Object[] objArr2;
        int i2;
        boolean z;
        ew3 ew3Var;
        du3 du3Var2;
        eu3 eu3Var;
        ej3 ej3Var2;
        long j4;
        if (this.y) {
            return;
        }
        k82 k82VarG = bm3Var.g();
        o82 o82VarF = bm3Var.f();
        k82 k82VarE = bm3Var.e();
        long jP = 0;
        if (o82VarF == null) {
            long jQ0 = 9223372034707292159L;
            if (k82VarG == null) {
                M0();
                this.q = null;
                this.r = null;
                this.s = null;
                ej3 ej3Var3 = this.p;
                if (ej3Var3 != null) {
                    ej3Var3.k = false;
                }
                if (ej3Var3 != null) {
                    ej3Var3.l = 9223372034707292159L;
                    return;
                }
                return;
            }
            this.r = null;
            this.s = null;
            boolean z2 = this.q != k82VarG;
            if (!z2 && F0().k) {
                o53 o53VarX0 = x0();
                jQ0 = pj6.q0(o53VarX0.D(0L));
                jP = o53VarX0.p();
                z2 = (vn2.a(jQ0, F0().l) && eo2.a(jP, F0().m)) ? false : true;
            }
            if (z2) {
                wm4 wm4Var = this.t;
                if (wm4Var != null) {
                    wm4Var.k = bm3Var;
                } else {
                    wm4Var = new wm4(bm3Var, this, null);
                    this.t = wm4Var;
                }
                q0(wm4Var, jQ0, jP);
                this.q = bm3Var.g();
                return;
            }
            return;
        }
        if (o82VarF != this.r || k82VarE != this.s) {
            this.r = o82VarF;
            this.s = k82VarE;
            M0();
            return;
        }
        du3 du3Var3 = this.w;
        long j5 = -9187201950435737472L;
        int i3 = 8;
        if (du3Var3 != null) {
            Object[] objArr3 = du3Var3.c;
            long[] jArr3 = du3Var3.a;
            j2 = 128;
            int length = jArr3.length - 2;
            if (length >= 0) {
                c = 7;
                int i4 = 0;
                ej3Var2 = null;
                while (true) {
                    long j6 = jArr3[i4];
                    j3 = 255;
                    if ((((~j6) << 7) & j6 & j5) != j5) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j6 & 255) < 128) {
                                j4 = j5;
                                ej3 ej3Var4 = (ej3) objArr3[(i4 << 3) + i6];
                                if (ej3Var4.k) {
                                    ej3Var2 = ej3Var4;
                                }
                            } else {
                                j4 = j5;
                            }
                            j6 >>= 8;
                            i6++;
                            j5 = j4;
                        }
                        j = j5;
                        if (i5 != 8) {
                            break;
                        }
                    } else {
                        j = j5;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    j5 = j;
                }
            } else {
                j = -9187201950435737472L;
                c = 7;
                j3 = 255;
                ej3Var2 = null;
            }
            ej3Var = ej3Var2;
        } else {
            j = -9187201950435737472L;
            c = 7;
            j2 = 128;
            j3 = 255;
            ej3Var = null;
        }
        if (ej3Var == null) {
            return;
        }
        o53 o53VarX1 = x0();
        long jQ1 = pj6.q0(o53VarX1.D(0L));
        long jP2 = o53VarX1.p();
        if ((vn2.a(jQ1, ej3Var.l) && eo2.a(jP2, ej3Var.m)) || (du3Var = this.w) == null) {
            return;
        }
        Object[] objArr4 = du3Var.b;
        Object[] objArr5 = du3Var.c;
        long[] jArr4 = du3Var.a;
        int length2 = jArr4.length - 2;
        if (length2 < 0) {
            return;
        }
        int i7 = 0;
        while (true) {
            long j7 = jArr4[i7];
            int i8 = length2;
            if ((((~j7) << c) & j7 & j) != j) {
                int i9 = 8 - ((~(i7 - i8)) >>> 31);
                int i10 = 0;
                while (i10 < i9) {
                    if ((j7 & j3) < j2) {
                        int i11 = (i7 << 3) + i10;
                        Object obj = objArr4[i11];
                        ej3 ej3Var5 = (ej3) objArr5[i11];
                        i2 = i3;
                        kg2 kg2Var = (kg2) obj;
                        jArr2 = jArr4;
                        if (ej3Var5.k) {
                            objArr2 = objArr4;
                            z = (eo2.a(ej3Var5.m, jP2) && vn2.a(ej3Var5.l, jQ1)) ? false : true;
                            ej3Var5.m = jP2;
                            ej3Var5.l = jQ1;
                            ej3Var5.k = false;
                            if (!z) {
                                ew3Var = this.A;
                                if (ew3Var != null) {
                                    ew3Var.b(kg2Var);
                                }
                                du3Var2 = this.B;
                                if (du3Var2 != null) {
                                    eu3Var = (eu3) du3Var2.g(kg2Var);
                                } else {
                                    eu3Var = null;
                                }
                                if (eu3Var != null) {
                                    I0(eu3Var);
                                    eu3Var.b();
                                }
                            }
                        } else {
                            objArr2 = objArr4;
                        }
                        ej3Var5.m = jP2;
                        ej3Var5.l = jQ1;
                        ej3Var5.k = false;
                        if (!z) {
                            ew3Var = this.A;
                            if (ew3Var != null) {
                                ew3Var.b(kg2Var);
                            }
                            du3Var2 = this.B;
                            if (du3Var2 != null) {
                                eu3Var = (eu3) du3Var2.g(kg2Var);
                            } else {
                                eu3Var = null;
                            }
                            if (eu3Var != null) {
                                I0(eu3Var);
                                eu3Var.b();
                            }
                        }
                    } else {
                        jArr2 = jArr4;
                        objArr2 = objArr4;
                        i2 = i3;
                    }
                    j7 >>= i2;
                    i10++;
                    objArr4 = objArr2;
                    i3 = i2;
                    jArr4 = jArr2;
                }
                jArr = jArr4;
                objArr = objArr4;
                i = i3;
                if (i9 != i) {
                    return;
                }
            } else {
                jArr = jArr4;
                objArr = objArr4;
                i = i3;
            }
            length2 = i8;
            if (i7 == length2) {
                return;
            }
            i7++;
            i3 = i;
            objArr4 = objArr;
            jArr4 = jArr;
        }
    }

    public abstract gj3 t0();

    public abstract o53 x0();

    public abstract boolean y0();

    @Override // com.aibrowser.runtime.r84
    public boolean z() {
        return z0().I();
    }

    public abstract i63 z0();
}
