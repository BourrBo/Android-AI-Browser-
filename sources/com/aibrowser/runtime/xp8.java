package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xp8 extends t1 {
    public static final Parcelable.Creator<xp8> CREATOR = new gj7((byte) 25);
    public final hk8[] k;
    public final tw7 l;
    public final tw7 m;
    public final String n;
    public final float o;
    public final String p;
    public final boolean q;

    public xp8(hk8[] hk8VarArr, tw7 tw7Var, tw7 tw7Var2, String str, float f, String str2, boolean z) {
        this.k = hk8VarArr;
        this.l = tw7Var;
        this.m = tw7Var2;
        this.n = str;
        this.o = f;
        this.p = str2;
        this.q = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.c(parcel, 2, this.k, i);
        xr7.a(parcel, 3, this.l, i);
        xr7.a(parcel, 4, this.m, i);
        xr7.b(parcel, 5, this.n);
        xr7.g(parcel, 6, 4);
        parcel.writeFloat(this.o);
        xr7.b(parcel, 7, this.p);
        xr7.g(parcel, 8, 4);
        parcel.writeInt(this.q ? 1 : 0);
        xr7.f(parcel, iE);
    }
}
