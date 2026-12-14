package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g10 implements Parcelable {
    public static final Parcelable.Creator<g10> CREATOR = new w4((byte) 3);
    public final ArrayList k;
    public final ArrayList l;

    public g10(Parcel parcel) {
        this.k = parcel.createStringArrayList();
        this.l = parcel.createTypedArrayList(f10.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.k);
        parcel.writeTypedList(this.l);
    }
}
