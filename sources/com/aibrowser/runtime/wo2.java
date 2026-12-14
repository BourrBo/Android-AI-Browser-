package com.aibrowser.runtime;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wo2 extends dx3 {
    public final Class q;
    public final Class r;

    public wo2(Class cls) {
        super(true);
        this.q = cls;
        if (!Serializable.class.isAssignableFrom(cls)) {
            bv1.q(cls, " does not implement Serializable.");
            throw null;
        }
        if (cls.isEnum()) {
            this.r = cls;
        } else {
            bv1.q(cls, " is not an Enum type.");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.dx3
    public final Object a(String str, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        Object obj = bundle.get(str);
        if (obj instanceof Serializable) {
            return (Serializable) obj;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.dx3
    public final String b() {
        return this.r.getName();
    }

    @Override // com.aibrowser.runtime.dx3
    public final Object c(String str) {
        Object obj;
        if (str.equals("null")) {
            return null;
        }
        Class cls = this.r;
        Object[] enumConstants = cls.getEnumConstants();
        enumConstants.getClass();
        int length = enumConstants.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i];
            Enum r5 = (Enum) obj;
            r5.getClass();
            if (q06.V(r5.name(), str, true)) {
                break;
            }
            i++;
        }
        Enum r4 = (Enum) obj;
        if (r4 != null) {
            return r4;
        }
        lw.n(ps4.m("Enum value ", str, " not found for type ", cls.getName(), "."));
        return null;
    }

    @Override // com.aibrowser.runtime.dx3
    public final void e(Bundle bundle, String str, Object obj) {
        str.getClass();
        bundle.putSerializable(str, (Serializable) this.q.cast((Serializable) obj));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wo2)) {
            return false;
        }
        return this.q.equals(((wo2) obj).q);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
