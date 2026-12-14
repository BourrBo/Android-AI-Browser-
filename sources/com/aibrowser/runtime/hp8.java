package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hp8 {
    /* JADX WARN: Code duplicated, block: B:177:0x0279  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r45v0, types: [com.aibrowser.runtime.z92] */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v48 */
    public static final void a(final lq3 lq3Var, d83 d83Var, final cd2 cd2Var, final se4 se4Var, final la1 la1Var, final boolean z, final mf mfVar, final qw qwVar, final ow owVar, final k82 k82Var, z92 z92Var, final int i, final int i2) {
        int i3;
        int i4;
        d83 d83Var2;
        boolean z2;
        d83 d83Var3;
        ?? r0;
        vz2 vz2Var;
        lq3 lq3VarB0;
        z92Var.X(708740370);
        if ((i & 6) == 0) {
            i3 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var.f(d83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? z92Var.f(cd2Var) : z92Var.h(cd2Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= z92Var.f(se4Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= z92Var.g(false) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= z92Var.g(true) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= z92Var.f(la1Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= z92Var.g(z) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= z92Var.f(mfVar) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= z92Var.f(qwVar) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (z92Var.f(owVar) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= z92Var.h(k82Var) ? 32 : 16;
        }
        if (z92Var.N(i5 & 1, ((i5 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            z92Var.S();
            if ((i & 1) != 0 && !z92Var.x()) {
                z92Var.Q();
            }
            z92Var.q();
            int i6 = i5 >> 3;
            int i7 = i6 & 14;
            int i8 = i7 | (i4 & 112);
            ku3 ku3VarE = ip2.E(k82Var, z92Var);
            int i9 = i4;
            boolean z3 = (((i8 & 14) ^ 6) > 4 && z92Var.f(d83Var)) || (i8 & 6) == 4;
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (z3 || objK == wz7Var) {
                es3 es3Var = es3.q;
                b8 b8Var = new b8(ku3VarE, (byte) 19);
                kr krVar = zv5.a;
                objK = new n73(new pd1(new m73(new pd1(b8Var, es3Var), d83Var, (byte) 0), es3Var), uy5.class, "value", "getValue()Ljava/lang/Object;", 0);
                z92Var.g0(objK);
            }
            vz2 vz2Var2 = (vz2) objK;
            int i10 = i7 | ((i5 >> 9) & 112);
            boolean z4 = ((((i10 & 112) ^ 48) > 32 && z92Var.g(false)) || (i10 & 48) == 32) | ((((i10 & 14) ^ 6) > 4 && z92Var.f(d83Var)) || (i10 & 6) == 4);
            Object objK2 = z92Var.K();
            if (z4 || objK2 == wz7Var) {
                objK2 = new yb3(d83Var);
                z92Var.g0(objK2);
            }
            yb3 yb3Var = (yb3) objK2;
            Object objK3 = z92Var.K();
            if (objK3 == wz7Var) {
                objK3 = rl3.A(z92Var);
                z92Var.g0(objK3);
            }
            d31 d31Var = (d31) objK3;
            rc2 rc2Var = (rc2) z92Var.j(ay0.g);
            int i11 = i5 & 112;
            wz7 wz7Var2 = !((Boolean) z92Var.j(ay0.x)).booleanValue() ? rz5.a : null;
            int i12 = (i5 & 524272) | ((i9 << 18) & 3670016) | ((i5 >> 6) & 29360128);
            boolean z5 = ((((i12 & 896) ^ 384) > 256 && z92Var.f(cd2Var)) || (i12 & 384) == 256) | ((((i12 & 112) ^ 48) > 32 && z92Var.f(d83Var)) || (i12 & 48) == 32) | ((((i12 & 7168) ^ 3072) > 2048 && z92Var.f(se4Var)) || (i12 & 3072) == 2048);
            if (((57344 & i12) ^ 24576) > 16384 && z92Var.g(false)) {
                z2 = true;
            } else if ((i12 & 24576) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zF = z5 | z2 | ((((458752 & i12) ^ 196608) > 131072 && z92Var.g(true)) || (i12 & 196608) == 131072) | ((((i12 & 3670016) ^ 1572864) > 1048576 && z92Var.f(owVar)) || (i12 & 1572864) == 1048576) | ((((i12 & 29360128) ^ 12582912) > 8388608 && z92Var.f(qwVar)) || (i12 & 12582912) == 8388608) | z92Var.f(rc2Var);
            Object objK4 = z92Var.K();
            if (zF || objK4 == wz7Var) {
                d83Var3 = d83Var;
                r0 = 0;
                t73 t73Var = new t73(d83Var3, se4Var, vz2Var2, cd2Var, qwVar, owVar, d31Var, rc2Var, wz7Var2);
                vz2Var = vz2Var2;
                z92Var.g0(t73Var);
                objK4 = t73Var;
            } else {
                d83Var3 = d83Var;
                vz2Var = vz2Var2;
                r0 = 0;
            }
            ba3 ba3Var = (ba3) objK4;
            ?? r5 = i11 == 32 ? 1 : r0;
            Object objK5 = z92Var.K();
            if (r5 != 0 || objK5 == wz7Var) {
                objK5 = new p73(d83Var3, r0);
                z92Var.g0(objK5);
            }
            qz5 qz5VarA = mp8.a(true, (z72) objK5, z92Var, (i5 >> 12) & 126);
            c74 c74Var = c74.k;
            if (z) {
                z92Var.W(27471107);
                ?? r6 = (((i7 ^ 6) <= 4 || !z92Var.f(d83Var3)) && (i6 & 6) != 4) ? r0 : 1;
                Object objK6 = z92Var.K();
                if (r6 != 0 || objK6 == wz7Var) {
                    objK6 = new g73(d83Var3);
                    z92Var.g0(objK6);
                }
                lq3VarB0 = he.b0((g73) objK6, d83Var3.n, c74Var);
                z92Var.p(r0);
            } else {
                z92Var.W(27767312);
                z92Var.p(r0);
                lq3VarB0 = iq3.k;
            }
            d83Var2 = d83Var3;
            hq2.a(vz2Var, he.j0(jn7.a(b91.H(lq3Var.y0(d83Var3.k).y0(d83Var3.l), vz2Var, yb3Var, c74Var, z).y0(lq3VarB0), d83Var3.m), d83Var3, c74Var, mfVar, z, la1Var, d83Var3.f, qz5VarA), d83Var2.o, ba3Var, z92Var, 0);
        } else {
            d83Var2 = d83Var;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            final d83 d83Var4 = d83Var2;
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.q73
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hp8.a(lq3Var, d83Var4, cd2Var, se4Var, la1Var, z, mfVar, qwVar, owVar, k82Var, (z92) obj, hw2.z(i | 1), hw2.z(i2));
                    return nm6.a;
                }
            };
        }
    }
}
