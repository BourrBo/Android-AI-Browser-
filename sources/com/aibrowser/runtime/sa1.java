package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sa1 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new ta1(parcel.readInt());
            case 1:
                return new di4(parcel.readFloat());
            case 2:
                return new ei4(parcel.readInt());
            default:
                return new fi4(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ta1[i];
            case 1:
                return new di4[i];
            case 2:
                return new ei4[i];
            default:
                return new fi4[i];
        }
    }
}
