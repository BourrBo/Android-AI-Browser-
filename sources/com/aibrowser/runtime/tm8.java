package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tm8 extends t1 {
    public static final Parcelable.Creator<tm8> CREATOR = new gj7((byte) 11);
    public final int k;
    public final String[] l;

    public tm8(int i, String[] strArr) {
        this.k = i;
        this.l = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        String[] strArr = this.l;
        if (strArr != null) {
            int iE2 = xr7.e(parcel, 2);
            parcel.writeStringArray(strArr);
            xr7.f(parcel, iE2);
        }
        xr7.f(parcel, iE);
    }
}
