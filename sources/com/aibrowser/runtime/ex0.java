package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class ex0 {
    public boolean a;
    public Object b;

    public /* synthetic */ ex0(Object obj) {
        this.b = obj;
        this.a = true;
    }

    public void a() {
        this.a = false;
    }

    public void b(byte b) {
        ((ho2) this.b).j(String.valueOf(b));
    }

    public void c(char c) {
        ho2 ho2Var = (ho2) this.b;
        ho2Var.d(ho2Var.b, 1);
        char[] cArr = (char[]) ho2Var.c;
        int i = ho2Var.b;
        ho2Var.b = i + 1;
        cArr[i] = c;
    }

    public void d(int i) {
        ((ho2) this.b).j(String.valueOf(i));
    }

    public void e(long j) {
        ((ho2) this.b).j(String.valueOf(j));
    }

    public void f(short s) {
        ((ho2) this.b).j(String.valueOf(s));
    }

    public void g(String str) {
        byte b;
        str.getClass();
        ho2 ho2Var = (ho2) this.b;
        ho2Var.d(ho2Var.b, str.length() + 2);
        char[] cArr = (char[]) ho2Var.c;
        int i = ho2Var.b;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            byte[] bArr = d06.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    ho2Var.d(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr2 = d06.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        ((char[]) ho2Var.c)[i4] = cCharAt;
                        i4 = i6;
                    } else if (b == 1) {
                        String str2 = d06.a[cCharAt];
                        str2.getClass();
                        ho2Var.d(i4, str2.length());
                        str2.getChars(0, str2.length(), (char[]) ho2Var.c, i4);
                        int length3 = str2.length() + i4;
                        ho2Var.b = length3;
                        i4 = length3;
                    } else {
                        char[] cArr2 = (char[]) ho2Var.c;
                        cArr2[i4] = '\\';
                        cArr2[i4 + 1] = (char) b;
                        i4 += 2;
                        ho2Var.b = i4;
                    }
                }
                ho2Var.d(i4, 1);
                ((char[]) ho2Var.c)[i4] = '\"';
                ho2Var.b = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        ho2Var.b = i3 + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ex0(jh6 jh6Var, int i) {
        this.b = jh6Var;
        this.a = i;
    }

    public void h() {
    }

    public void i() {
    }
}
