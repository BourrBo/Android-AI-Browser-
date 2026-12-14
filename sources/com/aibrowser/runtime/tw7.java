package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tw7 extends t1 {
    public static final Parcelable.Creator<tw7> CREATOR = new gj7((byte) 5);
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final float o;

    public tw7(int i, int i2, int i3, int i4, float f) {
        this.k = i;
        this.l = i2;
        this.m = i3;
        this.n = i4;
        this.o = f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 2, 4);
        parcel.writeInt(this.k);
        xr7.g(parcel, 3, 4);
        parcel.writeInt(this.l);
        xr7.g(parcel, 4, 4);
        parcel.writeInt(this.m);
        xr7.g(parcel, 5, 4);
        parcel.writeInt(this.n);
        xr7.g(parcel, 6, 4);
        parcel.writeFloat(this.o);
        xr7.f(parcel, iE);
    }
}
