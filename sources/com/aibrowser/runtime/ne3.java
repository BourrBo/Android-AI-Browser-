package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ne3 implements f52 {
    public final float a;

    public ne3(float f) {
        this.a = f;
    }

    @Override // com.aibrowser.runtime.f52
    public final float a(float f) {
        return f / this.a;
    }

    @Override // com.aibrowser.runtime.f52
    public final float b(float f) {
        return f * this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ne3) && Float.compare(this.a, ((ne3) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.a + ")";
    }
}
