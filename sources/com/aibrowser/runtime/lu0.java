package com.aibrowser.runtime;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class lu0 extends RuntimeException {
    public lu0(String str, Parcel parcel) {
        super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
    }

    public /* synthetic */ lu0(String str, Throwable th) {
        super(str, th);
    }

    public /* synthetic */ lu0(char c) {
    }

    public lu0(String str) {
        super(str);
    }

    public lu0(s55 s55Var) {
        StringBuilder sb = new StringBuilder("HTTP ");
        t55 t55Var = s55Var.a;
        sb.append(t55Var.n);
        sb.append(" ");
        sb.append(t55Var.m);
        super(sb.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu0(byte b) {
        super("Context cannot be null");
        switch (b) {
            case 11:
                super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
                break;
            default:
                break;
        }
    }

    public lu0(Throwable th) {
        super(th);
    }
}
