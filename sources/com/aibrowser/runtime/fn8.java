package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fn8 extends t1 {
    public static final Parcelable.Creator<fn8> CREATOR = new gj7((byte) 18);
    public final double k;
    public final double l;

    public fn8(double d, double d2) {
        this.k = d;
        this.l = d2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 8);
        parcel.writeDouble(this.k);
        xr7.g(parcel, 2, 8);
        parcel.writeDouble(this.l);
        xr7.f(parcel, iE);
    }
}
