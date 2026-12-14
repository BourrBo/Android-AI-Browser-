package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t07 extends t1 {
    public static final Parcelable.Creator<t07> CREATOR = new w4((byte) 19);
    public final int k;
    public final uy0 l;
    public final a17 m;

    public t07(int i, uy0 uy0Var, a17 a17Var) {
        this.k = i;
        this.l = uy0Var;
        this.m = a17Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.a(parcel, 2, this.l, i);
        xr7.a(parcel, 3, this.m, i);
        xr7.f(parcel, iE);
    }
}
