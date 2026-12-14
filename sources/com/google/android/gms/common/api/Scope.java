package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.aibrowser.runtime.gj7;
import com.aibrowser.runtime.ip2;
import com.aibrowser.runtime.t1;
import com.aibrowser.runtime.xr7;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class Scope extends t1 implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new gj7(0);
    public final int k;
    public final String l;

    public Scope(int i, String str) {
        ip2.h(str, "scopeUri must not be null or empty");
        this.k = i;
        this.l = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.l.equals(((Scope) obj).l);
    }

    public final int hashCode() {
        return this.l.hashCode();
    }

    public final String toString() {
        return this.l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.b(parcel, 2, this.l);
        xr7.f(parcel, iE);
    }
}
