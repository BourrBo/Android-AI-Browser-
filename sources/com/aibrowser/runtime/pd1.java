package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pd1 extends cz5 implements uy5 {
    public final z72 l;
    public final yv5 m;
    public od1 n = new od1(sv5.h().g());

    public pd1(z72 z72Var, yv5 yv5Var) {
        this.l = z72Var;
        this.m = yv5Var;
    }

    @Override // com.aibrowser.runtime.bz5
    public final dz5 a() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.bz5
    public final void b(dz5 dz5Var) {
        this.n = (od1) dz5Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x009c A[EDGE_INSN: B:101:0x009c->B:31:0x009c BREAK  A[LOOP:1: B:16:0x0049->B:30:0x0099], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[Catch: all -> 0x0038, LOOP:1: B:16:0x0049->B:30:0x0099, LOOP_END, TryCatch #3 {all -> 0x0038, blocks: (B:8:0x0023, B:10:0x002f, B:13:0x003b, B:16:0x0049, B:18:0x0059, B:20:0x0065, B:22:0x006f, B:24:0x0087, B:26:0x008d, B:30:0x0099, B:31:0x009c), top: B:96:0x0023 }] */
    public final od1 g(od1 od1Var, jv5 jv5Var, boolean z, z72 z72Var) {
        od1 od1Var2;
        yv5 yv5Var;
        int i;
        if (od1Var.d(this, jv5Var)) {
            if (z) {
                nu3 nu3VarA = zv5.a();
                Object[] objArr = nu3VarA.k;
                int i2 = nu3VarA.m;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((y92) objArr[i3]).b();
                }
                try {
                    pt3 pt3Var = od1Var.e;
                    kr krVar = zv5.a;
                    bo2 bo2Var = (bo2) krVar.u();
                    if (bo2Var == null) {
                        bo2Var = new bo2();
                        krVar.F(bo2Var);
                    }
                    int i4 = bo2Var.a;
                    Object[] objArr2 = pt3Var.b;
                    int[] iArr = pt3Var.c;
                    long[] jArr = pt3Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i5 != length) {
                                    break;
                                    break;
                                }
                                i5++;
                            } else {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        bz5 bz5Var = (bz5) objArr2[i9];
                                        i = i6;
                                        bo2Var.a = i4 + iArr[i9];
                                        k82 k82VarE = jv5Var.e();
                                        if (k82VarE != null) {
                                            k82VarE.A(bz5Var);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                                if (i5 != length) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    bo2Var.a = i4;
                } finally {
                    Object[] objArr3 = nu3VarA.k;
                    int i10 = nu3VarA.m;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((y92) objArr3[i11]).a();
                    }
                }
            }
            return od1Var;
        }
        pt3 pt3Var2 = new pt3();
        kr krVar2 = zv5.a;
        bo2 bo2Var2 = (bo2) krVar2.u();
        if (bo2Var2 == null) {
            bo2Var2 = new bo2();
            krVar2.F(bo2Var2);
        }
        bo2 bo2Var3 = bo2Var2;
        int i12 = bo2Var3.a;
        nu3 nu3VarA2 = zv5.a();
        Object[] objArr4 = nu3VarA2.k;
        int i13 = nu3VarA2.m;
        for (int i14 = 0; i14 < i13; i14++) {
            ((y92) objArr4[i14]).b();
        }
        try {
            bo2Var3.a = i12 + 1;
            Object objA = qu2.A(new nd1((byte) 0, i12, this, bo2Var3, pt3Var2), z72Var);
            bo2Var3.a = i12;
            Object[] objArr5 = nu3VarA2.k;
            int i15 = nu3VarA2.m;
            for (int i16 = 0; i16 < i15; i16++) {
                ((y92) objArr5[i16]).a();
            }
            Object obj = sv5.c;
            synchronized (obj) {
                try {
                    jv5 jv5VarH = sv5.h();
                    Object obj2 = od1Var.f;
                    if (obj2 == od1.h || (yv5Var = this.m) == null || !yv5Var.j(objA, obj2)) {
                        od1 od1Var3 = this.n;
                        synchronized (obj) {
                            dz5 dz5VarK = sv5.k(od1Var3, this);
                            dz5VarK.a(od1Var3);
                            dz5VarK.a = jv5VarH.g();
                            od1Var2 = (od1) dz5VarK;
                            od1Var2.e = pt3Var2;
                            od1Var2.g = od1Var2.e(this, jv5VarH);
                            od1Var2.f = objA;
                        }
                        return od1Var2;
                    }
                    od1Var.e = pt3Var2;
                    od1Var.g = od1Var.e(this, jv5VarH);
                    od1Var2 = od1Var;
                } catch (Throwable th) {
                    throw th;
                }
            }
            bo2 bo2Var4 = (bo2) zv5.a.u();
            if (bo2Var4 == null || bo2Var4.a != 0) {
                return od1Var2;
            }
            sv5.h().m();
            synchronized (obj) {
                jv5 jv5VarH2 = sv5.h();
                od1Var2.c = jv5VarH2.g();
                od1Var2.d = jv5VarH2.h();
                return od1Var2;
            }
        } catch (Throwable th2) {
            Object[] objArr6 = nu3VarA2.k;
            int i17 = nu3VarA2.m;
            for (int i18 = 0; i18 < i17; i18++) {
                ((y92) objArr6[i18]).a();
            }
            throw th2;
        }
    }

    @Override // com.aibrowser.runtime.uy5
    public final Object getValue() {
        k82 k82VarE = sv5.h().e();
        if (k82VarE != null) {
            k82VarE.A(this);
        }
        jv5 jv5VarH = sv5.h();
        return g((od1) sv5.g(this.n, jv5VarH), jv5VarH, true, this.l).f;
    }

    public final od1 h() {
        jv5 jv5VarH = sv5.h();
        return g((od1) sv5.g(this.n, jv5VarH), jv5VarH, false, this.l);
    }

    public final String toString() {
        od1 od1Var = (od1) sv5.f(this.n);
        return "DerivedState(value=" + (od1Var.d(this, sv5.h()) ? String.valueOf(od1Var.f) : "<Not calculated>") + ")@" + hashCode();
    }
}
