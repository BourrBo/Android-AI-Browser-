package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class e15 {
    public final tn2 a;
    public final sd b;
    public final ht3 c;
    public final id6 d;
    public final tt3 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public j0 i;
    public long j;
    public final ai k;
    public final cu3 l;

    public e15(et3 et3Var, sd sdVar) {
        this.a = et3Var;
        this.b = sdVar;
        ht3 ht3Var = new ht3();
        ht3Var.b = new long[192];
        ht3Var.c = new long[192];
        this.c = ht3Var;
        this.d = new id6();
        this.e = new tt3();
        this.j = -1L;
        this.k = new ai(this, (byte) 25);
        this.l = new cu3();
    }

    public static boolean c(qz3 qz3Var) {
        n84 n84Var = qz3Var.d0;
        return (n84Var == null || hw2.r(((vc2) n84Var).b())) ? false : true;
    }

    public static long f(i63 i63Var) {
        jz3 jz3Var = i63Var.P;
        qz3 qz3Var = jz3Var.d;
        long jC = 0;
        for (qz3 qz3Var2 = jz3Var.c; qz3Var2 != null && qz3Var2 != qz3Var; qz3Var2 = qz3Var2.G) {
            if (c(qz3Var2)) {
                return 9223372034707292159L;
            }
            jC = vn2.c(jC, qz3Var2.P);
        }
        return jC;
    }

    public static void i(i63 i63Var) {
        if (!i63Var.m || c(i63Var.P.d)) {
            return;
        }
        i63Var.m = false;
        if (i63Var.o) {
            i63Var.n = f(i63Var);
            i63Var.o = false;
        }
        if (vn2.a(i63Var.n, 9223372034707292159L)) {
            return;
        }
        nu3 nu3VarA = i63Var.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            i((i63) objArr[i2]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0242  */
    /* JADX WARN: Code duplicated, block: B:103:0x024b A[LOOP:11: B:102:0x0249->B:103:0x024b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0254 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0256 A[LOOP:9: B:95:0x0225->B:107:0x0256, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x025d A[ADDED_TO_REGION, LOOP:12: B:110:0x025d->B:111:0x025f, LOOP_START, PHI: r1
  0x025d: PHI (r1v8 com.aibrowser.runtime.hd6) = (r1v7 com.aibrowser.runtime.hd6), (r1v9 com.aibrowser.runtime.hd6) binds: [B:109:0x025b, B:111:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x025f A[LOOP:12: B:110:0x025d->B:111:0x025f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x026a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0259 A[EDGE_INSN: B:136:0x0259->B:108:0x0259 BREAK  A[LOOP:9: B:95:0x0225->B:107:0x0256], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0259 A[EDGE_INSN: B:137:0x0259->B:108:0x0259 BREAK  A[LOOP:9: B:95:0x0225->B:107:0x0256], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x017f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0189 A[ADDED_TO_REGION, LOOP:7: B:73:0x0189->B:74:0x018b, LOOP_START, PHI: r3
  0x0189: PHI (r3v6 com.aibrowser.runtime.hd6) = (r3v5 com.aibrowser.runtime.hd6), (r3v7 com.aibrowser.runtime.hd6) binds: [B:72:0x0187, B:74:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x018b A[LOOP:7: B:73:0x0189->B:74:0x018b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:88:0x0211  */
    /* JADX WARN: Code duplicated, block: B:92:0x0219  */
    /* JADX WARN: Code duplicated, block: B:94:0x0224  */
    /* JADX WARN: Code duplicated, block: B:97:0x0231  */
    /* JADX WARN: Code duplicated, block: B:99:0x023c  */
    public final void a() {
        boolean z;
        long j;
        int i;
        long j2;
        long j3;
        int i2;
        long j4;
        Object[] objArr;
        long[] jArr;
        int length;
        hd6 hd6Var;
        int i3;
        long j5;
        int i4;
        long j6;
        int i5;
        hd6 hd6Var2;
        long[] jArr2;
        long[] jArr3;
        int i6;
        int i7;
        int i8;
        long j7;
        long j8;
        float[] fArr;
        hd6 hd6Var3;
        long[] jArr4;
        long j9;
        long j10;
        j0 j0Var = this.i;
        if (j0Var != null) {
            this.b.removeCallbacks(j0Var);
            this.i = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f;
        boolean z3 = z2 || this.g;
        ht3 ht3Var = this.c;
        boolean z4 = true;
        id6 id6Var = this.d;
        if (z2) {
            this.f = false;
            tt3 tt3Var = this.e;
            Object[] objArr2 = tt3Var.a;
            int i9 = tt3Var.b;
            for (int i10 = 0; i10 < i9; i10++) {
                ((z72) objArr2[i10]).a();
            }
            long[] jArr5 = (long[]) ht3Var.b;
            int i11 = ht3Var.a;
            int i12 = 0;
            while (i12 < jArr5.length - 2 && i12 < i11) {
                long j11 = jArr5[i12 + 2];
                boolean z5 = z4;
                int i13 = i11;
                if ((((int) (j11 >> 60)) & 1) != 0) {
                    long j12 = jArr5[i12];
                    long j13 = jArr5[i12 + 1];
                    hd6 hd6Var4 = (hd6) id6Var.a.b(((int) j11) & 33554431);
                    while (hd6Var4 != null) {
                        hd6 hd6Var5 = hd6Var4.d;
                        boolean z6 = z3;
                        long j14 = hd6Var4.g;
                        boolean z7 = (jCurrentTimeMillis - j14 >= 0 || j14 == Long.MIN_VALUE) ? z5 : false;
                        hd6Var4.e = j12;
                        hd6Var4.f = j13;
                        if (z7) {
                            hd6Var4.g = jCurrentTimeMillis;
                            j9 = j12;
                            j10 = j13;
                            hd6Var4.a(j9, j10, id6Var.d, id6Var.e, id6Var.g);
                        } else {
                            j9 = j12;
                            j10 = j13;
                        }
                        hd6Var4 = hd6Var5;
                        j12 = j9;
                        j13 = j10;
                        z3 = z6;
                    }
                }
                i12 += 3;
                z4 = z5;
                i11 = i13;
                z3 = z3;
            }
            z = z3;
            j = 0;
            long[] jArr6 = (long[]) ht3Var.b;
            int i14 = ht3Var.a;
            for (int i15 = 0; i15 < jArr6.length - 2 && i15 < i14; i15 += 3) {
                int i16 = i15 + 2;
                jArr6[i16] = jArr6[i16] & (-1152921504606846977L);
            }
        } else {
            z = z3;
            j = 0;
        }
        if (this.g) {
            this.g = false;
            long j15 = id6Var.d;
            long j16 = id6Var.e;
            float[] fArr2 = id6Var.g;
            et3 et3Var = id6Var.a;
            j2 = 128;
            Object[] objArr3 = et3Var.c;
            long[] jArr7 = et3Var.a;
            int length2 = jArr7.length - 2;
            if (length2 >= 0) {
                int i17 = 0;
                int i18 = 8;
                j3 = 255;
                while (true) {
                    long j17 = j15;
                    long j18 = jArr7[i17];
                    int i19 = i18;
                    ht3Var = ht3Var;
                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i20 = 8 - ((~(i17 - length2)) >>> 31);
                        long j19 = j18;
                        int i21 = 0;
                        while (i21 < i20) {
                            if ((j19 & 255) < 128) {
                                hd6 hd6Var6 = (hd6) objArr3[(i17 << 3) + i21];
                                while (hd6Var6 != null) {
                                    id6Var.a(hd6Var6, j17, j16, fArr2, jCurrentTimeMillis);
                                    hd6Var6 = hd6Var6.d;
                                    i19 = i19;
                                    jArr7 = jArr7;
                                }
                            }
                            long[] jArr8 = jArr7;
                            int i22 = i19;
                            j19 >>= i22;
                            i21++;
                            j17 = j17;
                            i19 = i22;
                            jArr7 = jArr8;
                        }
                        jArr4 = jArr7;
                        i = i19;
                        j15 = j17;
                        if (i20 != i) {
                            break;
                        }
                    } else {
                        jArr4 = jArr7;
                        i = i19;
                        j15 = j17;
                    }
                    if (i17 == length2) {
                        break;
                    }
                    i17++;
                    i18 = i;
                    ht3Var = ht3Var;
                    jArr7 = jArr4;
                }
            } else {
                i = 8;
            }
            if (z) {
                j7 = id6Var.d;
                j8 = id6Var.e;
                fArr = id6Var.g;
                hd6Var3 = id6Var.b;
                if (hd6Var3 != null) {
                    while (hd6Var3 != null) {
                        i63 i63VarQ = t60.Q(hd6Var3.b);
                        long jB = ((sd) l63.a(i63VarQ)).getRectManager().b(i63VarQ);
                        hd6Var3.e = jB;
                        zl3 zl3Var = i63VarQ.Q.p;
                        hd6Var3.f = (((long) (zl3Var.k + ((int) (jB >> 32)))) << 32) | (((long) (zl3Var.l + ((int) (jB & 4294967295L)))) & 4294967295L);
                        id6Var.a(hd6Var3, j7, j8, fArr, jCurrentTimeMillis);
                        hd6Var3 = hd6Var3.d;
                    }
                }
            }
            if (this.h) {
                i2 = 0;
                this.h = false;
                ht3 ht3Var2 = ht3Var;
                jArr2 = (long[]) ht3Var2.b;
                int i23 = ht3Var2.a;
                jArr3 = (long[]) ht3Var2.c;
                i7 = 0;
                for (i6 = 0; i6 < jArr2.length - 2 && i7 < jArr3.length - 2 && i6 < i23; i6 += 3) {
                    i8 = i6 + 2;
                    if (jArr2[i8] != d15.a) {
                        jArr3[i7] = jArr2[i6];
                        jArr3[i7 + 1] = jArr2[i6 + 1];
                        jArr3[i7 + 2] = jArr2[i8];
                        i7 += 3;
                    }
                }
                ht3Var2.a = i7;
                ht3Var2.b = jArr3;
                ht3Var2.c = jArr2;
            } else {
                i2 = 0;
            }
            j4 = id6Var.c;
            if (j4 <= jCurrentTimeMillis) {
                et3 et3Var2 = id6Var.a;
                objArr = et3Var2.c;
                jArr = et3Var2.a;
                length = jArr.length - 2;
                if (length >= 0) {
                    i3 = i2;
                    while (true) {
                        j5 = jArr[i3];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            i4 = 8 - ((~(i3 - length)) >>> 31);
                            j6 = j5;
                            for (i5 = i2; i5 < i4; i5++) {
                                if ((j6 & j3) < j2) {
                                    for (hd6Var2 = (hd6) objArr[(i3 << 3) + i5]; hd6Var2 != null; hd6Var2 = hd6Var2.d) {
                                    }
                                }
                                j6 >>= i;
                            }
                            if (i4 == i) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                hd6Var = id6Var.b;
                if (hd6Var != null) {
                    while (hd6Var != null) {
                        hd6Var = hd6Var.d;
                    }
                }
                j4 = -1;
                id6Var.c = -1L;
            }
            if (j4 > j) {
                j();
            }
        }
        i = 8;
        j2 = 128;
        j3 = 255;
        if (z) {
            j7 = id6Var.d;
            j8 = id6Var.e;
            fArr = id6Var.g;
            hd6Var3 = id6Var.b;
            if (hd6Var3 != null) {
                while (hd6Var3 != null) {
                    i63 i63VarQ2 = t60.Q(hd6Var3.b);
                    long jB2 = ((sd) l63.a(i63VarQ2)).getRectManager().b(i63VarQ2);
                    hd6Var3.e = jB2;
                    zl3 zl3Var2 = i63VarQ2.Q.p;
                    hd6Var3.f = (((long) (zl3Var2.k + ((int) (jB2 >> 32)))) << 32) | (((long) (zl3Var2.l + ((int) (jB2 & 4294967295L)))) & 4294967295L);
                    id6Var.a(hd6Var3, j7, j8, fArr, jCurrentTimeMillis);
                    hd6Var3 = hd6Var3.d;
                }
            }
        }
        if (this.h) {
            i2 = 0;
            this.h = false;
            ht3 ht3Var3 = ht3Var;
            jArr2 = (long[]) ht3Var3.b;
            int i24 = ht3Var3.a;
            jArr3 = (long[]) ht3Var3.c;
            i7 = 0;
            while (i6 < jArr2.length - 2) {
                i8 = i6 + 2;
                if (jArr2[i8] != d15.a) {
                    jArr3[i7] = jArr2[i6];
                    jArr3[i7 + 1] = jArr2[i6 + 1];
                    jArr3[i7 + 2] = jArr2[i8];
                    i7 += 3;
                }
            }
            ht3Var3.a = i7;
            ht3Var3.b = jArr3;
            ht3Var3.c = jArr2;
        } else {
            i2 = 0;
        }
        j4 = id6Var.c;
        if (j4 <= jCurrentTimeMillis) {
            et3 et3Var3 = id6Var.a;
            objArr = et3Var3.c;
            jArr = et3Var3.a;
            length = jArr.length - 2;
            if (length >= 0) {
                i3 = i2;
                while (true) {
                    j5 = jArr[i3];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        i4 = 8 - ((~(i3 - length)) >>> 31);
                        j6 = j5;
                        while (i5 < i4) {
                            if ((j6 & j3) < j2) {
                                while (hd6Var2 != null) {
                                }
                            }
                            j6 >>= i;
                        }
                        if (i4 == i) {
                            break;
                            break;
                        } else {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
            hd6Var = id6Var.b;
            if (hd6Var != null) {
                while (hd6Var != null) {
                    hd6Var = hd6Var.d;
                }
            }
            j4 = -1;
            id6Var.c = -1L;
        }
        if (j4 > j) {
            j();
        }
    }

    public final long b(i63 i63Var) {
        if (i63Var.q == -4) {
            return 9223372034707292159L;
        }
        long j = ((long[]) this.c.b)[d(i63Var)];
        int i = (int) (j >> 32);
        return (((long) ((int) j)) & 4294967295L) | (((long) i) << 32);
    }

    public final int d(i63 i63Var) {
        int i = i63Var.q;
        if (i != -4) {
            int i2 = i63Var.l;
            ht3 ht3Var = this.c;
            long[] jArr = (long[]) ht3Var.b;
            if (i < 0 || i >= ht3Var.a - 2 || (((int) jArr[i + 2]) & 33554431) != (i2 & 33554431)) {
                int i3 = i2 & 33554431;
                int i4 = ht3Var.a;
                int i5 = 0;
                while (true) {
                    if (i5 >= i4 - 2) {
                        i = -4;
                        break;
                    }
                    if ((((int) jArr[i5 + 2]) & 33554431) == i3) {
                        i = i5;
                        break;
                    }
                    i5 += 3;
                }
            }
        } else {
            i = -4;
            break;
        }
        if (i == -4) {
            rl2.a("LayoutNode " + i63Var.l + " not found in RectList");
        }
        i63Var.q = i;
        return i;
    }

    public final void e(i63 i63Var) {
        i63Var.m = true;
        jz3 jz3Var = i63Var.P;
        zl3 zl3Var = i63Var.Q.p;
        int iB0 = zl3Var.b0();
        float fA0 = zl3Var.a0();
        cu3 cu3Var = this.l;
        cu3Var.a = 0.0f;
        cu3Var.b = 0.0f;
        cu3Var.c = iB0;
        cu3Var.d = fA0;
        for (qz3 qz3Var = jz3Var.d; qz3Var != null; qz3Var = qz3Var.G) {
            i63 i63Var2 = qz3Var.E;
            if (qz3Var == i63Var2.P.d && !i63Var2.m) {
                long jB = b(i63Var2);
                if (!vn2.a(jB, 9223372034707292159L)) {
                    cu3Var.c((((long) Float.floatToRawIntBits((int) (jB >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L));
                    break;
                }
            }
            n84 n84Var = qz3Var.d0;
            if (n84Var != null) {
                float[] fArrB = ((vc2) n84Var).b();
                if (!hw2.r(fArrB)) {
                    tl3.c(fArrB, cu3Var);
                }
            }
            long j = qz3Var.P;
            cu3Var.c((4294967295L & ((long) Float.floatToRawIntBits((int) (j & 4294967295L)))) | (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32));
        }
        int i = (int) cu3Var.a;
        int i2 = (int) cu3Var.b;
        int i3 = (int) cu3Var.c;
        int i4 = (int) cu3Var.d;
        int i5 = i63Var.l;
        int i6 = i63Var.q;
        ht3 ht3Var = this.c;
        if (i6 != -4) {
            int iD = d(i63Var);
            long[] jArr = (long[]) ht3Var.b;
            jArr[iD] = (((long) i) << 32) | (((long) i2) & 4294967295L);
            jArr[iD + 1] = (4294967295L & ((long) i4)) | (((long) i3) << 32);
            int i7 = iD + 2;
            long j2 = jArr[i7];
            jArr[i7] = j2 | (((j2 >> 63) & 1) << 60);
        } else {
            i63 i63VarU = i63Var.u();
            i63Var.q = ht3Var.d(i5, i, i2, i3, i4, i63VarU != null ? i63VarU.l : -1, i63VarU != null ? d(i63VarU) : -4, jz3Var.c(1024), jz3Var.c(16), this.d.a.a(i5));
        }
        i63Var.p = false;
        this.f = true;
        nu3 nu3VarA = i63Var.A();
        Object[] objArr = nu3VarA.k;
        int i8 = nu3VarA.m;
        for (int i9 = 0; i9 < i8; i9++) {
            i63 i63Var3 = (i63) objArr[i9];
            if (i63Var3.J()) {
                e(i63Var3);
            }
        }
    }

    public final void g(i63 i63Var) {
        long j;
        boolean zJ = i63Var.J();
        jz3 jz3Var = i63Var.P;
        if (zJ && i63Var.p) {
            i63 i63VarU = i63Var.u();
            if (i63VarU == null || i63VarU.m) {
                j = i63VarU == null ? 0L : 9223372034707292159L;
            } else {
                if (i63VarU.o) {
                    i63VarU.o = false;
                    i63VarU.n = f(i63VarU);
                }
                j = i63VarU.n;
            }
            qz3 qz3Var = jz3Var.d;
            if (vn2.a(j, 9223372034707292159L) || c(qz3Var)) {
                e(i63Var);
            } else if (i63Var.m) {
                e(i63Var);
                i(i63Var);
            } else {
                long jC = vn2.c(j, qz3Var.P);
                zl3 zl3Var = i63Var.Q.p;
                int iB0 = zl3Var.b0();
                int iA0 = zl3Var.a0();
                int i = i63Var.q;
                ht3 ht3Var = this.c;
                if (i != -4) {
                    int iD = d(i63Var);
                    if (i63VarU != null) {
                        int iD2 = d(i63VarU);
                        int i2 = (int) (jC >> 32);
                        int i3 = (int) (jC & 4294967295L);
                        long[] jArr = (long[]) ht3Var.b;
                        long j2 = jArr[iD2];
                        int i4 = ((int) (j2 >> 32)) + i2;
                        int i5 = ((int) j2) + i3;
                        int i6 = iA0 + i5;
                        long j3 = jArr[iD];
                        int i7 = i4 - ((int) (j3 >> 32));
                        int i8 = i5 - ((int) j3);
                        int i9 = iD + 2;
                        long j4 = jArr[i9];
                        jArr[iD] = (((long) i5) & 4294967295L) | (((long) i4) << 32);
                        jArr[iD + 1] = (((long) (iB0 + i4)) << 32) | (((long) i6) & 4294967295L);
                        jArr[i9] = (((j4 >> 63) & 1) << 60) | j4;
                        if (i7 != 0 || i8 != 0) {
                            ht3Var.e(j4, iD, i7, i8);
                        }
                    } else {
                        int iD3 = d(i63Var);
                        int i10 = (int) (jC >> 32);
                        int i11 = (int) (jC & 4294967295L);
                        long[] jArr2 = (long[]) ht3Var.b;
                        long j5 = jArr2[iD3];
                        jArr2[iD3] = (((long) i10) << 32) | (((long) i11) & 4294967295L);
                        jArr2[iD3 + 1] = (((long) (iA0 + i11)) & 4294967295L) | (((long) (iB0 + i10)) << 32);
                        int i12 = iD3 + 2;
                        long j6 = jArr2[i12];
                        jArr2[i12] = (((j6 >> 63) & 1) << 60) | j6;
                        int i13 = i10 - ((int) (j5 >> 32));
                        int i14 = i11 - ((int) j5);
                        if (i13 != 0 || i14 != 0) {
                            ht3Var.e(j6, iD3, i13, i14);
                        }
                    }
                } else {
                    int i15 = i63Var.l;
                    boolean zC = jz3Var.c(1024);
                    boolean zC2 = jz3Var.c(16);
                    boolean zA = this.d.a.a(i15);
                    if (i63VarU != null) {
                        int i16 = i63VarU.l;
                        int iD4 = d(i63VarU);
                        int i17 = (int) (jC >> 32);
                        int i18 = (int) (jC & 4294967295L);
                        int i19 = i15 & 33554431;
                        long[] jArr3 = (long[]) ht3Var.b;
                        if ((((int) jArr3[iD4 + 2]) & 33554431) != (33554431 & i16)) {
                            rl2.a("Inserted child " + i19 + " without valid parent index or parent " + i16 + " not found");
                        }
                        long j7 = jArr3[iD4];
                        int i20 = ((int) (j7 >> 32)) + i17;
                        int i21 = ((int) j7) + i18;
                        i63Var.q = ht3Var.d(i19, i20, i21, i20 + iB0, i21 + iA0, i16, iD4, zC, zC2, zA);
                    } else {
                        int i22 = (int) (jC >> 32);
                        int i23 = (int) (jC & 4294967295L);
                        i63Var.q = ht3Var.d(i15, i22, i23, i22 + iB0, i23 + iA0, -1, -4, zC, zC2, zA);
                    }
                }
            }
            i63Var.p = false;
            this.f = true;
            j();
        }
    }

    public final void h(i63 i63Var) {
        if (i63Var.q != -4) {
            int iD = d(i63Var);
            long[] jArr = (long[]) this.c.b;
            jArr[iD] = -1;
            jArr[iD + 1] = -1;
            jArr[iD + 2] = d15.a;
            i63Var.q = -4;
            i63Var.p = true;
            this.f = true;
            this.h = true;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j() {
        j0 j0Var = this.i;
        boolean z = j0Var != null;
        long j = this.d.c;
        if (j >= 0 || !z) {
            if (this.j == j && z) {
                return;
            }
            sd sdVar = this.b;
            if (j0Var != null) {
                sdVar.removeCallbacks(j0Var);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j, 16 + jCurrentTimeMillis);
            this.j = jMax;
            j0 j0Var2 = new j0(this.k, (byte) 1);
            sdVar.postDelayed(j0Var2, jMax - jCurrentTimeMillis);
            this.i = j0Var2;
        }
    }
}
