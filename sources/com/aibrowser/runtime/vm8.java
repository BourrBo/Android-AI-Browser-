package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vm8 extends t1 {
    public static final Parcelable.Creator<vm8> CREATOR = new gj7((byte) 13);
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final boolean q;
    public final String r;

    public vm8(int i, int i2, int i3, int i4, int i5, int i6, boolean z, String str) {
        this.k = i;
        this.l = i2;
        this.m = i3;
        this.n = i4;
        this.o = i5;
        this.p = i6;
        this.q = z;
        this.r = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.g(parcel, 2, 4);
        parcel.writeInt(this.l);
        xr7.g(parcel, 3, 4);
        parcel.writeInt(this.m);
        xr7.g(parcel, 4, 4);
        parcel.writeInt(this.n);
        xr7.g(parcel, 5, 4);
        parcel.writeInt(this.o);
        xr7.g(parcel, 6, 4);
        parcel.writeInt(this.p);
        xr7.g(parcel, 7, 4);
        parcel.writeInt(this.q ? 1 : 0);
        xr7.b(parcel, 8, this.r);
        xr7.f(parcel, iE);
    }
}
