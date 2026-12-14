package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vo3 extends t1 {
    public static final Parcelable.Creator<vo3> CREATOR = new w4(20);
    public final int k;
    public final int l;
    public final int m;
    public final long n;
    public final long o;
    public final String p;
    public final String q;
    public final int r;
    public final int s;

    public vo3(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.k = i;
        this.l = i2;
        this.m = i3;
        this.n = j;
        this.o = j2;
        this.p = str;
        this.q = str2;
        this.r = i4;
        this.s = i5;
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
        xr7.g(parcel, 4, 8);
        parcel.writeLong(this.n);
        xr7.g(parcel, 5, 8);
        parcel.writeLong(this.o);
        xr7.b(parcel, 6, this.p);
        xr7.b(parcel, 7, this.q);
        xr7.g(parcel, 8, 4);
        parcel.writeInt(this.r);
        xr7.g(parcel, 9, 4);
        parcel.writeInt(this.s);
        xr7.f(parcel, iE);
    }
}
