package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hb5 extends ib5 implements Iterator {
    public gb5 k;
    public boolean l = true;
    public final /* synthetic */ jb5 m;

    public hb5(jb5 jb5Var) {
        this.m = jb5Var;
    }

    @Override // com.aibrowser.runtime.ib5
    public final void a(gb5 gb5Var) {
        gb5 gb5Var2 = this.k;
        if (gb5Var == gb5Var2) {
            gb5 gb5Var3 = gb5Var2.n;
            this.k = gb5Var3;
            this.l = gb5Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.l) {
            return this.m.k != null;
        }
        gb5 gb5Var = this.k;
        return (gb5Var == null || gb5Var.m == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.l) {
            this.l = false;
            gb5 gb5Var = this.m.k;
            this.k = gb5Var;
            return gb5Var;
        }
        gb5 gb5Var2 = this.k;
        gb5 gb5Var3 = gb5Var2 != null ? gb5Var2.m : null;
        this.k = gb5Var3;
        return gb5Var3;
    }
}
