package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t56 extends t1 {
    public static final Parcelable.Creator<t56> CREATOR = new w4((byte) 11);
    public final int k;
    public List l;

    public t56(int i, List list) {
        this.k = i;
        this.l = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.d(parcel, 2, this.l);
        xr7.f(parcel, iE);
    }
}
