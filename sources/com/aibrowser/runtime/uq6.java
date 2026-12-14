package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uq6 {
    public final boolean a;
    public final tq6 b;
    public final int c;
    public final i51[] d;
    public int e;
    public final float[] f;
    public final float[] g;
    public final float[] h;

    public uq6(boolean z, tq6 tq6Var) {
        int i;
        this.a = z;
        this.b = tq6Var;
        if (z && tq6Var.equals(tq6.k)) {
            lw.r("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int iOrdinal = tq6Var.ordinal();
        if (iOrdinal == 0) {
            i = 3;
        } else {
            if (iOrdinal != 1) {
                bv1.p();
                throw null;
            }
            i = 2;
        }
        this.c = i;
        this.d = new i51[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    public final void a(float f, long j) {
        int i = (this.e + 1) % 20;
        this.e = i;
        i51[] i51VarArr = this.d;
        i51 i51Var = i51VarArr[i];
        if (i51Var != null) {
            i51Var.a = j;
            i51Var.b = f;
        } else {
            i51 i51Var2 = new i51();
            i51Var2.a = j;
            i51Var2.b = f;
            i51VarArr[i] = i51Var2;
        }
    }

    public final float b() {
        boolean z;
        tq6 tq6Var;
        float[] fArr;
        int i;
        float[] fArr2;
        int i2;
        float f;
        float f2;
        float fSignum;
        int i3 = this.e;
        i51[] i51VarArr = this.d;
        i51 i51Var = i51VarArr[i3];
        if (i51Var == null) {
            return 0.0f;
        }
        int i4 = 0;
        i51 i51Var2 = i51Var;
        do {
            i51 i51Var3 = i51VarArr[i3];
            z = this.a;
            tq6Var = this.b;
            float[] fArr3 = this.f;
            fArr = this.g;
            if (i51Var3 == null) {
                i = i4;
                fArr2 = fArr3;
                i2 = 1;
                f = 0.0f;
            } else {
                long j = i51Var.a;
                i = i4;
                f = 0.0f;
                long j2 = i51Var3.a;
                float f3 = j - j2;
                fArr2 = fArr3;
                i2 = 1;
                float fAbs = Math.abs(j2 - i51Var2.a);
                i51Var2 = (tq6Var == tq6.k || z) ? i51Var3 : i51Var;
                if (f3 <= 100.0f && fAbs <= 40.0f) {
                    fArr2[i] = i51Var3.b;
                    fArr[i] = -f3;
                    if (i3 == 0) {
                        i3 = 20;
                    }
                    i3--;
                    i4 = i + 1;
                }
            }
            i4 = i;
            break;
        } while (i4 < 20);
        if (i4 < this.c) {
            return f;
        }
        int iOrdinal = tq6Var.ordinal();
        if (iOrdinal == 0) {
            try {
                float[] fArr4 = this.h;
                bb8.d(fArr, fArr2, i4, fArr4);
                f2 = fArr4[1];
            } catch (IllegalArgumentException unused) {
                f2 = f;
            }
            fSignum = f2;
        } else {
            if (iOrdinal != i2) {
                bv1.p();
                return f;
            }
            int i5 = i4 - i2;
            float f4 = fArr[i5];
            int i6 = i5;
            float f5 = f;
            while (i6 > 0) {
                int i7 = i6 - 1;
                float f6 = fArr[i7];
                if (f4 != f6) {
                    float f7 = (z ? -fArr2[i7] : fArr2[i6] - fArr2[i7]) / (f4 - f6);
                    float fAbs2 = (Math.abs(f7) * (f7 - (Math.signum(f5) * ((float) Math.sqrt(Math.abs(f5) * 2.0f))))) + f5;
                    if (i6 == i5) {
                        fAbs2 *= 0.5f;
                    }
                    f5 = fAbs2;
                }
                i6--;
                f4 = f6;
            }
            fSignum = Math.signum(f5) * ((float) Math.sqrt(Math.abs(f5) * 2.0f));
        }
        return fSignum * 1000.0f;
    }

    public final float c(float f) {
        if (f <= 0.0f) {
            rl2.b("maximumVelocity should be a positive value. You specified=" + f);
        }
        float fB = b();
        if (fB == 0.0f || Float.isNaN(fB)) {
            return 0.0f;
        }
        if (fB <= 0.0f) {
            float f2 = -f;
            if (fB < f2) {
                return f2;
            }
        } else if (fB > f) {
            return f;
        }
        return fB;
    }

    public /* synthetic */ uq6() {
        this(false, tq6.k);
    }

    public uq6(boolean z) {
        this(z, tq6.l);
    }
}
