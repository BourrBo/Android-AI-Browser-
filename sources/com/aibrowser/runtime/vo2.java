package com.aibrowser.runtime;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vo2 extends hs0 {
    public final ax3 q;

    public vo2(Class cls) {
        super(true);
        this.q = new ax3(cls);
    }

    @Override // com.aibrowser.runtime.dx3
    public final String b() {
        return ps4.l("List<", this.q.r.getName(), "}>");
    }

    @Override // com.aibrowser.runtime.dx3
    public final Object c(String str) {
        return qp2.V(this.q.c(str));
    }

    @Override // com.aibrowser.runtime.dx3
    public final Object d(String str, Object obj) {
        List list = (List) obj;
        ax3 ax3Var = this.q;
        return list != null ? is0.T0(list, qp2.V(ax3Var.c(str))) : qp2.V(ax3Var.c(str));
    }

    @Override // com.aibrowser.runtime.dx3
    public final void e(Bundle bundle, String str, Object obj) {
        List list = (List) obj;
        str.getClass();
        bundle.putSerializable(str, list != null ? new ArrayList(list) : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vo2)) {
            return false;
        }
        return this.q.equals(((vo2) obj).q);
    }

    public final int hashCode() {
        return this.q.q.hashCode();
    }
}
