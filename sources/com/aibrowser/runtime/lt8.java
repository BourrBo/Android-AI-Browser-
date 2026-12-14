package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lt8 extends t1 {
    public static final Parcelable.Creator<lt8> CREATOR = new mt8((byte) 0);
    public final String k;
    public final String l;
    public final String m;
    public final boolean n;
    public final int o;
    public final String p;
    public final boolean q;

    public lt8(String str, String str2, String str3, boolean z, int i, String str4, boolean z2) {
        this.k = str;
        this.l = str2;
        this.m = str3;
        this.p = str4;
        this.o = i;
        this.n = z;
        this.q = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.b(parcel, 1, this.k);
        xr7.b(parcel, 2, this.l);
        xr7.b(parcel, 3, this.m);
        xr7.g(parcel, 4, 4);
        parcel.writeInt(this.n ? 1 : 0);
        xr7.g(parcel, 5, 4);
        parcel.writeInt(this.o);
        xr7.b(parcel, 6, this.p);
        xr7.g(parcel, 7, 4);
        parcel.writeInt(this.q ? 1 : 0);
        xr7.f(parcel, iE);
    }
}
