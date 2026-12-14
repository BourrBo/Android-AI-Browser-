package com.aibrowser.runtime;

import android.os.BadParcelableException;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l77 {
    public static final /* synthetic */ int a = 0;

    static {
        l77.class.getClassLoader();
    }

    public static void a(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(ps4.h(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}
