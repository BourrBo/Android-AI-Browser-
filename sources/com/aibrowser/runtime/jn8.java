package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jn8 extends t1 {
    public static final Parcelable.Creator<jn8> CREATOR = new gj7((byte) 20);
    public final int k;
    public final String l;

    public jn8(int i, String str) {
        this.k = i;
        this.l = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.b(parcel, 2, this.l);
        xr7.f(parcel, iE);
    }
}
