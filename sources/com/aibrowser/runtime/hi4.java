package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hi4 extends cz5 implements Parcelable, wv5 {
    public static final Parcelable.Creator<hi4> CREATOR = new gi4();
    public final yv5 l;
    public xv5 m;

    public hi4(Object obj, yv5 yv5Var) {
        this.l = yv5Var;
        jv5 jv5VarH = sv5.h();
        xv5 xv5Var = new xv5(jv5VarH.g(), obj);
        if (!(jv5VarH instanceof lb2)) {
            xv5Var.b = new xv5(1L, obj);
        }
        this.m = xv5Var;
    }

    @Override // com.aibrowser.runtime.bz5
    public final dz5 a() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.bz5
    public final void b(dz5 dz5Var) {
        this.m = (xv5) dz5Var;
    }

    @Override // com.aibrowser.runtime.wv5
    public final yv5 c() {
        return this.l;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.aibrowser.runtime.bz5
    public final dz5 e(dz5 dz5Var, dz5 dz5Var2, dz5 dz5Var3) {
        if (this.l.j(((xv5) dz5Var2).c, ((xv5) dz5Var3).c)) {
            return dz5Var2;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.uy5
    public final Object getValue() {
        return ((xv5) sv5.s(this.m, this)).c;
    }

    @Override // com.aibrowser.runtime.ku3
    public final void setValue(Object obj) {
        jv5 jv5VarH;
        xv5 xv5Var = (xv5) sv5.f(this.m);
        if (this.l.j(xv5Var.c, obj)) {
            return;
        }
        xv5 xv5Var2 = this.m;
        synchronized (sv5.c) {
            jv5VarH = sv5.h();
            ((xv5) sv5.n(xv5Var2, this, jv5VarH, xv5Var)).c = obj;
        }
        sv5.l(jv5VarH, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((xv5) sv5.f(this.m)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        lr0 lr0Var = lr0.H;
        yv5 yv5Var = this.l;
        if (yv5Var.equals(lr0Var)) {
            i2 = 0;
        } else if (yv5Var.equals(hq3.q)) {
            i2 = 1;
        } else {
            if (!yv5Var.equals(es3.q)) {
                lw.r("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
