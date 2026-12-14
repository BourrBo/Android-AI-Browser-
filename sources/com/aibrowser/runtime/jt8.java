package com.aibrowser.runtime;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jt8 extends t1 {
    public static final Parcelable.Creator<jt8> CREATOR = new gj7((byte) 28);
    public final String k;
    public final Rect l;
    public final List m;
    public final String n;
    public final List o;
    public final float p;
    public final float q;

    public jt8(float f, float f2, Rect rect, String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        this.k = str;
        this.l = rect;
        this.m = arrayList;
        this.n = str2;
        this.o = arrayList2;
        this.p = f;
        this.q = f2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.b(parcel, 1, this.k);
        xr7.a(parcel, 2, this.l, i);
        xr7.d(parcel, 3, this.m);
        xr7.b(parcel, 4, this.n);
        xr7.d(parcel, 5, this.o);
        xr7.g(parcel, 6, 4);
        parcel.writeFloat(this.p);
        xr7.g(parcel, 7, 4);
        parcel.writeFloat(this.q);
        xr7.f(parcel, iE);
    }
}
