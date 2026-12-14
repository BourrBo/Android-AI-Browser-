package com.aibrowser.runtime;

import android.util.Log;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.StringWriter;
import java.text.Bidi;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sa4 extends oc3 {
    public static final float L;
    public static final float M;
    public static final String[] N;
    public static final HashMap O;
    public final boolean A;
    public final float B;
    public final float C;
    public final float D;
    public final float E;
    public ArrayList F;
    public final ArrayList G;
    public final HashMap H;
    public StringWriter I;
    public boolean J;
    public ArrayList K;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public final boolean z;

    static {
        String property;
        String property2;
        BufferedInputStream bufferedInputStream = null;
        try {
            String lowerCase = sa4.class.getSimpleName().toLowerCase();
            property = System.getProperty(lowerCase + ".indent");
            try {
                property2 = System.getProperty(lowerCase + ".drop");
            } catch (SecurityException unused) {
                property2 = null;
            }
        } catch (SecurityException unused2) {
            property = null;
        }
        if (property != null && property.length() > 0) {
            try {
                L = Float.parseFloat(property);
            } catch (NumberFormatException unused3) {
            }
        }
        if (property2 != null && property2.length() > 0) {
            try {
                M = Float.parseFloat(property2);
            } catch (NumberFormatException unused4) {
            }
        }
        N = new String[]{"\\.", "\\d+\\.", "\\[\\d+\\]", "\\d+\\)", "[A-Z]\\.", "[a-z]\\.", "[A-Z]\\)", "[a-z]\\)", "[IVXL]+\\.", "[ivxl]+\\."};
        O = new HashMap();
        try {
            try {
                bufferedInputStream = pp2.b() ? new BufferedInputStream(pp2.a("com/tom_roush/pdfbox/resources/text/BidiMirroring.txt")) : new BufferedInputStream(sa4.class.getResourceAsStream("/com/tom_roush/pdfbox/resources/text/BidiMirroring.txt"));
                C(bufferedInputStream);
            } catch (IOException e) {
                Log.w("PdfBox-Android", "Could not parse BidiMirroring.txt, mirroring char map will be empty: " + e.getMessage());
            }
        } finally {
            try {
                bufferedInputStream.close();
            } catch (IOException e2) {
                Log.e("PdfBox-Android", "Could not close BidiMirroring.txt ", e2);
            }
        }
    }

    public sa4() {
        String property = System.getProperty("line.separator");
        this.m = property;
        this.n = " ";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = property;
        this.s = "";
        this.t = "";
        this.u = 0;
        this.v = 1;
        this.w = Integer.MAX_VALUE;
        this.x = -1;
        this.y = -1;
        this.z = true;
        this.A = true;
        this.B = L;
        this.C = M;
        this.D = 0.5f;
        this.E = 0.3f;
        this.F = null;
        this.G = new ArrayList();
        this.H = new HashMap();
        this.K = null;
    }

    public static LinkedList B(ArrayList arrayList) {
        LinkedList linkedList = new LinkedList();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            xb6 xb6Var = ((pa4) it.next()).a;
            if (xb6Var == null) {
                linkedList.add(x(sb.toString(), new ArrayList(arrayList2)));
                sb = new StringBuilder();
                arrayList2.clear();
            } else {
                sb.append(xb6Var.p);
                arrayList2.add(xb6Var);
            }
        }
        if (sb.length() > 0) {
            linkedList.add(x(sb.toString(), arrayList2));
        }
        return linkedList;
    }

    public static void C(BufferedInputStream bufferedInputStream) throws IOException {
        LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(bufferedInputStream));
        while (true) {
            String line = lineNumberReader.readLine();
            if (line == null) {
                return;
            }
            int iIndexOf = line.indexOf(35);
            if (iIndexOf != -1) {
                line = line.substring(0, iIndexOf);
            }
            if (line.length() >= 2) {
                StringTokenizer stringTokenizer = new StringTokenizer(line, ";");
                int iCountTokens = stringTokenizer.countTokens();
                Character[] chArr = new Character[iCountTokens];
                for (int i = 0; i < iCountTokens; i++) {
                    chArr[i] = Character.valueOf((char) Integer.parseInt(stringTokenizer.nextToken().trim(), 16));
                }
                if (iCountTokens == 2) {
                    O.put(chArr[0], chArr[1]);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    public static ra4 x(String str, ArrayList arrayList) {
        String strZ;
        int length = str.length();
        StringBuilder sb = null;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if ((64256 <= cCharAt && cCharAt <= 65023) || (65136 <= cCharAt && cCharAt <= 65279)) {
                if (sb == null) {
                    sb = new StringBuilder(length * 2);
                }
                sb.append((CharSequence) str, i2, i);
                if (cCharAt != 65010 || i <= 0) {
                    sb.append(Normalizer.normalize(str.substring(i, i + 1), Normalizer.Form.NFKC).trim());
                } else {
                    int i3 = i - 1;
                    if (str.charAt(i3) == 1575 || str.charAt(i3) == 65165) {
                        sb.append("لله");
                    } else {
                        sb.append(Normalizer.normalize(str.substring(i, i + 1), Normalizer.Form.NFKC).trim());
                    }
                }
                i2 = i + 1;
            }
            i++;
        }
        if (sb == null) {
            strZ = z(str);
        } else {
            sb.append((CharSequence) str, i2, i);
            strZ = z(sb.toString());
        }
        ra4 ra4Var = new ra4();
        ra4Var.a = strZ;
        return ra4Var;
    }

    public static String z(String str) {
        Bidi bidi = new Bidi(str, -2);
        if (!bidi.isMixed() && bidi.getBaseLevel() == 0) {
            return str;
        }
        int runCount = bidi.getRunCount();
        byte[] bArr = new byte[runCount];
        Integer[] numArr = new Integer[runCount];
        for (int i = 0; i < runCount; i++) {
            bArr[i] = (byte) bidi.getRunLevel(i);
            numArr[i] = Integer.valueOf(i);
        }
        Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < runCount; i2++) {
            int iIntValue = numArr[i2].intValue();
            int runStart = bidi.getRunStart(iIntValue);
            int runLimit = bidi.getRunLimit(iIntValue);
            if ((bArr[iIntValue] & 1) != 0) {
                while (true) {
                    runLimit--;
                    if (runLimit >= runStart) {
                        char cCharAt = str.charAt(runLimit);
                        if (Character.isMirrored(str.codePointAt(runLimit))) {
                            Character chValueOf = Character.valueOf(cCharAt);
                            HashMap map = O;
                            if (map.containsKey(chValueOf)) {
                                sb.append(map.get(Character.valueOf(cCharAt)));
                            } else {
                                sb.append(cCharAt);
                            }
                        } else {
                            sb.append(cCharAt);
                        }
                    }
                }
            } else {
                sb.append((CharSequence) str, runStart, runLimit);
            }
        }
        return sb.toString();
    }

    public final Pattern A(qa4 qa4Var) {
        String str = qa4Var.e.p;
        if (this.K == null) {
            this.K = new ArrayList();
            for (String str2 : N) {
                this.K.add(Pattern.compile(str2));
            }
        }
        for (Pattern pattern : this.K) {
            if (pattern.matcher(str).matches()) {
                return pattern;
            }
        }
        return null;
    }

    public final void D(LinkedList linkedList) throws IOException {
        int size = linkedList.size();
        for (int i = 0; i < size; i++) {
            this.I.write(((ra4) linkedList.get(i)).a);
            if (i < size - 1) {
                this.I.write(this.n);
            }
        }
    }

    public final void E() throws IOException {
        if (!this.J) {
            F();
        }
        this.I.write(this.p);
        this.J = false;
    }

    public final void F() throws IOException {
        if (this.J) {
            E();
            this.J = false;
        }
        this.I.write(this.o);
        this.J = true;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0356 A[PHI: r8 r12 r17 r21
  0x0356: PHI (r8v4 com.aibrowser.runtime.qa4) = (r8v3 com.aibrowser.runtime.qa4), (r8v10 com.aibrowser.runtime.qa4) binds: [B:93:0x022a, B:161:0x034f] A[DONT_GENERATE, DONT_INLINE]
  0x0356: PHI (r12v3 float) = (r12v2 float), (r12v16 float) binds: [B:93:0x022a, B:161:0x034f] A[DONT_GENERATE, DONT_INLINE]
  0x0356: PHI (r17v2 boolean) = (r17v1 boolean), (r17v4 boolean) binds: [B:93:0x022a, B:161:0x034f] A[DONT_GENERATE, DONT_INLINE]
  0x0356: PHI (r21v3 float) = (r21v2 float), (r21v7 float) binds: [B:93:0x022a, B:161:0x034f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02d2, code lost:
    
        if (r8.b == false) goto L113;
     */
    @Override // com.aibrowser.runtime.oc3, com.aibrowser.runtime.na4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(com.aibrowser.runtime.kc4 r28) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 956
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.sa4.i(com.aibrowser.runtime.kc4):void");
    }

    public final String y(ga4 ga4Var) throws IOException {
        StringWriter stringWriter = new StringWriter();
        this.u = 0;
        ArrayList arrayList = this.G;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.H.clear();
        this.I = stringWriter;
        nc4 nc4VarD = ga4Var.a().d();
        this.x = -1;
        this.y = -1;
        Iterator it = nc4VarD.iterator();
        while (true) {
            mc4 mc4Var = (mc4) it;
            if (!mc4Var.hasNext()) {
                return stringWriter.toString();
            }
            kc4 kc4Var = (kc4) mc4Var.next();
            this.u++;
            if (kc4Var.l()) {
                i(kc4Var);
            }
        }
    }
}
