package com.aibrowser.runtime;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class et8 extends t1 {
    public static final Parcelable.Creator<et8> CREATOR = new gj7((byte) 26);
    public final String k;
    public final Rect l;
    public final List m;
    public final String n;
    public final List o;

    public et8(String str, Rect rect, ArrayList arrayList, String str2, ArrayList arrayList2) {
        this.k = str;
        this.l = rect;
        this.m = arrayList;
        this.n = str2;
        this.o = arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.b(parcel, 1, this.k);
        xr7.a(parcel, 2, this.l, i);
        xr7.d(parcel, 3, this.m);
        xr7.b(parcel, 4, this.n);
        xr7.d(parcel, 5, this.o);
        xr7.f(parcel, iE);
    }
}
