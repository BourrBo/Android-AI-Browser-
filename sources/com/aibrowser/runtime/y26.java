package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/y26;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/f36;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y26 extends sq3 {
    public final Object k;
    public final Object l;
    public final PointerInputEventHandler m;

    public y26(Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler, int i) {
        obj2 = (i & 2) != 0 ? null : obj2;
        this.k = obj;
        this.l = obj2;
        this.m = pointerInputEventHandler;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new f36(this.k, this.l, this.m);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        f36 f36Var = (f36) kq3Var;
        Object obj = f36Var.y;
        Object obj2 = this.k;
        boolean z = !qp2.o(obj, obj2);
        f36Var.y = obj2;
        Object obj3 = f36Var.z;
        Object obj4 = this.l;
        if (!qp2.o(obj3, obj4)) {
            z = true;
        }
        f36Var.z = obj4;
        Class<?> cls = f36Var.A.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.m;
        if (cls == pointerInputEventHandler.getClass() ? z : true) {
            f36Var.g1();
        }
        f36Var.A = pointerInputEventHandler;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y26)) {
            return false;
        }
        y26 y26Var = (y26) obj;
        return qp2.o(this.k, y26Var.k) && qp2.o(this.l, y26Var.l) && this.m == y26Var.m;
    }

    public final int hashCode() {
        Object obj = this.k;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.l;
        return this.m.hashCode() + ((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 961);
    }
}
