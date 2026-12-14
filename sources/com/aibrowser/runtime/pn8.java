package com.aibrowser.runtime;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pn8 extends t1 {
    public static final Parcelable.Creator<pn8> CREATOR = new gj7((byte) 12);
    public final int k;
    public final String l;
    public final String m;
    public final byte[] n;
    public final Point[] o;
    public final int p;
    public final dn8 q;
    public final jn8 r;
    public final kn8 s;
    public final nn8 t;
    public final ln8 u;
    public final fn8 v;
    public final xm8 w;
    public final zm8 x;
    public final bn8 y;

    public pn8(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, dn8 dn8Var, jn8 jn8Var, kn8 kn8Var, nn8 nn8Var, ln8 ln8Var, fn8 fn8Var, xm8 xm8Var, zm8 zm8Var, bn8 bn8Var) {
        this.k = i;
        this.l = str;
        this.m = str2;
        this.n = bArr;
        this.o = pointArr;
        this.p = i2;
        this.q = dn8Var;
        this.r = jn8Var;
        this.s = kn8Var;
        this.t = nn8Var;
        this.u = ln8Var;
        this.v = fn8Var;
        this.w = xm8Var;
        this.x = zm8Var;
        this.y = bn8Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.b(parcel, 2, this.l);
        xr7.b(parcel, 3, this.m);
        byte[] bArr = this.n;
        if (bArr != null) {
            int iE2 = xr7.e(parcel, 4);
            parcel.writeByteArray(bArr);
            xr7.f(parcel, iE2);
        }
        xr7.c(parcel, 5, this.o, i);
        xr7.g(parcel, 6, 4);
        parcel.writeInt(this.p);
        xr7.a(parcel, 7, this.q, i);
        xr7.a(parcel, 8, this.r, i);
        xr7.a(parcel, 9, this.s, i);
        xr7.a(parcel, 10, this.t, i);
        xr7.a(parcel, 11, this.u, i);
        xr7.a(parcel, 12, this.v, i);
        xr7.a(parcel, 13, this.w, i);
        xr7.a(parcel, 14, this.x, i);
        xr7.a(parcel, 15, this.y, i);
        xr7.f(parcel, iE);
    }
}
