package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fb5 extends ib5 implements Iterator {
    public gb5 k;
    public gb5 l;

    @Override // com.aibrowser.runtime.ib5
    public final void a(gb5 gb5Var) {
        gb5 gb5Var2 = this.k;
        gb5 gb5Var3 = null;
        if (gb5Var2 == gb5Var && gb5Var == this.l) {
            this.l = null;
            this.k = null;
            gb5Var2 = null;
        }
        gb5 gb5Var4 = gb5Var2;
        if (gb5Var2 == gb5Var) {
            gb5Var4 = gb5Var2.n;
            this.k = gb5Var4;
        }
        gb5 gb5Var5 = this.l;
        if (gb5Var5 == gb5Var) {
            if (gb5Var5 != gb5Var4 && gb5Var4 != null) {
                gb5Var3 = gb5Var5.m;
            }
            this.l = gb5Var3;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.l != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        gb5 gb5Var = this.l;
        gb5 gb5Var2 = this.k;
        this.l = (gb5Var == gb5Var2 || gb5Var2 == null) ? null : gb5Var.m;
        return gb5Var;
    }
}
