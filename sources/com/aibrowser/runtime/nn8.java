package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nn8 extends t1 {
    public static final Parcelable.Creator<nn8> CREATOR = new gj7((byte) 23);
    public final String k;
    public final String l;
    public final int m;

    public nn8(String str, int i, String str2) {
        this.k = str;
        this.l = str2;
        this.m = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.b(parcel, 1, this.k);
        xr7.b(parcel, 2, this.l);
        xr7.g(parcel, 3, 4);
        parcel.writeInt(this.m);
        xr7.f(parcel, iE);
    }
}
