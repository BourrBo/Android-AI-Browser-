package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.ImageView;
import java.io.IOException;
import java.io.Serializable;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yf implements n36 {
    public final /* synthetic */ byte k;
    public int l;
    public Object m;
    public Object n;

    public yf(byte b) {
        this.k = b;
        switch (b) {
            case lo8.a /* 9 */:
                this.m = new Object[8];
                this.l = 0;
                break;
            default:
                this.m = new g02();
                this.n = new bv3();
                this.l = -1;
                break;
        }
    }

    public void a() {
        wy0 wy0Var;
        ImageView imageView = (ImageView) this.m;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            jn1.a(drawable);
        }
        if (drawable == null || (wy0Var = (wy0) this.n) == null) {
            return;
        }
        int[] drawableState = imageView.getDrawableState();
        PorterDuff.Mode mode = yp.b;
        m55.i(drawable, wy0Var, drawableState);
    }

    public char b() {
        return ((String) this.m).charAt(this.l);
    }

    public List c() {
        return (ArrayList) this.m;
    }

    @Override // com.aibrowser.runtime.n36
    public Object c0() {
        zz zzVar = (zz) this.m;
        ((oz5) zzVar.o).G((h00) this.n, this.l + 1, false);
        return null;
    }

    public char d() throws IOException {
        try {
            return (char) ((ByteBuffer) this.m).get();
        } catch (BufferUnderflowException unused) {
            lw.u("Premature end of buffer reached");
            return (char) 0;
        }
    }

    public int e() {
        return this.l;
    }

    public int f() {
        return this.l;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable g(h11 h11Var) {
        e02 e02Var;
        bv3 bv3Var;
        if (h11Var instanceof e02) {
            e02Var = (e02) h11Var;
            int i = e02Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                e02Var.n = i - Integer.MIN_VALUE;
            } else {
                e02Var = new e02(this, h11Var);
            }
        } else {
            e02Var = new e02(this, h11Var);
        }
        Object obj = e02Var.l;
        int i2 = e02Var.n;
        if (i2 == 0) {
            et2.M(obj);
            bv3 bv3Var2 = (bv3) this.n;
            e02Var.k = bv3Var2;
            e02Var.n = 1;
            Object objA = bv3Var2.a(e02Var);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
            }
            bv3Var = bv3Var2;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bv3Var = e02Var.k;
            et2.M(obj);
        }
        try {
            List listB = ((g02) this.m).b();
            int size = (this.l - listB.size()) + 1;
            ArrayList arrayList = new ArrayList(js0.p0(listB, 10));
            int i3 = 0;
            for (Object obj2 : listB) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    qp2.l0();
                    throw null;
                }
                arrayList.add(new jk2(i3 + size, (ef4) obj2));
                i3 = i4;
            }
            bv3Var.b(null);
            return arrayList;
        } catch (Throwable th) {
            bv3Var.b(null);
            throw th;
        }
    }

    public boolean h() {
        return this.l < ((String) this.m).length();
    }

    public void i(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.m;
        Context context = imageView.getContext();
        int[] iArr = jy4.f;
        os5 os5VarJ = os5.j(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) os5VarJ.b;
        Context context2 = imageView.getContext();
        TypedArray typedArray2 = (TypedArray) os5VarJ.b;
        WeakHashMap weakHashMap = xr6.a;
        ur6.b(imageView, context2, iArr, attributeSet, typedArray2, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = a88.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                jn1.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(os5VarJ.c(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(jn1.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            os5VarJ.l();
        }
    }

    public char j() {
        this.l++;
        if (h()) {
            return b();
        }
        return (char) 4;
    }

    public le6 k() {
        le6 le6Var = (le6) this.n;
        this.n = n(le6Var);
        return le6Var;
    }

    public boolean l(int i) {
        le6 le6Var = (le6) this.n;
        return le6Var != null && le6Var.c == i;
    }

    public String m() throws IOException {
        ByteBuffer byteBuffer = (ByteBuffer) this.m;
        StringBuilder sb = new StringBuilder();
        while (byteBuffer.hasRemaining()) {
            byteBuffer.mark();
            char cD = d();
            if (Character.isWhitespace(cD) || cD == '(' || cD == ')' || cD == '<' || cD == '>' || cD == '[' || cD == ']' || cD == '{' || cD == '}' || cD == '/' || cD == '%') {
                byteBuffer.reset();
                break;
            }
            sb.append(cD);
        }
        if (sb.length() == 0) {
            return null;
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0222  */
    /* JADX WARN: Code duplicated, block: B:136:0x022a  */
    /* JADX WARN: Code duplicated, block: B:142:0x023b A[LOOP:3: B:140:0x0235->B:142:0x023b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x0247  */
    /* JADX WARN: Code duplicated, block: B:147:0x0250  */
    /* JADX WARN: Code duplicated, block: B:150:0x025d  */
    /* JADX WARN: Code duplicated, block: B:153:0x026a A[LOOP:4: B:151:0x0264->B:153:0x026a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:161:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:162:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:165:0x02cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:166:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:168:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:170:0x02da  */
    /* JADX WARN: Code duplicated, block: B:176:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:185:0x030d  */
    /* JADX WARN: Code duplicated, block: B:192:0x027c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:185:0x030d, please report this as an issue */
    public le6 n(le6 le6Var) throws IOException {
        boolean z;
        char cD;
        le6 le6Var2;
        char cD2;
        StringBuilder sb;
        String strM;
        char cD3;
        char cD4;
        ByteBuffer byteBuffer = (ByteBuffer) this.m;
        do {
            z = false;
            while (byteBuffer.hasRemaining()) {
                char cD5 = d();
                if (cD5 == '%') {
                    while (byteBuffer.hasRemaining() && (cD = d()) != '\r' && cD != '\n') {
                    }
                } else {
                    if (cD5 == '(') {
                        StringBuilder sb2 = new StringBuilder();
                        while (byteBuffer.hasRemaining()) {
                            char cD6 = d();
                            if (cD6 == '\n' || cD6 == '\r') {
                                sb2.append("\n");
                            } else if (cD6 == '\\') {
                                char cD7 = d();
                                if (cD7 == '(') {
                                    sb2.append('(');
                                } else if (cD7 == ')') {
                                    sb2.append(')');
                                } else if (cD7 == '\\') {
                                    sb2.append('\\');
                                } else if (cD7 == 'b') {
                                    sb2.append('\b');
                                } else if (cD7 == 'f') {
                                    sb2.append('\f');
                                } else if (cD7 == 'n' || cD7 == 'r') {
                                    sb2.append("\n");
                                } else if (cD7 == 't') {
                                    sb2.append('\t');
                                }
                                if (Character.isDigit(cD7)) {
                                    try {
                                        sb2.append((char) Integer.parseInt(String.valueOf(new char[]{cD7, d(), d()}), 8));
                                    } catch (NumberFormatException e) {
                                        throw new IOException(e);
                                    }
                                } else {
                                    continue;
                                }
                            } else if (cD6 == '(') {
                                this.l++;
                                sb2.append('(');
                            } else if (cD6 != ')') {
                                sb2.append(cD6);
                            } else {
                                if (this.l == 0) {
                                    return new le6(2, sb2.toString());
                                }
                                sb2.append(')');
                                this.l--;
                            }
                        }
                        return null;
                    }
                    boolean z2 = false;
                    if (cD5 == ')') {
                        lw.u("unexpected closing parenthesis");
                        return null;
                    }
                    if (cD5 == '[') {
                        return new le6(cD5, 7);
                    }
                    if (cD5 == '{') {
                        return new le6(cD5, 9);
                    }
                    if (cD5 == ']') {
                        return new le6(cD5, 8);
                    }
                    if (cD5 == '}') {
                        return new le6(cD5, 10);
                    }
                    if (cD5 == '/') {
                        String strM2 = m();
                        if (strM2 != null) {
                            return new le6(4, strM2);
                        }
                        throw new d51("Could not read token at position " + byteBuffer.position());
                    }
                    if (cD5 == '<') {
                        if (d() == cD5) {
                            return new le6(11, "<<");
                        }
                        byteBuffer.position(byteBuffer.position() - 1);
                        return new le6(cD5, 3);
                    }
                    if (cD5 == '>') {
                        if (d() == cD5) {
                            return new le6(12, ">>");
                        }
                        byteBuffer.position(byteBuffer.position() - 1);
                        return new le6(cD5, 3);
                    }
                    if (!Character.isWhitespace(cD5)) {
                        if (cD5 != 0) {
                            byteBuffer.position(byteBuffer.position() - 1);
                            byteBuffer.mark();
                            StringBuilder sb3 = new StringBuilder();
                            char cD8 = d();
                            if (cD8 == '+' || cD8 == '-') {
                                sb3.append(cD8);
                                cD8 = d();
                            }
                            while (Character.isDigit(cD8)) {
                                sb3.append(cD8);
                                cD8 = d();
                                z2 = true;
                            }
                            if (cD8 != '.') {
                                if (cD8 == '#') {
                                    StringBuilder sb4 = new StringBuilder();
                                    cD2 = d();
                                    sb = sb3;
                                    sb3 = sb4;
                                    if (!Character.isDigit(cD2)) {
                                        sb3.append(cD2);
                                        cD2 = d();
                                    } else {
                                        if (cD2 == 'e' && cD2 != 'E') {
                                            byteBuffer.reset();
                                        }
                                        le6Var2 = null;
                                    }
                                    while (Character.isDigit(cD2)) {
                                        sb3.append(cD2);
                                        cD2 = d();
                                    }
                                    if (cD2 != 'E' || cD2 == 'e') {
                                        sb3.append(cD2);
                                        cD3 = d();
                                        if (cD3 == '-') {
                                            sb3.append(cD3);
                                            cD3 = d();
                                        }
                                        if (Character.isDigit(cD3)) {
                                            sb3.append(cD3);
                                            cD4 = d();
                                            while (Character.isDigit(cD4)) {
                                                sb3.append(cD4);
                                                cD4 = d();
                                            }
                                        } else {
                                            byteBuffer.reset();
                                            le6Var2 = null;
                                        }
                                    }
                                    byteBuffer.position(byteBuffer.position() - 1);
                                    if (sb != null) {
                                        try {
                                            le6Var2 = new le6(6, Integer.toString(Integer.parseInt(sb3.toString(), Integer.parseInt(sb.toString()))));
                                        } catch (NumberFormatException e2) {
                                            throw new IOException("Invalid number '" + sb3.toString() + "'", e2);
                                        }
                                    } else {
                                        le6Var2 = new le6(5, sb3.toString());
                                    }
                                } else if (sb3.length() == 0 || !z2) {
                                    byteBuffer.reset();
                                    le6Var2 = null;
                                } else if (cD8 != 'e' && cD8 != 'E') {
                                    byteBuffer.position(byteBuffer.position() - 1);
                                    le6Var2 = new le6(6, sb3.toString());
                                }
                                if (le6Var2 != null) {
                                    return le6Var2;
                                }
                                strM = m();
                                if (strM == null) {
                                    throw new d51("Could not read token at position " + byteBuffer.position());
                                }
                                if (strM.equals("RD") && !strM.equals("-|")) {
                                    return new le6(3, strM);
                                }
                                if (le6Var != null || le6Var.c != 6) {
                                    lw.u("expected INTEGER before -| or RD");
                                    return null;
                                }
                                int iA = le6Var.a();
                                try {
                                    byteBuffer.get();
                                    byte[] bArr = new byte[iA];
                                    byteBuffer.get(bArr);
                                    return new le6(bArr);
                                } catch (BufferUnderflowException unused) {
                                    lw.u("Premature end of buffer reached");
                                    return null;
                                }
                            }
                            sb3.append(cD8);
                            cD8 = d();
                            cD2 = cD8;
                            sb = null;
                            if (!Character.isDigit(cD2)) {
                                if (cD2 == 'e') {
                                }
                                if (le6Var2 != null) {
                                    return le6Var2;
                                }
                                strM = m();
                                if (strM == null) {
                                    if (strM.equals("RD")) {
                                    }
                                    if (le6Var != null) {
                                    }
                                    lw.u("expected INTEGER before -| or RD");
                                    return null;
                                }
                                throw new d51("Could not read token at position " + byteBuffer.position());
                            }
                            sb3.append(cD2);
                            cD2 = d();
                            while (Character.isDigit(cD2)) {
                                sb3.append(cD2);
                                cD2 = d();
                            }
                            if (cD2 != 'E') {
                                sb3.append(cD2);
                                cD3 = d();
                                if (cD3 == '-') {
                                    sb3.append(cD3);
                                    cD3 = d();
                                }
                                if (Character.isDigit(cD3)) {
                                    byteBuffer.reset();
                                    le6Var2 = null;
                                    if (le6Var2 != null) {
                                        return le6Var2;
                                    }
                                    strM = m();
                                    if (strM == null) {
                                        if (strM.equals("RD")) {
                                        }
                                        if (le6Var != null) {
                                        }
                                        lw.u("expected INTEGER before -| or RD");
                                        return null;
                                    }
                                    throw new d51("Could not read token at position " + byteBuffer.position());
                                }
                                sb3.append(cD3);
                                cD4 = d();
                                while (Character.isDigit(cD4)) {
                                    sb3.append(cD4);
                                    cD4 = d();
                                }
                            } else {
                                sb3.append(cD2);
                                cD3 = d();
                                if (cD3 == '-') {
                                    sb3.append(cD3);
                                    cD3 = d();
                                }
                                if (Character.isDigit(cD3)) {
                                    byteBuffer.reset();
                                    le6Var2 = null;
                                    if (le6Var2 != null) {
                                        return le6Var2;
                                    }
                                    strM = m();
                                    if (strM == null) {
                                        if (strM.equals("RD")) {
                                        }
                                        if (le6Var != null) {
                                        }
                                        lw.u("expected INTEGER before -| or RD");
                                        return null;
                                    }
                                    throw new d51("Could not read token at position " + byteBuffer.position());
                                }
                                sb3.append(cD3);
                                cD4 = d();
                                while (Character.isDigit(cD4)) {
                                    sb3.append(cD4);
                                    cD4 = d();
                                }
                            }
                            byteBuffer.position(byteBuffer.position() - 1);
                            if (sb != null) {
                                le6Var2 = new le6(6, Integer.toString(Integer.parseInt(sb3.toString(), Integer.parseInt(sb.toString()))));
                            } else {
                                le6Var2 = new le6(5, sb3.toString());
                            }
                            if (le6Var2 != null) {
                                return le6Var2;
                            }
                            strM = m();
                            if (strM == null) {
                                if (strM.equals("RD")) {
                                }
                                if (le6Var != null) {
                                }
                                lw.u("expected INTEGER before -| or RD");
                                return null;
                            }
                            throw new d51("Could not read token at position " + byteBuffer.position());
                        }
                        Log.w("PdfBox-Android", "NULL byte in font, skipped");
                    }
                    z = true;
                }
            }
        } while (z);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object o(jk2 jk2Var, h11 h11Var) {
        f02 f02Var;
        bv3 bv3Var;
        if (h11Var instanceof f02) {
            f02Var = (f02) h11Var;
            int i = f02Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                f02Var.o = i - Integer.MIN_VALUE;
            } else {
                f02Var = new f02(this, h11Var);
            }
        } else {
            f02Var = new f02(this, h11Var);
        }
        Object obj = f02Var.m;
        int i2 = f02Var.o;
        if (i2 == 0) {
            et2.M(obj);
            bv3Var = (bv3) this.n;
            f02Var.k = jk2Var;
            f02Var.l = bv3Var;
            f02Var.o = 1;
            Object objA = bv3Var.a(f02Var);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bv3 bv3Var2 = f02Var.l;
            jk2 jk2Var2 = f02Var.k;
            et2.M(obj);
            bv3Var = bv3Var2;
            jk2Var = jk2Var2;
        }
        try {
            this.l = jk2Var.a;
            ((g02) this.m).a((ef4) jk2Var.b);
            return nm6.a;
        } finally {
            bv3Var.b(null);
        }
    }

    public void p(String str, tx1 tx1Var) {
        int i = this.l + 1;
        Object[] objArrCopyOf = (Object[]) this.m;
        int length = objArrCopyOf.length;
        int i2 = i + i;
        if (i2 > length) {
            if (i2 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                int iHighestOneBit = Integer.highestOneBit(i2 - 1);
                i3 = iHighestOneBit + iHighestOneBit;
            }
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            this.m = objArrCopyOf;
        }
        int i4 = this.l;
        int i5 = i4 + i4;
        objArrCopyOf[i5] = str;
        objArrCopyOf[i5 + 1] = tx1Var;
        this.l = i4 + 1;
    }

    public String toString() {
        switch (this.k) {
            case 2:
                return ((String) this.m) + "-" + ((String) this.n) + "-" + this.l;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                StringBuilder sb = new StringBuilder();
                if (((nx4) this.m) == nx4.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.l);
                sb.append(' ');
                sb.append((String) this.n);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public yf(nx4 nx4Var, int i, String str) {
        this.k = (byte) 6;
        this.m = nx4Var;
        this.l = i;
        this.n = str;
    }

    public yf(ArrayList arrayList, int i, MotionEvent motionEvent) {
        this.k = (byte) 0;
        this.m = arrayList;
        this.l = i;
        this.n = motionEvent;
        if (arrayList.isEmpty()) {
            lw.n("changes cannot be empty");
            throw null;
        }
    }

    public yf(ImageView imageView) {
        this.k = (byte) 1;
        this.l = 0;
        this.m = imageView;
    }

    public yf(byte[] bArr) {
        this.k = (byte) 7;
        this.l = 0;
        this.m = ByteBuffer.wrap(bArr);
        this.n = n(null);
    }

    public /* synthetic */ yf(byte b, int i, Object obj, Object obj2) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.l = i;
    }

    public yf(String str, mn2 mn2Var) {
        this.k = (byte) 5;
        this.n = new StringBuilder();
        this.m = str;
    }

    public yf(as6 as6Var) {
        this.k = (byte) 3;
        this.m = as6Var;
    }
}
