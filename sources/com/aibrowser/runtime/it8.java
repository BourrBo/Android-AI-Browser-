package com.aibrowser.runtime;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class it8 extends t1 {
    public static final Parcelable.Creator<it8> CREATOR = new gj7((byte) 27);
    public final String k;
    public final Rect l;
    public final List m;
    public final String n;
    public final float o;
    public final float p;
    public final List q;

    public it8(float f, float f2, Rect rect, String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        this.k = str;
        this.l = rect;
        this.m = arrayList;
        this.n = str2;
        this.o = f;
        this.p = f2;
        this.q = arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.b(parcel, 1, this.k);
        xr7.a(parcel, 2, this.l, i);
        xr7.d(parcel, 3, this.m);
        xr7.b(parcel, 4, this.n);
        xr7.g(parcel, 5, 4);
        parcel.writeFloat(this.o);
        xr7.g(parcel, 6, 4);
        parcel.writeFloat(this.p);
        xr7.d(parcel, 7, this.q);
        xr7.f(parcel, iE);
    }
}
