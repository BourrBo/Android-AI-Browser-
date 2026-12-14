package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hn8 extends t1 {
    public static final Parcelable.Creator<hn8> CREATOR = new gj7((byte) 19);
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;

    public hn8(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.k = str;
        this.l = str2;
        this.m = str3;
        this.n = str4;
        this.o = str5;
        this.p = str6;
        this.q = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.b(parcel, 1, this.k);
        xr7.b(parcel, 2, this.l);
        xr7.b(parcel, 3, this.m);
        xr7.b(parcel, 4, this.n);
        xr7.b(parcel, 5, this.o);
        xr7.b(parcel, 6, this.p);
        xr7.b(parcel, 7, this.q);
        xr7.f(parcel, iE);
    }
}
