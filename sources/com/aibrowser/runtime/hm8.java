package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hm8 {
    public final gm8 a;
    public final Integer b;

    public /* synthetic */ hm8(wx6 wx6Var) {
        this.a = (gm8) wx6Var.k;
        this.b = (Integer) wx6Var.l;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hm8)) {
            return false;
        }
        hm8 hm8Var = (hm8) obj;
        return es8.a(this.a, hm8Var.a) && es8.a(this.b, hm8Var.b) && es8.a(null, null) && es8.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
