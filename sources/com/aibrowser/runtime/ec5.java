package com.aibrowser.runtime;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ec5 implements hc5 {
    public final gm2 a;
    public boolean b;
    public Bundle c;
    public final o36 d;

    public ec5(gm2 gm2Var, ns6 ns6Var) {
        gm2Var.getClass();
        this.a = gm2Var;
        this.d = new o36(new ai(ns6Var, (byte) 28));
    }

    @Override // com.aibrowser.runtime.hc5
    public final Bundle a() {
        Bundle bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleB.putAll(bundle);
        }
        for (Map.Entry entry : ((fc5) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((su0) ((ac5) entry.getValue()).b.e).a();
            if (!bundleA.isEmpty()) {
                str.getClass();
                bundleB.putBundle(str, bundleA);
            }
        }
        this.b = false;
        return bundleB;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        Bundle bundleJ = this.a.j("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleB.putAll(bundle);
        }
        if (bundleJ != null) {
            bundleB.putAll(bundleJ);
        }
        this.c = bundleB;
        this.b = true;
    }
}
