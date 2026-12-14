package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ma4 extends u10 {
    public final byte[] e;
    public final qy4 f;
    public final String g;
    public long h;
    public final long i;
    public final boolean j;
    public boolean k;
    public boolean l;
    public HashMap m;
    public Long n;
    public ArrayList o;
    public ArrayList p;
    public v84 q;
    public ij5 r;
    public final int s;
    public final os5 t;
    public final byte[] u;
    public static final char[] v = {'x', 'r', 'e', 'f'};
    public static final char[] w = {'/', 'X', 'R', 'e', 'f'};
    public static final char[] x = {'s', 't', 'a', 'r', 't', 'x', 'r', 'e', 'f'};
    public static final byte[] y = {101, 110, 100, 115, 116, 114, 101, 97, 109};
    public static final byte[] z = {101, 110, 100, 111, 98, 106};
    public static final char[] A = {'%', '%', 'E', 'O', 'F'};
    public static final char[] B = {'o', 'b', 'j'};
    public static final char[] C = {'t', 'r', 'a', 'i', 'l', 'e', 'r'};
    public static final char[] D = {'/', 'O', 'b', 'j', 'S', 't', 'm'};

    public ma4(qy4 qy4Var, sd5 sd5Var) {
        super(new uy4(qy4Var));
        this.e = new byte[2048];
        this.g = "";
        this.j = true;
        this.k = false;
        this.l = false;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = 2048;
        this.t = new os5((byte) 9);
        this.u = new byte[8192];
        this.f = qy4Var;
        this.g = "";
        this.i = qy4Var.t;
        String property = System.getProperty("com.tom_roush.pdfbox.pdfparser.nonSequentialPDFParser.eofLookupRange");
        if (property != null) {
            try {
                int i = Integer.parseInt(property);
                if (i > 15) {
                    this.s = i;
                }
            } catch (NumberFormatException unused) {
                Log.w("PdfBox-Android", "System property com.tom_roush.pdfbox.pdfparser.nonSequentialPDFParser.eofLookupRange does not contain an integer value, but: '" + property + "'");
            }
        }
        this.c = new xh0(sd5Var);
    }

    public static fi0 B(fi0 fi0Var, Long l, fi0 fi0Var2, Long l2) {
        return (fi0Var2 == null || (fi0Var2.l != fi0Var.l ? !(l2 == null || l.longValue() <= l2.longValue()) : fi0Var2.m < fi0Var.m)) ? fi0Var : fi0Var2;
    }

    public static boolean F(vh0 vh0Var) {
        if (vh0Var.k.containsKey(ci0.P3)) {
            return false;
        }
        if (vh0Var.k.containsKey(ci0.o)) {
            return false;
        }
        if (vh0Var.k.containsKey(ci0.f1)) {
            return false;
        }
        if (vh0Var.k.containsKey(ci0.l3)) {
            return true;
        }
        if (vh0Var.k.containsKey(ci0.R4)) {
            return true;
        }
        if (vh0Var.k.containsKey(ci0.L)) {
            return true;
        }
        if (vh0Var.k.containsKey(ci0.L4)) {
            return true;
        }
        if (vh0Var.k.containsKey(ci0.E2)) {
            return true;
        }
        if (vh0Var.k.containsKey(ci0.O0)) {
            return true;
        }
        if (vh0Var.k.containsKey(ci0.Z3)) {
            return true;
        }
        return vh0Var.k.containsKey(ci0.N0);
    }

    public static int H(char[] cArr, byte[] bArr, int i) {
        int length = cArr.length - 1;
        char c = cArr[length];
        while (true) {
            int i2 = length;
            while (true) {
                i--;
                if (i < 0) {
                    return -1;
                }
                if (bArr[i] == c) {
                    i2--;
                    if (i2 < 0) {
                        return i;
                    }
                    c = cArr[i2];
                } else if (i2 < length) {
                    break;
                }
            }
            c = cArr[length];
        }
    }

    public static long X(ArrayList arrayList, long j) {
        int size = arrayList.size();
        Long lValueOf = null;
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            long jLongValue = j - ((Long) arrayList.get(i2)).longValue();
            if (lValueOf == null || Math.abs(lValueOf.longValue()) > Math.abs(jLongValue)) {
                lValueOf = Long.valueOf(jLongValue);
                i = i2;
            }
        }
        if (i > -1) {
            return ((Long) arrayList.get(i)).longValue();
        }
        return -1L;
    }

    public static void w(LinkedList linkedList, th0 th0Var, HashSet hashSet) {
        if (th0Var instanceof fi0) {
            fi0 fi0Var = (fi0) th0Var;
            if (hashSet.add(Long.valueOf((fi0Var.l << 32) | ((long) fi0Var.m)))) {
                linkedList.add(th0Var);
                return;
            }
            return;
        }
        if ((th0Var instanceof vh0) || (th0Var instanceof rh0)) {
            linkedList.add(th0Var);
        }
    }

    public static int z(vh0 vh0Var, HashSet hashSet) {
        th0 th0VarL0 = vh0Var.l0(ci0.F2);
        int iZ = 0;
        if (th0VarL0 instanceof rh0) {
            rh0 rh0Var = (rh0) th0VarL0;
            for (th0 th0Var : new ArrayList(rh0Var.k)) {
                if (th0Var instanceof fi0) {
                    fi0 fi0Var = (fi0) th0Var;
                    if (!hashSet.contains(fi0Var)) {
                        th0 th0Var2 = fi0Var.k;
                        if (th0Var2 == null || th0Var2.equals(di0.k)) {
                            Log.w("PdfBox-Android", "Removed null object " + th0Var + " from pages dictionary");
                            rh0Var.l0(th0Var);
                        } else if (th0Var2 instanceof vh0) {
                            vh0 vh0Var2 = (vh0) th0Var2;
                            ci0 ci0VarJ0 = vh0Var2.j0(ci0.Z4);
                            if (ci0.M3.equals(ci0VarJ0)) {
                                hashSet.add(fi0Var);
                                iZ = z(vh0Var2, hashSet) + iZ;
                            } else if (ci0.L3.equals(ci0VarJ0)) {
                                iZ++;
                            }
                        }
                    }
                }
                rh0Var.l0(th0Var);
            }
        }
        vh0Var.y0(ci0.L0, iZ);
        return iZ;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0177  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        if ("XRef".equals(r3.u0(com.aibrowser.runtime.ci0.Z4)) != false) goto L111;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long A(long r29) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.ma4.A(long):long");
    }

    public final ga4 C() throws IOException {
        xh0 xh0Var = this.c;
        if (xh0Var == null) {
            lw.u("You must parse the document first before calling getDocument()");
            return null;
        }
        if (xh0Var == null) {
            lw.u("You must parse the document first before calling getAccessPermission()");
            return null;
        }
        ga4 ga4Var = new ga4(xh0Var, this.f);
        if (this.c != null) {
            return ga4Var;
        }
        lw.u("You must parse the document first before calling getEncryption()");
        return null;
    }

    public final long D() throws IOException {
        qy4 qy4Var = this.f;
        try {
            long j = this.i;
            int i = this.s;
            if (j < i) {
                i = (int) j;
            }
            byte[] bArr = new byte[i];
            long j2 = j - ((long) i);
            qy4Var.seek(j2);
            int i2 = 0;
            while (i2 < i) {
                int i3 = i - i2;
                int i4 = qy4Var.read(bArr, i2, i3);
                if (i4 < 1) {
                    throw new IOException("No more bytes to read for trailing buffer, but expected: " + i3);
                }
                i2 += i4;
            }
            qy4Var.seek(0L);
            char[] cArr = A;
            int iH = H(cArr, bArr, i);
            if (iH >= 0) {
                i = iH;
            } else {
                if (!this.j) {
                    throw new IOException("Missing end of file marker '" + new String(cArr) + "'");
                }
                Log.d("PdfBox-Android", "Missing end of file marker '" + new String(cArr) + "'");
            }
            int iH2 = H(x, bArr, i);
            if (iH2 >= 0) {
                return j2 + ((long) iH2);
            }
            lw.u("Missing 'startxref' marker.");
            return 0L;
        } catch (Throwable th) {
            qy4Var.seek(0L);
            throw th;
        }
    }

    public final void E() throws Throwable {
        boolean z2;
        vh0 vh0VarP;
        boolean z3;
        vh0 vh0VarU;
        vh0 vh0VarU2;
        boolean z4 = this.j;
        try {
            long jD = D();
            if (jD > -1) {
                vh0VarP = P(jD);
                z2 = false;
            } else {
                z2 = z4;
                vh0VarP = null;
            }
        } catch (IOException e) {
            if (!z4) {
                throw e;
            }
            z2 = true;
        }
        if (vh0VarP != null && vh0VarP.s0(ci0.o4) == null) {
            z2 = z4;
        }
        if (z2) {
            y();
            if (this.m != null) {
                os5 os5Var = this.t;
                Iterator it = ((HashMap) os5Var.a).values().iterator();
                while (it.hasNext()) {
                    ((ny6) it.next()).b.clear();
                }
                os5Var.b = null;
                os5Var.c = null;
                os5Var.i(0L, 1);
                for (Map.Entry entry : this.m.entrySet()) {
                    os5Var.n((gi0) entry.getKey(), ((Long) entry.getValue()).longValue());
                }
                os5Var.m(0L);
                ny6 ny6Var = (ny6) os5Var.c;
                vh0VarP = ny6Var == null ? null : ny6Var.a;
                xh0 xh0Var = this.c;
                if (xh0Var == null) {
                    lw.u("You must parse the document first before calling getDocument()");
                    return;
                }
                xh0Var.o = vh0VarP;
                qy4 qy4Var = this.f;
                long j = qy4Var.u;
                qy4Var.seek(6L);
                while (true) {
                    if (qy4Var.i()) {
                        qy4Var.seek(j);
                        if (!W(vh0VarP)) {
                            x();
                            W(vh0VarP);
                            z3 = true;
                            break;
                        }
                    } else {
                        if (G(C)) {
                            qy4Var.seek(qy4Var.u + 7);
                            try {
                                u();
                                vh0 vh0VarI = i();
                                ci0 ci0Var = ci0.o4;
                                th0 th0VarS0 = vh0VarI.s0(ci0Var);
                                fi0 fi0Var = th0VarS0 instanceof fi0 ? (fi0) th0VarS0 : null;
                                boolean z5 = (fi0Var == null || (vh0VarU2 = U(fi0Var)) == null || !ci0.p0.equals(vh0VarU2.j0(ci0.Z4))) ? false : true;
                                ci0 ci0Var2 = ci0.w2;
                                th0 th0VarS1 = vh0VarI.s0(ci0Var2);
                                fi0 fi0Var2 = th0VarS1 instanceof fi0 ? (fi0) th0VarS1 : null;
                                boolean z6 = (fi0Var2 == null || (vh0VarU = U(fi0Var2)) == null || !F(vh0VarU)) ? false : true;
                                if (z5 && z6) {
                                    vh0VarP.z0(ci0Var, fi0Var);
                                    vh0VarP.z0(ci0Var2, fi0Var2);
                                    ci0 ci0Var3 = ci0.y1;
                                    if (vh0VarI.k.containsKey(ci0Var3)) {
                                        th0 th0VarS2 = vh0VarI.s0(ci0Var3);
                                        fi0 fi0Var3 = th0VarS2 instanceof fi0 ? (fi0) th0VarS2 : null;
                                        if (fi0Var3 != null && U(fi0Var3) != null) {
                                            vh0VarP.z0(ci0Var3, fi0Var3);
                                        }
                                    }
                                    ci0 ci0Var4 = ci0.m2;
                                    if (vh0VarI.k.containsKey(ci0Var4)) {
                                        th0 th0VarS3 = vh0VarI.s0(ci0Var4);
                                        if (th0VarS3 instanceof rh0) {
                                            vh0VarP.z0(ci0Var4, th0VarS3);
                                        }
                                    }
                                }
                            } catch (IOException unused) {
                                continue;
                            }
                        }
                        qy4Var.read();
                    }
                    z3 = false;
                    break;
                }
                R();
                if (!z3) {
                    x();
                }
            } else {
                vh0VarP = null;
            }
            this.l = true;
        } else {
            R();
            HashMap map = this.m;
            if (map != null && !map.isEmpty()) {
                x();
            }
        }
        for (th0 th0Var : vh0VarP.k.values()) {
            if (th0Var instanceof fi0) {
                fi0 fi0Var4 = (fi0) th0Var;
                N(fi0Var4.m, fi0Var4.l, false);
            }
        }
        th0 th0VarS4 = vh0VarP.s0(ci0.o4);
        fi0 fi0Var5 = th0VarS4 instanceof fi0 ? (fi0) th0VarS4 : null;
        if (fi0Var5 == null) {
            lw.u("Missing root object specification in trailer.");
            return;
        }
        th0 th0Var2 = fi0Var5.k;
        if (!(th0Var2 instanceof vh0)) {
            zu3.w("Expected root dictionary, but got this: ", th0Var2);
            return;
        }
        vh0 vh0Var = (vh0) th0Var2;
        if (z4) {
            ci0 ci0Var5 = ci0.Z4;
            if (!vh0Var.k.containsKey(ci0Var5)) {
                vh0Var.z0(ci0Var5, ci0.p0);
            }
        }
        K(vh0Var);
        th0 th0VarL0 = vh0VarP.l0(ci0.w2);
        if (th0VarL0 instanceof vh0) {
            K((vh0) th0VarL0);
        }
        if (this.l) {
            th0 th0VarL1 = vh0Var.l0(ci0.M3);
            if (th0VarL1 instanceof vh0) {
                z((vh0) th0VarL1, new HashSet());
            }
        }
        if (!(vh0Var.l0(ci0.M3) instanceof vh0)) {
            lw.u("Page tree root must be a dictionary");
        } else {
            this.c.getClass();
            this.k = true;
        }
    }

    public final boolean G(char[] cArr) throws IOException {
        qy4 qy4Var = this.f;
        long j = qy4Var.u;
        boolean z2 = false;
        for (char c : cArr) {
            if (qy4Var.read() != c) {
                qy4Var.seek(j);
                return z2;
            }
        }
        z2 = true;
        qy4Var.seek(j);
        return z2;
    }

    public final void I() {
        try {
            if (!M("%PDF-", "1.4") && !M("%FDF-", "1.0")) {
                throw new IOException("Error: Header doesn't contain versioninfo");
            }
            if (this.k) {
                return;
            }
            E();
        } catch (Throwable th) {
            xh0 xh0Var = this.c;
            if (xh0Var != null) {
                wk8.b(xh0Var);
                this.c = null;
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x020c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x020d  */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x020d, please report this as an issue */
    public final ki0 J(vh0 vh0Var) throws IOException {
        ei0 ei0Var;
        ji0 ji0VarI0;
        String strS;
        boolean z2;
        boolean z3;
        ki0 ki0Var = new ki0(this.c.r);
        for (Map.Entry entry : vh0Var.k.entrySet()) {
            ki0Var.z0((ci0) entry.getKey(), (th0) entry.getValue());
        }
        s();
        v();
        th0 th0VarS0 = vh0Var.s0(ci0.M2);
        ci0 ci0VarJ0 = vh0Var.j0(ci0.Z4);
        qy4 qy4Var = this.f;
        if (th0VarS0 == null) {
            ei0Var = null;
        } else if (th0VarS0 instanceof ei0) {
            ei0Var = (ei0) th0VarS0;
        } else {
            if (!(th0VarS0 instanceof fi0)) {
                lw.u("Wrong type of length object: ".concat(th0VarS0.getClass().getSimpleName()));
                return null;
            }
            fi0 fi0Var = (fi0) th0VarS0;
            th0 th0Var = fi0Var.k;
            if (th0Var == null) {
                long j = qy4Var.u;
                N(fi0Var.m, fi0Var.l, ci0.u3.equals(ci0VarJ0));
                qy4Var.seek(j);
                th0Var = fi0Var.k;
            }
            if (th0Var == null) {
                lw.u("Length object content was not read.");
                return null;
            }
            if (di0.k == th0Var) {
                Log.w("PdfBox-Android", "Length object (" + fi0Var.l + " " + fi0Var.m + ") not found");
                ei0Var = null;
            } else {
                if (!(th0Var instanceof ei0)) {
                    StringBuilder sb = new StringBuilder("Wrong type of referenced length object ");
                    sb.append(fi0Var);
                    String simpleName = th0Var.getClass().getSimpleName();
                    sb.append(": ");
                    sb.append(simpleName);
                    throw new IOException(sb.toString());
                }
                ei0Var = (ei0) th0Var;
            }
        }
        boolean z4 = this.j;
        if (ei0Var == null) {
            if (!z4) {
                lw.u("Missing length for stream.");
                return null;
            }
            Log.w("PdfBox-Android", "The stream doesn't provide any stream length, using fallback readUntilEnd, at offset " + qy4Var.u);
        }
        try {
            if (ei0Var != null) {
                long jI0 = ei0Var.i0();
                long j2 = qy4Var.u;
                long j3 = j2 + jI0;
                if (j3 > this.i) {
                    Log.w("PdfBox-Android", "The end of the stream is out of range, using workaround to read the stream, stream start position: " + j2 + ", length: " + jI0 + ", expected end position: " + j3);
                    ki0Var = ki0Var;
                    z3 = false;
                } else {
                    qy4Var.seek(j3);
                    u();
                    int iPeek = qy4Var.peek();
                    byte[] bArr = y;
                    if (iPeek == bArr[0]) {
                        byte[] bArr2 = new byte[9];
                        int i = qy4Var.read(bArr2, 0, 9);
                        for (int i2 = 9; i < i2; i2 = 9) {
                            int i3 = qy4Var.read(bArr2, i, 9 - i);
                            if (i3 < 0) {
                                break;
                            }
                            i += i3;
                        }
                        boolean zEquals = Arrays.equals(bArr, bArr2);
                        qy4Var.y(i);
                        z2 = zEquals;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = true;
                    } else {
                        Log.w("PdfBox-Android", "The end of the stream doesn't point to the correct offset, using workaround to read the stream, stream start position: " + j2 + ", length: " + jI0 + ", expected end position: " + j3);
                        z3 = false;
                    }
                    qy4Var.seek(j2);
                }
                if (z3) {
                    ji0 ji0VarI1 = ki0Var.I0();
                    try {
                        T(ji0VarI1, ei0Var);
                        ji0VarI1.close();
                        ki0Var = ki0Var;
                        ki0Var.z0(ci0.M2, ei0Var);
                    } catch (Throwable th) {
                        ji0VarI1.close();
                        ki0Var.z0(ci0.M2, ei0Var);
                        throw th;
                    }
                } else {
                    ki0Var = ki0Var;
                }
                strS = s();
                if (!strS.equals("endobj") && z4) {
                    Log.w("PdfBox-Android", "stream ends with 'endobj' instead of 'endstream' at offset " + qy4Var.u);
                    qy4Var.y(6);
                    return ki0Var;
                }
                if (strS.length() <= 9 && z4 && strS.startsWith("endstream")) {
                    Log.w("PdfBox-Android", "stream ends with '" + strS + "' instead of 'endstream' at offset " + qy4Var.u);
                    qy4Var.y(strS.substring(9).getBytes(go0.d).length);
                    return ki0Var;
                }
                if (strS.equals("endstream")) {
                    return ki0Var;
                }
                throw new IOException("Error reading stream, expected='endstream' actual='" + strS + "' at offset " + qy4Var.u);
            }
            z4 = z4;
            ks1 ks1Var = new ks1(ji0VarI0);
            ks1Var.k = false;
            ks1Var.l = false;
            ks1Var.m = 0;
            ks1Var.n = true;
            S(ks1Var);
            ji0VarI0.close();
            if (ei0Var != null) {
                ki0Var.z0(ci0.M2, ei0Var);
            }
            strS = s();
            if (!strS.equals("endobj")) {
            }
            if (strS.length() <= 9) {
            }
            if (strS.equals("endstream")) {
                return ki0Var;
            }
            throw new IOException("Error reading stream, expected='endstream' actual='" + strS + "' at offset " + qy4Var.u);
        } catch (Throwable th2) {
            ji0VarI0.close();
            if (ei0Var != null) {
                ki0Var.z0(ci0.M2, ei0Var);
            }
            throw th2;
        }
        ji0VarI0 = ki0Var.I0();
    }

    public final void K(vh0 vh0Var) throws IOException {
        LinkedList linkedList = new LinkedList();
        TreeMap treeMap = new TreeMap();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator it = vh0Var.k.values().iterator();
        while (it.hasNext()) {
            w(linkedList, (th0) it.next(), hashSet2);
        }
        while (true) {
            if (linkedList.isEmpty() && treeMap.isEmpty()) {
                return;
            }
            while (true) {
                th0 th0Var = (th0) linkedList.poll();
                if (th0Var != null) {
                    if (th0Var instanceof vh0) {
                        Iterator it2 = ((vh0) th0Var).k.values().iterator();
                        while (it2.hasNext()) {
                            w(linkedList, (th0) it2.next(), hashSet2);
                        }
                    } else if (th0Var instanceof rh0) {
                        Iterator it3 = ((rh0) th0Var).k.iterator();
                        while (it3.hasNext()) {
                            w(linkedList, (th0) it3.next(), hashSet2);
                        }
                    } else if (th0Var instanceof fi0) {
                        fi0 fi0Var = (fi0) th0Var;
                        long j = fi0Var.l;
                        int i = fi0Var.m;
                        long j2 = (j << 32) | ((long) i);
                        gi0 gi0Var = new gi0(j, i);
                        if (hashSet.contains(Long.valueOf(j2))) {
                            continue;
                        } else {
                            Long l = (Long) this.c.m.get(gi0Var);
                            boolean z2 = this.j;
                            if (l == null && z2) {
                                y();
                                l = (Long) this.m.get(gi0Var);
                                if (l != null) {
                                    Log.d("PdfBox-Android", "Set missing " + l + " for object " + gi0Var);
                                    this.c.m.put(gi0Var, l);
                                }
                            }
                            if (l == null || l.longValue() == 0) {
                                this.c.f0(gi0Var).k = di0.k;
                            } else if (l.longValue() > 0) {
                                treeMap.put(l, Collections.singletonList(fi0Var));
                            } else {
                                gi0 gi0Var2 = new gi0((int) (-l.longValue()), 0);
                                Long l2 = (Long) this.c.m.get(gi0Var2);
                                if (l2 == null || l2.longValue() <= 0) {
                                    if (z2) {
                                        y();
                                        l2 = (Long) this.m.get(gi0Var2);
                                        if (l2 != null) {
                                            Log.d("PdfBox-Android", "Set missing " + l2 + " for object " + gi0Var2);
                                            this.c.m.put(gi0Var2, l2);
                                        } else {
                                            Log.w("PdfBox-Android", "Invalid object stream xref object reference for key '" + gi0Var + "': " + l2);
                                        }
                                    } else {
                                        String str = "Invalid object stream xref object reference for key '" + gi0Var + "': " + l2;
                                        if (!z2 || l2 != null) {
                                            lw.u(str);
                                            return;
                                        }
                                        Log.w("PdfBox-Android", str);
                                    }
                                }
                                List arrayList = (List) treeMap.get(l2);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    treeMap.put(l2, arrayList);
                                } else if (!(arrayList instanceof ArrayList)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(fi0Var);
                                    sb.append(" cannot be assigned to offset ");
                                    sb.append(l2);
                                    Object obj = arrayList.get(0);
                                    sb.append(", this belongs to ");
                                    sb.append(obj);
                                    throw new IOException(sb.toString());
                                }
                                arrayList.add(fi0Var);
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            if (treeMap.isEmpty()) {
                return;
            }
            for (fi0 fi0Var2 : (List) treeMap.remove(treeMap.firstKey())) {
                th0 th0VarN = N(fi0Var2.m, fi0Var2.l, false);
                if (th0VarN != null) {
                    fi0Var2.k = th0VarN;
                    w(linkedList, th0VarN, hashSet2);
                    hashSet.add(Long.valueOf((fi0Var2.l << 32) | ((long) fi0Var2.m)));
                }
            }
        }
    }

    public final void L(fi0 fi0Var) throws IOException {
        N(fi0Var.m, fi0Var.l, true);
        th0 th0Var = fi0Var.k;
        if (!(th0Var instanceof vh0)) {
            throw new IOException("Dictionary object expected at offset " + this.f.u);
        }
        for (th0 th0Var2 : ((vh0) th0Var).k.values()) {
            if (th0Var2 instanceof fi0) {
                fi0 fi0Var2 = (fi0) th0Var2;
                if (fi0Var2.k == null) {
                    L(fi0Var2);
                }
            }
        }
    }

    public final boolean M(String str, String str2) throws IOException {
        String strP = p();
        if (!strP.contains(str)) {
            strP = p();
            while (!strP.contains(str) && (strP.length() <= 0 || !Character.isDigit(strP.charAt(0)))) {
                strP = p();
            }
        }
        boolean zContains = strP.contains(str);
        qy4 qy4Var = this.f;
        if (!zContains) {
            qy4Var.seek(0L);
            return false;
        }
        int iIndexOf = strP.indexOf(str);
        if (iIndexOf > 0) {
            strP = strP.substring(iIndexOf);
        }
        if (strP.startsWith(str) && !strP.matches(str.concat("\\d.\\d"))) {
            if (strP.length() < str.length() + 3) {
                strP = str.concat(str2);
                Log.d("PdfBox-Android", "No version found, set to " + str2 + " as default.");
            } else {
                String strConcat = strP.substring(str.length() + 3, strP.length()).concat("\n");
                strP = strP.substring(0, str.length() + 3);
                qy4Var.y(strConcat.getBytes(go0.d).length);
            }
        }
        float f = -1.0f;
        try {
            String[] strArrSplit = strP.split("-");
            if (strArrSplit.length == 2) {
                f = Float.parseFloat(strArrSplit[1]);
            }
        } catch (NumberFormatException e) {
            Log.d("PdfBox-Android", "Can't parse the header version.", e);
        }
        if (f < 0.0f) {
            if (!this.j) {
                lw.u("Error getting header version: ".concat(strP));
                return false;
            }
            f = 1.7f;
        }
        this.c.k = f;
        qy4Var.seek(0L);
        return true;
    }

    public final th0 N(int i, long j, boolean z2) throws IOException {
        String str;
        th0 th0Var;
        ki0 ki0Var;
        gi0 gi0Var = new gi0(j, i);
        fi0 fi0VarF0 = this.c.f0(gi0Var);
        if (fi0VarF0.k == null) {
            Long l = (Long) this.c.m.get(gi0Var);
            boolean z3 = this.j;
            if (l == null && z3) {
                y();
                l = (Long) this.m.get(gi0Var);
                if (l != null) {
                    Log.d("PdfBox-Android", "Set missing offset " + l + " for object " + gi0Var);
                    this.c.m.put(gi0Var, l);
                }
            }
            if (z2 && (l == null || l.longValue() <= 0)) {
                throw new IOException("Object must be defined and must not be compressed object: " + j + ":" + i);
            }
            if (fi0VarF0.n) {
                throw new IOException("Possible recursion detected when dereferencing object " + j + " " + i);
            }
            fi0VarF0.n = true;
            if (l == null && z3 && this.m == null) {
                y();
                if (!this.m.isEmpty()) {
                    Log.d("PdfBox-Android", "Add all new read objects from brute force search to the xref table");
                    HashMap map = this.c.m;
                    for (Map.Entry entry : this.m.entrySet()) {
                        gi0 gi0Var2 = (gi0) entry.getKey();
                        if (!map.containsKey(gi0Var2)) {
                            map.put(gi0Var2, entry.getValue());
                        }
                    }
                    l = (Long) map.get(gi0Var);
                }
            }
            if (l == null) {
                fi0VarF0.k = di0.k;
            } else if (l.longValue() > 0) {
                long jLongValue = l.longValue();
                qy4 qy4Var = this.f;
                qy4Var.seek(jLongValue);
                long jR = r();
                int iO = o();
                n(B);
                int i2 = gi0Var.l;
                if (jR != j || iO != i2) {
                    throw new IOException("XREF for " + j + ":" + i2 + " points to wrong object: " + jR + ":" + iO + " at offset " + l);
                }
                u();
                th0 th0VarL = l();
                String strS = s();
                if (strS.equals("stream")) {
                    qy4Var.y(strS.getBytes(go0.d).length);
                    if (!(th0VarL instanceof vh0)) {
                        throw new IOException("Stream not preceded by dictionary (offset: " + l + ").");
                    }
                    ki0 ki0VarJ = J((vh0) th0VarL);
                    ij5 ij5Var = this.r;
                    if (ij5Var != null) {
                        ij5Var.c(ki0VarJ, gi0Var.k, i2);
                    }
                    u();
                    strS = p();
                    if (!strS.startsWith("endobj") && strS.startsWith("endstream")) {
                        strS = strS.substring(9).trim();
                        if (strS.length() == 0) {
                            strS = p();
                        }
                    }
                    str = "endobj";
                    ki0Var = ki0VarJ;
                } else {
                    str = "endobj";
                    ij5 ij5Var2 = this.r;
                    if (ij5Var2 != null) {
                        th0Var = th0VarL;
                        str = str;
                        ij5Var2.a(th0Var, gi0Var.k, i2);
                    } else {
                        th0Var = th0VarL;
                    }
                    ki0Var = th0Var;
                }
                fi0VarF0.k = ki0Var;
                if (!strS.startsWith(str)) {
                    if (!z3) {
                        throw new IOException("Object (" + jR + ":" + iO + ") at offset " + l + " does not end with 'endobj' but with '" + strS + "'");
                    }
                    Log.w("PdfBox-Android", "Object (" + jR + ":" + iO + ") at offset " + l + " does not end with 'endobj' but with '" + strS + "'");
                }
            } else {
                O((int) (-l.longValue()));
            }
            fi0VarF0.n = false;
        }
        return fi0VarF0.k;
    }

    public final void O(int i) throws IOException {
        boolean z2 = this.j;
        th0 th0VarN = N(0, i, true);
        if (th0VarN instanceof ki0) {
            try {
                la4 la4Var = new la4((ki0) th0VarN, this.c);
                try {
                    la4Var.w();
                    for (fi0 fi0Var : la4Var.e) {
                        gi0 gi0Var = new gi0(fi0Var.l, fi0Var.m);
                        ny6 ny6Var = (ny6) this.t.c;
                        Long l = (Long) (ny6Var == null ? null : ny6Var.b).get(gi0Var);
                        if (l != null && l.longValue() == (-i)) {
                            this.c.f0(gi0Var).k = fi0Var.k;
                        }
                    }
                } catch (IOException e) {
                    if (!z2) {
                        throw e;
                    }
                    Log.d("PdfBox-Android", "Stop reading object stream " + i + " due to an exception", e);
                }
            } catch (IOException e2) {
                if (!z2) {
                    throw e2;
                }
                Log.e("PdfBox-Android", "object stream " + i + " could not be parsed due to an exception", e2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:124:0x0300  */
    /* JADX WARN: Code duplicated, block: B:149:0x0377  */
    /* JADX WARN: Code duplicated, block: B:191:0x0485 A[EDGE_INSN: B:191:0x0485->B:211:0x0519 BREAK  A[LOOP:4: B:131:0x0321->B:196:0x04a2]] */
    /* JADX WARN: Code duplicated, block: B:192:0x0494 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x0496  */
    /* JADX WARN: Code duplicated, block: B:194:0x049a  */
    /* JADX WARN: Code duplicated, block: B:213:0x0521  */
    /* JADX WARN: Code duplicated, block: B:214:0x0524  */
    /* JADX WARN: Code duplicated, block: B:256:0x0464 A[SYNTHETIC] */
    public final vh0 P(long j) throws IOException {
        long jQ;
        vh0 vh0Var;
        Iterator it;
        gi0 gi0Var;
        ny6 ny6Var;
        HashMap map;
        HashSet hashSet;
        long jQ2;
        vh0 vh0Var2;
        qy4 qy4Var = this.f;
        qy4Var.seek(j);
        long j2 = -1;
        if (G(x)) {
            s();
            u();
            jQ = q();
        } else {
            jQ = -1;
        }
        long j3 = 0;
        long jMax = Math.max(0L, jQ);
        long jA = A(jMax);
        if (jA > -1) {
            jMax = jA;
        }
        this.c.getClass();
        HashSet hashSet2 = new HashSet();
        long j4 = jMax;
        while (true) {
            boolean z2 = this.j;
            long j5 = j2;
            os5 os5Var = this.t;
            if (j4 <= j3) {
                long j6 = j3;
                os5Var.m(jMax);
                ny6 ny6Var2 = (ny6) os5Var.c;
                vh0 vh0Var3 = ny6Var2 == null ? null : ny6Var2.a;
                this.c.o = vh0Var3;
                if (z2) {
                    HashMap map2 = ny6Var2 == null ? null : ny6Var2.b;
                    if (map2 != null) {
                        HashMap map3 = new HashMap();
                        HashSet hashSet3 = new HashSet();
                        Iterator it2 = map2.entrySet().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                vh0Var = vh0Var3;
                                HashMap map4 = new HashMap();
                                for (Map.Entry entry : map3.entrySet()) {
                                    if (!hashSet3.contains(entry.getValue())) {
                                        map4.put(entry.getValue(), map2.get(entry.getKey()));
                                    }
                                }
                                Iterator it3 = map3.entrySet().iterator();
                                while (it3.hasNext()) {
                                    map2.remove(((Map.Entry) it3.next()).getKey());
                                }
                                for (Map.Entry entry2 : map4.entrySet()) {
                                    map2.put(entry2.getKey(), entry2.getValue());
                                }
                                break;
                            }
                            Map.Entry entry3 = (Map.Entry) it2.next();
                            gi0 gi0Var2 = (gi0) entry3.getKey();
                            Long l = (Long) entry3.getValue();
                            if (l == null || l.longValue() < j6) {
                                vh0Var = vh0Var3;
                                it = it2;
                            } else {
                                long jLongValue = l.longValue();
                                if (jLongValue < 6) {
                                    vh0Var = vh0Var3;
                                } else {
                                    try {
                                        qy4Var.seek(jLongValue);
                                        v();
                                        if (qy4Var.u == jLongValue) {
                                            qy4Var.seek(jLongValue - 1);
                                            if (qy4Var.u >= jLongValue) {
                                                vh0Var = vh0Var3;
                                            } else if (c()) {
                                                long j7 = qy4Var.u - 1;
                                                qy4Var.seek(j7);
                                                while (c()) {
                                                    j7--;
                                                    qy4Var.seek(j7);
                                                }
                                                vh0Var = vh0Var3;
                                                try {
                                                    gi0 gi0Var3 = new gi0(r(), o());
                                                    Long l2 = (Long) map2.get(gi0Var3);
                                                    if (l2 == null || l2.longValue() <= j6 || Math.abs(jLongValue - l2.longValue()) >= 10) {
                                                        qy4Var.seek(jLongValue);
                                                    } else {
                                                        Log.d("PdfBox-Android", "Found the object " + gi0Var3 + " instead of " + gi0Var2 + " at offset " + jLongValue + " - ignoring");
                                                    }
                                                } catch (IOException e) {
                                                    e = e;
                                                    it = it2;
                                                    Log.d("PdfBox-Android", "No valid object at given location " + jLongValue + " - ignoring", e);
                                                    if (gi0Var == null) {
                                                        Log.d("PdfBox-Android", "Stop checking xref offsets as at least one (" + gi0Var2 + ") couldn't be dereferenced");
                                                        y();
                                                        if (this.m.isEmpty()) {
                                                            Log.d("PdfBox-Android", "Replaced read xref table with the results of a brute force search");
                                                            map2.clear();
                                                            map2.putAll(this.m);
                                                            break;
                                                        }
                                                        break;
                                                        xh0 xh0Var = this.c;
                                                        ny6Var = (ny6) os5Var.c;
                                                        if (ny6Var == null) {
                                                            map = null;
                                                        } else {
                                                            map = ny6Var.b;
                                                        }
                                                        xh0Var.m.putAll(map);
                                                        return vh0Var;
                                                    }
                                                    if (gi0Var != gi0Var2) {
                                                        map3.put(gi0Var2, gi0Var);
                                                    } else {
                                                        hashSet3.add(gi0Var2);
                                                    }
                                                    it2 = it;
                                                    vh0Var3 = vh0Var;
                                                }
                                            } else {
                                                qy4Var.read();
                                                vh0Var = vh0Var3;
                                            }
                                        } else {
                                            vh0Var = vh0Var3;
                                        }
                                        long jR = r();
                                        it = it2;
                                        try {
                                            if (gi0Var2.k != jR) {
                                                Log.w("PdfBox-Android", "found wrong object number. expected [" + gi0Var2.k + "] found [" + jR + "]");
                                                if (z2) {
                                                    gi0Var = new gi0(jR, gi0Var2.l);
                                                }
                                                if (gi0Var == null) {
                                                    Log.d("PdfBox-Android", "Stop checking xref offsets as at least one (" + gi0Var2 + ") couldn't be dereferenced");
                                                    y();
                                                    if (this.m.isEmpty()) {
                                                        break;
                                                    }
                                                    Log.d("PdfBox-Android", "Replaced read xref table with the results of a brute force search");
                                                    map2.clear();
                                                    map2.putAll(this.m);
                                                    break;
                                                }
                                                if (gi0Var != gi0Var2) {
                                                    map3.put(gi0Var2, gi0Var);
                                                } else {
                                                    hashSet3.add(gi0Var2);
                                                }
                                            } else {
                                                gi0Var = gi0Var2;
                                            }
                                            int iO = o();
                                            n(B);
                                            int i = gi0Var.l;
                                            if (iO != i) {
                                                gi0Var = (!z2 || iO <= i) ? null : new gi0(gi0Var.k, iO);
                                            }
                                        } catch (IOException e2) {
                                            e = e2;
                                            Log.d("PdfBox-Android", "No valid object at given location " + jLongValue + " - ignoring", e);
                                        }
                                    } catch (IOException e3) {
                                        e = e3;
                                        vh0Var = vh0Var3;
                                    }
                                    if (gi0Var == null) {
                                        Log.d("PdfBox-Android", "Stop checking xref offsets as at least one (" + gi0Var2 + ") couldn't be dereferenced");
                                        y();
                                        if (this.m.isEmpty()) {
                                            break;
                                        }
                                        Log.d("PdfBox-Android", "Replaced read xref table with the results of a brute force search");
                                        map2.clear();
                                        map2.putAll(this.m);
                                        break;
                                    }
                                    if (gi0Var != gi0Var2) {
                                        map3.put(gi0Var2, gi0Var);
                                    } else {
                                        hashSet3.add(gi0Var2);
                                    }
                                }
                                it = it2;
                                if (gi0Var == null) {
                                    Log.d("PdfBox-Android", "Stop checking xref offsets as at least one (" + gi0Var2 + ") couldn't be dereferenced");
                                    y();
                                    if (this.m.isEmpty()) {
                                        break;
                                    }
                                    Log.d("PdfBox-Android", "Replaced read xref table with the results of a brute force search");
                                    map2.clear();
                                    map2.putAll(this.m);
                                    break;
                                }
                                if (gi0Var != gi0Var2) {
                                    map3.put(gi0Var2, gi0Var);
                                } else {
                                    hashSet3.add(gi0Var2);
                                }
                            }
                            it2 = it;
                            vh0Var3 = vh0Var;
                        }
                    } else {
                        vh0Var = vh0Var3;
                    }
                } else {
                    vh0Var = vh0Var3;
                }
                xh0 xh0Var2 = this.c;
                ny6Var = (ny6) os5Var.c;
                if (ny6Var == null) {
                    map = null;
                } else {
                    map = ny6Var.b;
                }
                xh0Var2.m.putAll(map);
                return vh0Var;
            }
            hashSet2.add(Long.valueOf(j4));
            qy4Var.seek(j4);
            u();
            long j8 = j3;
            hashSet2.add(Long.valueOf(qy4Var.u));
            char c = 1;
            if (qy4Var.peek() == 120) {
                if (qy4Var.peek() == 120 && s().trim().equals("xref")) {
                    String strS = s();
                    qy4Var.y(strS.getBytes(go0.d).length);
                    os5Var.i(j4, 1);
                    if (strS.startsWith("trailer")) {
                        Log.w("PdfBox-Android", "skipping empty xref table");
                    } else {
                        while (true) {
                            String strP = p();
                            String str = "\\s";
                            char c2 = c;
                            String[] strArrSplit = strP.split("\\s");
                            if (strArrSplit.length == 2) {
                                int i2 = 0;
                                try {
                                    long j9 = Long.parseLong(strArrSplit[0]);
                                    try {
                                        int i3 = Integer.parseInt(strArrSplit[c2]);
                                        u();
                                        hashSet = hashSet2;
                                        long j10 = j9;
                                        boolean z3 = z2;
                                        while (i2 < i3 && !qy4Var.i() && !u10.e((char) qy4Var.peek())) {
                                            int i4 = i3;
                                            if (qy4Var.peek() == 116) {
                                                break;
                                            }
                                            String strP2 = p();
                                            String[] strArrSplit2 = strP2.split(str);
                                            int i5 = i2;
                                            String str2 = str;
                                            if (strArrSplit2.length < 3) {
                                                Log.w("PdfBox-Android", "invalid xref line: ".concat(strP2));
                                                break;
                                            }
                                            if (strArrSplit2[strArrSplit2.length - 1].equals("n")) {
                                                try {
                                                    long j11 = Long.parseLong(strArrSplit2[0]);
                                                    if (j11 > j8) {
                                                        os5Var.n(new gi0(j10, Integer.parseInt(strArrSplit2[c2])), j11);
                                                    } else {
                                                        continue;
                                                    }
                                                } catch (NumberFormatException e4) {
                                                    throw new IOException(e4);
                                                }
                                            } else if (!strArrSplit2[2].equals("f")) {
                                                lw.u(gt2.j("Corrupt XRefTable Entry - ObjID:", j10));
                                                return null;
                                            }
                                            j10++;
                                            u();
                                            i2 = i5 + 1;
                                            i3 = i4;
                                            str = str2;
                                        }
                                        u();
                                        if (!c()) {
                                            this.h = qy4Var.u;
                                            if (z3) {
                                                for (int iPeek = qy4Var.peek(); iPeek != 116 && u10.d(iPeek); iPeek = qy4Var.peek()) {
                                                    if (qy4Var.u == this.h) {
                                                        Log.w("PdfBox-Android", "Expected trailer object at offset " + this.h + ", keep trying");
                                                    }
                                                    p();
                                                }
                                            }
                                            if (qy4Var.peek() == 116) {
                                                long j12 = qy4Var.u;
                                                String strP3 = p();
                                                if (!strP3.trim().equals("trailer")) {
                                                    if (strP3.startsWith("trailer")) {
                                                        qy4Var.seek(j12 + 7);
                                                    }
                                                }
                                                u();
                                                vh0 vh0VarI = i();
                                                ny6 ny6Var3 = (ny6) os5Var.b;
                                                if (ny6Var3 == null) {
                                                    Log.w("PdfBox-Android", "Cannot add trailer because XRef start was not signalled.");
                                                } else {
                                                    ny6Var3.a = vh0VarI;
                                                }
                                                u();
                                                vh0Var2 = ((ny6) os5Var.b).a;
                                                ci0 ci0Var = ci0.t5;
                                                if (vh0Var2.k.containsKey(ci0Var)) {
                                                    int iR0 = vh0Var2.r0(ci0Var, null, -1);
                                                    long j13 = iR0;
                                                    long jA2 = A(j13);
                                                    if (jA2 > j5 && jA2 != j13) {
                                                        Log.w("PdfBox-Android", "/XRefStm offset " + iR0 + " is incorrect, corrected to " + jA2);
                                                        iR0 = (int) jA2;
                                                        vh0Var2.y0(ci0Var, iR0);
                                                    }
                                                    if (iR0 > 0) {
                                                        qy4Var.seek(iR0);
                                                        u();
                                                        try {
                                                            Q(j4, false);
                                                        } catch (IOException e5) {
                                                            if (!z3) {
                                                                throw e5;
                                                            }
                                                            Log.e("PdfBox-Android", "Failed to parse /XRefStm at offset " + iR0, e5);
                                                        }
                                                    } else {
                                                        if (!z3) {
                                                            lw.u(ps4.h(iR0, "Skipped XRef stream due to a corrupt offset:"));
                                                            return null;
                                                        }
                                                        Log.e("PdfBox-Android", "Skipped XRef stream due to a corrupt offset:" + iR0);
                                                    }
                                                }
                                                jQ2 = vh0Var2.t0(ci0.Y3);
                                                break;
                                            }
                                        } else {
                                            c = c2;
                                            hashSet2 = hashSet;
                                            z2 = z3;
                                        }
                                    } catch (NumberFormatException unused) {
                                        Log.w("PdfBox-Android", "XRefTable: invalid number of objects: ".concat(strP));
                                    }
                                } catch (NumberFormatException unused2) {
                                    Log.w("PdfBox-Android", "XRefTable: invalid ID for the first object: ".concat(strP));
                                }
                            } else {
                                Log.w("PdfBox-Android", "Unexpected XRefTable Entry: ".concat(strP));
                            }
                        }
                    }
                }
                throw new IOException("Expected trailer object at offset " + qy4Var.u);
            }
            hashSet = hashSet2;
            jQ2 = Q(j4, true);
            vh0Var2 = ((ny6) os5Var.b).a;
            if (jQ2 > j8) {
                long jA3 = A(jQ2);
                if (jA3 <= j5 || jA3 == jQ2) {
                    j4 = jQ2;
                } else {
                    ci0 ci0Var2 = ci0.Y3;
                    vh0Var2.getClass();
                    vh0Var2.z0(ci0Var2, bi0.j0(jA3));
                    j4 = jA3;
                }
            } else {
                j4 = jQ2;
            }
            HashSet hashSet4 = hashSet;
            if (hashSet4.contains(Long.valueOf(j4))) {
                lw.u(gt2.j("/Prev loop at offset ", j4));
                return null;
            }
            hashSet2 = hashSet4;
            j3 = j8;
            j2 = j5;
        }
    }

    public final long Q(long j, boolean z2) throws IOException {
        mn5 mn5Var;
        long jR = r();
        xh0 xh0Var = this.c;
        xh0Var.s = Math.max(xh0Var.s, jR);
        o();
        n(B);
        vh0 vh0VarI = i();
        ki0 ki0VarJ = J(vh0VarI);
        os5 os5Var = this.t;
        if (z2) {
            os5Var.i(j, 2);
            ny6 ny6Var = (ny6) os5Var.b;
            if (ny6Var == null) {
                Log.w("PdfBox-Android", "Cannot add trailer because XRef start was not signalled.");
            } else {
                ny6Var.a = ki0VarJ;
            }
        }
        ua4 ua4Var = new ua4(ki0VarJ, this.c, os5Var);
        int[] iArr = ua4Var.f;
        byte[] bArr = new byte[iArr[0] + iArr[1] + iArr[2]];
        while (true) {
            mn5Var = ua4Var.b;
            if (mn5Var.i() || !ua4Var.g.hasNext()) {
                break;
            }
            mn5Var.read(bArr);
            long jLongValue = ua4Var.g.next().longValue();
            int i = iArr[0];
            int iX = i == 0 ? 1 : (int) ua4.x(bArr, 0, i);
            if (iX != 0) {
                long jX = ua4.x(bArr, iArr[0], iArr[1]);
                gi0 gi0Var = new gi0(jLongValue, iX == 1 ? (int) ua4.x(bArr, iArr[0] + iArr[1], iArr[2]) : 0);
                os5 os5Var2 = ua4Var.e;
                if (iX == 1) {
                    os5Var2.n(gi0Var, jX);
                } else {
                    os5Var2.n(gi0Var, -jX);
                }
            }
        }
        mn5Var.close();
        ua4Var.c = null;
        ki0VarJ.close();
        return vh0VarI.t0(ci0.Y3);
    }

    public final void R() throws IOException {
        String str = this.g;
        if (this.q != null) {
            return;
        }
        vh0 vh0Var = this.c.o;
        ci0 ci0Var = ci0.y1;
        th0 th0VarS0 = vh0Var.s0(ci0Var);
        if (th0VarS0 == null || (th0VarS0 instanceof di0)) {
            return;
        }
        if (th0VarS0 instanceof fi0) {
            L((fi0) th0VarS0);
        }
        try {
            v84 v84Var = new v84(this.c.o.i0(ci0Var), (byte) 1);
            this.q = v84Var;
            yx5 yx5Var = new yx5(str);
            ij5 ij5VarN = v84Var.n();
            this.r = ij5VarN;
            ij5VarN.h(this.q, this.c.o.h0(ci0.m2), yx5Var);
            vv1 vv1Var = this.r.g;
        } catch (IOException e) {
            throw e;
        } catch (Exception e2) {
            throw new IOException("Error (" + e2.getClass().getSimpleName() + ") while creating security handler for decryption", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0054  */
    public final void S(ks1 ks1Var) throws IOException {
        byte b;
        byte[] bArr = y;
        int i = 0;
        byte[] bArr2 = bArr;
        while (true) {
            qy4 qy4Var = this.f;
            byte[] bArr3 = this.e;
            int i2 = qy4Var.read(bArr3, i, 2048 - i);
            if (i2 <= 0) {
                break;
            }
            int i3 = i2 + i;
            int i4 = i3 - 5;
            byte[] bArr4 = bArr2;
            int i5 = i;
            while (i < i3) {
                int i6 = i + 5;
                if (i5 != 0 || i6 >= i4 || ((b = bArr3[i6]) <= 116 && b >= 97)) {
                    byte b2 = bArr3[i];
                    if (b2 == bArr4[i5]) {
                        i5++;
                        if (i5 == bArr4.length) {
                            i++;
                            break;
                        }
                    } else if (i5 == 3) {
                        bArr4 = z;
                        if (b2 == bArr4[i5]) {
                            i5++;
                        } else {
                            if (b2 == 101) {
                                i5 = 1;
                            } else if (b2 == 110 || i5 != 7) {
                                i5 = 0;
                            } else {
                                i5 = 2;
                            }
                            bArr4 = bArr;
                        }
                    } else {
                        if (b2 == 101) {
                            i5 = 1;
                        } else if (b2 == 110) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                        }
                        bArr4 = bArr;
                    }
                } else {
                    i = i6;
                }
                i++;
            }
            int iMax = Math.max(0, i - i5);
            if (iMax > 0) {
                ks1Var.write(bArr3, 0, iMax);
            }
            if (i5 == bArr4.length) {
                qy4Var.y(i3 - iMax);
                break;
            } else {
                System.arraycopy(bArr4, 0, bArr3, 0, i5);
                i = i5;
                bArr2 = bArr4;
            }
        }
        ks1Var.flush();
    }

    public final void T(ji0 ji0Var, ei0 ei0Var) throws IOException {
        long jI0 = ei0Var.i0();
        while (jI0 > 0) {
            int i = jI0 > 8192 ? 8192 : (int) jI0;
            qy4 qy4Var = this.f;
            byte[] bArr = this.u;
            int i2 = qy4Var.read(bArr, 0, i);
            if (i2 <= 0) {
                throw new IOException("read error at offset " + qy4Var.u + ": expected " + i + " bytes, but read() returns " + i2);
            }
            ji0Var.write(bArr, 0, i2);
            jI0 -= (long) i2;
        }
    }

    public final vh0 U(fi0 fi0Var) throws IOException {
        gi0 gi0Var = new gi0(fi0Var.l, fi0Var.m);
        Long l = (Long) this.m.get(gi0Var);
        if (l == null) {
            return null;
        }
        qy4 qy4Var = this.f;
        long j = qy4Var.u;
        vh0 vh0VarV = V(gi0Var, l.longValue());
        qy4Var.seek(j);
        return vh0VarV;
    }

    public final vh0 V(gi0 gi0Var, long j) throws IOException {
        if (j < 0) {
            fi0 fi0VarF0 = this.c.f0(gi0Var);
            if (fi0VarF0.k == null) {
                O((int) (-j));
            }
            th0 th0Var = fi0VarF0.k;
            if (th0Var instanceof vh0) {
                return (vh0) th0Var;
            }
        } else {
            qy4 qy4Var = this.f;
            qy4Var.seek(j);
            r();
            o();
            n(B);
            if (qy4Var.peek() == 60) {
                try {
                    return i();
                } catch (IOException unused) {
                    Log.d("PdfBox-Android", "Skipped object " + gi0Var + ", either it's corrupt or not a dictionary");
                    return null;
                }
            }
        }
        return null;
    }

    public final boolean W(vh0 vh0Var) throws IOException {
        fi0 fi0VarF0;
        fi0 fi0VarB = null;
        fi0 fi0VarB2 = null;
        Long l = null;
        Long l2 = null;
        for (Map.Entry entry : this.m.entrySet()) {
            vh0 vh0VarV = V((gi0) entry.getKey(), ((Long) entry.getValue()).longValue());
            if (vh0VarV != null) {
                if (ci0.p0.equals(vh0VarV.j0(ci0.Z4))) {
                    fi0 fi0VarF1 = this.c.f0((gi0) entry.getKey());
                    fi0VarB = B(fi0VarF1, (Long) entry.getValue(), fi0VarB, l);
                    if (fi0VarB == fi0VarF1) {
                        l = (Long) entry.getValue();
                    }
                } else if (F(vh0VarV) && (fi0VarB2 = B((fi0VarF0 = this.c.f0((gi0) entry.getKey())), (Long) entry.getValue(), fi0VarB2, l2)) == fi0VarF0) {
                    l2 = (Long) entry.getValue();
                }
            }
        }
        if (fi0VarB != null) {
            vh0Var.z0(ci0.o4, fi0VarB);
        }
        if (fi0VarB2 != null) {
            vh0Var.z0(ci0.w2, fi0VarB2);
        }
        return fi0VarB != null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ac  */
    public final void x() throws Throwable {
        HashMap map;
        ki0 ki0Var;
        ki0 ki0Var2;
        long j;
        long j2;
        long j3;
        HashMap map2 = new HashMap();
        qy4 qy4Var = this.f;
        long j4 = qy4Var.u;
        long j5 = 6;
        qy4Var.seek(6L);
        char[] cArr = {' ', 'o', 'b', 'j'};
        while (!qy4Var.i()) {
            if (G(D)) {
                long j6 = j5;
                long j7 = qy4Var.u;
                long j8 = -1;
                int i = 1;
                boolean z2 = false;
                while (i < 40 && !z2) {
                    long j9 = j7 - ((long) (i * 10));
                    if (j9 > 0) {
                        qy4Var.seek(j9);
                        j2 = j6;
                        int i2 = 0;
                        while (true) {
                            if (i2 < 10) {
                                if (G(cArr)) {
                                    qy4Var.seek(j9 - 1);
                                    if (u10.d(qy4Var.peek())) {
                                        qy4Var.seek(j9 - 2);
                                        if (32 == this.b.peek()) {
                                            long j10 = j9 - 3;
                                            qy4Var.seek(j10);
                                            int i3 = 0;
                                            while (j10 > j2 && c()) {
                                                j10--;
                                                qy4Var.seek(j10);
                                                i3++;
                                            }
                                            if (i3 > 0) {
                                                qy4Var.read();
                                                j3 = qy4Var.u;
                                                map2.put(Long.valueOf(j3), new gi0(r(), o()));
                                            } else {
                                                j3 = j8;
                                            }
                                        } else {
                                            j3 = j8;
                                        }
                                    } else {
                                        j3 = j8;
                                    }
                                    Log.d("PdfBox-Android", "Dictionary start for object stream -> " + j3);
                                    j8 = j3;
                                    z2 = true;
                                    break;
                                }
                                j9++;
                                qy4Var.read();
                                i2++;
                            }
                        }
                        i++;
                        j6 = j2;
                        j7 = j7;
                    } else {
                        j2 = j6;
                    }
                    j7 = j7;
                    i++;
                    j6 = j2;
                    j7 = j7;
                }
                j = j6;
                qy4Var.seek(j7 + 7);
            } else {
                j = j5;
            }
            qy4Var.read();
            j5 = j;
        }
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            Long l2 = (Long) this.m.get(map2.get(l));
            if (l2 == null) {
                Log.w("PdfBox-Android", "Skipped incomplete object stream:" + map2.get(l) + " at " + l);
            } else {
                if (l.equals(l2)) {
                    qy4Var.seek(l.longValue());
                    long jR = r();
                    int iO = o();
                    n(B);
                    try {
                        vh0 vh0VarI = i();
                        int iR0 = vh0VarI.r0(ci0.G1, null, -1);
                        int iR1 = vh0VarI.r0(ci0.n3, null, -1);
                        if (iR0 == -1 || iR1 == -1) {
                            map = map2;
                        } else {
                            ki0 ki0VarJ = J(vh0VarI);
                            try {
                                try {
                                    ij5 ij5Var = this.r;
                                    if (ij5Var != null) {
                                        try {
                                            ij5Var.c(ki0VarJ, jR, iO);
                                        } catch (IOException unused) {
                                            ki0Var2 = ki0VarJ;
                                            jR = jR;
                                            map = map2;
                                            Log.d("PdfBox-Android", "Skipped corrupt stream: (" + jR + " 0 at offset " + l);
                                            if (ki0Var2 != null) {
                                                ki0Var2.close();
                                            }
                                            map2 = map;
                                            it = it;
                                            qy4Var = qy4Var;
                                            j4 = j4;
                                        }
                                    }
                                    try {
                                        try {
                                            la4 la4Var = new la4(ki0VarJ, this.c);
                                            ArrayList arrayList = new ArrayList(iR1);
                                            map = map2;
                                            int i4 = 0;
                                            while (i4 < iR1) {
                                                try {
                                                    int i5 = i4;
                                                    arrayList.add(Long.valueOf(la4Var.r()));
                                                    la4Var.q();
                                                    i4 = i5 + 1;
                                                } catch (IOException unused2) {
                                                    Log.d("PdfBox-Android", "Skipped corrupt stream: (" + jR + " 0 at offset " + l);
                                                    if (ki0Var2 != null) {
                                                        ki0Var2.close();
                                                    }
                                                    map2 = map;
                                                    it = it;
                                                    qy4Var = qy4Var;
                                                    j4 = j4;
                                                }
                                            }
                                            ki0VarJ.close();
                                            if (arrayList.size() < iR1) {
                                                Log.d("PdfBox-Android", "Skipped corrupt stream: (" + jR + " 0 at offset " + l);
                                                map2 = map;
                                            } else {
                                                ny6 ny6Var = (ny6) this.t.c;
                                                HashMap map3 = ny6Var == null ? null : ny6Var.b;
                                                Iterator it2 = arrayList.iterator();
                                                while (it2.hasNext()) {
                                                    Iterator it3 = it2;
                                                    Iterator it4 = it;
                                                    gi0 gi0Var = new gi0(((Long) it2.next()).longValue(), 0);
                                                    Long l3 = (Long) this.m.get(gi0Var);
                                                    if (l3 != null && l3.longValue() < 0) {
                                                        l3 = (Long) this.m.get(new gi0(Math.abs(l3.longValue()), 0));
                                                    }
                                                    if (l3 == null || l.longValue() > l3.longValue()) {
                                                        long j11 = -jR;
                                                        this.m.put(gi0Var, Long.valueOf(j11));
                                                        map3.put(gi0Var, Long.valueOf(j11));
                                                    }
                                                    it2 = it3;
                                                    it = it4;
                                                    qy4Var = qy4Var;
                                                    j4 = j4;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            ki0Var = ki0VarJ;
                                            if (ki0Var != null) {
                                                ki0Var.close();
                                            }
                                            throw th;
                                        }
                                    } catch (IOException unused3) {
                                        map = map2;
                                        Log.d("PdfBox-Android", "Skipped corrupt stream: (" + jR + " 0 at offset " + l);
                                        if (ki0Var2 != null) {
                                            ki0Var2.close();
                                        }
                                        map2 = map;
                                        it = it;
                                        qy4Var = qy4Var;
                                        j4 = j4;
                                    }
                                } catch (IOException unused4) {
                                    map = map2;
                                    ki0Var2 = ki0VarJ;
                                    jR = jR;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                ki0VarJ = ki0VarJ;
                            }
                        }
                    } catch (IOException unused5) {
                        map = map2;
                        jR = jR;
                        ki0Var2 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        ki0Var = null;
                    }
                } else {
                    map = map2;
                }
                qy4Var = qy4Var;
                j4 = j4;
                it = it;
                map2 = map;
                it = it;
                qy4Var = qy4Var;
                j4 = j4;
            }
        }
        qy4Var.seek(j4);
    }

    public final void y() throws IOException {
        long j;
        if (this.m == null) {
            Long l = this.n;
            long j2 = 6;
            qy4 qy4Var = this.f;
            if (l == null) {
                long j3 = qy4Var.u;
                qy4Var.seek(6L);
                while (!qy4Var.i()) {
                    if (G(A)) {
                        long j4 = qy4Var.u;
                        qy4Var.seek(5 + j4);
                        try {
                            u();
                            if (!G(v)) {
                                r();
                                o();
                            }
                        } catch (IOException unused) {
                            this.n = Long.valueOf(j4);
                        }
                    }
                    qy4Var.read();
                }
                qy4Var.seek(j3);
                if (this.n == null) {
                    this.n = Long.MAX_VALUE;
                }
            }
            this.m = new HashMap();
            long j5 = qy4Var.u;
            char[] cArr = {'n', 'd', 'o'};
            char[] cArr2 = {'b', 'j'};
            long j6 = Long.MIN_VALUE;
            long j7 = 6;
            int i = Integer.MIN_VALUE;
            boolean z2 = false;
            long j8 = Long.MIN_VALUE;
            while (true) {
                qy4Var.seek(j7);
                long j9 = j2;
                int i2 = qy4Var.read();
                long j10 = j7 + 1;
                if (u10.g(i2) && G(B)) {
                    qy4Var.seek((-1) + j7);
                    int iPeek = qy4Var.peek();
                    if (u10.d(iPeek)) {
                        int i3 = iPeek - 48;
                        j = j8;
                        long j11 = j7 - 2;
                        qy4Var.seek(j11);
                        mn5 mn5Var = this.b;
                        if (u10.g(mn5Var.peek())) {
                            while (j11 > j9 && u10.g(mn5Var.peek())) {
                                j11--;
                                qy4Var.seek(j11);
                            }
                            boolean z3 = false;
                            while (j11 > j9 && c()) {
                                j11--;
                                qy4Var.seek(j11);
                                z3 = true;
                            }
                            if (z3) {
                                qy4Var.read();
                                long jR = r();
                                if (j > 0) {
                                    this.m.put(new gi0(j6, i), Long.valueOf(j));
                                }
                                j8 = j11 + 1;
                                i = i3;
                                j6 = jR;
                                z2 = false;
                                j10 = j7 + 3;
                            }
                        }
                        j7 = j10;
                    } else {
                        j = j8;
                    }
                    j8 = j;
                    j7 = j10;
                } else {
                    long j12 = j8;
                    if (i2 == 101 && G(cArr)) {
                        long j13 = 4 + j7;
                        qy4Var.seek(j13);
                        if (qy4Var.i()) {
                            j7 = j13;
                        } else if (G(cArr2)) {
                            j7 += j9;
                        } else {
                            j7 = j13;
                        }
                        z2 = true;
                    } else {
                        j7 = j10;
                    }
                    j8 = j12;
                }
                if (j7 >= this.n.longValue() || qy4Var.i()) {
                    break;
                } else {
                    j2 = j9;
                }
            }
            if ((this.n.longValue() < Long.MAX_VALUE || z2) && j8 > 0) {
                this.m.put(new gi0(j6, i), Long.valueOf(j8));
            }
            qy4Var.seek(j5);
        }
    }
}
