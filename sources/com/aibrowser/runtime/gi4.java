package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gi4 implements Parcelable.ClassLoaderCreator {
    public static hi4 a(Parcel parcel, ClassLoader classLoader) {
        yv5 yv5Var;
        if (classLoader == null) {
            classLoader = gi4.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            yv5Var = lr0.H;
        } else if (i == 1) {
            yv5Var = hq3.q;
        } else {
            if (i != 2) {
                lw.r(ps4.i("Unsupported MutableState policy ", i, " was restored"));
                return null;
            }
            yv5Var = es3.q;
        }
        return new hi4(value, yv5Var);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new hi4[i];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }
}
