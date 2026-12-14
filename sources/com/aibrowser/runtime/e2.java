package com.aibrowser.runtime;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e2 implements zi6 {
    public final /* synthetic */ vg1 k;

    public e2(vg1 vg1Var) {
        this.k = vg1Var;
    }

    @Override // com.aibrowser.runtime.zi6
    public final pq0 A() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.zi6
    public final boolean F() {
        return true;
    }

    @Override // com.aibrowser.runtime.zi6
    public final Collection d() {
        Collection collectionD = this.k.v0().o0().d();
        collectionD.getClass();
        return collectionD;
    }

    @Override // com.aibrowser.runtime.zi6
    public final y23 f() {
        return tf1.e(this.k);
    }

    @Override // com.aibrowser.runtime.zi6
    public final List g() {
        List list = this.k.z;
        if (list != null) {
            return list;
        }
        qp2.m0("typeConstructorParameters");
        throw null;
    }

    public final String toString() {
        return "[typealias " + this.k.getName().b() + ']';
    }
}
