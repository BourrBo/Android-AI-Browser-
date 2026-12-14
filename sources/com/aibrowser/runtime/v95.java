package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v95 extends t1 {
    public static final Parcelable.Creator<v95> CREATOR = new gj7((byte) 1);
    public final int k;
    public final boolean l;
    public final boolean m;
    public final int n;
    public final int o;

    public v95(int i, boolean z, boolean z2, int i2, int i3) {
        this.k = i;
        this.l = z;
        this.m = z2;
        this.n = i2;
        this.o = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.g(parcel, 2, 4);
        parcel.writeInt(this.l ? 1 : 0);
        xr7.g(parcel, 3, 4);
        parcel.writeInt(this.m ? 1 : 0);
        xr7.g(parcel, 4, 4);
        parcel.writeInt(this.n);
        xr7.g(parcel, 5, 4);
        parcel.writeInt(this.o);
        xr7.f(parcel, iE);
    }
}
