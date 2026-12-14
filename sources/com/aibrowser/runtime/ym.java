package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ym implements Appendable {
    public final StringBuilder k;
    public final ArrayList l;

    public ym() {
        this.k = new StringBuilder(16);
        new ArrayList();
        this.l = new ArrayList();
        new ArrayList();
    }

    public final void a(ww5 ww5Var, int i, int i2) {
        this.l.add(new xm(ww5Var, i, i2, ""));
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof an) {
            b((an) charSequence);
            return this;
        }
        this.k.append(charSequence);
        return this;
    }

    public final void b(an anVar) {
        StringBuilder sb = this.k;
        int length = sb.length();
        sb.append(anVar.l);
        List list = anVar.k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                zm zmVar = (zm) list.get(i);
                this.l.add(new xm(zmVar.a, zmVar.b + length, zmVar.c + length, zmVar.d));
            }
        }
    }

    public final void c(an anVar, int i, int i2) {
        StringBuilder sb = this.k;
        int length = sb.length();
        sb.append((CharSequence) anVar.l, i, i2);
        List listA = bn.a(anVar, i, i2, null);
        if (listA != null) {
            int size = listA.size();
            for (int i3 = 0; i3 < size; i3++) {
                zm zmVar = (zm) listA.get(i3);
                this.l.add(new xm(zmVar.a, zmVar.b + length, zmVar.c + length, zmVar.d));
            }
        }
    }

    public final an d() {
        StringBuilder sb = this.k;
        String string = sb.toString();
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xm xmVar = (xm) arrayList.get(i);
            int length = sb.length();
            int i2 = xmVar.c;
            if (i2 != Integer.MIN_VALUE) {
                length = i2;
            }
            if (length == Integer.MIN_VALUE) {
                sl2.b("Item.end should be set first");
            }
            arrayList2.add(new zm(xmVar.a, xmVar.b, length, xmVar.d));
        }
        return new an(string, (List) arrayList2);
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence instanceof an) {
            c((an) charSequence, i, i2);
            return this;
        }
        this.k.append(charSequence, i, i2);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.k.append(c);
        return this;
    }

    public ym(an anVar) {
        this();
        b(anVar);
    }
}
