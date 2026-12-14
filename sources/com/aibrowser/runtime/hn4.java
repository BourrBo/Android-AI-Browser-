package com.aibrowser.runtime;

import java.io.IOException;
import java.text.AttributedString;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hn4 {
    public xv a;
    public boolean b;
    public float c;
    public k94 d;
    public zv e;
    public float f;
    public float g;

    public hn4(hn4 hn4Var) {
        this.a = hn4Var.a;
        this.b = hn4Var.b;
        this.c = hn4Var.c;
        this.d = hn4Var.d;
        this.e = hn4Var.e;
        this.f = hn4Var.f;
        this.g = hn4Var.g;
    }

    public void a() throws IOException {
        Iterator it;
        Iterator it2;
        k94 k94Var = this.d;
        xv xvVar = this.a;
        zv zvVar = this.e;
        if (zvVar != null) {
            ArrayList arrayList = zvVar.a;
            if (arrayList.isEmpty()) {
                return;
            }
            Iterator it3 = arrayList.iterator();
            boolean z = true;
            while (it3.hasNext()) {
                cn4 cn4Var = (cn4) it3.next();
                if (this.b) {
                    ya4 ya4Var = xvVar.a;
                    float f = xvVar.b;
                    float f2 = this.c;
                    cn4Var.getClass();
                    BreakIterator lineInstance = BreakIterator.getLineInstance();
                    String str = cn4Var.a;
                    lineInstance.setText(str);
                    float f3 = f / 1000.0f;
                    int iFirst = lineInstance.first();
                    int next = lineInstance.next();
                    ArrayList arrayList2 = new ArrayList();
                    int i = iFirst;
                    int next2 = next;
                    an4 an4Var = new an4();
                    float fU = 0.0f;
                    float f4 = 0.0f;
                    while (next2 != -1) {
                        String strSubstring = str.substring(i, next2);
                        float fU2 = ya4Var.u(strSubstring) * f3;
                        fU += fU2;
                        if (fU >= f2) {
                            it2 = it3;
                            if (Character.isWhitespace(strSubstring.charAt(strSubstring.length() - 1))) {
                                fU -= ya4Var.u(strSubstring.substring(strSubstring.length() - 1)) * f3;
                            }
                        } else {
                            it2 = it3;
                        }
                        if (fU >= f2) {
                            an4Var.a(ya4Var, f);
                            arrayList2.add(an4Var);
                            an4 an4Var2 = new an4();
                            fU = ya4Var.u(strSubstring) * f3;
                            an4Var = an4Var2;
                        }
                        AttributedString attributedString = new AttributedString(strSubstring);
                        boolean z2 = z;
                        attributedString.addAttribute(en4.k, Float.valueOf(fU2));
                        gn4 gn4Var = new gn4(strSubstring);
                        gn4Var.a = attributedString;
                        an4Var.a.add(gn4Var);
                        i = next2;
                        z = z2;
                        next2 = lineInstance.next();
                        it3 = it2;
                    }
                    it = it3;
                    boolean z3 = z;
                    an4Var.a(ya4Var, f);
                    arrayList2.add(an4Var);
                    Iterator it4 = arrayList2.iterator();
                    float f5 = 0.0f;
                    while (true) {
                        int i2 = 0;
                        if (!it4.hasNext()) {
                            break;
                        }
                        an4 an4Var3 = (an4) it4.next();
                        float f6 = (-f5) + f4 + this.f;
                        if (arrayList2.indexOf(an4Var3) == 0 && z3) {
                            k94Var.L(f6, this.g);
                        } else {
                            float f7 = this.g;
                            float f8 = xvVar.c;
                            this.g = f7 - f8;
                            k94Var.L(f6, -f8);
                        }
                        f5 += f6;
                        ArrayList<gn4> arrayList3 = an4Var3.a;
                        for (gn4 gn4Var2 : arrayList3) {
                            k94Var.p0(gn4Var2.b);
                            float fFloatValue = ((Float) gn4Var2.a.getIterator().getAttribute(en4.k)).floatValue();
                            if (i2 != arrayList3.size() - 1) {
                                float f9 = f4;
                                k94Var.L(fFloatValue + f4, f9);
                                f5 = f5 + fFloatValue + f9;
                            }
                            i2++;
                            f4 = 0.0f;
                        }
                        f4 = 0.0f;
                    }
                    this.f -= f5;
                    z = false;
                } else {
                    it = it3;
                    xvVar.a.u(cn4Var.a);
                    k94Var.L(this.f + 0.0f, this.g);
                    k94Var.p0(cn4Var.a);
                }
                it3 = it;
            }
        }
    }
}
