package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yy0 extends t1 {
    public static final Parcelable.Creator<yy0> CREATOR = new gj7((byte) 7);
    public final v95 k;
    public final boolean l;
    public final boolean m;
    public final int[] n;
    public final int o;
    public final int[] p;

    public yy0(v95 v95Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.k = v95Var;
        this.l = z;
        this.m = z2;
        this.n = iArr;
        this.o = i;
        this.p = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.a(parcel, 1, this.k, i);
        xr7.g(parcel, 2, 4);
        parcel.writeInt(this.l ? 1 : 0);
        xr7.g(parcel, 3, 4);
        parcel.writeInt(this.m ? 1 : 0);
        int[] iArr = this.n;
        if (iArr != null) {
            int iE2 = xr7.e(parcel, 4);
            parcel.writeIntArray(iArr);
            xr7.f(parcel, iE2);
        }
        xr7.g(parcel, 5, 4);
        parcel.writeInt(this.o);
        int[] iArr2 = this.p;
        if (iArr2 != null) {
            int iE3 = xr7.e(parcel, 6);
            parcel.writeIntArray(iArr2);
            xr7.f(parcel, iE3);
        }
        xr7.f(parcel, iE);
    }
}
