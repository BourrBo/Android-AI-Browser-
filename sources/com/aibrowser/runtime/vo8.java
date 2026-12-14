package com.aibrowser.runtime;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vo8 extends nz6 {
    public final gi2 g(y14 y14Var, String str, int i) {
        Parcel parcelD = d();
        do7.c(parcelD, y14Var);
        parcelD.writeString(str);
        parcelD.writeInt(i);
        Parcel parcelC = c(parcelD, 2);
        gi2 gi2VarG = y14.g(parcelC.readStrongBinder());
        parcelC.recycle();
        return gi2VarG;
    }

    public final gi2 h(y14 y14Var, String str, int i, y14 y14Var2) {
        Parcel parcelD = d();
        do7.c(parcelD, y14Var);
        parcelD.writeString(str);
        parcelD.writeInt(i);
        do7.c(parcelD, y14Var2);
        Parcel parcelC = c(parcelD, 8);
        gi2 gi2VarG = y14.g(parcelC.readStrongBinder());
        parcelC.recycle();
        return gi2VarG;
    }

    public final gi2 i(y14 y14Var, String str, int i) {
        Parcel parcelD = d();
        do7.c(parcelD, y14Var);
        parcelD.writeString(str);
        parcelD.writeInt(i);
        Parcel parcelC = c(parcelD, 4);
        gi2 gi2VarG = y14.g(parcelC.readStrongBinder());
        parcelC.recycle();
        return gi2VarG;
    }

    public final gi2 j(y14 y14Var, String str, boolean z, long j) {
        Parcel parcelD = d();
        do7.c(parcelD, y14Var);
        parcelD.writeString(str);
        parcelD.writeInt(z ? 1 : 0);
        parcelD.writeLong(j);
        Parcel parcelC = c(parcelD, 7);
        gi2 gi2VarG = y14.g(parcelC.readStrongBinder());
        parcelC.recycle();
        return gi2VarG;
    }
}
