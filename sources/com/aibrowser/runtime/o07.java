package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o07 extends t1 {
    public static final Parcelable.Creator<o07> CREATOR = new w4((byte) 17);
    public final List k;
    public final String l;

    public o07(String str, ArrayList arrayList) {
        this.k = arrayList;
        this.l = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        List<String> list = this.k;
        if (list != null) {
            int iE2 = xr7.e(parcel, 1);
            parcel.writeStringList(list);
            xr7.f(parcel, iE2);
        }
        xr7.b(parcel, 2, this.l);
        xr7.f(parcel, iE);
    }
}
