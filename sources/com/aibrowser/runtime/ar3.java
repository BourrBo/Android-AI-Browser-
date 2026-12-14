package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ar3 extends t1 {
    public static final Parcelable.Creator<ar3> CREATOR = new w4((byte) 16);
    public final int k;
    public final boolean l;

    public ar3(int i, boolean z) {
        this.k = i;
        this.l = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.g(parcel, 2, 4);
        parcel.writeInt(this.l ? 1 : 0);
        xr7.f(parcel, iE);
    }
}
