package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zk1 {
    public final long a(wc1 wc1Var) {
        int i = jf6.b;
        return n88.b(wc1Var.B0(10.0f), wc1Var.B0(40.0f), wc1Var.B0(10.0f), wc1Var.B0(40.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zk1) && vk1.b(10.0f, 10.0f) && vk1.b(40.0f, 40.0f) && vk1.b(10.0f, 10.0f) && vk1.b(40.0f, 40.0f);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + l8.b(40.0f, l8.b(10.0f, l8.b(40.0f, Float.hashCode(10.0f) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strC = vk1.c(10.0f);
        String strC2 = vk1.c(40.0f);
        String strC3 = vk1.c(10.0f);
        String strC4 = vk1.c(40.0f);
        StringBuilder sbR = ps4.r("DpTouchBoundsExpansion(start=", strC, ", top=", strC2, ", end=");
        sbR.append(strC3);
        sbR.append(", bottom=");
        sbR.append(strC4);
        sbR.append(", isLayoutDirectionAware=true)");
        return sbR.toString();
    }
}
