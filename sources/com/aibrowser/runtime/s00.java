package com.aibrowser.runtime;

import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class s00 implements kh4 {
    public final Object a;
    public Object b;
    public final Object c;
    public Object d;
    public Object e;

    public s00(an anVar, wc1 wc1Var, g42 g42Var, jc6 jc6Var, List list, boolean z) {
        int i;
        an anVar2 = anVar;
        jc6 jc6Var2 = jc6Var;
        this.a = anVar2;
        this.b = list;
        p73 p73Var = new p73(this, (byte) 4);
        fc3 fc3Var = fc3.l;
        this.c = hw2.t(fc3Var, p73Var);
        this.d = hw2.t(fc3Var, new ai(this, (byte) 15));
        mh4 mh4Var = jc6Var2.b;
        an anVar3 = bn.a;
        ArrayList arrayList = anVar2.n;
        String str = anVar2.l;
        lq1 lq1Var = lq1.k;
        List listD1 = arrayList != null ? is0.d1(arrayList, new j31((byte) 8)) : lq1Var;
        ArrayList arrayList2 = new ArrayList();
        uw uwVar = new uw();
        int size = listD1.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            zm zmVar = (zm) listD1.get(i3);
            zm zmVarA = zm.a(zmVar, mh4Var.a((mh4) zmVar.a), i2, i2, 14);
            Object obj = zmVarA.a;
            int i5 = zmVarA.c;
            int i6 = zmVarA.b;
            while (i4 < i6 && !uwVar.isEmpty()) {
                zm zmVar2 = (zm) uwVar.last();
                listD1 = listD1;
                int i7 = zmVar2.c;
                lq1Var = lq1Var;
                Object obj2 = zmVar2.a;
                if (i6 < i7) {
                    arrayList2.add(new zm(i4, i6, obj2));
                    i4 = i6;
                } else {
                    int i8 = size;
                    arrayList2.add(new zm(i4, i7, obj2));
                    i4 = zmVar2.c;
                    while (!uwVar.isEmpty() && i4 == ((zm) uwVar.last()).c) {
                        uwVar.removeLast();
                    }
                    size = i8;
                }
            }
            List list2 = listD1;
            lq1 lq1Var2 = lq1Var;
            int i9 = size;
            if (i4 < i6) {
                arrayList2.add(new zm(i4, i6, mh4Var));
                i4 = i6;
            }
            zm zmVar3 = (zm) uwVar.h();
            if (zmVar3 != null) {
                int i10 = zmVar3.c;
                Object obj3 = zmVar3.a;
                int i11 = zmVar3.b;
                if (i11 == i6 && i10 == i5) {
                    uwVar.removeLast();
                    uwVar.addLast(new zm(i6, i5, ((mh4) obj3).a((mh4) obj)));
                } else if (i11 == i10) {
                    arrayList2.add(new zm(i11, i10, obj3));
                    uwVar.removeLast();
                    uwVar.addLast(new zm(i6, i5, obj));
                } else {
                    if (i10 < i5) {
                        zu3.m();
                        throw null;
                    }
                    uwVar.addLast(new zm(i6, i5, ((mh4) obj3).a((mh4) obj)));
                }
            } else {
                uwVar.addLast(new zm(i6, i5, obj));
            }
            i3++;
            listD1 = list2;
            lq1Var = lq1Var2;
            size = i9;
            i2 = 0;
        }
        lq1 lq1Var3 = lq1Var;
        while (i4 <= str.length() && !uwVar.isEmpty()) {
            zm zmVar4 = (zm) uwVar.last();
            Object obj4 = zmVar4.a;
            int i12 = zmVar4.c;
            arrayList2.add(new zm(i4, i12, obj4));
            while (!uwVar.isEmpty() && i12 == ((zm) uwVar.last()).c) {
                uwVar.removeLast();
            }
            i4 = i12;
        }
        if (i4 < str.length()) {
            arrayList2.add(new zm(i4, str.length(), mh4Var));
        }
        if (arrayList2.isEmpty()) {
            i = 0;
            arrayList2.add(new zm(0, 0, mh4Var));
        } else {
            i = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int i13 = i;
        for (int size2 = arrayList2.size(); i13 < size2; size2 = size2) {
            zm zmVar5 = (zm) arrayList2.get(i13);
            int i14 = zmVar5.b;
            int i15 = zmVar5.c;
            String strSubstring = i14 != i15 ? str.substring(i14, i15) : "";
            List listA = bn.a(anVar2, i14, i15, new t4((byte) 6));
            an anVar4 = new an(strSubstring, listA == null ? lq1Var3 : listA);
            mh4 mh4Var2 = (mh4) zmVar5.a;
            if (mh4Var2.b == 0) {
                mh4Var2 = new mh4(mh4Var2.a, mh4Var.b, mh4Var2.c, mh4Var2.d, mh4Var2.e, mh4Var2.f, mh4Var2.g, mh4Var2.h, mh4Var2.i);
            }
            jc6 jc6Var3 = new jc6(jc6Var2.a, mh4Var.a(mh4Var2));
            List list3 = anVar4.k;
            List list4 = list3 == null ? lq1Var3 : list3;
            List list5 = (List) this.b;
            ArrayList arrayList4 = new ArrayList(list5.size());
            int size3 = list5.size();
            int i16 = 0;
            while (i16 < size3) {
                zm zmVar6 = (zm) list5.get(i16);
                int i17 = zmVar6.b;
                mh4 mh4Var3 = mh4Var;
                int i18 = zmVar6.c;
                if (bn.b(i14, i15, i17, i18)) {
                    if (i14 > i17 || i18 > i15) {
                        sl2.a("placeholder can not overlap with paragraph.");
                    }
                    arrayList4.add(new zm(i17 - i14, i18 - i14, zmVar6.a));
                }
                i16++;
                mh4Var = mh4Var3;
                str = str;
            }
            arrayList3.add(new jh4(new fh(strSubstring, jc6Var3, list4, arrayList4, g42Var, wc1Var, z), i14, i15));
            i13++;
            anVar2 = anVar;
            jc6Var2 = jc6Var;
            arrayList2 = arrayList2;
        }
        this.e = arrayList3;
    }

    @Override // com.aibrowser.runtime.kh4
    public boolean a() {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((jh4) arrayList.get(i)).a.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.kh4
    public float b() {
        return ((Number) ((b73) this.c).getValue()).floatValue();
    }

    @Override // com.aibrowser.runtime.kh4
    public float c() {
        return ((Number) ((b73) this.d).getValue()).floatValue();
    }

    public kl0 d(r00 r00Var, z72 z72Var) {
        int i;
        int i2;
        int i3;
        k15 k15Var = new k15();
        k15Var.k = -1;
        synchronized (this.a) {
            Throwable th = (Throwable) this.b;
            if (th != null) {
                r00Var.b(th);
                return qe0.n;
            }
            ky kyVar = (ky) this.c;
            do {
                i = kyVar.get();
                i2 = i + 1;
            } while (!kyVar.compareAndSet(i, i2));
            boolean z = (134217727 & i2) == 1;
            k15Var.k = (i2 >>> 27) & 15;
            ((tt3) this.d).a(r00Var);
            if (z) {
                try {
                    z72Var.a();
                } catch (Throwable th2) {
                    synchronized (this.a) {
                        try {
                            if (((Throwable) this.b) == null) {
                                this.b = th2;
                                tt3 tt3Var = (tt3) this.d;
                                Object[] objArr = tt3Var.a;
                                int i4 = tt3Var.b;
                                for (int i5 = 0; i5 < i4; i5++) {
                                    ((r00) objArr[i5]).b(th2);
                                }
                                ((tt3) this.d).d();
                                ky kyVar2 = (ky) this.c;
                                do {
                                    i3 = kyVar2.get();
                                } while (!kyVar2.compareAndSet(i3, ((((i3 >>> 27) & 15) + 1) & 15) << 27));
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            q00 q00Var = new q00(r00Var, this, k15Var, (byte) 0);
            gm2 gm2Var = new gm2();
            gm2Var.k = q00Var;
            gm2Var.l = new ky(0);
            return gm2Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    public Bidi e(int i) {
        Bidi bidi;
        Layout layout = (Layout) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.c;
        boolean[] zArr = (boolean[]) this.d;
        if (zArr[i]) {
            return (Bidi) arrayList2.get(i);
        }
        int iIntValue = i == 0 ? 0 : ((Number) arrayList.get(i - 1)).intValue();
        int iIntValue2 = ((Number) arrayList.get(i)).intValue();
        int i2 = iIntValue2 - iIntValue;
        char[] cArr = (char[]) this.e;
        if (cArr == null || cArr.length < i2) {
            cArr = new char[i2];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i2)) {
            bidi = new Bidi(cArr2, 0, null, 0, i2, layout.getParagraphDirection(layout.getLineForOffset(j(i))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList2.set(i, bidi);
        zArr[i] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.e;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.e = cArr2;
        return bidi;
    }

    public void f(k82 k82Var) {
        int i;
        synchronized (this.a) {
            try {
                tt3 tt3Var = (tt3) this.d;
                this.d = (tt3) this.e;
                this.e = tt3Var;
                ky kyVar = (ky) this.c;
                do {
                    i = kyVar.get();
                } while (!kyVar.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
                int i2 = tt3Var.b;
                for (int i3 = 0; i3 < i2; i3++) {
                    k82Var.A(tt3Var.g(i3));
                }
                tt3Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public float g(int i, boolean z) {
        Layout layout = (Layout) this.a;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    public float h(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        Layout layout = (Layout) this.a;
        if (!z2) {
            return g(i, z);
        }
        int iA = ep8.a(layout, i, z2);
        int lineStart = layout.getLineStart(iA);
        int lineEnd = layout.getLineEnd(iA);
        if (i != lineStart && i != lineEnd) {
            return g(i, z);
        }
        if (i == 0 || i == layout.getText().length()) {
            return g(i, z);
        }
        int i4 = i(i, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(j(i4))) == -1;
        int iK = k(lineEnd, lineStart);
        int iJ = j(i4);
        int i5 = lineStart - iJ;
        int i6 = iK - iJ;
        Bidi bidiE = e(i4);
        Bidi bidiCreateLineBidi = bidiE != null ? bidiE.createLineBidi(i5, i6) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z || z3 == zIsRtlCharAt) {
                z3 = !z3;
            }
            return i == lineStart ? z3 : !z3 ? layout.getLineLeft(iA) : layout.getLineRight(iA);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        r53[] r53VarArr = new r53[runCount];
        for (int i7 = 0; i7 < runCount; i7++) {
            r53VarArr[i7] = new r53(bidiCreateLineBidi.getRunStart(i7) + lineStart, bidiCreateLineBidi.getRunLimit(i7) + lineStart, bidiCreateLineBidi.getRunLevel(i7) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i8 = 0; i8 < runCount2; i8++) {
            bArr[i8] = (byte) bidiCreateLineBidi.getRunLevel(i8);
        }
        Bidi.reorderVisually(bArr, 0, r53VarArr, 0, runCount);
        if (i == lineStart) {
            int i9 = 0;
            while (true) {
                if (i9 >= runCount) {
                    i3 = -1;
                    break;
                }
                if (r53VarArr[i9].b() == i) {
                    i3 = i9;
                    break;
                }
                i9++;
            }
            boolean z4 = (z || z3 == r53VarArr[i3].c()) ? !z3 : z3;
            if (i3 == 0 && z4) {
                return layout.getLineLeft(iA);
            }
            if (i3 != runCount - 1 || z4) {
                return z4 ? layout.getPrimaryHorizontal(r53VarArr[i3 - 1].b()) : layout.getPrimaryHorizontal(r53VarArr[i3 + 1].b());
            }
            return layout.getLineRight(iA);
        }
        int iK2 = i > iK ? k(i, lineStart) : i;
        int i10 = 0;
        while (true) {
            if (i10 >= runCount) {
                i2 = -1;
                break;
            }
            if (r53VarArr[i10].a() == iK2) {
                i2 = i10;
                break;
            }
            i10++;
        }
        boolean z5 = (z || z3 == r53VarArr[i2].c()) ? z3 : !z3;
        if (i2 == 0 && z5) {
            return layout.getLineLeft(iA);
        }
        if (i2 != runCount - 1 || z5) {
            return z5 ? layout.getPrimaryHorizontal(r53VarArr[i2 - 1].a()) : layout.getPrimaryHorizontal(r53VarArr[i2 + 1].a());
        }
        return layout.getLineRight(iA);
    }

    public int i(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.b;
        int iS = qp2.s(arrayList, Integer.valueOf(i));
        int i2 = iS < 0 ? -(iS + 1) : iS + 1;
        if (z && i2 > 0) {
            int i3 = i2 - 1;
            if (i == ((Number) arrayList.get(i3)).intValue()) {
                return i3;
            }
        }
        return i2;
    }

    public int j(int i) {
        if (i == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.b).get(i - 1)).intValue();
    }

    public int k(int i, int i2) {
        while (i > i2) {
            char cCharAt = ((Layout) this.a).getText().charAt(i - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((qp2.A(cCharAt, 8192) < 0 || qp2.A(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i;
            }
            i--;
        }
        return i;
    }

    public void l(String str, Object obj) {
        str.getClass();
        ((LinkedHashMap) this.a).put(str, obj);
        xy5 xy5Var = (xy5) ((LinkedHashMap) this.c).get(str);
        if (xy5Var != null) {
            xy5Var.i(obj);
        }
        xy5 xy5Var2 = (xy5) ((LinkedHashMap) this.d).get(str);
        if (xy5Var2 != null) {
            xy5Var2.i(obj);
        }
    }

    public s00() {
        this.a = new Object();
        this.c = new ky(0);
        this.d = new tt3();
        this.e = new tt3();
    }

    public s00(Layout layout) {
        this.a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iL0 = j06.l0(((Layout) this.a).getText(), '\n', length, 4);
            length = iL0 < 0 ? ((Layout) this.a).getText().length() : iL0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.a).getText().length());
        this.b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        this.c = arrayList2;
        this.d = new boolean[((ArrayList) this.b).size()];
        ((ArrayList) this.b).size();
    }

    public s00(Map map) {
        map.getClass();
        this.a = new LinkedHashMap(map);
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new su0(this, (byte) 4);
    }
}
