package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f10 implements Parcelable {
    public static final Parcelable.Creator<f10> CREATOR = new w4((byte) 2);
    public final int[] k;
    public final ArrayList l;
    public final int[] m;
    public final int[] n;
    public final int o;
    public final String p;
    public final int q;
    public final int r;
    public final CharSequence s;
    public final int t;
    public final CharSequence u;
    public final ArrayList v;
    public final ArrayList w;
    public final boolean x;

    public f10(e10 e10Var) {
        int size = e10Var.a.size();
        this.k = new int[size * 6];
        if (!e10Var.g) {
            lw.r("Not on back stack");
            throw null;
        }
        this.l = new ArrayList(size);
        this.m = new int[size];
        this.n = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            k72 k72Var = (k72) e10Var.a.get(i2);
            int i3 = i + 1;
            this.k[i] = k72Var.a;
            ArrayList arrayList = this.l;
            l62 l62Var = k72Var.b;
            arrayList.add(l62Var != null ? l62Var.o : null);
            int[] iArr = this.k;
            iArr[i3] = k72Var.c ? 1 : 0;
            iArr[i + 2] = k72Var.d;
            iArr[i + 3] = k72Var.e;
            int i4 = i + 5;
            iArr[i + 4] = k72Var.f;
            i += 6;
            iArr[i4] = k72Var.g;
            this.m[i2] = k72Var.h.ordinal();
            this.n[i2] = k72Var.i.ordinal();
        }
        this.o = e10Var.f;
        this.p = e10Var.h;
        this.q = e10Var.s;
        this.r = e10Var.i;
        this.s = e10Var.j;
        this.t = e10Var.k;
        this.u = e10Var.l;
        this.v = e10Var.m;
        this.w = e10Var.n;
        this.x = e10Var.o;
    }

    public final e10 a(a72 a72Var) {
        e10 e10Var = new e10(a72Var);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.k;
            boolean z = true;
            if (i2 >= iArr.length) {
                break;
            }
            k72 k72Var = new k72();
            int i4 = i2 + 1;
            k72Var.a = iArr[i2];
            if (a72.J(2)) {
                Log.v("FragmentManager", "Instantiate " + e10Var + " op #" + i3 + " base fragment #" + iArr[i4]);
            }
            k72Var.h = cd3.values()[this.m[i3]];
            k72Var.i = cd3.values()[this.n[i3]];
            int i5 = i2 + 2;
            if (iArr[i4] == 0) {
                z = false;
            }
            k72Var.c = z;
            int i6 = iArr[i5];
            k72Var.d = i6;
            int i7 = iArr[i2 + 3];
            k72Var.e = i7;
            int i8 = i2 + 5;
            int i9 = iArr[i2 + 4];
            k72Var.f = i9;
            i2 += 6;
            int i10 = iArr[i8];
            k72Var.g = i10;
            e10Var.b = i6;
            e10Var.c = i7;
            e10Var.d = i9;
            e10Var.e = i10;
            e10Var.c(k72Var);
            i3++;
        }
        e10Var.f = this.o;
        e10Var.h = this.p;
        e10Var.g = true;
        e10Var.i = this.r;
        e10Var.j = this.s;
        e10Var.k = this.t;
        e10Var.l = this.u;
        e10Var.m = this.v;
        e10Var.n = this.w;
        e10Var.o = this.x;
        e10Var.s = this.q;
        while (true) {
            ArrayList arrayList = this.l;
            if (i >= arrayList.size()) {
                e10Var.d(1);
                return e10Var;
            }
            String str = (String) arrayList.get(i);
            if (str != null) {
                ((k72) e10Var.a.get(i)).b = a72Var.c.o(str);
            }
            i++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.k);
        parcel.writeStringList(this.l);
        parcel.writeIntArray(this.m);
        parcel.writeIntArray(this.n);
        parcel.writeInt(this.o);
        parcel.writeString(this.p);
        parcel.writeInt(this.q);
        parcel.writeInt(this.r);
        TextUtils.writeToParcel(this.s, parcel, 0);
        parcel.writeInt(this.t);
        TextUtils.writeToParcel(this.u, parcel, 0);
        parcel.writeStringList(this.v);
        parcel.writeStringList(this.w);
        parcel.writeInt(this.x ? 1 : 0);
    }

    public f10(Parcel parcel) {
        this.k = parcel.createIntArray();
        this.l = parcel.createStringArrayList();
        this.m = parcel.createIntArray();
        this.n = parcel.createIntArray();
        this.o = parcel.readInt();
        this.p = parcel.readString();
        this.q = parcel.readInt();
        this.r = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.s = (CharSequence) creator.createFromParcel(parcel);
        this.t = parcel.readInt();
        this.u = (CharSequence) creator.createFromParcel(parcel);
        this.v = parcel.createStringArrayList();
        this.w = parcel.createStringArrayList();
        this.x = parcel.readInt() != 0;
    }
}
