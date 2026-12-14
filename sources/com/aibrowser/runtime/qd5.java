package com.aibrowser.runtime;

import android.content.ClipData;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qd5 implements em2, qf6, jr0, sb7, rs8 {
    public final /* synthetic */ byte k;

    public qd5(fz5 fz5Var) {
        this.k = (byte) 1;
    }

    public static final zg7 e(Object obj, Object obj2) {
        zg7 zg7Var = (zg7) obj;
        zg7 zg7Var2 = (zg7) obj2;
        if (!zg7Var2.isEmpty()) {
            if (!zg7Var.k) {
                if (zg7Var.isEmpty()) {
                    zg7Var = new zg7();
                } else {
                    zg7 zg7Var3 = new zg7(zg7Var);
                    zg7Var3.k = true;
                    zg7Var = zg7Var3;
                }
            }
            zg7Var.a();
            if (!zg7Var2.isEmpty()) {
                zg7Var.putAll(zg7Var2);
            }
        }
        return zg7Var;
    }

    @Override // com.aibrowser.runtime.jr0
    public long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.aibrowser.runtime.em2
    public boolean b(sj3 sj3Var, int i, Bundle bundle) {
        if ((i & 1) != 0) {
            try {
                ((InputContentInfo) ((u95) sj3Var.l).l).requestPermission();
                InputContentInfo inputContentInfo = (InputContentInfo) ((u95) sj3Var.l).l;
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("EXTRA_INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception e) {
                e.toString();
                return false;
            }
        }
        u95 u95Var = (u95) sj3Var.l;
        u95 u95Var2 = (u95) sj3Var.l;
        new ClipData(((InputContentInfo) u95Var.l).getDescription(), new ClipData.Item(((InputContentInfo) u95Var2.l).getContentUri()));
        ((InputContentInfo) u95Var2.l).getDescription();
        ((InputContentInfo) u95Var2.l).getLinkUri();
        if (bundle == null) {
            Bundle bundle2 = Bundle.EMPTY;
        }
        return false;
    }

    @Override // com.aibrowser.runtime.sb7
    public String c(Object obj) {
        return ((pd7) obj).k;
    }

    @Override // com.aibrowser.runtime.rs8
    public Object d(Object obj) {
        switch (this.k) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                jt8 jt8Var = (jt8) obj;
                float f = jt8Var.p;
                y56 y56Var = new y56(jt8Var.k, jt8Var.l, jt8Var.m, jt8Var.n, null);
                md8.b(jt8Var.o, new pb5((byte) 6));
                return y56Var;
            default:
                String str = (String) ((y56) obj).a;
                return str == null ? "" : str;
        }
    }

    public /* synthetic */ qd5(byte b) {
        this.k = b;
    }
}
