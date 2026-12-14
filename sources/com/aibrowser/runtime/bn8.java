package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bn8 extends t1 {
    public static final Parcelable.Creator<bn8> CREATOR = new gj7((byte) 16);
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;

    public bn8(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.k = str;
        this.l = str2;
        this.m = str3;
        this.n = str4;
        this.o = str5;
        this.p = str6;
        this.q = str7;
        this.r = str8;
        this.s = str9;
        this.t = str10;
        this.u = str11;
        this.v = str12;
        this.w = str13;
        this.x = str14;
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
        xr7.b(parcel, 8, this.r);
        xr7.b(parcel, 9, this.s);
        xr7.b(parcel, 10, this.t);
        xr7.b(parcel, 11, this.u);
        xr7.b(parcel, 12, this.v);
        xr7.b(parcel, 13, this.w);
        xr7.b(parcel, 14, this.x);
        xr7.f(parcel, iE);
    }
}
