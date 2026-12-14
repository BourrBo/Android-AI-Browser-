package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ay2 implements g23 {
    public static final h23 c = new h23(f35.a.b(ay2.class));
    public boolean a;
    public final ArrayList b = new ArrayList();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ay2.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        ay2 ay2Var = (ay2) obj;
        return this.a == ay2Var.a && this.b.equals(ay2Var.b);
    }

    @Override // com.aibrowser.runtime.g23
    public final h23 getType() {
        return c;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }
}
