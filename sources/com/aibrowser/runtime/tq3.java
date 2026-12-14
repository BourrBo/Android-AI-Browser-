package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tq3 extends t1 {
    public static final Parcelable.Creator<tq3> CREATOR = new w4((byte) 10);
    public final boolean k;
    public final int l;

    public tq3(boolean z, int i) {
        this.k = z;
        this.l = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k ? 1 : 0);
        xr7.g(parcel, 2, 4);
        parcel.writeInt(this.l);
        xr7.f(parcel, iE);
    }
}
