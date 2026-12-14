package com.aibrowser.runtime;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ub8 extends t1 {
    public static final Parcelable.Creator<ub8> CREATOR = new gj7((byte) 6);
    public Bundle k;
    public tx1[] l;
    public int m;
    public yy0 n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        Bundle bundle = this.k;
        if (bundle != null) {
            int iE2 = xr7.e(parcel, 1);
            parcel.writeBundle(bundle);
            xr7.f(parcel, iE2);
        }
        xr7.c(parcel, 2, this.l, i);
        int i2 = this.m;
        xr7.g(parcel, 3, 4);
        parcel.writeInt(i2);
        xr7.a(parcel, 4, this.n, i);
        xr7.f(parcel, iE);
    }
}
