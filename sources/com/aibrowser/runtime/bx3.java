package com.aibrowser.runtime;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bx3 extends dx3 {
    public final Class q;

    public bx3(Class cls) {
        super(true);
        if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
            this.q = cls;
        } else {
            bv1.q(cls, " does not implement Parcelable or Serializable.");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.dx3
    public final Object a(String str, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        return bundle.get(str);
    }

    @Override // com.aibrowser.runtime.dx3
    public final String b() {
        return this.q.getName();
    }

    @Override // com.aibrowser.runtime.dx3
    public final void e(Bundle bundle, String str, Object obj) {
        str.getClass();
        this.q.cast(obj);
        if (obj == null || (obj instanceof Parcelable)) {
            bundle.putParcelable(str, (Parcelable) obj);
        } else if (obj instanceof Serializable) {
            bundle.putSerializable(str, (Serializable) obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !bx3.class.equals(obj.getClass())) {
            return false;
        }
        return this.q.equals(((bx3) obj).q);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
