package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hk5 {
    public final float a;
    public final float b;

    public hk5(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof hk5)) {
            return false;
        }
        return vk1.b(0.0f, 0.0f) && vk1.b(0.0f, 0.0f) && vk1.b(0.0f, 0.0f) && vk1.b(this.a, ((hk5) obj).a) && vk1.b(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + l8.b(this.a, l8.b(0.0f, l8.b(0.0f, Float.hashCode(0.0f) * 31, 31), 31), 31);
    }
}
