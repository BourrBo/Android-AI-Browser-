package com.aibrowser.runtime;

import android.graphics.Path;
import android.graphics.RectF;
import android.util.Log;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wd4 extends ya4 implements ee4 {
    public final p94 t;
    public mh0 u;
    public mh0 v;
    public boolean w;
    public boolean x;
    public final HashSet y;

    /* JADX WARN: Code duplicated, block: B:149:0x0508  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public wd4(ga4 ga4Var, ci6 ci6Var) throws IOException {
        int i;
        this.y = new HashSet();
        vh0 vh0Var = this.k;
        lc lcVar = new lc();
        new HashSet();
        lcVar.k = ci6Var;
        String name = ci6Var.getName();
        y36 y36Var = ci6Var.n;
        p14 p14Var = (p14) ci6Var.D("OS/2");
        if (p14Var == null) {
            lw.u(ps4.k("os2 table is missing in font ", name));
            throw null;
        }
        or4 or4Var = (or4) ci6Var.D("post");
        if (or4Var == null) {
            lw.u(ps4.k("post table is missing in font ", name));
            throw null;
        }
        za4 za4Var = new za4();
        ci0 ci0VarF0 = name != null ? ci0.f0(name) : null;
        ci0 ci0Var = ci0.U1;
        vh0 vh0Var2 = za4Var.k;
        vh0Var2.z0(ci0Var, ci0VarF0);
        gg2 gg2Var = (gg2) ci6Var.D("hhea");
        boolean z = true;
        za4Var.i(1, or4Var.h > 0 || gg2Var.h == 1);
        Map.Entry entry = null;
        za4Var.i(64, (p14Var.k & 513) != 0);
        int i2 = p14Var.i;
        char c = 4;
        if (i2 == 1) {
            i = 2;
            za4Var.i(i, z);
        } else if (i2 == 7) {
            z = true;
            i = 2;
            za4Var.i(i, z);
        } else if (i2 == 10) {
            z = true;
            za4Var.i(8, true);
        } else if (i2 == 3 || i2 == 4 || i2 == 5) {
            i = 2;
            z = true;
            za4Var.i(i, z);
        } else {
            z = true;
        }
        vh0Var2.x0(ci0.V1, p14Var.g);
        za4Var.i(4, z);
        za4Var.i(32, false);
        vh0Var2.x0(ci0.A2, or4Var.g);
        ee2 ee2VarB = ci6Var.b();
        vc4 vc4Var = new vc4();
        float f = 1000.0f / ee2VarB.f;
        vc4Var.k(ee2VarB.g * f);
        vc4Var.l(ee2VarB.h * f);
        vc4Var.n(ee2VarB.i * f);
        vc4Var.o(ee2VarB.j * f);
        vh0Var2.z0(ci0.N1, vc4Var.k);
        vh0Var2.x0(ci0.F, gg2Var.f * f);
        vh0Var2.x0(ci0.e1, gg2Var.g * f);
        if (p14Var.f >= 1.2d) {
            float f2 = p14Var.q * f;
            vh0Var2.x0(ci0.o0, f2);
            za4Var.l = f2;
            vh0Var2.x0(ci0.q5, p14Var.p * f);
        } else {
            Path pathW = ci6Var.w(hy5.n);
            if (pathW != null) {
                RectF rectF = new RectF();
                pathW.computeBounds(rectF, true);
                float fRound = Math.round(rectF.bottom) * f;
                vh0Var2.x0(ci0.o0, fRound);
                za4Var.l = fRound;
            } else {
                float f3 = (p14Var.l + p14Var.m) * f;
                vh0Var2.x0(ci0.o0, f3);
                za4Var.l = f3;
            }
            Path pathW2 = ci6Var.w("x");
            if (pathW2 != null) {
                RectF rectF2 = new RectF();
                pathW2.computeBounds(rectF2, true);
                vh0Var2.x0(ci0.q5, Math.round(rectF2.bottom) * f);
            } else {
                vh0Var2.x0(ci0.q5, (p14Var.l / 2.0f) * f);
            }
        }
        vh0Var2.x0(ci0.H4, za4Var.d().i() * 0.13f);
        if (((p14) ci6Var.D("OS/2")) != null) {
            short s = ((p14) ci6Var.D("OS/2")).h;
            if ((s & 15) == 2 || (s & 512) == 512) {
                lw.u("This font does not permit embedding");
                throw null;
            }
        }
        InputStream inputStreamB = y36Var.b();
        byte[] bArr = new byte[4];
        inputStreamB.mark(4);
        if (inputStreamB.read(bArr) == 4 && new String(bArr).equals("ttcf")) {
            inputStreamB.close();
            lw.u("Full embedding of TrueType font collections not supported");
            throw null;
        }
        if (inputStreamB.markSupported()) {
            inputStreamB.reset();
        } else {
            inputStreamB.close();
            inputStreamB = y36Var.b();
        }
        id4 id4Var = new id4(ga4Var, inputStreamB, ci0.K1);
        ki0 ki0Var = (ki0) id4Var.l;
        ci0 ci0Var2 = ci0.N2;
        long jD = y36Var.d();
        ki0Var.getClass();
        ki0Var.z0(ci0Var2, bi0.j0(jD));
        vh0Var2.A0(ci0.R1, id4Var);
        ci0 ci0Var3 = ci0.P;
        vh0Var.B0(ci0Var3, ci6Var.getName());
        ci6Var.H(true);
        lcVar.l = ci6Var.J(true);
        lcVar.m = ga4Var;
        lcVar.o = vh0Var;
        lcVar.n = this;
        ci0 ci0Var4 = ci0.M4;
        vh0Var.z0(ci0Var4, ci0.a5);
        vh0Var.B0(ci0Var3, za4Var.f());
        vh0Var.z0(ci0.x1, ci0.p2);
        vh0 vh0Var3 = new vh0();
        vh0Var3.z0(ci0.Z4, ci0.M1);
        vh0Var3.z0(ci0Var4, ci0.x0);
        vh0Var3.B0(ci0Var3, za4Var.f());
        vh0 vh0Var4 = new vh0();
        vh0Var4.D0(ci0.j4, "Adobe");
        vh0Var4.D0(ci0.I3, "Identity");
        vh0Var4.y0(ci0.N4, 0);
        vh0Var3.z0(ci0.z0, vh0Var4);
        vh0Var3.z0(ci0.O1, vh0Var2);
        int iX = ci6Var.x();
        int i3 = iX * 2;
        int[] iArr = new int[i3];
        hg2 hg2Var = (hg2) ci6Var.D("hmtx");
        for (int i4 = 0; i4 < iX; i4++) {
            int i5 = i4 * 2;
            iArr[i5] = i4;
            iArr[i5 + 1] = hg2Var.b(i4);
        }
        ci0 ci0Var5 = ci0.k5;
        if (i3 < 2) {
            lw.n("length of widths must be >= 2");
            throw null;
        }
        float f4 = 1000.0f / ci6Var.b().f;
        long j = iArr[0];
        long jRound = Math.round(iArr[1] * f4);
        rh0 rh0Var = new rh0();
        rh0 rh0Var2 = new rh0();
        rh0Var2.f0(bi0.j0(j));
        long j2 = jRound;
        int i6 = 2;
        int i7 = 1;
        while (i6 < i3 - 1) {
            char c2 = c;
            float f5 = f4;
            long j3 = iArr[i6];
            int[] iArr2 = iArr;
            long j4 = j;
            long jRound2 = Math.round(iArr[i6 + 1] * f5);
            int iX2 = ps4.x(i7);
            if (iX2 == 0) {
                long j5 = j4 + 1;
                if (j3 == j5 && jRound2 == j2) {
                    i7 = 3;
                } else if (j3 == j5) {
                    rh0Var = new rh0();
                    rh0Var.f0(bi0.j0(j2));
                    i7 = 2;
                } else {
                    rh0Var = new rh0();
                    rh0Var.f0(bi0.j0(j2));
                    rh0Var2.f0(rh0Var);
                    rh0Var2.f0(bi0.j0(j3));
                }
            } else if (iX2 == 1) {
                long j6 = j4 + 1;
                if (j3 == j6 && jRound2 == j2) {
                    rh0Var2.f0(rh0Var);
                    rh0Var2.f0(bi0.j0(j4));
                    i7 = 3;
                } else if (j3 == j6) {
                    rh0Var.f0(bi0.j0(j2));
                } else {
                    rh0Var.f0(bi0.j0(j2));
                    rh0Var2.f0(rh0Var);
                    rh0Var2.f0(bi0.j0(j3));
                    i7 = 1;
                }
            } else if (iX2 == 2 && (j3 != j4 + 1 || jRound2 != j2)) {
                rh0Var2.f0(bi0.j0(j4));
                rh0Var2.f0(bi0.j0(j2));
                rh0Var2.f0(bi0.j0(j3));
                i7 = 1;
            }
            i6 += 2;
            j2 = jRound2;
            j = j3;
            c = c2;
            iArr = iArr2;
            f4 = f5;
        }
        long j7 = j;
        int iX3 = ps4.x(i7);
        if (iX3 == 0) {
            rh0 rh0Var3 = new rh0();
            rh0Var3.f0(bi0.j0(j2));
            rh0Var2.f0(rh0Var3);
        } else if (iX3 == 1) {
            rh0Var.f0(bi0.j0(j2));
            rh0Var2.f0(rh0Var);
        } else if (iX3 == 2) {
            rh0Var2.f0(bi0.j0(j7));
            rh0Var2.f0(bi0.j0(j2));
        }
        vh0Var3.z0(ci0Var5, rh0Var2);
        vh0Var3.z0(ci0.y0, ci0.o2);
        lcVar.p = vh0Var3;
        rh0 rh0Var4 = new rh0();
        rh0Var4.f0(vh0Var3);
        vh0Var.z0(ci0.d1, rh0Var4);
        ga4 ga4Var2 = (ga4) lcVar.m;
        TreeMap treeMap = new TreeMap();
        int i8 = ((ul3) ((ci6) lcVar.k).D("maxp")).f;
        boolean z2 = false;
        for (int i9 = 1; i9 <= i8; i9++) {
            ArrayList arrayListA = ((sr0) lcVar.l).a(i9);
            if (arrayListA != null) {
                int iIntValue = ((Integer) arrayListA.get(0)).intValue();
                z2 = iIntValue > 65535 ? true : z2;
                String str = new String(new int[]{iIntValue}, 0, 1);
                if (i9 < 0 || i9 > 65535) {
                    lw.n("CID is not valid");
                    throw null;
                }
                if (str.isEmpty()) {
                    lw.n("Text is null or empty");
                    throw null;
                }
                treeMap.put(Integer.valueOf(i9), str);
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, go0.a));
        bufferedWriter.write("/CIDInit /ProcSet findresource begin");
        bufferedWriter.write(10);
        bufferedWriter.write("12 dict begin\n");
        bufferedWriter.write(10);
        bufferedWriter.write("begincmap");
        bufferedWriter.write(10);
        bufferedWriter.write("/CIDSystemInfo");
        bufferedWriter.write(10);
        bufferedWriter.write("<< /Registry (Adobe)");
        bufferedWriter.write(10);
        bufferedWriter.write("/Ordering (UCS)");
        bufferedWriter.write(10);
        bufferedWriter.write("/Supplement 0");
        bufferedWriter.write(10);
        bufferedWriter.write(">> def\n");
        bufferedWriter.write(10);
        bufferedWriter.write("/CMapName /Adobe-Identity-UCS def");
        bufferedWriter.write(10);
        bufferedWriter.write("/CMapType 2 def\n");
        bufferedWriter.write(10);
        bufferedWriter.write("1 begincodespacerange");
        bufferedWriter.write(10);
        bufferedWriter.write("<0000> <FFFF>");
        bufferedWriter.write(10);
        bufferedWriter.write("endcodespacerange\n");
        bufferedWriter.write(10);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry entry2 : treeMap.entrySet()) {
            if (entry == null || entry2 == null || !d88.a(((Integer) entry.getKey()).intValue(), ((Integer) entry2.getKey()).intValue())) {
                arrayList.add(entry2.getKey());
                arrayList2.add(entry2.getKey());
                arrayList3.add(entry2.getValue());
            } else {
                String str2 = (String) entry.getValue();
                String str3 = (String) entry2.getValue();
                if (!str2.isEmpty() && !str3.isEmpty()) {
                    if (d88.a(str2.codePointAt(0), str3.codePointAt(0))) {
                        if (str2.codePointCount(0, str2.length()) == 1) {
                            arrayList2.set(arrayList2.size() - 1, entry2.getKey());
                        }
                    }
                    arrayList.add(entry2.getKey());
                    arrayList2.add(entry2.getKey());
                    arrayList3.add(entry2.getValue());
                }
                arrayList.add(entry2.getKey());
                arrayList2.add(entry2.getKey());
                arrayList3.add(entry2.getValue());
            }
            entry = entry2;
        }
        int i10 = 0;
        int iCeil = (int) Math.ceil(((double) arrayList.size()) / 100.0d);
        int i11 = 0;
        while (i11 < iCeil) {
            int size = i11 == iCeil + (-1) ? arrayList.size() - (i11 * 100) : 100;
            bufferedWriter.write(size + " beginbfrange\n");
            int i12 = i10;
            while (i12 < size) {
                int i13 = (i11 * 100) + i12;
                bufferedWriter.write(60);
                bufferedWriter.write(wm7.a(((Integer) arrayList.get(i13)).shortValue()));
                bufferedWriter.write("> ");
                bufferedWriter.write(60);
                bufferedWriter.write(wm7.a(((Integer) arrayList2.get(i13)).shortValue()));
                bufferedWriter.write("> ");
                bufferedWriter.write(60);
                String str4 = (String) arrayList3.get(i13);
                char[] cArr = new char[str4.length() * 4];
                int i14 = iCeil;
                int i15 = 0;
                for (int i16 = 0; i16 < str4.length(); i16++) {
                    char cCharAt = str4.charAt(i16);
                    char[] cArr2 = wm7.b;
                    cArr[i15] = cArr2[(cCharAt >> '\f') & 15];
                    cArr[i15 + 1] = cArr2[(cCharAt >> '\b') & 15];
                    int i17 = i15 + 3;
                    cArr[i15 + 2] = cArr2[(cCharAt >> 4) & 15];
                    i15 += 4;
                    cArr[i17] = cArr2[cCharAt & 15];
                }
                bufferedWriter.write(cArr);
                bufferedWriter.write(">\n");
                i12++;
                iCeil = i14;
            }
            bufferedWriter.write("endbfrange\n");
            bufferedWriter.write(10);
            i11++;
            iCeil = iCeil;
            i10 = 0;
        }
        bufferedWriter.write("endcmap");
        bufferedWriter.write(10);
        bufferedWriter.write("CMapName currentdict /CMap defineresource pop");
        bufferedWriter.write(10);
        bufferedWriter.write("end");
        bufferedWriter.write(10);
        bufferedWriter.write("end");
        bufferedWriter.write(10);
        bufferedWriter.flush();
        id4 id4Var2 = new id4(ga4Var2, new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), ci0.K1);
        if (z2 && ga4Var2.b() < 1.5d) {
            float fB = ga4Var2.b();
            if (1.5f != fB) {
                if (1.5f < fB) {
                    Log.e("PdfBox-Android", "It's not allowed to downgrade the version of a pdf.");
                } else {
                    xh0 xh0Var = ga4Var2.k;
                    if (xh0Var.k >= 1.4f) {
                        ga4Var2.a().k.B0(ci0.h5, Float.toString(1.5f));
                    } else {
                        xh0Var.k = 1.5f;
                    }
                }
            }
        }
        ((vh0) lcVar.o).A0(ci0.T4, id4Var2);
        this.t = new r94((vh0) lcVar.p, (wd4) lcVar.n, (ci6) lcVar.k);
        I();
        H();
    }

    @Override // com.aibrowser.runtime.ya4
    public final int B(ByteArrayInputStream byteArrayInputStream) throws IOException {
        mh0 mh0Var = this.u;
        if (mh0Var == null) {
            lw.u("required cmap is null");
            return 0;
        }
        byte[] bArr = new byte[mh0Var.f];
        byteArrayInputStream.read(bArr, 0, mh0Var.e);
        byteArrayInputStream.mark(mh0Var.f);
        int i = mh0Var.e - 1;
        while (i < mh0Var.f) {
            i++;
            for (ds0 ds0Var : mh0Var.g) {
                int i2 = ds0Var.c;
                if (i2 == i) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = bArr[i3] & 255;
                        if (i4 >= ds0Var.a[i3] && i4 <= ds0Var.b[i3]) {
                        }
                    }
                    return mh0.c(i, bArr);
                }
            }
            if (i < mh0Var.f) {
                bArr[i] = (byte) byteArrayInputStream.read();
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < mh0Var.f; i5++) {
            sb.append(String.format("0x%02X (%04o) ", Byte.valueOf(bArr[i5]), Byte.valueOf(bArr[i5])));
        }
        Log.w("PdfBox-Android", "Invalid character code sequence " + ((Object) sb) + "in CMap " + mh0Var.b);
        if (byteArrayInputStream.markSupported()) {
            byteArrayInputStream.reset();
        } else {
            StringBuilder sb2 = new StringBuilder("mark() and reset() not supported, ");
            sb2.append(mh0Var.f - 1);
            sb2.append(" bytes have been skipped");
            Log.w("PdfBox-Android", sb2.toString());
        }
        return mh0.c(mh0Var.e, bArr);
    }

    @Override // com.aibrowser.runtime.ya4
    public final String C(int i) {
        ci6 ci6Var;
        String strC = super.C(i);
        if (strC != null) {
            return strC;
        }
        boolean z = this.w;
        p94 p94Var = this.t;
        if ((z || this.x) && this.v != null) {
            return (String) this.v.h.get(Integer.valueOf(p94Var.i(i)));
        }
        if ((p94Var instanceof r94) && (ci6Var = ((r94) p94Var).t) != null) {
            try {
                sr0 sr0VarJ = ci6Var.J(false);
                if (sr0VarJ != null) {
                    ArrayList arrayListA = sr0VarJ.a(((r94) p94Var).v ? p94Var.k(i) : p94Var.i(i));
                    if (arrayListA != null && !arrayListA.isEmpty()) {
                        return Character.toString((char) ((Integer) arrayListA.get(0)).intValue());
                    }
                }
            } catch (IOException e) {
                Log.w("PdfBox-Android", "get unicode from font cmap fail", e);
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        HashSet hashSet = this.y;
        if (hashSet.contains(numValueOf)) {
            return null;
        }
        Log.w("PdfBox-Android", "No Unicode mapping for " + ("CID+" + p94Var.i(i)) + " (" + i + ") in font " + this.k.u0(ci0.P));
        hashSet.add(Integer.valueOf(i));
        return null;
    }

    public final void H() {
        ci0 ci0Var = ci0.x1;
        vh0 vh0Var = this.k;
        ci0 ci0VarJ0 = vh0Var.j0(ci0Var);
        if ((!this.w || ci0VarJ0 == ci0.p2 || ci0VarJ0 == ci0.q2) && !this.x) {
            return;
        }
        String str = null;
        if (this.x) {
            j94 j94VarP = this.t.p();
            if (j94VarP != null) {
                vh0 vh0Var2 = j94VarP.l;
                str = vh0Var2.u0(ci0.j4) + "-" + j94VarP.h() + "-" + vh0Var2.r0(ci0.N4, null, -1);
            }
        } else if (ci0VarJ0 != null) {
            str = ci0VarJ0.k;
        }
        if (str != null) {
            try {
                mh0 mh0VarA = nh0.a(str);
                this.v = nh0.a(mh0VarA.c + "-" + mh0VarA.d + "-UCS2");
            } catch (IOException e) {
                Log.w("PdfBox-Android", "Could not get " + str + " UC2 map for font " + vh0Var.u0(ci0.P), e);
            }
        }
    }

    public final void I() throws IOException {
        ci0 ci0Var = ci0.x1;
        vh0 vh0Var = this.k;
        th0 th0VarL0 = vh0Var.l0(ci0Var);
        boolean z = true;
        if (th0VarL0 instanceof ci0) {
            this.u = nh0.a(((ci0) th0VarL0).k);
            this.w = true;
        } else if (th0VarL0 != null) {
            mh0 mh0VarA = ya4.A(th0VarL0);
            this.u = mh0VarA;
            if (mh0VarA.j.isEmpty() && mh0VarA.k.isEmpty()) {
                Log.w("PdfBox-Android", "Invalid Encoding CMap in font " + vh0Var.u0(ci0.P));
            }
        }
        j94 j94VarP = this.t.p();
        if (j94VarP != null) {
            String strH = j94VarP.h();
            if (!"Adobe".equals(j94VarP.l.u0(ci0.j4)) || (!"GB1".equals(strH) && !"CNS1".equals(strH) && !"Japan1".equals(strH) && !"Korea1".equals(strH))) {
                z = false;
            }
            this.x = z;
        }
    }

    @Override // com.aibrowser.runtime.ab4
    public final boolean c(int i) {
        return this.t.c(i);
    }

    @Override // com.aibrowser.runtime.ya4, com.aibrowser.runtime.ab4
    public final sl3 d() {
        return this.t.d();
    }

    @Override // com.aibrowser.runtime.ab4
    public final y60 e() {
        return this.t.e();
    }

    @Override // com.aibrowser.runtime.ab4
    public final float f(int i) {
        return this.t.f(i);
    }

    @Override // com.aibrowser.runtime.ee4
    public final Path g(int i) {
        return this.t.g(i);
    }

    @Override // com.aibrowser.runtime.ab4
    public final String getName() {
        return this.k.u0(ci0.P);
    }

    @Override // com.aibrowser.runtime.ab4
    public final boolean h() {
        return this.t.h();
    }

    @Override // com.aibrowser.runtime.ya4
    public final byte[] k(int i) {
        return this.t.l(i);
    }

    @Override // com.aibrowser.runtime.ya4
    public final float n() {
        return this.t.n();
    }

    @Override // com.aibrowser.runtime.ya4
    public final zp6 o(int i) {
        if (!z()) {
            return super.o(i);
        }
        p94 p94Var = this.t;
        Float fValueOf = (Float) p94Var.o.get(Integer.valueOf(p94Var.i(i)));
        if (fValueOf == null) {
            fValueOf = Float.valueOf(p94Var.q[1]);
        }
        return new zp6(0.0f, fValueOf.floatValue() / 1000.0f);
    }

    @Override // com.aibrowser.runtime.ya4
    public final za4 p() {
        return this.t.r();
    }

    @Override // com.aibrowser.runtime.ya4
    public final zp6 q(int i) {
        p94 p94Var = this.t;
        int i2 = p94Var.i(i);
        zp6 zp6Var = (zp6) p94Var.p.get(Integer.valueOf(i2));
        if (zp6Var == null) {
            Float fValueOf = (Float) p94Var.l.get(Integer.valueOf(i2));
            if (fValueOf == null) {
                fValueOf = Float.valueOf(p94Var.q());
            }
            zp6Var = new zp6(fValueOf.floatValue() / 2.0f, p94Var.q[0]);
        }
        return new zp6(zp6Var.a * (-0.001f), zp6Var.b * (-0.001f));
    }

    @Override // com.aibrowser.runtime.ya4
    public final String toString() {
        p94 p94Var = this.t;
        return wd4.class.getSimpleName() + "/" + (p94Var != null ? p94Var.getClass().getSimpleName() : null) + ", PostScript name: " + this.k.u0(ci0.P);
    }

    @Override // com.aibrowser.runtime.ya4
    public final float v(int i) {
        p94 p94Var = this.t;
        Float fValueOf = (Float) p94Var.l.get(Integer.valueOf(p94Var.i(i)));
        if (fValueOf == null) {
            fValueOf = Float.valueOf(p94Var.q());
        }
        return fValueOf.floatValue();
    }

    @Override // com.aibrowser.runtime.ya4
    public final boolean z() {
        mh0 mh0Var = this.u;
        return mh0Var != null && mh0Var.a == 1;
    }

    public wd4(vh0 vh0Var) throws IOException {
        p94 r94Var;
        super(vh0Var);
        this.y = new HashSet();
        th0 th0VarL0 = vh0Var.l0(ci0.d1);
        if (th0VarL0 instanceof rh0) {
            rh0 rh0Var = (rh0) th0VarL0;
            if (rh0Var.k.size() != 0) {
                th0 th0VarJ0 = rh0Var.j0(0);
                if (th0VarJ0 instanceof vh0) {
                    ci0 ci0Var = ci0.M1;
                    vh0 vh0Var2 = (vh0) th0VarJ0;
                    ci0 ci0Var2 = ci0.Z4;
                    th0 th0VarL1 = vh0Var2.l0(ci0Var2);
                    if (ci0Var.equals(th0VarL1 instanceof ci0 ? (ci0) th0VarL1 : ci0Var)) {
                        th0 th0VarL2 = vh0Var2.l0(ci0Var2);
                        ci0 ci0Var3 = th0VarL2 instanceof ci0 ? (ci0) th0VarL2 : ci0Var;
                        if (ci0Var.equals(ci0Var3)) {
                            ci0 ci0VarJ0 = vh0Var2.j0(ci0.M4);
                            if (ci0.w0.equals(ci0VarJ0)) {
                                r94Var = new q94(vh0Var2, this);
                            } else if (ci0.x0.equals(ci0VarJ0)) {
                                r94Var = new r94(vh0Var2, this, null);
                            } else {
                                zu3.w("Invalid font type: ", ci0Var3);
                                throw null;
                            }
                            this.t = r94Var;
                            I();
                            H();
                            return;
                        }
                        lw.u(ps4.n(new StringBuilder("Expected 'Font' dictionary but found '"), ci0Var3.k, "'"));
                        throw null;
                    }
                    lw.u("Missing or wrong type in descendant font dictionary");
                    throw null;
                }
                lw.u("Missing descendant font dictionary");
                throw null;
            }
            lw.u("Descendant font array is empty");
            throw null;
        }
        lw.u("Missing descendant font array");
        throw null;
    }
}
