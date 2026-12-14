package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ga0 {
    public final hi4 a = ip2.A(Boolean.FALSE);
    public final ei4 b = new ei4(0);
    public final LinkedHashSet c = new LinkedHashSet();
    public final LinkedHashSet d = new LinkedHashSet();

    public final boolean a() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    public final iv b(z72 z72Var) {
        this.c.add(z72Var);
        if (!a()) {
            z72Var.a();
        }
        return new iv(this, z72Var, (byte) 1);
    }

    public final void c(boolean z) {
        if (a() == z) {
            return;
        }
        this.a.setValue(Boolean.valueOf(z));
        Iterator it = is0.j1(this.d).iterator();
        while (it.hasNext()) {
            ((k82) it.next()).A(Boolean.valueOf(z));
        }
        if (z) {
            return;
        }
        ei4 ei4Var = this.b;
        ei4Var.h(ei4Var.g() + 1);
        Iterator it2 = is0.j1(this.c).iterator();
        while (it2.hasNext()) {
            ((z72) it2.next()).a();
        }
    }
}
