package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ck4 extends lk4 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public ck4(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ck4)) {
            return false;
        }
        ck4 ck4Var = (ck4) obj;
        return Float.compare(this.c, ck4Var.c) == 0 && Float.compare(this.d, ck4Var.d) == 0 && Float.compare(this.e, ck4Var.e) == 0 && Float.compare(this.f, ck4Var.f) == 0 && Float.compare(this.g, ck4Var.g) == 0 && Float.compare(this.h, ck4Var.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + l8.b(this.g, l8.b(this.f, l8.b(this.e, l8.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = ps4.o("RelativeCurveTo(dx1=", this.c, ", dy1=", this.d, ", dx2=");
        sbO.append(this.e);
        sbO.append(", dy2=");
        sbO.append(this.f);
        sbO.append(", dx3=");
        sbO.append(this.g);
        sbO.append(", dy3=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }
}
