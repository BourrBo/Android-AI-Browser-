package com.aibrowser.runtime;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lo2 implements Parcelable {
    public static final Parcelable.Creator<lo2> CREATOR = new w4((byte) 7);
    public final IntentSender k;
    public final Intent l;
    public final int m;
    public final int n;

    public lo2(IntentSender intentSender, Intent intent, int i, int i2) {
        intentSender.getClass();
        this.k = intentSender;
        this.l = intent;
        this.m = i;
        this.n = i2;
    }

    public final Intent a() {
        return this.l;
    }

    public final int b() {
        return this.m;
    }

    public final int c() {
        return this.n;
    }

    public final IntentSender d() {
        return this.k;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.k, i);
        parcel.writeParcelable(this.l, i);
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
    }
}
