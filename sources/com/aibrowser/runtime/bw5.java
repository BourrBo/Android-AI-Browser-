package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bw5 implements Parcelable.ClassLoaderCreator {
    public static cw5 a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = bw5.class.getClassLoader();
        }
        int i = parcel.readInt();
        ai5 ai5Var = new ai5((Object) parcel, (Object) classLoader, (byte) 7);
        if (i == 0) {
            return new cw5();
        }
        mm4 mm4VarF = hu5.l.f();
        for (int i2 = 0; i2 < i; i2++) {
            mm4VarF.add(ai5Var.A(Integer.valueOf(i2)));
        }
        return new cw5(mm4VarF.c());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new cw5[i];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }
}
