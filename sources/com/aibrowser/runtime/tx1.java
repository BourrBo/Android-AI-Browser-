package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tx1 extends t1 {
    public static final Parcelable.Creator<tx1> CREATOR = new gj7(4);
    public final String k;
    public final int l;
    public final long m;

    public tx1(String str, long j) {
        this.k = str;
        this.m = j;
        this.l = -1;
    }

    public final long a() {
        long j = this.m;
        return j == -1 ? this.l : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tx1) {
            tx1 tx1Var = (tx1) obj;
            String str = tx1Var.k;
            String str2 = this.k;
            if (((str2 != null && str2.equals(str)) || (str2 == null && str == null)) && a() == tx1Var.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.k, Long.valueOf(a())});
    }

    public final String toString() {
        d14 d14Var = new d14(this, (byte) 1);
        d14Var.b0("name", this.k);
        d14Var.b0("version", Long.valueOf(a()));
        return d14Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.b(parcel, 1, this.k);
        xr7.g(parcel, 2, 4);
        parcel.writeInt(this.l);
        long jA = a();
        xr7.g(parcel, 3, 8);
        parcel.writeLong(jA);
        xr7.f(parcel, iE);
    }

    public tx1(int i, long j, String str) {
        this.k = str;
        this.l = i;
        this.m = j;
    }
}
