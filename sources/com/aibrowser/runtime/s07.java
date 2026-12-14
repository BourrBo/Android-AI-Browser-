package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s07 extends t1 {
    public static final Parcelable.Creator<s07> CREATOR = new w4((byte) 18);
    public final int k;
    public final y07 l;

    public s07(int i, y07 y07Var) {
        this.k = i;
        this.l = y07Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.a(parcel, 2, this.l, i);
        xr7.f(parcel, iE);
    }
}
