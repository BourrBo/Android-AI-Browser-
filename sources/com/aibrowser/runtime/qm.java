package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qm extends tm {
    public float a;
    public float b;

    public qm(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // com.aibrowser.runtime.tm
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i != 1) {
            return 0.0f;
        }
        return this.b;
    }

    @Override // com.aibrowser.runtime.tm
    public final int b() {
        return 2;
    }

    @Override // com.aibrowser.runtime.tm
    public final tm c() {
        return new qm(0.0f, 0.0f);
    }

    @Override // com.aibrowser.runtime.tm
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
    }

    @Override // com.aibrowser.runtime.tm
    public final void e(int i, float f) {
        if (i == 0) {
            this.a = f;
        } else {
            if (i != 1) {
                return;
            }
            this.b = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qm)) {
            return false;
        }
        qm qmVar = (qm) obj;
        return qmVar.a == this.a && qmVar.b == this.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.a + ", v2 = " + this.b;
    }
}
