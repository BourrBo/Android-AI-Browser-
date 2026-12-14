package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ue4 implements se4 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public ue4(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (!((f >= 0.0f) & (f2 >= 0.0f) & (f3 >= 0.0f)) || !(f4 >= 0.0f)) {
            pl2.a("Padding must be non-negative");
        }
    }

    @Override // com.aibrowser.runtime.se4
    public final float a() {
        return this.d;
    }

    @Override // com.aibrowser.runtime.se4
    public final float b(p53 p53Var) {
        return p53Var == p53.k ? this.c : this.a;
    }

    @Override // com.aibrowser.runtime.se4
    public final float c() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.se4
    public final float d(p53 p53Var) {
        return p53Var == p53.k ? this.a : this.c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ue4)) {
            return false;
        }
        ue4 ue4Var = (ue4) obj;
        return vk1.b(this.a, ue4Var.a) && vk1.b(this.b, ue4Var.b) && vk1.b(this.c, ue4Var.c) && vk1.b(this.d, ue4Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + l8.b(this.c, l8.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String strC = vk1.c(this.a);
        String strC2 = vk1.c(this.b);
        String strC3 = vk1.c(this.c);
        String strC4 = vk1.c(this.d);
        StringBuilder sbR = ps4.r("PaddingValues(start=", strC, ", top=", strC2, ", end=");
        sbR.append(strC3);
        sbR.append(", bottom=");
        sbR.append(strC4);
        sbR.append(")");
        return sbR.toString();
    }
}
