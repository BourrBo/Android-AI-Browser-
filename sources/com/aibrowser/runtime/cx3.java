package com.aibrowser.runtime;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class cx3 extends dx3 {
    public final Class q;

    public cx3(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            bv1.q(cls, " does not implement Serializable.");
            throw null;
        }
        if (cls.isEnum()) {
            bv1.q(cls, " is an Enum. You should use EnumType instead.");
            throw null;
        }
        this.q = cls;
    }

    @Override // com.aibrowser.runtime.dx3
    public final Object a(String str, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        return (Serializable) bundle.get(str);
    }

    @Override // com.aibrowser.runtime.dx3
    public String b() {
        return this.q.getName();
    }

    @Override // com.aibrowser.runtime.dx3
    public final void e(Bundle bundle, String str, Object obj) {
        Serializable serializable = (Serializable) obj;
        str.getClass();
        serializable.getClass();
        this.q.cast(serializable);
        bundle.putSerializable(str, serializable);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cx3)) {
            return false;
        }
        return this.q.equals(((cx3) obj).q);
    }

    @Override // com.aibrowser.runtime.dx3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Serializable c(String str) {
        throw new UnsupportedOperationException("Serializables don't support default values.");
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public cx3(Class cls, int i) {
        super(false);
        if (Serializable.class.isAssignableFrom(cls)) {
            this.q = cls;
        } else {
            bv1.q(cls, " does not implement Serializable.");
            throw null;
        }
    }
}
