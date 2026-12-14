package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zm8 extends t1 {
    public static final Parcelable.Creator<zm8> CREATOR = new gj7((byte) 15);
    public final hn8 k;
    public final String l;
    public final String m;
    public final jn8[] n;
    public final dn8[] o;
    public final String[] p;
    public final tm8[] q;

    public zm8(hn8 hn8Var, String str, String str2, jn8[] jn8VarArr, dn8[] dn8VarArr, String[] strArr, tm8[] tm8VarArr) {
        this.k = hn8Var;
        this.l = str;
        this.m = str2;
        this.n = jn8VarArr;
        this.o = dn8VarArr;
        this.p = strArr;
        this.q = tm8VarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.a(parcel, 1, this.k, i);
        xr7.b(parcel, 2, this.l);
        xr7.b(parcel, 3, this.m);
        xr7.c(parcel, 4, this.n, i);
        xr7.c(parcel, 5, this.o, i);
        String[] strArr = this.p;
        if (strArr != null) {
            int iE2 = xr7.e(parcel, 6);
            parcel.writeStringArray(strArr);
            xr7.f(parcel, iE2);
        }
        xr7.c(parcel, 7, this.q, i);
        xr7.f(parcel, iE);
    }
}
