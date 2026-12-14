package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zj4 extends lk4 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public zj4(float f, float f2, float f3, float f4) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj4)) {
            return false;
        }
        zj4 zj4Var = (zj4) obj;
        return Float.compare(this.c, zj4Var.c) == 0 && Float.compare(this.d, zj4Var.d) == 0 && Float.compare(this.e, zj4Var.e) == 0 && Float.compare(this.f, zj4Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + l8.b(this.e, l8.b(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = ps4.o("ReflectiveCurveTo(x1=", this.c, ", y1=", this.d, ", x2=");
        sbO.append(this.e);
        sbO.append(", y2=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }
}
