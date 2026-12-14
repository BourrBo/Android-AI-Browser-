package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class aj1 extends kq3 implements ym1 {
    public v93 y;

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        this.y.getClass();
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        v93 v93Var = this.y;
        v93Var.d();
        v93Var.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aj1) && qp2.o(this.y, ((aj1) obj).y);
    }

    public final int hashCode() {
        return this.y.hashCode();
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        ArrayList arrayList = this.y.h;
        if (arrayList.size() <= 0) {
            k63Var.b();
        } else {
            ps4.w(arrayList.get(0));
            throw null;
        }
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.y + ")";
    }
}
