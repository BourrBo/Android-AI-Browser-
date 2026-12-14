package com.aibrowser.runtime;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zq3 extends t1 {
    public static final Parcelable.Creator<zq3> CREATOR = new w4((byte) 12);
    public final PendingIntent k;

    public zq3(PendingIntent pendingIntent) {
        this.k = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.a(parcel, 1, this.k, i);
        xr7.f(parcel, iE);
    }
}
