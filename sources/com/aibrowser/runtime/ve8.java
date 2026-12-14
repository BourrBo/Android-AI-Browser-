package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ve8 extends t1 {
    public static final Parcelable.Creator<ve8> CREATOR = new gj7((byte) 8);
    public final xp8[] k;
    public final tw7 l;
    public final tw7 m;
    public final tw7 n;
    public final String o;
    public final float p;
    public final String q;
    public final int r;
    public final boolean s;
    public final int t;
    public final int u;

    public ve8(xp8[] xp8VarArr, tw7 tw7Var, tw7 tw7Var2, tw7 tw7Var3, String str, float f, String str2, int i, boolean z, int i2, int i3) {
        this.k = xp8VarArr;
        this.l = tw7Var;
        this.m = tw7Var2;
        this.n = tw7Var3;
        this.o = str;
        this.p = f;
        this.q = str2;
        this.r = i;
        this.s = z;
        this.t = i2;
        this.u = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.c(parcel, 2, this.k, i);
        xr7.a(parcel, 3, this.l, i);
        xr7.a(parcel, 4, this.m, i);
        xr7.a(parcel, 5, this.n, i);
        xr7.b(parcel, 6, this.o);
        xr7.g(parcel, 7, 4);
        parcel.writeFloat(this.p);
        xr7.b(parcel, 8, this.q);
        xr7.g(parcel, 9, 4);
        parcel.writeInt(this.r);
        xr7.g(parcel, 10, 4);
        parcel.writeInt(this.s ? 1 : 0);
        xr7.g(parcel, 11, 4);
        parcel.writeInt(this.t);
        xr7.g(parcel, 12, 4);
        parcel.writeInt(this.u);
        xr7.f(parcel, iE);
    }
}
