package com.aibrowser.runtime;

import java.text.AttributedString;
import java.text.BreakIterator;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bn4 {
    public final String a;

    public bn4(String str) {
        this.a = str;
    }

    public final ArrayList a(ya4 ya4Var, float f, float f2) {
        boolean z;
        String strSubstring;
        BreakIterator lineInstance = BreakIterator.getLineInstance();
        String str = this.a;
        lineInstance.setText(str);
        float f3 = f / 1000.0f;
        int iFirst = lineInstance.first();
        int next = lineInstance.next();
        ArrayList arrayList = new ArrayList();
        zm4 zm4Var = new zm4();
        float fU = 0.0f;
        while (next != -1) {
            String strSubstring2 = str.substring(iFirst, next);
            float fU2 = ya4Var.u(strSubstring2) * f3;
            int i = next - iFirst;
            fU += fU2;
            if (fU >= f2 && Character.isWhitespace(strSubstring2.charAt(strSubstring2.length() - 1))) {
                fU -= ya4Var.u(strSubstring2.substring(strSubstring2.length() - 1)) * f3;
            }
            if (fU >= f2 && !zm4Var.a.isEmpty()) {
                zm4Var.b = zm4Var.a(ya4Var, f);
                arrayList.add(zm4Var);
                zm4Var = new zm4();
                fU = ya4Var.u(strSubstring2) * f3;
            }
            ArrayList arrayList2 = zm4Var.a;
            if (fU2 <= f2 || !arrayList2.isEmpty()) {
                z = false;
            } else {
                do {
                    i--;
                    strSubstring = strSubstring2.substring(0, i);
                } while (ya4Var.u(strSubstring) * f3 >= f2);
                fU2 = ya4Var.u(strSubstring) * f3;
                strSubstring2 = strSubstring;
                fU = fU2;
                z = true;
            }
            AttributedString attributedString = new AttributedString(strSubstring2);
            attributedString.addAttribute(dn4.k, Float.valueOf(fU2));
            fn4 fn4Var = new fn4(strSubstring2);
            fn4Var.a = attributedString;
            arrayList2.add(fn4Var);
            if (z) {
                iFirst += i;
            } else {
                int i2 = next;
                next = lineInstance.next();
                iFirst = i2;
            }
        }
        zm4Var.b = zm4Var.a(ya4Var, f);
        arrayList.add(zm4Var);
        return arrayList;
    }
}
