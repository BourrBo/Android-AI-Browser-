package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class an4 {
    public final ArrayList a = new ArrayList();

    public final float a(ya4 ya4Var, float f) {
        float f2 = f / 1000.0f;
        ArrayList<gn4> arrayList = this.a;
        float f3 = 0.0f;
        int i = 0;
        for (gn4 gn4Var : arrayList) {
            float fFloatValue = ((Float) gn4Var.a.getIterator().getAttribute(en4.k)).floatValue() + f3;
            String str = gn4Var.b;
            if (i == arrayList.size() - 1 && Character.isWhitespace(str.charAt(str.length() - 1))) {
                fFloatValue -= ya4Var.u(str.substring(str.length() - 1)) * f2;
            }
            f3 = fFloatValue;
            i++;
        }
        return f3;
    }
}
