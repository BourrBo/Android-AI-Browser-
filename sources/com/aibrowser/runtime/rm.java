package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rm extends tm {
    public float a;
    public float b;
    public float c;

    public rm(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    @Override // com.aibrowser.runtime.tm
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i != 2) {
            return 0.0f;
        }
        return this.c;
    }

    @Override // com.aibrowser.runtime.tm
    public final int b() {
        return 3;
    }

    @Override // com.aibrowser.runtime.tm
    public final tm c() {
        return new rm(0.0f, 0.0f, 0.0f);
    }

    @Override // com.aibrowser.runtime.tm
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
    }

    @Override // com.aibrowser.runtime.tm
    public final void e(int i, float f) {
        if (i == 0) {
            this.a = f;
        } else if (i == 1) {
            this.b = f;
        } else {
            if (i != 2) {
                return;
            }
            this.c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rm)) {
            return false;
        }
        rm rmVar = (rm) obj;
        return rmVar.a == this.a && rmVar.b == this.b && rmVar.c == this.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + l8.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        StringBuilder sbO = ps4.o("AnimationVector3D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        sbO.append(f3);
        return sbO.toString();
    }
}
