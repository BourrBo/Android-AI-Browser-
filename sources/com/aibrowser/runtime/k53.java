package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k53 {
    public static final k53 a;

    static {
        k53 k53Var = new k53();
        if (vk1.a(0.0f, 0.0f) < 0 || vk1.a(0.0f, 0.0f) < 0 || vk1.a(0.0f, 0.0f) < 0 || vk1.a(0.0f, 0.0f) < 0) {
            ql2.a("Layer outsets must be non-negative");
        }
        a = k53Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k53) && vk1.b(0.0f, 0.0f) && vk1.b(0.0f, 0.0f) && vk1.b(0.0f, 0.0f) && vk1.b(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + l8.b(0.0f, l8.b(0.0f, Float.hashCode(0.0f) * 31, 31), 31);
    }

    public final String toString() {
        String strC = vk1.c(0.0f);
        String strC2 = vk1.c(0.0f);
        String strC3 = vk1.c(0.0f);
        String strC4 = vk1.c(0.0f);
        StringBuilder sbR = ps4.r("LayerOutsets(left=", strC, ", top=", strC2, ", right=");
        sbR.append(strC3);
        sbR.append(", bottom=");
        sbR.append(strC4);
        sbR.append(")");
        return sbR.toString();
    }
}
