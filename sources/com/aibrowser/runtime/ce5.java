package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ce5 implements de5, t21, co1, rs8 {
    public static ce5 k;

    @Override // com.aibrowser.runtime.co1
    public int a(Context context, String str, boolean z) {
        return fo1.d(context, str, z);
    }

    @Override // com.aibrowser.runtime.co1
    public int b(Context context, String str) {
        return fo1.a(context, str);
    }

    @Override // com.aibrowser.runtime.rs8
    public Object d(Object obj) {
        xp8 xp8Var = (xp8) obj;
        tw7 tw7Var = xp8Var.l;
        String str = xp8Var.p;
        List listD = gd8.d(tw7Var);
        String str2 = xp8Var.n;
        if (be8.c(str2)) {
            str2 = "";
        }
        String str3 = str2;
        Rect rectC = gd8.c(listD);
        if (be8.c(str)) {
            str = "und";
        }
        float f = xp8Var.l.o;
        pm7 pm7Var = vm7.n;
        qo7 qo7Var = qo7.q;
        return new x56(str3, rectC, listD, str, null);
    }

    @Override // com.aibrowser.runtime.de5
    public void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // com.aibrowser.runtime.de5
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }
}
