package com.aibrowser.runtime;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.TextView;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uq {
    public final int a;
    public int b;
    public final Object c;
    public final Object d;

    public uq(CharSequence charSequence, int i, Locale locale) {
        this.c = charSequence;
        if (charSequence.length() < 0) {
            sl2.a("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            sl2.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.d = wordInstance;
        this.a = Math.max(0, -50);
        this.b = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new ao0(i, charSequence));
    }

    public static int d(int i, int i2) {
        return f(i2) + k(i);
    }

    public static int e(int i, int i2) {
        return f(i2) + k(i);
    }

    public static int f(int i) {
        if (i >= 0) {
            return i(i);
        }
        return 10;
    }

    public static int g(int i, d1 d1Var) {
        return h(d1Var) + k(i);
    }

    public static int h(d1 d1Var) {
        int iB = d1Var.b();
        return i(iB) + iB;
    }

    public static int i(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int j(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int k(int i) {
        return i(i << 3);
    }

    public static Handler m() {
        return new Handler(Looper.getMainLooper());
    }

    public static uq t(OutputStream outputStream, int i) {
        return new uq(outputStream, new byte[i]);
    }

    public void A(int i) throws IOException {
        if (i >= 0) {
            I(i);
        } else {
            J(i);
        }
    }

    public void B(int i, d1 d1Var) throws IOException {
        K(i, 2);
        C(d1Var);
    }

    public void C(d1 d1Var) throws IOException {
        I(d1Var.b());
        d1Var.f(this);
    }

    public void D(int i) throws IOException {
        byte b = (byte) i;
        if (this.b == this.a) {
            x();
        }
        byte[] bArr = (byte[]) this.c;
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = b;
    }

    public void E(wf0 wf0Var) throws IOException {
        int size = wf0Var.size();
        int i = this.b;
        int i2 = this.a;
        int i3 = i2 - i;
        byte[] bArr = (byte[]) this.c;
        if (i3 >= size) {
            wf0Var.c(0, i, size, bArr);
            this.b += size;
            return;
        }
        wf0Var.c(0, i, i3, bArr);
        int i4 = size - i3;
        this.b = i2;
        x();
        if (i4 <= i2) {
            wf0Var.c(i3, 0, i4, bArr);
            this.b = i4;
            return;
        }
        OutputStream outputStream = (OutputStream) this.d;
        if (i3 < 0) {
            bv1.d(30, i3, "Source offset < 0: ");
            return;
        }
        if (i4 < 0) {
            bv1.d(23, i4, "Length < 0: ");
            return;
        }
        int i5 = i3 + i4;
        if (i5 > wf0Var.size()) {
            bv1.d(39, i5, "Source end offset exceeded: ");
        } else if (i4 > 0) {
            wf0Var.p(outputStream, i3, i4);
        }
    }

    public void F(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i = this.b;
        int i2 = this.a;
        int i3 = i2 - i;
        byte[] bArr2 = (byte[]) this.c;
        if (i3 >= length) {
            System.arraycopy(bArr, 0, bArr2, i, length);
            this.b += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i, i3);
        int i4 = length - i3;
        this.b = i2;
        x();
        if (i4 > i2) {
            ((OutputStream) this.d).write(bArr, i3, i4);
        } else {
            System.arraycopy(bArr, i3, bArr2, 0, i4);
            this.b = i4;
        }
    }

    public void G(int i) throws IOException {
        D(i & 255);
        D((i >> 8) & 255);
        D((i >> 16) & 255);
        D((i >> 24) & 255);
    }

    public void H(long j) throws IOException {
        D(((int) j) & 255);
        D(((int) (j >> 8)) & 255);
        D(((int) (j >> 16)) & 255);
        D(((int) (j >> 24)) & 255);
        D(((int) (j >> 32)) & 255);
        D(((int) (j >> 40)) & 255);
        D(((int) (j >> 48)) & 255);
        D(((int) (j >> 56)) & 255);
    }

    public void I(int i) throws IOException {
        while ((i & (-128)) != 0) {
            D((i & 127) | 128);
            i >>>= 7;
        }
        D(i);
    }

    public void J(long j) throws IOException {
        while (((-128) & j) != 0) {
            D((((int) j) & 127) | 128);
            j >>>= 7;
        }
        D((int) j);
    }

    public void K(int i, int i2) {
        I((i << 3) | i2);
    }

    public void a(int i) {
        m().post(new h62(i, this));
    }

    public void b(Typeface typeface) {
        m().post(new ke(this, typeface, (byte) 6));
    }

    public void c(int i) {
        int i2 = this.b;
        boolean z = false;
        int i3 = this.a;
        if (i <= i2 && i3 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbQ = ps4.q("Invalid offset: ", i, ". Valid range is [", i3, " , ");
        sbQ.append(i2);
        sbQ.append("]");
        sl2.a(sbQ.toString());
    }

    public void l() throws IOException {
        x();
    }

    public boolean n(int i) {
        CharSequence charSequence = (CharSequence) this.c;
        int i2 = this.a + 1;
        if (i > this.b || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i3 = i - 1;
            if (!Character.isSurrogate(charSequence.charAt(i3))) {
                if (!fp1.d()) {
                    return false;
                }
                fp1 fp1VarA = fp1.a();
                if (fp1VarA.c() != 1 || fp1VarA.b(i3, charSequence) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean o(int i) {
        int i2 = this.a + 1;
        if (i > this.b || i2 > i) {
            return false;
        }
        return dc8.b(Character.codePointBefore((CharSequence) this.c, i));
    }

    public boolean p(int i) {
        c(i);
        if (!((BreakIterator) this.d).isBoundary(i)) {
            return false;
        }
        if (r(i) && r(i - 1) && r(i + 1)) {
            return false;
        }
        return i <= 0 || i >= ((CharSequence) this.c).length() - 1 || !(q(i) || q(i + 1));
    }

    public boolean q(int i) {
        CharSequence charSequence = (CharSequence) this.c;
        int i2 = i - 1;
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(charSequence.charAt(i2));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (qp2.o(unicodeBlockOf, unicodeBlock) && qp2.o(Character.UnicodeBlock.of(charSequence.charAt(i)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return qp2.o(Character.UnicodeBlock.of(charSequence.charAt(i)), unicodeBlock) && qp2.o(Character.UnicodeBlock.of(charSequence.charAt(i2)), Character.UnicodeBlock.KATAKANA);
    }

    public boolean r(int i) {
        CharSequence charSequence = (CharSequence) this.c;
        if (i >= this.b || this.a > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i)) && !Character.isSurrogate(charSequence.charAt(i))) {
            if (!fp1.d()) {
                return false;
            }
            fp1 fp1VarA = fp1.a();
            if (fp1VarA.c() != 1 || fp1VarA.b(i, charSequence) == -1) {
                return false;
            }
        }
        return true;
    }

    public boolean s(int i) {
        if (i >= this.b || this.a > i) {
            return false;
        }
        return dc8.b(Character.codePointAt((CharSequence) this.c, i));
    }

    public int u(int i) {
        c(i);
        int iFollowing = ((BreakIterator) this.d).following(i);
        return (r(iFollowing + (-1)) && r(iFollowing) && !q(iFollowing)) ? u(iFollowing) : iFollowing;
    }

    public void v(Typeface typeface) {
        int i = this.a;
        if (i != -1) {
            typeface = Typeface.create(typeface, i, (this.b & 2) != 0);
        }
        zq zqVar = (zq) this.d;
        WeakReference weakReference = (WeakReference) this.c;
        if (zqVar.n) {
            zqVar.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i2 = zqVar.j;
                if (zIsAttachedToWindow) {
                    textView.post(new vq(textView, typeface, i2));
                    return;
                }
                rj3 rj3Var = xq.a;
                String fontVariationSettings = textView.getFontVariationSettings();
                if (!TextUtils.isEmpty(fontVariationSettings)) {
                    xq.a(textView, null);
                }
                textView.setTypeface(typeface, i2);
                if (TextUtils.isEmpty(fontVariationSettings)) {
                    return;
                }
                xq.a(textView, fontVariationSettings);
            }
        }
    }

    public int w(int i) {
        c(i);
        int iPreceding = ((BreakIterator) this.d).preceding(i);
        return (r(iPreceding) && n(iPreceding) && !q(iPreceding)) ? w(iPreceding) : iPreceding;
    }

    public void x() throws IOException {
        ((OutputStream) this.d).write((byte[]) this.c, 0, this.b);
        this.b = 0;
    }

    public void y(int i, int i2) throws IOException {
        K(i, 0);
        A(i2);
    }

    public void z(int i, int i2) throws IOException {
        K(i, 0);
        A(i2);
    }

    public uq(OutputStream outputStream, byte[] bArr) {
        this.d = outputStream;
        this.c = bArr;
        this.b = 0;
        this.a = bArr.length;
    }

    public uq(zq zqVar, int i, int i2, WeakReference weakReference) {
        this.d = zqVar;
        this.a = i;
        this.b = i2;
        this.c = weakReference;
    }
}
