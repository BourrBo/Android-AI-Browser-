package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pw implements ow, qw {
    public final float k;
    public final lw l;
    public final float m;

    public pw(float f, lw lwVar) {
        this.k = f;
        this.l = lwVar;
        this.m = f;
    }

    @Override // com.aibrowser.runtime.ow, com.aibrowser.runtime.qw
    public final float b() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.ow
    public final void c0(wc1 wc1Var, int i, int[] iArr, p53 p53Var, int[] iArr2) {
        int i2;
        if (iArr.length == 0) {
            return;
        }
        int iB0 = wc1Var.B0(this.k);
        boolean z = p53Var == p53.l;
        if (z) {
            int length = iArr.length;
            int i3 = 0;
            int iMin = 0;
            int i4 = 0;
            while (i3 < length) {
                int iMax = Math.max(0, i - iArr[i3]);
                iArr2[i4] = iMax;
                iMin = Math.min(iB0, iMax);
                i = iArr2[i4] - iMin;
                i3++;
                i4++;
            }
            i2 = i + iMin;
        } else {
            int length2 = iArr.length;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (i5 < length2) {
                int i9 = iArr[i5];
                int iMin2 = Math.min(i6, i - i9);
                iArr2[i8] = iMin2;
                int iMin3 = Math.min(iB0, (i - iMin2) - i9);
                int i10 = iArr2[i8] + i9 + iMin3;
                i5++;
                i7 = iMin3;
                i6 = i10;
                i8++;
            }
            i2 = i - (i6 - i7);
        }
        if (i2 > 0) {
            int iRound = Math.round((1.0f + (p53Var == p53.k ? -1.0f : 1.0f)) * (i2 / 2.0f));
            if (z) {
                iRound -= i2;
            }
            if (iRound != 0) {
                int length3 = iArr2.length;
                for (int i11 = 0; i11 < length3; i11++) {
                    iArr2[i11] = iArr2[i11] + iRound;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pw) {
            pw pwVar = (pw) obj;
            return vk1.b(this.k, pwVar.k) && this.l == pwVar.l;
        }
        return false;
    }

    @Override // com.aibrowser.runtime.qw
    public final void g(int i, cm3 cm3Var, int[] iArr, int[] iArr2) {
        c0(cm3Var, i, iArr, p53.k, iArr2);
    }

    public final int hashCode() {
        return this.l.hashCode() + gt2.f(Float.hashCode(this.k) * 31, 31, true);
    }

    public final String toString() {
        return "Arrangement#spacedAligned(" + vk1.c(this.k) + ", " + this.l + ")";
    }
}
