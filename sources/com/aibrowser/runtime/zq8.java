package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zq8 {
    public final yq8 a;

    public /* synthetic */ zq8(ln3 ln3Var) {
        this.a = (yq8) ln3Var.l;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof zq8) && es8.a(this.a, ((zq8) obj).a) && es8.a(null, null) && es8.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, null, null});
    }
}
