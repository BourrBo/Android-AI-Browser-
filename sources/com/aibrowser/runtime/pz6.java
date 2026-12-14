package com.aibrowser.runtime;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pz6 extends t1 {
    public static final Parcelable.Creator<pz6> CREATOR = new w4((byte) 13);
    public final int k;
    public final int l;
    public final Intent m;

    public pz6(int i, int i2, Intent intent) {
        this.k = i;
        this.l = i2;
        this.m = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.g(parcel, 2, 4);
        parcel.writeInt(this.l);
        xr7.a(parcel, 3, this.m, i);
        xr7.f(parcel, iE);
    }
}
