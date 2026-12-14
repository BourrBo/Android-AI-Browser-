package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nq6 implements jq6 {
    public final dt3 k;
    public final et3 l;
    public final short m;
    public final go1 n;
    public int[] o = iq6.a;
    public float[] p;
    public tm q;
    public tm r;
    public tm s;
    public tm t;
    public float[] u;
    public float[] v;
    public d45 w;

    /* JADX WARN: Multi-variable type inference failed */
    public nq6(dt3 dt3Var, et3 et3Var, int i, go1 go1Var) {
        this.k = dt3Var;
        this.l = et3Var;
        this.m = i;
        this.n = go1Var;
        float[] fArr = iq6.b;
        this.p = fArr;
        this.u = fArr;
        this.v = fArr;
        this.w = iq6.c;
    }

    @Override // com.aibrowser.runtime.hq6
    public final tm c(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        tm tmVar4;
        tm tmVar5;
        tm tmVar6 = tmVar;
        long j2 = j / 1000000;
        int[] iArr = iq6.a;
        short s = this.m;
        long j3 = s;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        int i = (int) j3;
        et3 et3Var = this.l;
        mq6 mq6Var = (mq6) et3Var.b(i);
        if (mq6Var != null) {
            return mq6Var.a;
        }
        if (i >= s) {
            return tmVar2;
        }
        if (i <= 0) {
            return tmVar6;
        }
        j(tmVar6, tmVar2, tmVar3);
        tm tmVar7 = this.q;
        tmVar7.getClass();
        int i2 = 0;
        if (this.w != iq6.c) {
            float fI = i(e(i), i, false);
            float[] fArr = this.u;
            gw[][] gwVarArr = (gw[][]) this.w.l;
            int length = gwVarArr.length - 1;
            float f = gwVarArr[0][0].a;
            float f2 = gwVarArr[length][0].b;
            int length2 = fArr.length;
            if (fI < f || fI > f2) {
                if (fI > f2) {
                    f = f2;
                } else {
                    length = 0;
                }
                float f3 = fI - f;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length2 - 1) {
                    gw gwVar = gwVarArr[length][i4];
                    boolean z = gwVar.p;
                    float f4 = gwVar.r;
                    float f5 = gwVar.q;
                    if (z) {
                        float f6 = gwVar.a;
                        float f7 = gwVar.k;
                        float f8 = gwVar.c;
                        fArr[i3] = (f5 * f3) + ((gwVar.e - f8) * (f - f6) * f7) + f8;
                        float f9 = (f - f6) * f7;
                        float f10 = gwVar.d;
                        fArr[i3 + 1] = (f4 * f3) + ((gwVar.f - f10) * f9) + f10;
                    } else {
                        gwVar.c(f);
                        fArr[i3] = (gwVar.a() * f3) + (gwVar.n * gwVar.h) + f5;
                        fArr[i3 + 1] = (gwVar.b() * f3) + (gwVar.o * gwVar.i) + f4;
                    }
                    i3 += 2;
                    i4++;
                    gwVarArr = gwVarArr;
                }
            } else {
                int length3 = gwVarArr.length;
                int i5 = 0;
                boolean z2 = false;
                while (i5 < length3) {
                    int i6 = i2;
                    int i7 = i6;
                    while (i6 < length2 - 1) {
                        gw gwVar2 = gwVarArr[i5][i7];
                        if (fI <= gwVar2.b) {
                            if (gwVar2.p) {
                                float f11 = gwVar2.a;
                                float f12 = gwVar2.k;
                                float f13 = gwVar2.c;
                                fArr[i6] = ((gwVar2.e - f13) * (fI - f11) * f12) + f13;
                                float f14 = gwVar2.d;
                                fArr[i6 + 1] = ((gwVar2.f - f14) * (fI - f11) * f12) + f14;
                            } else {
                                gwVar2.c(fI);
                                fArr[i6] = (gwVar2.n * gwVar2.h) + gwVar2.q;
                                fArr[i6 + 1] = (gwVar2.o * gwVar2.i) + gwVar2.r;
                            }
                            z2 = true;
                        }
                        i6 += 2;
                        i7++;
                    }
                    if (z2) {
                        break;
                    }
                    i5++;
                    i2 = 0;
                }
            }
            int length4 = fArr.length;
            for (int i8 = 0; i8 < length4; i8++) {
                tmVar7.e(i8, fArr[i8]);
            }
        } else {
            int iE = e(i);
            float fI2 = i(iE, i, true);
            dt3 dt3Var = this.k;
            mq6 mq6Var2 = (mq6) et3Var.b(dt3Var.c(iE));
            if (mq6Var2 != null && (tmVar5 = mq6Var2.a) != null) {
                tmVar6 = tmVar5;
            }
            mq6 mq6Var3 = (mq6) et3Var.b(dt3Var.c(iE + 1));
            if (mq6Var3 == null || (tmVar4 = mq6Var3.a) == null) {
                tmVar4 = tmVar2;
            }
            int iB = tmVar7.b();
            for (int i9 = 0; i9 < iB; i9++) {
                tmVar7.e(i9, (tmVar4.a(i9) * fI2) + ((1.0f - fI2) * tmVar6.a(i9)));
            }
        }
        return tmVar7;
    }

    public final int e(int i) {
        int i2;
        dt3 dt3Var = this.k;
        int i3 = dt3Var.b;
        if (i3 <= 0) {
            yn7.g("");
            throw null;
        }
        int i4 = i3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 <= i4) {
                i2 = (i5 + i4) >>> 1;
                int i6 = dt3Var.a[i2];
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i4 = i2 - 1;
                } else {
                    i5 = i2 + 1;
                }
            } else {
                i2 = -(i5 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    @Override // com.aibrowser.runtime.hq6
    public final tm f(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        long j2 = j / 1000000;
        int[] iArr = iq6.a;
        long j3 = this.m;
        if (j2 < 0) {
            j2 = 0;
        }
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 < 0) {
            return tmVar3;
        }
        j(tmVar, tmVar2, tmVar3);
        tm tmVar4 = this.r;
        tmVar4.getClass();
        int i = 0;
        if (this.w != iq6.c) {
            int i2 = (int) j4;
            float fI = i(e(i2), i2, false);
            float[] fArr = this.v;
            gw[][] gwVarArr = (gw[][]) this.w.l;
            float f = gwVarArr[0][0].a;
            float f2 = gwVarArr[gwVarArr.length - 1][0].b;
            if (fI < f) {
                fI = f;
            }
            if (fI <= f2) {
                f2 = fI;
            }
            int length = fArr.length;
            boolean z = false;
            for (gw[] gwVarArr2 : gwVarArr) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < length - 1) {
                    gw gwVar = gwVarArr2[i4];
                    if (f2 <= gwVar.b) {
                        if (gwVar.p) {
                            fArr[i3] = gwVar.q;
                            fArr[i3 + 1] = gwVar.r;
                        } else {
                            gwVar.c(f2);
                            fArr[i3] = gwVar.a();
                            fArr[i3 + 1] = gwVar.b();
                        }
                        z = true;
                    }
                    i3 += 2;
                    i4++;
                }
                if (z) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i < length2) {
                tmVar4.e(i, fArr[i]);
                i++;
            }
        } else {
            tm tmVarC = c((j4 - 1) * 1000000, tmVar, tmVar2, tmVar3);
            tm tmVarC2 = c(j4 * 1000000, tmVar, tmVar2, tmVar3);
            int iB = tmVarC.b();
            while (i < iB) {
                tmVar4.e(i, (tmVarC.a(i) - tmVarC2.a(i)) * 1000.0f);
                i++;
            }
        }
        return tmVar4;
    }

    @Override // com.aibrowser.runtime.jq6
    public final int g() {
        return 0;
    }

    @Override // com.aibrowser.runtime.jq6
    public final int h() {
        return this.m;
    }

    public final float i(int i, int i2, boolean z) {
        go1 go1Var;
        float f;
        dt3 dt3Var = this.k;
        if (i >= dt3Var.b - 1) {
            f = i2;
        } else {
            int iC = dt3Var.c(i);
            int iC2 = dt3Var.c(i + 1);
            if (i2 != iC) {
                int i3 = iC2 - iC;
                mq6 mq6Var = (mq6) this.l.b(iC);
                if (mq6Var == null || (go1Var = mq6Var.b) == null) {
                    go1Var = this.n;
                }
                float f2 = i3;
                float fA = go1Var.a((i2 - iC) / f2);
                return z ? fA : ((f2 * fA) + iC) / 1000.0f;
            }
            f = iC;
        }
        return f / 1000.0f;
    }

    public final void j(tm tmVar, tm tmVar2, tm tmVar3) {
        float[] fArr;
        boolean z = this.w != iq6.c;
        tm tmVar4 = this.q;
        et3 et3Var = this.l;
        dt3 dt3Var = this.k;
        if (tmVar4 == null) {
            this.q = tmVar.c();
            this.r = tmVar3.c();
            int i = dt3Var.b;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = dt3Var.c(i2) / 1000.0f;
            }
            this.p = fArr2;
            int i3 = dt3Var.b;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = 0;
            }
            this.o = iArr;
        }
        if (z) {
            if (this.w != iq6.c && qp2.o(this.s, tmVar) && qp2.o(this.t, tmVar2)) {
                return;
            }
            this.s = tmVar;
            this.t = tmVar2;
            int iB = tmVar.b() + (tmVar.b() % 2);
            this.u = new float[iB];
            this.v = new float[iB];
            int i5 = dt3Var.b;
            float[][] fArr3 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int iC = dt3Var.c(i6);
                mq6 mq6Var = (mq6) et3Var.b(iC);
                if (iC == 0 && mq6Var == null) {
                    fArr = new float[iB];
                    for (int i7 = 0; i7 < iB; i7++) {
                        fArr[i7] = tmVar.a(i7);
                    }
                } else if (iC == this.m && mq6Var == null) {
                    fArr = new float[iB];
                    for (int i8 = 0; i8 < iB; i8++) {
                        fArr[i8] = tmVar2.a(i8);
                    }
                } else {
                    mq6Var.getClass();
                    tm tmVar5 = mq6Var.a;
                    float[] fArr4 = new float[iB];
                    for (int i9 = 0; i9 < iB; i9++) {
                        fArr4[i9] = tmVar5.a(i9);
                    }
                    fArr = fArr4;
                }
                fArr3[i6] = fArr;
            }
            this.w = new d45(this.o, this.p, fArr3);
        }
    }
}
