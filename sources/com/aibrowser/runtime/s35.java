package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s35 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final float[] f;
    public final o00 g;

    public s35(long j, long j2, long j3, long j4, long j5, o00 o00Var, float[] fArr) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = fArr;
        this.g = o00Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj != null && s35.class == obj.getClass()) {
            s35 s35Var = (s35) obj;
            if (this.a == s35Var.a && this.b == s35Var.b && this.e == s35Var.e && vn2.a(this.c, s35Var.c) && vn2.a(this.d, s35Var.d)) {
                float[] fArr = s35Var.f;
                float[] fArr2 = this.f;
                if (fArr2 == null) {
                    if (fArr == null) {
                        zEquals = true;
                    } else {
                        zEquals = false;
                    }
                } else if (fArr == null) {
                    zEquals = false;
                } else {
                    zEquals = fArr2.equals(fArr);
                }
                return zEquals && this.g == s35Var.g;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iG = gt2.g(this.d, gt2.g(this.c, gt2.g(this.e, gt2.g(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31);
        float[] fArr = this.f;
        return this.g.hashCode() + ((iG + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }
}
