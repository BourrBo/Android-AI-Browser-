package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nn7 {
    public static final void a(final lq3 lq3Var, final lu3 lu3Var, final ku3 ku3Var, final le5 le5Var, final bq5 bq5Var, final long j, final float f, final mv0 mv0Var, z92 z92Var, final int i) {
        float f2;
        z92Var.X(848986741);
        int i2 = i | (z92Var.f(lq3Var) ? 4 : 2) | (z92Var.f(lu3Var) ? 32 : 16) | (z92Var.f(le5Var) ? 2048 : 1024) | (z92Var.f(bq5Var) ? 16384 : 8192) | (z92Var.e(j) ? 131072 : 65536) | (z92Var.c(0.0f) ? 1048576 : 524288) | (z92Var.c(f) ? 8388608 : 4194304) | (z92Var.f(null) ? 67108864 : 33554432) | (z92Var.h(mv0Var) ? 536870912 : 268435456);
        if (z92Var.N(i2 & 1, (i2 & 306783379) != 306783378)) {
            pg6 pg6VarF0 = he.f0(lu3Var, "DropDownMenu", z92Var, (((i2 >> 3) & 14) | 48) & 126);
            qx5 qx5VarA = vp2.A(qr3.l, z92Var);
            qx5 qx5VarA2 = vp2.A(qr3.n, z92Var);
            ji6 ji6Var = t60.M;
            g83 g83Var = pg6VarF0.a;
            hi4 hi4Var = pg6VarF0.d;
            boolean zBooleanValue = ((Boolean) g83Var.g()).booleanValue();
            z92Var.W(143964305);
            float f3 = zBooleanValue ? 1.0f : 0.8f;
            z92Var.p(false);
            Float fValueOf = Float.valueOf(f3);
            boolean zBooleanValue2 = ((Boolean) hi4Var.getValue()).booleanValue();
            z92Var.W(143964305);
            float f4 = zBooleanValue2 ? 1.0f : 0.8f;
            z92Var.p(false);
            Float fValueOf2 = Float.valueOf(f4);
            pg6VarF0.f();
            z92Var.W(-745957716);
            z92Var.p(false);
            mg6 mg6VarW = he.w(pg6VarF0, fValueOf, fValueOf2, qx5VarA, ji6Var, z92Var, 0);
            boolean zBooleanValue3 = ((Boolean) pg6VarF0.a.g()).booleanValue();
            z92Var.W(892761509);
            float f5 = zBooleanValue3 ? 1.0f : 0.0f;
            z92Var.p(false);
            Float fValueOf3 = Float.valueOf(f5);
            boolean zBooleanValue4 = ((Boolean) hi4Var.getValue()).booleanValue();
            z92Var.W(892761509);
            float f6 = zBooleanValue4 ? 1.0f : 0.0f;
            z92Var.p(false);
            Float fValueOf4 = Float.valueOf(f6);
            pg6VarF0.f();
            z92Var.W(2839488);
            z92Var.p(false);
            mg6 mg6VarW2 = he.w(pg6VarF0, fValueOf3, fValueOf4, qx5VarA2, ji6Var, z92Var, 0);
            boolean zBooleanValue5 = ((Boolean) z92Var.j(an2.a)).booleanValue();
            boolean zG = z92Var.g(zBooleanValue5) | z92Var.f(mg6VarW) | ((i2 & 112) == 32) | z92Var.f(mg6VarW2);
            Object objK = z92Var.K();
            if (zG || objK == dx0.a) {
                f2 = 0.0f;
                Object rn3Var = new rn3(zBooleanValue5, lu3Var, ku3Var, mg6VarW, mg6VarW2);
                z92Var.g0(rn3Var);
                objK = rn3Var;
            } else {
                f2 = 0.0f;
            }
            int i3 = i2 >> 9;
            int i4 = i2 >> 6;
            q26.a(y75.E(iq3.k, (k82) objK), bq5Var, j, 0L, f2, f, ds3.e0(-1463404422, new tn3(lq3Var, le5Var, mv0Var), z92Var), z92Var, (i3 & 896) | (i3 & 112) | 12582912 | (57344 & i4) | (458752 & i4) | (i4 & 3670016), 8);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(lu3Var, ku3Var, le5Var, bq5Var, j, f, mv0Var, i) { // from class: com.aibrowser.runtime.sn3
                public final /* synthetic */ lu3 l;
                public final /* synthetic */ ku3 m;
                public final /* synthetic */ le5 n;
                public final /* synthetic */ bq5 o;
                public final /* synthetic */ long p;
                public final /* synthetic */ float q;
                public final /* synthetic */ mv0 r;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(385);
                    nn7.a(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(mv0 mv0Var, z72 z72Var, lq3 lq3Var, o82 o82Var, boolean z, jn3 jn3Var, se4 se4Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-1325192924);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(mv0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(z72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.f(lq3Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.h(o82Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.h(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= z92Var.g(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= z92Var.f(jn3Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= z92Var.f(se4Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= z92Var.f(null) ? 67108864 : 33554432;
        }
        if (z92Var.N(i2 & 1, (38347923 & i2) != 38347922)) {
            lq3 lq3VarV = ds3.V(qt5.k(qp2.w(lq3Var, null, i75.a(true, 0.0f, 6), z, null, z72Var, 24).y0(qt5.a), 112.0f, 48.0f, 280.0f, 8), se4Var);
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var, 48);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarV);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, la5VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            tv0 tv0Var = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var);
            }
            qu2.M(wz7.n, z92Var, lq3VarD0);
            mb6.a(((zk6) z92Var.j(bl6.a)).m, ds3.e0(865999929, new un3(o82Var, jn3Var, z, mv0Var), z92Var), z92Var, 48);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new nm0(mv0Var, z72Var, lq3Var, o82Var, z, jn3Var, se4Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f A[LOOP:0: B:21:0x0050->B:25:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(com.aibrowser.runtime.d36 r6, com.aibrowser.runtime.s10 r7) {
        /*
            boolean r0 = r7 instanceof com.aibrowser.runtime.b75
            if (r0 == 0) goto L13
            r0 = r7
            com.aibrowser.runtime.b75 r0 = (com.aibrowser.runtime.b75) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            com.aibrowser.runtime.b75 r0 = new com.aibrowser.runtime.b75
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.l
            int r1 = r0.m
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            com.aibrowser.runtime.d36 r6 = r0.k
            com.aibrowser.runtime.et2.M(r7)
            goto L40
        L27:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            r6 = 0
            return r6
        L2e:
            com.aibrowser.runtime.et2.M(r7)
        L31:
            r0.k = r6
            r0.m = r2
            com.aibrowser.runtime.uo4 r7 = com.aibrowser.runtime.uo4.l
            java.lang.Object r7 = r6.b(r7, r0)
            com.aibrowser.runtime.e31 r1 = com.aibrowser.runtime.e31.k
            if (r7 != r1) goto L40
            return r1
        L40:
            com.aibrowser.runtime.to4 r7 = (com.aibrowser.runtime.to4) r7
            int r1 = r7.d
            java.util.List r7 = r7.a
            r1 = r1 & 66
            if (r1 == 0) goto L31
            int r1 = r7.size()
            r3 = 0
            r4 = r3
        L50:
            if (r4 >= r1) goto L62
            java.lang.Object r5 = r7.get(r4)
            com.aibrowser.runtime.ap4 r5 = (com.aibrowser.runtime.ap4) r5
            boolean r5 = com.aibrowser.runtime.qu2.k(r5)
            if (r5 != 0) goto L5f
            goto L31
        L5f:
            int r4 = r4 + 1
            goto L50
        L62:
            java.lang.Object r6 = r7.get(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.nn7.c(com.aibrowser.runtime.d36, com.aibrowser.runtime.s10):java.lang.Object");
    }

    public static final Object d(fp4 fp4Var, k82 k82Var, g11 g11Var) {
        Object objJ = he.j(fp4Var, new c75(null, k82Var), g11Var);
        return objJ == e31.k ? objJ : nm6.a;
    }
}
