package com.aibrowser.runtime;

import android.graphics.Typeface;
import android.os.LocaleList;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fh implements kh4 {
    public final String a;
    public final jc6 b;
    public final List c;
    public final List d;
    public final g42 e;
    public final wc1 f;
    public final lj g;
    public final CharSequence h;
    public final u53 i;
    public os5 j;
    public final boolean k;
    public final int l;
    public final int m;

    /* JADX WARN: Code duplicated, block: B:15:0x0071  */
    /* JADX WARN: Code duplicated, block: B:18:0x0076  */
    /* JADX WARN: Code duplicated, block: B:242:0x0489  */
    /* JADX WARN: Code duplicated, block: B:248:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:254:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:255:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:257:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:258:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:261:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:262:0x0501  */
    /* JADX WARN: Code duplicated, block: B:264:0x050c  */
    /* JADX WARN: Code duplicated, block: B:265:0x0513  */
    /* JADX WARN: Code duplicated, block: B:269:0x0542  */
    /* JADX WARN: Code duplicated, block: B:271:0x054e  */
    /* JADX WARN: Code duplicated, block: B:280:0x0564  */
    /* JADX WARN: Code duplicated, block: B:293:0x057f  */
    /* JADX WARN: Code duplicated, block: B:296:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:298:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:301:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:303:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:305:0x05fd A[LOOP:8: B:304:0x05fb->B:305:0x05fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:308:0x0613  */
    /* JADX WARN: Code duplicated, block: B:310:0x0618  */
    /* JADX WARN: Code duplicated, block: B:312:0x061f  */
    /* JADX WARN: Code duplicated, block: B:314:0x0623  */
    /* JADX WARN: Code duplicated, block: B:315:0x062c  */
    /* JADX WARN: Code duplicated, block: B:317:0x0636  */
    /* JADX WARN: Code duplicated, block: B:328:0x066d  */
    /* JADX WARN: Code duplicated, block: B:333:0x068b  */
    /* JADX WARN: Code duplicated, block: B:335:0x0697  */
    /* JADX WARN: Code duplicated, block: B:342:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:396:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:398:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:400:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:407:0x0802  */
    /* JADX WARN: Code duplicated, block: B:421:0x084f  */
    /* JADX WARN: Code duplicated, block: B:423:0x0860  */
    /* JADX WARN: Code duplicated, block: B:424:0x0864  */
    /* JADX WARN: Code duplicated, block: B:426:0x086f  */
    /* JADX WARN: Code duplicated, block: B:429:0x0879 A[LOOP:6: B:428:0x0877->B:429:0x0879, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:432:0x088a  */
    /* JADX WARN: Code duplicated, block: B:434:0x0895  */
    /* JADX WARN: Code duplicated, block: B:436:0x08a2 A[LOOP:7: B:435:0x08a0->B:436:0x08a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:439:0x08af  */
    /* JADX WARN: Code duplicated, block: B:443:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:455:0x0567 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:434:0x0895, please report this as an issue */
    public fh(String str, jc6 jc6Var, List list, List list2, g42 g42Var, wc1 wc1Var, boolean z) throws Throwable {
        boolean zBooleanValue;
        Locale locale;
        int i;
        Object obj;
        eh ehVar;
        Typeface typeface;
        CharSequence charSequence;
        int i2;
        gb6 gb6Var;
        wc1 wc1Var2;
        ArrayList arrayList;
        int size;
        int i3;
        h42 h42Var;
        ww5 ww5Var;
        ip5 ip5Var;
        int size2;
        int i4;
        int[] iArr;
        int size3;
        int i5;
        int i6;
        int i7;
        int i8;
        int size4;
        ww5 ww5VarC;
        int i9;
        ArrayList arrayList2;
        ww5 ww5Var2;
        int i10;
        int i11;
        int i12;
        int size5;
        int i13;
        boolean z2;
        wc1 wc1Var3;
        gb6 gb6Var2;
        int size6;
        int i14;
        int i15;
        zm zmVar;
        long j;
        long jB;
        int size7;
        int i16;
        zm zmVar2;
        wm wmVar;
        int i17;
        int i18;
        int i19;
        zm zmVar3;
        Object obj2;
        int i20;
        int i21;
        wc1 wc1Var4;
        int i22;
        int i23;
        zm zmVar4;
        Object obj3;
        ww5 ww5Var3;
        long j2;
        long j3;
        int i24;
        long jB2;
        float f;
        float fC;
        long jB3;
        float fC2;
        xn4 xn4Var;
        CharSequence charSequence2;
        xn4 xn4Var2;
        this.a = str;
        this.b = jc6Var;
        this.c = list;
        this.d = list2;
        this.e = g42Var;
        this.f = wc1Var;
        float fA = wc1Var.a();
        lj ljVar = new lj(1);
        ((TextPaint) ljVar).density = fA;
        ljVar.b = d76.b;
        ljVar.c = (byte) 3;
        ljVar.d = yp5.d;
        this.g = ljVar;
        boolean zS = fo2.s(jc6Var);
        ww5 ww5Var4 = jc6Var.a;
        mh4 mh4Var = jc6Var.b;
        byte b = 0;
        if (zS) {
            d45 d45Var = kp1.a;
            d45 d45Var2 = kp1.a;
            uy5 uy5VarJ = (uy5) d45Var2.l;
            if (uy5VarJ == null) {
                if (fp1.d()) {
                    uy5VarJ = d45Var2.j();
                    d45Var2.l = uy5VarJ;
                } else {
                    uy5VarJ = mm7.a;
                }
            }
            zBooleanValue = ((Boolean) uy5VarJ.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.k = zBooleanValue;
        int i25 = mh4Var.b;
        qh3 qh3Var = ww5Var4.k;
        if (i25 == 4) {
            i = 2;
        } else if (i25 == 5) {
            i = 3;
        } else if (i25 == 1) {
            i = 0;
        } else if (i25 == 2) {
            i = 1;
        } else {
            if (i25 != 3 && i25 != 0) {
                lw.r("Invalid TextDirection.");
                throw null;
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((qh3Var == null || (locale = ((ph3) qh3Var.k.get(0)).a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i = 2;
            } else {
                i = 3;
            }
        }
        this.l = i;
        this.m = -1;
        eh ehVar2 = new eh(this, b);
        vb6 vb6Var = mh4Var.i;
        vb6Var = vb6Var == null ? vb6.c : vb6Var;
        ljVar.setFlags(vb6Var.b ? ljVar.getFlags() | 128 : ljVar.getFlags() & (-129));
        int i26 = vb6Var.a;
        if (i26 == 1) {
            ljVar.setFlags(ljVar.getFlags() | 64);
            ljVar.setHinting(0);
        } else if (i26 == 2) {
            ljVar.getFlags();
            ljVar.setHinting(1);
        } else if (i26 == 3) {
            ljVar.getFlags();
            ljVar.setHinting(0);
        } else {
            ljVar.getFlags();
        }
        int size8 = list.size();
        int i27 = 0;
        while (true) {
            if (i27 >= size8) {
                obj = null;
                break;
            }
            obj = list.get(i27);
            if (((zm) obj).a instanceof ww5) {
                break;
            } else {
                i27++;
            }
        }
        boolean z3 = obj != null;
        long j4 = ww5Var4.b;
        k52 k52Var = ww5Var4.c;
        i52 i52Var = ww5Var4.d;
        String str2 = ww5Var4.g;
        qh3 qh3Var2 = ww5Var4.k;
        db6 db6Var = ww5Var4.a;
        eb6 eb6Var = ww5Var4.j;
        long j5 = ww5Var4.h;
        long jB4 = qc6.b(j4);
        boolean z4 = z3;
        if (rc6.a(jB4, 4294967296L)) {
            ljVar.setTextSize(wc1Var.J0(j4));
        } else if (rc6.a(jB4, 8589934592L)) {
            ljVar.setTextSize(qc6.c(j4) * ljVar.getTextSize());
        }
        h42 h42Var2 = ww5Var4.f;
        if (h42Var2 == null && i52Var == null && k52Var == null) {
            ehVar = ehVar2;
        } else {
            k52 k52Var2 = k52Var == null ? k52.m : k52Var;
            int i28 = i52Var != null ? i52Var.a : 0;
            j52 j52Var = ww5Var4.e;
            int i29 = j52Var != null ? j52Var.a : 65535;
            ehVar = ehVar2;
            fh fhVar = (fh) ehVar.l;
            uk6 uk6VarB = ((i42) fhVar.e).b(h42Var2, k52Var2, i28, i29);
            if (uk6VarB instanceof uk6) {
                Object obj4 = uk6VarB.k;
                obj4.getClass();
                typeface = (Typeface) obj4;
            } else {
                os5 os5Var = new os5(uk6VarB, fhVar.j);
                fhVar.j = os5Var;
                Object obj5 = os5Var.c;
                obj5.getClass();
                typeface = (Typeface) obj5;
            }
            ljVar.setTypeface(typeface);
        }
        if (qh3Var2 != null) {
            qh3 qh3Var3 = qh3.m;
            if (!qh3Var2.equals(vn4.a.w())) {
                ArrayList arrayList3 = new ArrayList(js0.p0(qh3Var2, 10));
                Iterator it = qh3Var2.k.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((ph3) it.next()).a);
                }
                Locale[] localeArr = (Locale[]) arrayList3.toArray(new Locale[0]);
                ljVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
            }
        }
        if (str2 != null && !str2.equals("")) {
            ljVar.setFontFeatureSettings(str2);
        }
        if (eb6Var != null && !eb6Var.equals(eb6.c)) {
            ljVar.setTextScaleX(ljVar.getTextScaleX() * eb6Var.a);
            ljVar.setTextSkewX(ljVar.getTextSkewX() + eb6Var.b);
        }
        ljVar.d(db6Var.a());
        ljVar.c(db6Var.b(), 9205357640488583168L, db6Var.c());
        ljVar.f(ww5Var4.n);
        ljVar.g(ww5Var4.m);
        ljVar.e(ww5Var4.p);
        if (rc6.a(qc6.b(j5), 4294967296L) && qc6.c(j5) != 0.0f) {
            float textScaleX = ljVar.getTextScaleX() * ljVar.getTextSize();
            float fJ0 = wc1Var.J0(j5);
            if (textScaleX != 0.0f) {
                ljVar.setLetterSpacing(fJ0 / textScaleX);
            }
        } else if (rc6.a(qc6.b(j5), 8589934592L)) {
            ljVar.setLetterSpacing(qc6.c(j5));
        }
        long j6 = ww5Var4.l;
        w10 w10Var = ww5Var4.i;
        boolean z5 = z4 && rc6.a(qc6.b(j5), 4294967296L) && qc6.c(j5) != 0.0f;
        long j7 = ps0.g;
        boolean z6 = (pl6.a(j6, j7) || pl6.a(j6, ps0.f)) ? false : true;
        boolean z7 = (w10Var == null || Float.compare(w10Var.a, 0.0f) == 0) ? false : true;
        ww5 ww5Var5 = (z5 || z6 || z7) ? new ww5(0L, 0L, (k52) null, (i52) null, (j52) null, (h42) null, (String) null, z5 ? j5 : qc6.c, z7 ? w10Var : null, (eb6) null, (qh3) null, z6 ? j6 : j7, (d76) null, (yp5) null, 63103) : null;
        List list3 = this.c;
        if (ww5Var5 != null) {
            int size9 = list3.size() + 1;
            ArrayList arrayList4 = new ArrayList(size9);
            int i30 = 0;
            while (i30 < size9) {
                arrayList4.add(i30 == 0 ? new zm(0, this.a.length(), ww5Var5) : (zm) this.c.get(i30 - 1));
                i30++;
            }
            list3 = arrayList4;
        }
        String str3 = this.a;
        float textSize = this.g.getTextSize();
        jc6 jc6Var2 = this.b;
        List list4 = this.d;
        wc1 wc1Var5 = this.f;
        boolean z8 = this.k;
        String str4 = this.a;
        if (this.m == -1) {
            this.m = (str4.length() > 512 || j06.g0(str4, '\n')) ? 1 : 0;
        }
        ch chVar = dh.a;
        if (z8 && fp1.d()) {
            po4 po4Var = jc6Var2.c;
            vp1 vp1Var = (po4Var == null || (xn4Var2 = po4Var.b) == null) ? null : new vp1(xn4Var2.b);
            CharSequence charSequenceG = fp1.a().g(0, str3.length(), (vp1Var != null && vp1Var.a == 2) ? 1 : 0, str3);
            charSequenceG.getClass();
            charSequence = charSequenceG;
        } else {
            charSequence = str3;
        }
        if (!list3.isEmpty() || !list4.isEmpty() || !qp2.o(jc6Var2.b.d, gb6.c) || (jc6Var2.b.c & 1095216660480L) != 0) {
            charSequence2 = charSequence;
            Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
            ww5 ww5Var6 = jc6Var2.a;
            mh4 mh4Var2 = jc6Var2.b;
            if (qp2.o(ww5Var6.m, d76.c)) {
                spannableString.setSpan(dh.a, 0, str3.length(), 33);
            }
            po4 po4Var2 = jc6Var2.c;
            if (((po4Var2 == null || (xn4Var = po4Var2.b) == null) ? false : xn4Var.a) && mh4Var2.f == null) {
                float fG = hq2.G(mh4Var2.c, textSize, wc1Var5);
                if (!Float.isNaN(fG)) {
                    spannableString.setSpan(new he3(fG), 0, spannableString.length(), 33);
                }
            } else {
                le3 le3Var = mh4Var2.f;
                le3Var = le3Var == null ? le3.d : le3Var;
                float fG2 = hq2.G(mh4Var2.c, textSize, wc1Var5);
                if (!Float.isNaN(fG2)) {
                    int length = (spannableString.length() == 0 || j06.p0(spannableString) == '\n') ? spannableString.length() + 1 : spannableString.length();
                    int i31 = le3Var.b;
                    i2 = 0;
                    spannableString.setSpan(new me3(fG2, length, (i31 & 1) > 0, (i31 & 16) > 0, le3Var.a, le3Var.c), 0, spannableString.length(), 33);
                }
                gb6Var = mh4Var2.d;
                if (gb6Var != null) {
                    j2 = gb6Var.a;
                    j3 = gb6Var.b;
                    i24 = i2;
                    if ((!qc6.a(j2, vp2.l(i24)) && qc6.a(j3, vp2.l(i24))) || (j2 & 1095216660480L) == r13 || (j3 & 1095216660480L) == 0) {
                        wc1Var2 = wc1Var5;
                    } else {
                        jB2 = qc6.b(j2);
                        if (rc6.a(jB2, 4294967296L)) {
                            wc1Var2 = wc1Var5;
                            f = textSize;
                            fC = wc1Var2.J0(j2);
                        } else {
                            f = textSize;
                            wc1Var2 = wc1Var5;
                            if (rc6.a(jB2, 8589934592L)) {
                                fC = qc6.c(j2) * f;
                            } else {
                                fC = 0.0f;
                            }
                        }
                        jB3 = qc6.b(j3);
                        if (rc6.a(jB3, 4294967296L)) {
                            fC2 = wc1Var2.J0(j3);
                        } else if (rc6.a(jB3, 8589934592L)) {
                            fC2 = qc6.c(j3) * f;
                        } else {
                            fC2 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                    }
                } else {
                    wc1Var2 = wc1Var5;
                }
                arrayList = new ArrayList(list3.size());
                size = list3.size();
                for (i3 = 0; i3 < size; i3++) {
                    zmVar4 = (zm) list3.get(i3);
                    obj3 = zmVar4.a;
                    if (obj3 instanceof ww5) {
                        ww5Var3 = (ww5) obj3;
                        if (ww5Var3.f == null || ww5Var3.d != null || ww5Var3.c != null || ((ww5) obj3).e != null) {
                            arrayList.add(zmVar4);
                        }
                    }
                }
                h42Var = ww5Var6.f;
                if (h42Var != null && ww5Var6.d == null && ww5Var6.c == null && ww5Var6.e == null) {
                    ww5Var = null;
                } else {
                    ww5Var = new ww5(0L, 0L, ww5Var6.c, ww5Var6.d, ww5Var6.e, h42Var, (String) null, 0L, (w10) null, (eb6) null, (qh3) null, 0L, (d76) null, (yp5) null, 65475);
                }
                ip5Var = new ip5(spannableString, ehVar, (byte) 3);
                if (arrayList.size() <= 1) {
                    size2 = arrayList.size();
                    i4 = size2 * 2;
                    iArr = new int[i4];
                    size3 = arrayList.size();
                    for (i5 = 0; i5 < size3; i5++) {
                        zm zmVar5 = (zm) arrayList.get(i5);
                        iArr[i5] = zmVar5.b;
                        iArr[i5 + size2] = zmVar5.c;
                    }
                    if (i4 > 1) {
                        Arrays.sort(iArr);
                    }
                    if (i4 != 0) {
                        zu3.n("Array is empty.");
                        throw null;
                    }
                    i6 = iArr[0];
                    i7 = 0;
                    while (i7 < i4) {
                        i8 = iArr[i7];
                        if (i8 == i6) {
                            arrayList2 = arrayList;
                            ww5Var2 = ww5Var;
                            i10 = i4;
                        } else {
                            size4 = arrayList.size();
                            ww5VarC = ww5Var;
                            i9 = 0;
                            while (i9 < size4) {
                                ArrayList arrayList5 = arrayList;
                                zm zmVar6 = (zm) arrayList.get(i9);
                                ww5 ww5Var7 = ww5Var;
                                i11 = zmVar6.b;
                                int i32 = i4;
                                i12 = zmVar6.c;
                                if (i11 == i12 && bn.b(i6, i8, i11, i12)) {
                                    ww5 ww5Var8 = (ww5) zmVar6.a;
                                    ww5VarC = ww5VarC == null ? ww5Var8 : ww5VarC.c(ww5Var8);
                                }
                                i9++;
                                arrayList = arrayList5;
                                ww5Var = ww5Var7;
                                i4 = i32;
                            }
                            arrayList2 = arrayList;
                            ww5Var2 = ww5Var;
                            i10 = i4;
                            if (ww5VarC != null) {
                                ip5Var.f(ww5VarC, Integer.valueOf(i6), Integer.valueOf(i8));
                            }
                            i6 = i8;
                        }
                        i7++;
                        arrayList = arrayList2;
                        ww5Var = ww5Var2;
                        i4 = i10;
                    }
                } else if (!arrayList.isEmpty()) {
                    ww5 ww5Var9 = (ww5) ((zm) arrayList.get(0)).a;
                    ip5Var.f(ww5Var != null ? ww5Var.c(ww5Var9) : ww5Var9, Integer.valueOf(((zm) arrayList.get(0)).b), Integer.valueOf(((zm) arrayList.get(0)).c));
                }
                size5 = list3.size();
                i13 = 0;
                z2 = false;
                while (i13 < size5) {
                    zmVar3 = (zm) list3.get(i13);
                    obj2 = zmVar3.a;
                    if (obj2 instanceof ww5) {
                        i22 = zmVar3.b;
                        int i33 = zmVar3.c;
                        if (i22 >= 0 || i22 >= spannableString.length() || i33 <= i22 || i33 > spannableString.length()) {
                            i20 = size5;
                            i21 = i13;
                            z2 = z2;
                            wc1Var4 = wc1Var2;
                        } else {
                            ww5 ww5Var10 = (ww5) obj2;
                            i20 = size5;
                            i21 = i13;
                            long j8 = ww5Var10.h;
                            w10 w10Var2 = ww5Var10.i;
                            db6 db6Var2 = ww5Var10.a;
                            if (w10Var2 != null) {
                                spannableString.setSpan(new x10(w10Var2.a), i22, i33, 33);
                            }
                            hq2.H(spannableString, db6Var2.a(), i22, i33);
                            ed0 ed0VarB = db6Var2.b();
                            float fC3 = db6Var2.c();
                            if (ed0VarB != null) {
                                if (ed0VarB instanceof lw5) {
                                    hq2.H(spannableString, ((lw5) ed0VarB).a, i22, i33);
                                } else {
                                    spannableString.setSpan(new xp5((wp5) ed0VarB, fC3), i22, i33, 33);
                                }
                            }
                            d76 d76Var = ww5Var10.m;
                            if (d76Var != null) {
                                int i34 = d76Var.a;
                                e76 e76Var = new e76((i34 | 1) == i34, (i34 | 2) == i34);
                                i23 = 33;
                                spannableString.setSpan(e76Var, i22, i33, 33);
                            } else {
                                i23 = 33;
                            }
                            wc1Var4 = wc1Var2;
                            hq2.I(spannableString, ww5Var10.b, wc1Var4, i22, i33);
                            String str5 = ww5Var10.g;
                            if (str5 != null) {
                                spannableString.setSpan(new k42(str5, (byte) 0), i22, i33, i23);
                            }
                            eb6 eb6Var2 = ww5Var10.j;
                            if (eb6Var2 != null) {
                                spannableString.setSpan(new ScaleXSpan(eb6Var2.a), i22, i33, i23);
                                spannableString.setSpan(new vt5(eb6Var2.b), i22, i33, i23);
                            }
                            qh3 qh3Var4 = ww5Var10.k;
                            if (qh3Var4 != null) {
                                spannableString.setSpan(zp8.a(qh3Var4), i22, i33, i23);
                            }
                            long j9 = ww5Var10.l;
                            if (j9 != 16) {
                                spannableString.setSpan(new BackgroundColorSpan(rl3.X(j9)), i22, i33, i23);
                            }
                            yp5 yp5Var = ww5Var10.n;
                            if (yp5Var != null) {
                                long j10 = yp5Var.b;
                                int iX = rl3.X(yp5Var.a);
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                                float f2 = yp5Var.c;
                                aq5 aq5Var = new aq5(iX, fIntBitsToFloat, fIntBitsToFloat2, f2 == 0.0f ? Float.MIN_VALUE : f2);
                                i23 = 33;
                                spannableString.setSpan(aq5Var, i22, i33, 33);
                            }
                            an1 an1Var = ww5Var10.p;
                            if (an1Var != null) {
                                spannableString.setSpan(new bn1(an1Var), i22, i33, i23);
                            }
                            z2 = (rc6.a(qc6.b(j8), 4294967296L) || rc6.a(qc6.b(j8), 8589934592L)) ? true : z2;
                        }
                        z2 = z2;
                    } else {
                        i20 = size5;
                        i21 = i13;
                        z2 = z2;
                        wc1Var4 = wc1Var2;
                        z2 = z2;
                    }
                    i13 = i21 + 1;
                    size5 = i20;
                    wc1Var2 = wc1Var4;
                }
                wc1Var3 = wc1Var2;
                if (z2) {
                    size7 = list3.size();
                    i16 = 0;
                    while (i16 < size7) {
                        zmVar2 = (zm) list3.get(i16);
                        wmVar = (wm) zmVar2.a;
                        if (wmVar instanceof ww5) {
                            i19 = zmVar2.b;
                            int i35 = zmVar2.c;
                            if (i19 >= 0 || i19 >= spannableString.length() || i35 <= i19 || i35 > spannableString.length()) {
                                i17 = size7;
                                i18 = i16;
                            } else {
                                long j11 = ((ww5) wmVar).h;
                                long jB5 = qc6.b(j11);
                                i17 = size7;
                                i18 = i16;
                                Object xc3Var = rc6.a(jB5, 4294967296L) ? new xc3(wc1Var3.J0(j11)) : rc6.a(jB5, 8589934592L) ? new wc3(qc6.c(j11)) : null;
                                if (xc3Var != null) {
                                    spannableString.setSpan(xc3Var, i19, i35, 33);
                                }
                            }
                        } else {
                            i17 = size7;
                            i18 = i16;
                        }
                        i16 = i18 + 1;
                        size7 = i17;
                    }
                }
                gb6Var2 = mh4Var2.d;
                if (gb6Var2 != null) {
                    j = gb6Var2.a;
                    jB = qc6.b(j);
                    if (rc6.a(jB, 4294967296L)) {
                        wc1Var3.J0(j);
                    } else if (rc6.a(jB, 8589934592L)) {
                        qc6.c(j);
                    }
                }
                size6 = list3.size();
                for (i14 = 0; i14 < size6; i14++) {
                    Object obj6 = ((zm) list3.get(i14)).a;
                }
                charSequence2 = spannableString;
                if (list4.size() > 0) {
                    zmVar = (zm) list4.get(0);
                    if (zmVar.a == null) {
                        zu3.c();
                        throw null;
                    }
                    for (Object obj7 : spannableString.getSpans(zmVar.b, zmVar.c, sk6.class)) {
                        spannableString.removeSpan((sk6) obj7);
                    }
                    throw null;
                }
            }
            i2 = 0;
            gb6Var = mh4Var2.d;
            if (gb6Var != null) {
                j2 = gb6Var.a;
                j3 = gb6Var.b;
                i24 = i2;
                if (!qc6.a(j2, vp2.l(i24))) {
                    jB2 = qc6.b(j2);
                    if (rc6.a(jB2, 4294967296L)) {
                        wc1Var2 = wc1Var5;
                        f = textSize;
                        fC = wc1Var2.J0(j2);
                    } else {
                        f = textSize;
                        wc1Var2 = wc1Var5;
                        if (rc6.a(jB2, 8589934592L)) {
                            fC = qc6.c(j2) * f;
                        } else {
                            fC = 0.0f;
                        }
                    }
                    jB3 = qc6.b(j3);
                    if (rc6.a(jB3, 4294967296L)) {
                        fC2 = wc1Var2.J0(j3);
                    } else if (rc6.a(jB3, 8589934592L)) {
                        fC2 = qc6.c(j3) * f;
                    } else {
                        fC2 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                } else {
                    jB2 = qc6.b(j2);
                    if (rc6.a(jB2, 4294967296L)) {
                        wc1Var2 = wc1Var5;
                        f = textSize;
                        fC = wc1Var2.J0(j2);
                    } else {
                        f = textSize;
                        wc1Var2 = wc1Var5;
                        if (rc6.a(jB2, 8589934592L)) {
                            fC = qc6.c(j2) * f;
                        } else {
                            fC = 0.0f;
                        }
                    }
                    jB3 = qc6.b(j3);
                    if (rc6.a(jB3, 4294967296L)) {
                        fC2 = wc1Var2.J0(j3);
                    } else if (rc6.a(jB3, 8589934592L)) {
                        fC2 = qc6.c(j3) * f;
                    } else {
                        fC2 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                }
            } else {
                wc1Var2 = wc1Var5;
            }
            arrayList = new ArrayList(list3.size());
            size = list3.size();
            while (i3 < size) {
                zmVar4 = (zm) list3.get(i3);
                obj3 = zmVar4.a;
                if (obj3 instanceof ww5) {
                    ww5Var3 = (ww5) obj3;
                    if (ww5Var3.f == null) {
                        arrayList.add(zmVar4);
                    } else {
                        arrayList.add(zmVar4);
                    }
                }
            }
            h42Var = ww5Var6.f;
            if (h42Var != null) {
                ww5Var = new ww5(0L, 0L, ww5Var6.c, ww5Var6.d, ww5Var6.e, h42Var, (String) null, 0L, (w10) null, (eb6) null, (qh3) null, 0L, (d76) null, (yp5) null, 65475);
            } else {
                ww5Var = new ww5(0L, 0L, ww5Var6.c, ww5Var6.d, ww5Var6.e, h42Var, (String) null, 0L, (w10) null, (eb6) null, (qh3) null, 0L, (d76) null, (yp5) null, 65475);
            }
            ip5Var = new ip5(spannableString, ehVar, (byte) 3);
            if (arrayList.size() <= 1) {
                size2 = arrayList.size();
                i4 = size2 * 2;
                iArr = new int[i4];
                size3 = arrayList.size();
                while (i5 < size3) {
                    zm zmVar7 = (zm) arrayList.get(i5);
                    iArr[i5] = zmVar7.b;
                    iArr[i5 + size2] = zmVar7.c;
                }
                if (i4 > 1) {
                    Arrays.sort(iArr);
                }
                if (i4 != 0) {
                    zu3.n("Array is empty.");
                    throw null;
                }
                i6 = iArr[0];
                i7 = 0;
                while (i7 < i4) {
                    i8 = iArr[i7];
                    if (i8 == i6) {
                        arrayList2 = arrayList;
                        ww5Var2 = ww5Var;
                        i10 = i4;
                    } else {
                        size4 = arrayList.size();
                        ww5VarC = ww5Var;
                        i9 = 0;
                        while (i9 < size4) {
                            ArrayList arrayList6 = arrayList;
                            zm zmVar8 = (zm) arrayList.get(i9);
                            ww5 ww5Var11 = ww5Var;
                            i11 = zmVar8.b;
                            int i36 = i4;
                            i12 = zmVar8.c;
                            if (i11 == i12) {
                            }
                            i9++;
                            arrayList = arrayList6;
                            ww5Var = ww5Var11;
                            i4 = i36;
                        }
                        arrayList2 = arrayList;
                        ww5Var2 = ww5Var;
                        i10 = i4;
                        if (ww5VarC != null) {
                            ip5Var.f(ww5VarC, Integer.valueOf(i6), Integer.valueOf(i8));
                        }
                        i6 = i8;
                    }
                    i7++;
                    arrayList = arrayList2;
                    ww5Var = ww5Var2;
                    i4 = i10;
                }
            } else if (!arrayList.isEmpty()) {
                ww5 ww5Var12 = (ww5) ((zm) arrayList.get(0)).a;
                ip5Var.f(ww5Var != null ? ww5Var.c(ww5Var12) : ww5Var12, Integer.valueOf(((zm) arrayList.get(0)).b), Integer.valueOf(((zm) arrayList.get(0)).c));
            }
            size5 = list3.size();
            i13 = 0;
            z2 = false;
            while (i13 < size5) {
                zmVar3 = (zm) list3.get(i13);
                obj2 = zmVar3.a;
                if (obj2 instanceof ww5) {
                    i22 = zmVar3.b;
                    int i37 = zmVar3.c;
                    if (i22 >= 0) {
                        i20 = size5;
                        i21 = i13;
                        z2 = z2;
                        wc1Var4 = wc1Var2;
                        z2 = z2;
                    } else {
                        i20 = size5;
                        i21 = i13;
                        z2 = z2;
                        wc1Var4 = wc1Var2;
                        z2 = z2;
                    }
                } else {
                    i20 = size5;
                    i21 = i13;
                    z2 = z2;
                    wc1Var4 = wc1Var2;
                    z2 = z2;
                }
                i13 = i21 + 1;
                size5 = i20;
                wc1Var2 = wc1Var4;
            }
            wc1Var3 = wc1Var2;
            if (z2) {
                size7 = list3.size();
                i16 = 0;
                while (i16 < size7) {
                    zmVar2 = (zm) list3.get(i16);
                    wmVar = (wm) zmVar2.a;
                    if (wmVar instanceof ww5) {
                        i19 = zmVar2.b;
                        int i38 = zmVar2.c;
                        if (i19 >= 0) {
                            i17 = size7;
                            i18 = i16;
                        } else {
                            i17 = size7;
                            i18 = i16;
                        }
                    } else {
                        i17 = size7;
                        i18 = i16;
                    }
                    i16 = i18 + 1;
                    size7 = i17;
                }
            }
            gb6Var2 = mh4Var2.d;
            if (gb6Var2 != null) {
                j = gb6Var2.a;
                jB = qc6.b(j);
                if (rc6.a(jB, 4294967296L)) {
                    wc1Var3.J0(j);
                } else if (rc6.a(jB, 8589934592L)) {
                    qc6.c(j);
                }
            }
            size6 = list3.size();
            while (i14 < size6) {
                Object obj8 = ((zm) list3.get(i14)).a;
            }
            charSequence2 = spannableString;
            if (list4.size() > 0) {
                zmVar = (zm) list4.get(0);
                if (zmVar.a == null) {
                    zu3.c();
                    throw null;
                }
                while (i15 < r1) {
                    spannableString.removeSpan((sk6) obj7);
                }
                throw null;
            }
        }
        charSequence2 = charSequence;
        this.h = charSequence2;
        this.i = new u53(charSequence2, this.g, this.l);
    }

    @Override // com.aibrowser.runtime.kh4
    public final boolean a() {
        os5 os5Var = this.j;
        if (os5Var != null ? os5Var.h() : false) {
            return true;
        }
        if (!this.k && fo2.s(this.b)) {
            d45 d45Var = kp1.a;
            d45 d45Var2 = kp1.a;
            uy5 uy5VarJ = (uy5) d45Var2.l;
            if (uy5VarJ == null) {
                if (fp1.d()) {
                    uy5VarJ = d45Var2.j();
                    d45Var2.l = uy5VarJ;
                } else {
                    uy5VarJ = mm7.a;
                }
            }
            if (((Boolean) uy5VarJ.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.kh4
    public final float b() {
        u53 u53Var = this.i;
        float f = u53Var.e;
        TextPaint textPaint = u53Var.b;
        if (!Float.isNaN(f)) {
            return u53Var.e;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = u53Var.a;
        lineInstance.setText(new ao0(charSequence.length(), charSequence));
        PriorityQueue priorityQueue = new PriorityQueue(10, y75.G);
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new yn2(i, next, 1));
            } else {
                yn2 yn2Var = (yn2) priorityQueue.peek();
                if (yn2Var != null && yn2Var.l - yn2Var.k < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new yn2(i, next, 1));
                }
            }
            i = next;
        }
        float desiredWidth = 0.0f;
        if (!priorityQueue.isEmpty()) {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                zu3.r();
                return 0.0f;
            }
            yn2 yn2Var2 = (yn2) it.next();
            desiredWidth = Layout.getDesiredWidth(u53Var.b(), yn2Var2.k, yn2Var2.l, textPaint);
            while (it.hasNext()) {
                yn2 yn2Var3 = (yn2) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(u53Var.b(), yn2Var3.k, yn2Var3.l, textPaint));
            }
        }
        u53Var.e = desiredWidth;
        return desiredWidth;
    }

    @Override // com.aibrowser.runtime.kh4
    public final float c() {
        return this.i.c();
    }

    public final CharSequence d() {
        return this.h;
    }

    public final u53 e() {
        return this.i;
    }

    public final jc6 f() {
        return this.b;
    }

    public final int g() {
        return this.l;
    }

    public final lj h() {
        return this.g;
    }
}
