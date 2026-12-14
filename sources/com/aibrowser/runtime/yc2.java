package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yc2 implements ad2 {
    @Override // com.aibrowser.runtime.ad2
    public final ArrayList a(wc1 wc1Var, int i, int i2) {
        return gp8.b(i, Math.max((i + i2) / (wc1Var.B0(240.0f) + i2), 1), i2);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof yc2) && vk1.b(240.0f, 240.0f);
    }

    public final int hashCode() {
        return Float.hashCode(240.0f);
    }
}
