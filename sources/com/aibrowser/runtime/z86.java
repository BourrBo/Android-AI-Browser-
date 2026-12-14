package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z86 {
    public static final nr5 g = new nr5();
    public final cm3 a;
    public final p53 b;
    public final g42 c;
    public final long d;
    public final float e;
    public final float f;

    public z86(cm3 cm3Var, p53 p53Var, g42 g42Var, long j) {
        this.a = cm3Var;
        this.b = p53Var;
        this.c = g42Var;
        this.d = j;
        this.e = cm3Var.a();
        this.f = cm3Var.e0();
    }

    public final String toString() {
        return "MeasureInputs(density=" + this.a + ", densityValue=" + this.e + ", fontScale=" + this.f + ", layoutDirection=" + this.b + ", fontFamilyResolver=" + this.c + ", constraints=" + tz0.l(this.d) + ")";
    }
}
