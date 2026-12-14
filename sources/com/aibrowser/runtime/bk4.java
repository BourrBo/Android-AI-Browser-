package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bk4 extends lk4 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public bk4(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z;
        this.g = z2;
        this.h = f4;
        this.i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk4)) {
            return false;
        }
        bk4 bk4Var = (bk4) obj;
        return Float.compare(this.c, bk4Var.c) == 0 && Float.compare(this.d, bk4Var.d) == 0 && Float.compare(this.e, bk4Var.e) == 0 && this.f == bk4Var.f && this.g == bk4Var.g && Float.compare(this.h, bk4Var.h) == 0 && Float.compare(this.i, bk4Var.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + l8.b(this.h, gt2.f(gt2.f(l8.b(this.e, l8.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbO = ps4.o("RelativeArcTo(horizontalEllipseRadius=", this.c, ", verticalEllipseRadius=", this.d, ", theta=");
        sbO.append(this.e);
        sbO.append(", isMoreThanHalf=");
        sbO.append(this.f);
        sbO.append(", isPositiveArc=");
        sbO.append(this.g);
        sbO.append(", arcStartDx=");
        sbO.append(this.h);
        sbO.append(", arcStartDy=");
        sbO.append(this.i);
        sbO.append(")");
        return sbO.toString();
    }
}
