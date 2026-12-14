package com.aibrowser.runtime;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y07 extends t1 {
    public static final Parcelable.Creator<y07> CREATOR = new w4((byte) 21);
    public final int k;
    public final Account l;
    public final int m;
    public final GoogleSignInAccount n;

    public y07(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.k = i;
        this.l = account;
        this.m = i2;
        this.n = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.a(parcel, 2, this.l, i);
        xr7.g(parcel, 3, 4);
        parcel.writeInt(this.m);
        xr7.a(parcel, 4, this.n, i);
        xr7.f(parcel, iE);
    }
}
