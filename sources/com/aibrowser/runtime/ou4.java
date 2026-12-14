package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ou4 {
    public static final y31 a = rr3.b;

    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x0165  */
    /* JADX WARN: Code duplicated, block: B:53:0x0189  */
    /* JADX WARN: Code duplicated, block: B:57:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void a(lq3 lq3Var, long j, float f, long j2, int i, float f2, z92 z92Var, final int i2, final int i3) {
        lq3 lq3Var2;
        int i4;
        final float f3;
        int i5;
        boolean z;
        final long j3;
        final int i6;
        final float f4;
        final lq3 lq3Var3;
        final long j4;
        s05 s05VarR;
        long jE;
        final float f5;
        int i7;
        long j5;
        int i8;
        final r06 r06Var;
        Object objK;
        Object obj;
        final el2 el2VarQ;
        float f6;
        final el2 el2VarQ2;
        int i9;
        final el2 el2VarQ3;
        boolean zF;
        Object objK2;
        final long j6;
        final int i10;
        final long j7;
        final float f7;
        z92Var.X(333154241);
        int i11 = i3 & 1;
        if (i11 != 0) {
            i4 = i2 | 6;
            lq3Var2 = lq3Var;
        } else if ((i2 & 6) == 0) {
            lq3Var2 = lq3Var;
            i4 = (z92Var.f(lq3Var2) ? 4 : 2) | i2;
        } else {
            lq3Var2 = lq3Var;
            i4 = i2;
        }
        int i12 = i4 | 16;
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                f3 = f;
                i12 |= z92Var.c(f3) ? 256 : 128;
            }
            i5 = i12 | 222208;
            if ((74899 & i5) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (z92Var.N(i5 & 1, z)) {
                z92Var.S();
                if ((i2 & 1) != 0 || z92Var.x()) {
                    if (i11 != 0) {
                        lq3Var3 = iq3.k;
                    } else {
                        lq3Var3 = lq3Var2;
                    }
                    jE = ws0.e(qp2.b, z92Var);
                    if (i13 != 0) {
                        f3 = 4.0f;
                    }
                    f5 = 4.0f;
                    i7 = i5 & (-7281);
                    j5 = ps0.f;
                    i8 = 1;
                } else {
                    z92Var.Q();
                    int i14 = i5 & (-7281);
                    lq3 lq3Var4 = lq3Var2;
                    i7 = i14;
                    lq3Var3 = lq3Var4;
                    jE = j;
                    j5 = j2;
                    i8 = i;
                    f5 = f2;
                }
                z92Var.q();
                r06Var = new r06(((wc1) z92Var.j(ay0.h)).m0(f3), 0.0f, i8, 0, 26);
                objK = z92Var.K();
                obj = dx0.a;
                if (objK == obj) {
                    objK = new gl2();
                    z92Var.g0(objK);
                }
                gl2 gl2Var = (gl2) objK;
                gl2Var.a(0, z92Var);
                el2VarQ = rl3.q(gl2Var, 0.0f, 1080.0f, new dl2(b91.T(6000, 2, ho1.c)), z92Var);
                tc3 tc3Var = new tc3((byte) 22);
                f6 = f3;
                a13 a13Var = new a13();
                tc3Var.A(a13Var);
                el2VarQ2 = rl3.q(gl2Var, 0.0f, 360.0f, new dl2(new b13(a13Var)), z92Var);
                a13 a13Var2 = new a13();
                a13Var2.a = (short) 6000;
                i9 = i8;
                a13Var2.a(Float.valueOf(0.87f), 3000).b = a;
                a13Var2.a(Float.valueOf(0.1f), 6000);
                el2VarQ3 = rl3.q(gl2Var, 0.1f, 0.87f, new dl2(new b13(a13Var2)), z92Var);
                lq3 lq3VarH = qt5.h(jm5.a(lq3Var3, true, new tc3((byte) 23)), 40.0f);
                zF = z92Var.f(el2VarQ3) | ((i7 & 896) == 256) | z92Var.f(el2VarQ) | z92Var.f(el2VarQ2) | z92Var.e(j5) | z92Var.h(r06Var) | z92Var.e(jE);
                objK2 = z92Var.K();
                if (!zF || objK2 == obj) {
                    j6 = jE;
                    i10 = i9;
                    j7 = j5;
                    f7 = f6;
                    Object obj2 = new k82() { // from class: com.aibrowser.runtime.mu4
                        @Override // com.aibrowser.runtime.k82
                        public final Object A(Object obj3) {
                            long j8 = j7;
                            r06 r06Var2 = r06Var;
                            long j9 = j6;
                            zm1 zm1Var = (zm1) obj3;
                            float fFloatValue = ((Number) el2VarQ3.getValue()).floatValue() * 360.0f;
                            boolean z2 = i10;
                            float f8 = f5;
                            if (z2 && Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L)) <= Float.intBitsToFloat((int) (zm1Var.h() >> 32))) {
                                f8 += f7;
                            }
                            float fX = (f8 / ((float) (((double) zm1Var.X(Float.intBitsToFloat((int) (zm1Var.h() >> 32)))) * 3.141592653589793d))) * 360.0f;
                            float fFloatValue2 = ((Number) el2VarQ2.getValue()).floatValue() + ((Number) el2VarQ.getValue()).floatValue();
                            long jC0 = zm1Var.C0();
                            kr krVarR0 = zm1Var.r0();
                            long jZ = krVarR0.z();
                            krVarR0.v().e();
                            try {
                                ((d45) krVarR0.l).q(fFloatValue2, jC0);
                                ou4.c(zm1Var, Math.min(fFloatValue, fX) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fX) * 2.0f), j8, r06Var2);
                                ou4.c(zm1Var, 0.0f, fFloatValue, j9, r06Var2);
                                return nm6.a;
                            } finally {
                                ps4.u(krVarR0, jZ);
                            }
                        }
                    };
                    z92Var.g0(obj2);
                    objK2 = obj2;
                } else {
                    i10 = i9;
                    j7 = j5;
                    j6 = jE;
                    f7 = f6;
                }
                he.a(0, (k82) objK2, z92Var, lq3VarH);
                i6 = i10;
                f4 = f5;
                f3 = f7;
                j3 = j7;
                j4 = j6;
            } else {
                z92Var.Q();
                j3 = j2;
                i6 = i;
                f4 = f2;
                lq3Var3 = lq3Var2;
                j4 = j;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.nu4
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        int iZ = hw2.z(i2 | 1);
                        lq3 lq3Var5 = lq3Var3;
                        long j8 = j4;
                        float f8 = f3;
                        long j9 = j3;
                        boolean z2 = i6;
                        float f9 = f4;
                        ou4.a(lq3Var5, j8, f8, j9, z2 ? 1 : 0, f9, (z92) obj3, iZ, i3);
                        return nm6.a;
                    }
                };
            }
        }
        i12 = i4 | 400;
        f3 = f;
        i5 = i12 | 222208;
        if ((74899 & i5) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (z92Var.N(i5 & 1, z)) {
            z92Var.S();
            if ((i2 & 1) != 0) {
                if (i11 != 0) {
                    lq3Var3 = iq3.k;
                } else {
                    lq3Var3 = lq3Var2;
                }
                jE = ws0.e(qp2.b, z92Var);
                if (i13 != 0) {
                    f3 = 4.0f;
                }
                f5 = 4.0f;
                i7 = i5 & (-7281);
                j5 = ps0.f;
                i8 = 1;
            } else {
                if (i11 != 0) {
                    lq3Var3 = iq3.k;
                } else {
                    lq3Var3 = lq3Var2;
                }
                jE = ws0.e(qp2.b, z92Var);
                if (i13 != 0) {
                    f3 = 4.0f;
                }
                f5 = 4.0f;
                i7 = i5 & (-7281);
                j5 = ps0.f;
                i8 = 1;
            }
            z92Var.q();
            r06Var = new r06(((wc1) z92Var.j(ay0.h)).m0(f3), 0.0f, i8, 0, 26);
            objK = z92Var.K();
            obj = dx0.a;
            if (objK == obj) {
                objK = new gl2();
                z92Var.g0(objK);
            }
            gl2 gl2Var2 = (gl2) objK;
            gl2Var2.a(0, z92Var);
            el2VarQ = rl3.q(gl2Var2, 0.0f, 1080.0f, new dl2(b91.T(6000, 2, ho1.c)), z92Var);
            tc3 tc3Var2 = new tc3((byte) 22);
            f6 = f3;
            a13 a13Var3 = new a13();
            tc3Var2.A(a13Var3);
            el2VarQ2 = rl3.q(gl2Var2, 0.0f, 360.0f, new dl2(new b13(a13Var3)), z92Var);
            a13 a13Var4 = new a13();
            a13Var4.a = (short) 6000;
            i9 = i8;
            a13Var4.a(Float.valueOf(0.87f), 3000).b = a;
            a13Var4.a(Float.valueOf(0.1f), 6000);
            el2VarQ3 = rl3.q(gl2Var2, 0.1f, 0.87f, new dl2(new b13(a13Var4)), z92Var);
            lq3 lq3VarH2 = qt5.h(jm5.a(lq3Var3, true, new tc3((byte) 23)), 40.0f);
            zF = z92Var.f(el2VarQ3) | ((i7 & 896) == 256) | z92Var.f(el2VarQ) | z92Var.f(el2VarQ2) | z92Var.e(j5) | z92Var.h(r06Var) | z92Var.e(jE);
            objK2 = z92Var.K();
            if (zF) {
                j6 = jE;
                i10 = i9;
                j7 = j5;
                f7 = f6;
                Object obj3 = new k82() { // from class: com.aibrowser.runtime.mu4
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj4) {
                        long j8 = j7;
                        r06 r06Var2 = r06Var;
                        long j9 = j6;
                        zm1 zm1Var = (zm1) obj4;
                        float fFloatValue = ((Number) el2VarQ3.getValue()).floatValue() * 360.0f;
                        boolean z2 = i10;
                        float f8 = f5;
                        if (z2 && Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L)) <= Float.intBitsToFloat((int) (zm1Var.h() >> 32))) {
                            f8 += f7;
                        }
                        float fX = (f8 / ((float) (((double) zm1Var.X(Float.intBitsToFloat((int) (zm1Var.h() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fFloatValue2 = ((Number) el2VarQ2.getValue()).floatValue() + ((Number) el2VarQ.getValue()).floatValue();
                        long jC0 = zm1Var.C0();
                        kr krVarR0 = zm1Var.r0();
                        long jZ = krVarR0.z();
                        krVarR0.v().e();
                        try {
                            ((d45) krVarR0.l).q(fFloatValue2, jC0);
                            ou4.c(zm1Var, Math.min(fFloatValue, fX) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fX) * 2.0f), j8, r06Var2);
                            ou4.c(zm1Var, 0.0f, fFloatValue, j9, r06Var2);
                            return nm6.a;
                        } finally {
                            ps4.u(krVarR0, jZ);
                        }
                    }
                };
                z92Var.g0(obj3);
                objK2 = obj3;
            } else {
                j6 = jE;
                i10 = i9;
                j7 = j5;
                f7 = f6;
                Object obj4 = new k82() { // from class: com.aibrowser.runtime.mu4
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj5) {
                        long j8 = j7;
                        r06 r06Var2 = r06Var;
                        long j9 = j6;
                        zm1 zm1Var = (zm1) obj5;
                        float fFloatValue = ((Number) el2VarQ3.getValue()).floatValue() * 360.0f;
                        boolean z2 = i10;
                        float f8 = f5;
                        if (z2 && Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L)) <= Float.intBitsToFloat((int) (zm1Var.h() >> 32))) {
                            f8 += f7;
                        }
                        float fX = (f8 / ((float) (((double) zm1Var.X(Float.intBitsToFloat((int) (zm1Var.h() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fFloatValue2 = ((Number) el2VarQ2.getValue()).floatValue() + ((Number) el2VarQ.getValue()).floatValue();
                        long jC0 = zm1Var.C0();
                        kr krVarR0 = zm1Var.r0();
                        long jZ = krVarR0.z();
                        krVarR0.v().e();
                        try {
                            ((d45) krVarR0.l).q(fFloatValue2, jC0);
                            ou4.c(zm1Var, Math.min(fFloatValue, fX) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fX) * 2.0f), j8, r06Var2);
                            ou4.c(zm1Var, 0.0f, fFloatValue, j9, r06Var2);
                            return nm6.a;
                        } finally {
                            ps4.u(krVarR0, jZ);
                        }
                    }
                };
                z92Var.g0(obj4);
                objK2 = obj4;
            }
            he.a(0, (k82) objK2, z92Var, lq3VarH2);
            i6 = i10;
            f4 = f5;
            f3 = f7;
            j3 = j7;
            j4 = j6;
        } else {
            z92Var.Q();
            j3 = j2;
            i6 = i;
            f4 = f2;
            lq3Var3 = lq3Var2;
            j4 = j;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.nu4
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iZ = hw2.z(i2 | 1);
                    lq3 lq3Var5 = lq3Var3;
                    long j8 = j4;
                    float f8 = f3;
                    long j9 = j3;
                    boolean z2 = i6;
                    float f9 = f4;
                    ou4.a(lq3Var5, j8, f8, j9, z2 ? 1 : 0, f9, (z92) obj5, iZ, i3);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(final z72 z72Var, final lq3 lq3Var, long j, long j2, int i, float f, k82 k82Var, z92 z92Var, final int i2) {
        final long j3;
        final long j4;
        final int i3;
        final float f2;
        final k82 k82Var2;
        long jE;
        long jE2;
        k82 k82Var3;
        int i4;
        final int i5;
        final float f3;
        final k82 k82Var4;
        final long j5;
        final long j6;
        z92Var.X(-339970038);
        int i6 = i2 | (z92Var.h(z72Var) ? 4 : 2) | 746624;
        if (z92Var.N(i6 & 1, (599187 & i6) != 599186)) {
            z92Var.S();
            int i7 = i2 & 1;
            Object obj = dx0.a;
            if (i7 == 0 || z92Var.x()) {
                jE = ws0.e(qp2.b, z92Var);
                jE2 = ws0.e(qp2.c, z92Var);
                boolean zE = z92Var.e(jE);
                Object objK = z92Var.K();
                if (zE || objK == obj) {
                    objK = new te(jE, (byte) 7);
                    z92Var.g0(objK);
                }
                k82Var3 = (k82) objK;
                i4 = i6 & (-3678081);
                i5 = 1;
                f3 = 4.0f;
            } else {
                z92Var.Q();
                i4 = i6 & (-3678081);
                jE = j;
                jE2 = j2;
                i5 = i;
                f3 = f;
                k82Var3 = k82Var;
            }
            z92Var.q();
            boolean z = (i4 & 14) == 4;
            Object objK2 = z92Var.K();
            if (z || objK2 == obj) {
                objK2 = new qd2(z72Var, (byte) 3);
                z92Var.g0(objK2);
            }
            final z72 z72Var2 = (z72) objK2;
            lq3 lq3VarY0 = lq3Var.y0(o3.a());
            boolean zF = z92Var.f(z72Var2);
            Object objK3 = z92Var.K();
            if (zF || objK3 == obj) {
                objK3 = new i8(z72Var2, (byte) 7);
                z92Var.g0(objK3);
            }
            lq3 lq3VarI = qt5.i(jm5.a(lq3VarY0, true, (k82) objK3), 240.0f, 4.0f);
            boolean zF2 = z92Var.f(z72Var2) | z92Var.e(jE2) | z92Var.e(jE) | z92Var.f(k82Var3);
            Object objK4 = z92Var.K();
            if (zF2 || objK4 == obj) {
                k82Var4 = k82Var3;
                j5 = jE;
                j6 = jE2;
                Object obj2 = new k82() { // from class: com.aibrowser.runtime.ku4
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj3) {
                        zm1 zm1Var = (zm1) obj3;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L));
                        boolean z2 = i5;
                        float fX = f3;
                        if (z2 && Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L)) <= Float.intBitsToFloat((int) (zm1Var.h() >> 32))) {
                            fX += zm1Var.X(fIntBitsToFloat);
                        }
                        float fX2 = fX / zm1Var.X(Float.intBitsToFloat((int) (zm1Var.h() >> 32)));
                        float fFloatValue = ((Number) z72Var2.a()).floatValue();
                        float fMin = Math.min(fFloatValue, fX2) + fFloatValue;
                        if (fMin <= 1.0f) {
                            ou4.d(zm1Var, fMin, 1.0f, j6, fIntBitsToFloat, z2 ? 1 : 0);
                        }
                        ou4.d(zm1Var, 0.0f, fFloatValue, j5, fIntBitsToFloat, z2 ? 1 : 0);
                        k82Var4.A(zm1Var);
                        return nm6.a;
                    }
                };
                z92Var.g0(obj2);
                objK4 = obj2;
            } else {
                k82Var4 = k82Var3;
                j5 = jE;
                j6 = jE2;
            }
            he.a(0, (k82) objK4, z92Var, lq3VarI);
            i3 = i5;
            f2 = f3;
            j4 = j6;
            j3 = j5;
            k82Var2 = k82Var4;
        } else {
            z92Var.Q();
            j3 = j;
            j4 = j2;
            i3 = i;
            f2 = f;
            k82Var2 = k82Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(lq3Var, j3, j4, i3, f2, k82Var2, i2) { // from class: com.aibrowser.runtime.lu4
                public final /* synthetic */ lq3 l;
                public final /* synthetic */ long m;
                public final /* synthetic */ long n;
                public final /* synthetic */ boolean o;
                public final /* synthetic */ float p;
                public final /* synthetic */ k82 q;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iZ = hw2.z(49);
                    z72 z72Var3 = this.k;
                    lq3 lq3Var2 = this.l;
                    long j7 = this.m;
                    long j8 = this.n;
                    boolean z2 = this.o;
                    float f4 = this.p;
                    k82 k82Var5 = this.q;
                    ou4.b(z72Var3, lq3Var2, j7, j8, z2 ? 1 : 0, f4, k82Var5, (z92) obj3, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void c(zm1 zm1Var, float f, float f2, long j, r06 r06Var) {
        float f3 = r06Var.a / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (zm1Var.h() >> 32)) - (2.0f * f3);
        zm1Var.C(j, f, f2, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), r06Var);
    }

    public static final void d(zm1 zm1Var, float f, float f2, long j, float f3, int i) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (zm1Var.h() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (zm1Var.h() & 4294967295L));
        float f4 = fIntBitsToFloat2 / 2.0f;
        boolean z = zm1Var.getLayoutDirection() == p53.k;
        float f5 = (z ? f : 1.0f - f2) * fIntBitsToFloat;
        float f6 = (z ? f2 : 1.0f - f) * fIntBitsToFloat;
        if (i == 0 || fIntBitsToFloat2 > fIntBitsToFloat) {
            zm1.m(zm1Var, j, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), f3, 0, 496);
            return;
        }
        float f7 = f3 / 2.0f;
        float f8 = fIntBitsToFloat - f7;
        if (f5 < f7) {
            f5 = f7;
        }
        if (f5 > f8) {
            f5 = f8;
        }
        if (f6 < f7) {
            f6 = f7;
        }
        if (f6 <= f8) {
            f8 = f6;
        }
        if (Math.abs(f2 - f) > 0.0f) {
            zm1.m(zm1Var, j, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), f3, i, 480);
        }
    }
}
