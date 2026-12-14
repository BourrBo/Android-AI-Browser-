package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l implements Parcelable {
    public final Parcelable k;
    public static final j l = new j();
    public static final Parcelable.Creator<l> CREATOR = new k(0);

    public l(Parcelable parcelable) {
        if (parcelable != null) {
            this.k = parcelable == l ? null : parcelable;
        } else {
            lw.n("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.k, i);
    }

    public l() {
        this.k = null;
    }

    public l(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.k = parcelable == null ? l : parcelable;
    }
}
