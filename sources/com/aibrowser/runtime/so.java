package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class so extends t1 {
    public static final Parcelable.Creator<so> CREATOR = new w4((byte) 15);
    public final List k;
    public final boolean l;
    public final String m;
    public final String n;

    public so(ArrayList arrayList, boolean z, String str, String str2) {
        ip2.i(arrayList);
        this.k = arrayList;
        this.l = z;
        this.m = str;
        this.n = str2;
    }

    public static so a(List list, boolean z) {
        TreeSet treeSet = new TreeSet(j31.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((v64) it.next()).a());
        }
        return new so(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof so)) {
            return false;
        }
        so soVar = (so) obj;
        return this.l == soVar.l && es8.a(this.k, soVar.k) && es8.a(this.m, soVar.m) && es8.a(this.n, soVar.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.l), this.k, this.m, this.n});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.d(parcel, 1, this.k);
        xr7.g(parcel, 2, 4);
        parcel.writeInt(this.l ? 1 : 0);
        xr7.b(parcel, 3, this.m);
        xr7.b(parcel, 4, this.n);
        xr7.f(parcel, iE);
    }
}
