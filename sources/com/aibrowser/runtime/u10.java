package com.aibrowser.runtime;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u10 {
    public static final int d = Long.toString(Long.MAX_VALUE).length();
    public final CharsetDecoder a = go0.f.newDecoder();
    public final mn5 b;
    public xh0 c;

    public u10(mn5 mn5Var) {
        this.b = mn5Var;
    }

    public static boolean d(int i) {
        return i >= 48 && i <= 57;
    }

    public static boolean e(int i) {
        return i == 32 || i == 13 || i == 10 || i == 9 || i == 62 || i == 60 || i == 91 || i == 47 || i == 93 || i == 41 || i == 40 || i == 0 || i == 12 || i == 37;
    }

    public static boolean f(char c) {
        if (d(c)) {
            return true;
        }
        if (c < 'a' || c > 'f') {
            return c >= 'A' && c <= 'F';
        }
        return true;
    }

    public static boolean g(int i) {
        return i == 0 || i == 9 || i == 12 || i == 10 || i == 13 || i == 32;
    }

    public final int a(int i) {
        byte b;
        byte[] bArr = new byte[3];
        mn5 mn5Var = this.b;
        int i2 = mn5Var.read(bArr);
        if (i2 == 3 && bArr[0] == 13 && (((b = bArr[1]) == 10 && bArr[2] == 47) || bArr[2] == 62 || b == 47 || b == 62)) {
            i = 0;
        }
        if (i2 > 0) {
            mn5Var.o(i2, bArr);
        }
        return i;
    }

    public final fi0 b(gi0 gi0Var) throws IOException {
        xh0 xh0Var = this.c;
        if (xh0Var != null) {
            return xh0Var.f0(gi0Var);
        }
        StringBuilder sb = new StringBuilder("object reference ");
        sb.append(gi0Var);
        long position = this.b.getPosition();
        sb.append(" at offset ");
        sb.append(position);
        sb.append(" in content stream");
        throw new IOException(sb.toString());
    }

    public final boolean c() {
        return d(this.b.peek());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    public final rh0 h() throws IOException {
        mn5 mn5Var = this.b;
        long position = mn5Var.getPosition();
        m('[');
        rh0 rh0Var = new rh0();
        u();
        while (true) {
            int iPeek = mn5Var.peek();
            if (iPeek <= 0 || ((char) iPeek) == ']') {
                break;
            }
            th0 th0VarL = l();
            if (th0VarL instanceof fi0) {
                ArrayList arrayList = rh0Var.k;
                if (arrayList.size() <= 0 || !(rh0Var.g0(arrayList.size() - 1) instanceof bi0)) {
                    th0VarL = null;
                } else {
                    bi0 bi0Var = (bi0) rh0Var.k0(arrayList.size() - 1);
                    if (arrayList.size() <= 0 || !(rh0Var.g0(arrayList.size() - 1) instanceof bi0)) {
                        th0VarL = null;
                    } else {
                        th0VarL = b(new gi0(((bi0) rh0Var.k0(arrayList.size() - 1)).k, (int) bi0Var.k));
                    }
                }
            }
            if (th0VarL == null) {
                Log.w("PdfBox-Android", "Corrupt array element at offset " + mn5Var.getPosition() + ", start offset: " + position);
                String strS = s();
                if (!strS.isEmpty() || mn5Var.peek() != 91) {
                    mn5Var.V(strS.getBytes(go0.d));
                    if ("endobj".equals(strS) || "endstream".equals(strS)) {
                    }
                }
                return rh0Var;
            }
            rh0Var.f0(th0VarL);
            u();
        }
        mn5Var.read();
        u();
        return rh0Var;
    }

    public final vh0 i() throws IOException {
        m('<');
        m('<');
        u();
        vh0 vh0Var = new vh0();
        boolean z = false;
        while (!z) {
            u();
            mn5 mn5Var = this.b;
            char cPeek = (char) mn5Var.peek();
            if (cPeek == '>') {
                z = true;
            } else if (cPeek == '/') {
                ci0 ci0VarJ = j();
                if (ci0VarJ == null || ci0VarJ.k.isEmpty()) {
                    Log.w("PdfBox-Android", "Empty COSName at offset " + mn5Var.getPosition());
                }
                long position = mn5Var.getPosition();
                th0 th0VarL = l();
                u();
                if ((th0VarL instanceof ei0) && c()) {
                    long position2 = mn5Var.getPosition();
                    th0 th0VarL2 = l();
                    u();
                    m('R');
                    boolean z2 = th0VarL instanceof bi0;
                    di0 di0Var = di0.k;
                    if (!z2) {
                        Log.e("PdfBox-Android", "expected number, actual=" + th0VarL + " at offset " + position);
                    } else if (th0VarL2 instanceof bi0) {
                        long j = ((bi0) th0VarL).k;
                        if (j <= 0) {
                            Log.w("PdfBox-Android", "invalid object number value =" + j + " at offset " + position);
                        } else {
                            int i = (int) ((bi0) th0VarL2).k;
                            if (i < 0) {
                                Log.e("PdfBox-Android", "invalid generation number value =" + i + " at offset " + position);
                            } else {
                                th0VarL = b(new gi0(j, i));
                            }
                        }
                    } else {
                        Log.e("PdfBox-Android", "expected number, actual=" + th0VarL2 + " at offset " + position2);
                    }
                    th0VarL = di0Var;
                }
                u();
                if (th0VarL == null) {
                    Log.w("PdfBox-Android", "Bad dictionary declaration at offset " + mn5Var.getPosition());
                    return vh0Var;
                }
                if (!(th0VarL instanceof bi0) || ((bi0) th0VarL).l) {
                    vh0Var.z0(ci0VarJ, th0VarL);
                } else {
                    Log.w("PdfBox-Android", "Skipped out of range number value at offset " + mn5Var.getPosition());
                }
            } else {
                Log.w("PdfBox-Android", "Invalid dictionary, found: '" + cPeek + "' but expected: '/' at offset " + mn5Var.getPosition());
                int i2 = mn5Var.read();
                while (i2 != -1 && i2 != 47 && i2 != 62) {
                    if (i2 == 101 && mn5Var.read() == 110 && mn5Var.read() == 100) {
                        int i3 = mn5Var.read();
                        boolean z3 = i3 == 115 && mn5Var.read() == 116 && mn5Var.read() == 114 && mn5Var.read() == 101 && mn5Var.read() == 97 && mn5Var.read() == 109;
                        boolean z4 = !z3 && i3 == 111 && mn5Var.read() == 98 && mn5Var.read() == 106;
                        if (z3 || z4) {
                            return vh0Var;
                        }
                    }
                    i2 = mn5Var.read();
                }
                if (i2 == -1) {
                    return vh0Var;
                }
                mn5Var.K(i2);
            }
        }
        m('>');
        m('>');
        return vh0Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    public final ci0 j() throws IOException {
        String str;
        m('/');
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        mn5 mn5Var = this.b;
        int i = mn5Var.read();
        while (i != -1) {
            if (i == 35) {
                int i2 = mn5Var.read();
                int i3 = mn5Var.read();
                char c = (char) i2;
                if (!f(c)) {
                    if (i3 != -1) {
                    }
                    Log.e("PdfBox-Android", "Premature EOF in BaseParser#parseCOSName");
                    i = -1;
                    break;
                }
                char c2 = (char) i3;
                if (f(c2)) {
                    String str2 = Character.toString(c) + c2;
                    try {
                        byteArrayOutputStream.write(Integer.parseInt(str2, 16));
                        i2 = mn5Var.read();
                    } catch (NumberFormatException e) {
                        throw new IOException(ps4.l("Error: expected hex digit, actual='", str2, "'"), e);
                    }
                } else {
                    if (i3 != -1 || i2 == -1) {
                        Log.e("PdfBox-Android", "Premature EOF in BaseParser#parseCOSName");
                        i = -1;
                        break;
                    }
                    mn5Var.K(i3);
                    byteArrayOutputStream.write(i);
                }
                i = i2;
            } else {
                if (e(i)) {
                    break;
                }
                byteArrayOutputStream.write(i);
                i = mn5Var.read();
            }
        }
        if (i != -1) {
            mn5Var.K(i);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            this.a.decode(ByteBuffer.wrap(byteArray));
            str = new String(byteArray, go0.f);
        } catch (CharacterCodingException unused) {
            str = new String(byteArray, go0.e);
        }
        return ci0.f0(str);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0194  */
    /* JADX WARN: Code duplicated, block: B:154:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x00d3 A[SYNTHETIC] */
    public final li0 k() throws IOException {
        int i;
        mn5 mn5Var = this.b;
        char c = (char) mn5Var.read();
        int iA = 1;
        if (c == '<') {
            StringBuilder sb = new StringBuilder();
            while (true) {
                int i2 = mn5Var.read();
                char c2 = (char) i2;
                if (!f(c2)) {
                    if (i2 == 62) {
                        break;
                    }
                    if (i2 < 0) {
                        lw.u("Missing closing bracket for hex string. Reached EOS.");
                        return null;
                    }
                    if (i2 != 32 && i2 != 10 && i2 != 9 && i2 != 13 && i2 != 8 && i2 != 12) {
                        if (sb.length() % 2 != 0) {
                            sb.deleteCharAt(sb.length() - 1);
                        }
                        do {
                            i = mn5Var.read();
                            if (i == 62) {
                                break;
                            }
                        } while (i >= 0);
                        if (i >= 0) {
                            break;
                        }
                        lw.u("Missing closing bracket for hex string. Reached EOS.");
                        return null;
                    }
                } else {
                    sb.append(c2);
                }
            }
            String string = sb.toString();
            boolean z = li0.l;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            StringBuilder sb2 = new StringBuilder(string.trim());
            if (sb2.length() % 2 != 0) {
                sb2.append('0');
            }
            int length = sb2.length();
            int i3 = 0;
            while (i3 < length) {
                int i4 = i3 + 2;
                try {
                    byteArrayOutputStream.write(Integer.parseInt(sb2.substring(i3, i4), 16));
                } catch (NumberFormatException e) {
                    if (!li0.l) {
                        throw new IOException("Invalid hex string: ".concat(string), e);
                    }
                    Log.w("PdfBox-Android", "Encountered a malformed hex string");
                    byteArrayOutputStream.write(63);
                }
                i3 = i4;
            }
            return new li0(byteArrayOutputStream.toByteArray());
        }
        if (c != '(') {
            throw new IOException("parseCOSString string should start with '(' or '<' and not '" + c + "' at offset " + mn5Var.getPosition());
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        int i5 = mn5Var.read();
        while (iA > 0 && i5 != -1) {
            char c3 = (char) i5;
            if (c3 == ')') {
                iA = a(iA - 1);
                if (iA != 0) {
                    byteArrayOutputStream2.write(c3);
                }
            } else if (c3 == '(') {
                iA++;
                byteArrayOutputStream2.write(c3);
            } else if (c3 == '\\') {
                char c4 = (char) mn5Var.read();
                if (c4 == '\n' || c4 == '\r') {
                    i5 = mn5Var.read();
                    while (true) {
                        if ((10 == i5 || 13 == i5) && i5 != -1) {
                            i5 = mn5Var.read();
                        }
                    }
                } else if (c4 == '\\') {
                    byteArrayOutputStream2.write(c4);
                } else if (c4 == 'b') {
                    byteArrayOutputStream2.write(8);
                } else if (c4 == 'f') {
                    byteArrayOutputStream2.write(12);
                } else if (c4 == 'n') {
                    byteArrayOutputStream2.write(10);
                } else if (c4 == 'r') {
                    byteArrayOutputStream2.write(13);
                } else if (c4 == 't') {
                    byteArrayOutputStream2.write(9);
                } else if (c4 == '(') {
                    byteArrayOutputStream2.write(c4);
                } else if (c4 != ')') {
                    switch (c4) {
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(c4);
                            i5 = mn5Var.read();
                            char c5 = (char) i5;
                            if (c5 >= '0' && c5 <= '7') {
                                sb3.append(c5);
                                i5 = mn5Var.read();
                                char c6 = (char) i5;
                                if (c6 >= '0' && c6 <= '7') {
                                    sb3.append(c6);
                                    i5 = -2;
                                }
                            }
                            try {
                                byteArrayOutputStream2.write(Integer.parseInt(sb3.toString(), 8));
                            } catch (NumberFormatException e2) {
                                throw new IOException("Error: Expected octal character, actual='" + ((Object) sb3) + "'", e2);
                            }
                            break;
                        default:
                            byteArrayOutputStream2.write(c4);
                            break;
                    }
                } else {
                    iA = a(iA);
                    if (iA != 0) {
                        byteArrayOutputStream2.write(c4);
                    } else {
                        byteArrayOutputStream2.write(92);
                    }
                }
                if (i5 != -2) {
                    i5 = mn5Var.read();
                }
            } else {
                byteArrayOutputStream2.write(c3);
            }
            i5 = -2;
            if (i5 != -2) {
                i5 = mn5Var.read();
            }
        }
        if (i5 != -1) {
            mn5Var.K(i5);
        }
        return new li0(byteArrayOutputStream2.toByteArray());
    }

    public final th0 l() throws IOException {
        u();
        mn5 mn5Var = this.b;
        char cPeek = (char) mn5Var.peek();
        if (cPeek == '(') {
            return k();
        }
        if (cPeek == '/') {
            return j();
        }
        if (cPeek == '<') {
            int i = mn5Var.read();
            char cPeek2 = (char) mn5Var.peek();
            mn5Var.K(i);
            return cPeek2 == '<' ? i() : k();
        }
        if (cPeek == 'R') {
            mn5Var.read();
            return new fi0(null);
        }
        if (cPeek == '[') {
            return h();
        }
        if (cPeek == 'f') {
            String str = new String(mn5Var.h(5), go0.d);
            if (str.equals("false")) {
                return uh0.o;
            }
            StringBuilder sb = new StringBuilder("expected false actual='");
            sb.append(str);
            sb.append("' ");
            sb.append(mn5Var);
            long position = mn5Var.getPosition();
            sb.append("' at offset ");
            sb.append(position);
            throw new IOException(sb.toString());
        }
        if (cPeek == 'n') {
            n(new char[]{'n', 'u', 'l', 'l'});
            return di0.k;
        }
        if (cPeek == 't') {
            String str2 = new String(mn5Var.h(4), go0.d);
            if (str2.equals("true")) {
                return uh0.n;
            }
            StringBuilder sb2 = new StringBuilder("expected true actual='");
            sb2.append(str2);
            sb2.append("' ");
            sb2.append(mn5Var);
            long position2 = mn5Var.getPosition();
            sb2.append("' at offset ");
            sb2.append(position2);
            throw new IOException(sb2.toString());
        }
        if (cPeek == 65535) {
            return null;
        }
        if (Character.isDigit(cPeek) || cPeek == '-' || cPeek == '+' || cPeek == '.') {
            StringBuilder sb3 = new StringBuilder();
            int i2 = mn5Var.read();
            while (true) {
                char c = (char) i2;
                if (!Character.isDigit(c) && c != '-' && c != '+' && c != '.' && c != 'E' && c != 'e') {
                    break;
                }
                sb3.append(c);
                i2 = mn5Var.read();
            }
            if (i2 != -1) {
                mn5Var.K(i2);
            }
            return ei0.g0(sb3.toString());
        }
        long position3 = mn5Var.getPosition();
        String strS = s();
        if (!strS.isEmpty()) {
            if ("endobj".equals(strS) || "endstream".equals(strS)) {
                mn5Var.V(strS.getBytes(go0.d));
                return null;
            }
            Log.w("PdfBox-Android", "Skipped unexpected dir object = '" + strS + "' at offset " + mn5Var.getPosition() + " (start offset: " + position3 + ")");
            return null;
        }
        int iPeek = mn5Var.peek();
        throw new IOException("Unknown dir object c='" + cPeek + "' cInt=" + ((int) cPeek) + " peek='" + ((char) iPeek) + "' peekInt=" + iPeek + " at offset " + mn5Var.getPosition() + " (start offset: " + position3 + ")");
    }

    public final void m(char c) throws IOException {
        mn5 mn5Var = this.b;
        char c2 = (char) mn5Var.read();
        if (c2 == c) {
            return;
        }
        throw new IOException("expected='" + c + "' actual='" + c2 + "' at offset " + mn5Var.getPosition());
    }

    public final void n(char[] cArr) throws IOException {
        u();
        for (char c : cArr) {
            mn5 mn5Var = this.b;
            if (mn5Var.read() != c) {
                throw new IOException("Expected string '" + new String(cArr) + "' but missed at character '" + c + "' at offset " + mn5Var.getPosition());
            }
        }
        u();
    }

    public final int o() throws IOException {
        u();
        StringBuilder sbT = t();
        try {
            int i = Integer.parseInt(sbT.toString());
            if (i >= 0 && i <= 65535) {
                return i;
            }
            lw.u(ps4.i("Generation Number '", i, "' has more than 5 digits"));
            return 0;
        } catch (NumberFormatException e) {
            byte[] bytes = sbT.toString().getBytes(go0.d);
            mn5 mn5Var = this.b;
            mn5Var.V(bytes);
            throw new IOException("Error: Expected an integer type at offset " + mn5Var.getPosition() + ", instead got '" + ((Object) sbT) + "'", e);
        }
    }

    public final String p() throws IOException {
        int i;
        mn5 mn5Var = this.b;
        if (mn5Var.i()) {
            throw new IOException("Error: End-of-File, expected line at offset " + mn5Var.getPosition());
        }
        StringBuilder sb = new StringBuilder(11);
        while (true) {
            i = mn5Var.read();
            if (i == -1 || 10 == i || 13 == i) {
                break;
            }
            sb.append((char) i);
        }
        if (13 == i && 10 == mn5Var.peek()) {
            mn5Var.read();
        }
        return sb.toString();
    }

    public final long q() throws IOException {
        u();
        StringBuilder sbT = t();
        try {
            return Long.parseLong(sbT.toString());
        } catch (NumberFormatException e) {
            byte[] bytes = sbT.toString().getBytes(go0.d);
            mn5 mn5Var = this.b;
            mn5Var.V(bytes);
            throw new IOException("Error: Expected a long type at offset " + mn5Var.getPosition() + ", instead got '" + ((Object) sbT) + "'", e);
        }
    }

    public final long r() throws IOException {
        long jQ = q();
        if (jQ >= 0 && jQ < 10000000000L) {
            return jQ;
        }
        throw new IOException("Object Number '" + jQ + "' has more than 10 digits or is negative");
    }

    public final String s() {
        u();
        StringBuilder sb = new StringBuilder();
        mn5 mn5Var = this.b;
        int i = mn5Var.read();
        while (true) {
            char c = (char) i;
            if (e(c) || i == -1) {
                break;
            }
            sb.append(c);
            i = mn5Var.read();
        }
        if (i != -1) {
            mn5Var.K(i);
        }
        return sb.toString();
    }

    public final StringBuilder t() throws IOException {
        mn5 mn5Var;
        StringBuilder sb = new StringBuilder();
        do {
            mn5Var = this.b;
            int i = mn5Var.read();
            if (i < 48 || i > 57) {
                if (i != -1) {
                    mn5Var.K(i);
                }
                return sb;
            }
            sb.append((char) i);
        } while (sb.length() <= d);
        StringBuilder sb2 = new StringBuilder("Number '");
        sb2.append((Object) sb);
        long position = mn5Var.getPosition();
        sb2.append("' is getting too long, stop reading at offset ");
        sb2.append(position);
        throw new IOException(sb2.toString());
    }

    public final void u() {
        mn5 mn5Var = this.b;
        int i = mn5Var.read();
        while (true) {
            if (!g(i) && i != 37) {
                break;
            }
            if (i == 37) {
                i = mn5Var.read();
                while (10 != i && 13 != i && i != -1) {
                    i = mn5Var.read();
                }
            } else {
                i = mn5Var.read();
            }
        }
        if (i != -1) {
            mn5Var.K(i);
        }
    }

    public final void v() {
        mn5 mn5Var = this.b;
        int i = mn5Var.read();
        while (32 == i) {
            i = mn5Var.read();
        }
        if (13 != i) {
            if (10 != i) {
                mn5Var.K(i);
            }
        } else {
            int i2 = mn5Var.read();
            if (10 != i2) {
                mn5Var.K(i2);
            }
        }
    }
}
