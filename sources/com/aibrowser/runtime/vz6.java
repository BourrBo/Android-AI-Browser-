package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vz6 {
    public final to a;
    public final tx1 b;

    public /* synthetic */ vz6(to toVar, tx1 tx1Var) {
        this.a = toVar;
        this.b = tx1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof vz6)) {
            return false;
        }
        vz6 vz6Var = (vz6) obj;
        return es8.a(this.a, vz6Var.a) && es8.a(this.b, vz6Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        d14 d14Var = new d14(this, (byte) 1);
        d14Var.b0("key", this.a);
        d14Var.b0("feature", this.b);
        return d14Var.toString();
    }
}
