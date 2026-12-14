package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sm extends tm {
    public float a;
    public float b;
    public float c;
    public float d;

    public sm(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // com.aibrowser.runtime.tm
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.d;
    }

    @Override // com.aibrowser.runtime.tm
    public final int b() {
        return 4;
    }

    @Override // com.aibrowser.runtime.tm
    public final tm c() {
        return new sm(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.aibrowser.runtime.tm
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    @Override // com.aibrowser.runtime.tm
    public final void e(int i, float f) {
        if (i == 0) {
            this.a = f;
            return;
        }
        if (i == 1) {
            this.b = f;
        } else if (i == 2) {
            this.c = f;
        } else {
            if (i != 3) {
                return;
            }
            this.d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sm)) {
            return false;
        }
        sm smVar = (sm) obj;
        return smVar.a == this.a && smVar.b == this.b && smVar.c == this.c && smVar.d == this.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + l8.b(this.c, l8.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        float f4 = this.d;
        StringBuilder sbO = ps4.o("AnimationVector4D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        sbO.append(f3);
        sbO.append(", v4 = ");
        sbO.append(f4);
        return sbO.toString();
    }
}
