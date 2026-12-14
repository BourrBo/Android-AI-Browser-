package com.aibrowser.runtime;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import java.io.EOFException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class oa implements e12 {
    public final /* synthetic */ byte k;
    public int l;
    public Object m;

    public oa(Context context) {
        this.k = (byte) 0;
        int iH = pa.h(context, 0);
        this.m = new ka(new ContextThemeWrapper(context, pa.h(context, iH)));
        this.l = iH;
    }

    public static oa c(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        byte b;
        int i2;
        int color;
        float f;
        float f2;
        byte b2;
        Shader.TileMode tileMode;
        Object radialGradient;
        Shader.TileMode tileMode2;
        int i3;
        TypedArray typedArrayObtainStyledAttributes;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            b = 1;
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        Object obj = null;
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                return new oa(obj, bt0.b(resources, xml, attributeSetAsAttributeSet, theme).getDefaultColor(), b);
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        int[] iArr = gy4.e;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
        float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayObtainAttributes.getFloat(8, 0.0f) : 0.0f;
        float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayObtainAttributes.getFloat(9, 0.0f) : 0.0f;
        float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayObtainAttributes.getFloat(10, 0.0f) : 0.0f;
        float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayObtainAttributes.getFloat(11, 0.0f) : 0.0f;
        float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayObtainAttributes.getFloat(3, 0.0f) : 0.0f;
        float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayObtainAttributes.getFloat(4, 0.0f) : 0.0f;
        int i4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayObtainAttributes.getInt(2, 0) : 0;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayObtainAttributes.getColor(0, 0) : 0;
        boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayObtainAttributes.getColor(7, 0) : 0;
        if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null) {
            i2 = 0;
            color = typedArrayObtainAttributes.getColor(1, 0);
        } else {
            i2 = 0;
            color = 0;
        }
        int i5 = 1;
        int i6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayObtainAttributes.getInt(6, i2) : 0;
        float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayObtainAttributes.getFloat(5, 0.0f) : 0.0f;
        typedArrayObtainAttributes.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f10 = f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f3;
            if (next2 == i5) {
                f2 = f4;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f4;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                int[] iArr2 = gy4.f;
                if (theme == null) {
                    typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                    i3 = 0;
                } else {
                    i3 = 0;
                    typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                }
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i3);
                boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayObtainStyledAttributes.getColor(0, 0);
                float f11 = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f11));
            }
            f3 = f;
            f4 = f2;
            i5 = 1;
        }
        ba1 ba1Var = arrayList2.size() > 0 ? new ba1(arrayList2, arrayList) : null;
        if (ba1Var == null) {
            ba1Var = z ? new ba1(color2, color3, color) : new ba1(color2, color);
        }
        if (i4 != 1) {
            if (i4 != 2) {
                int[] iArr3 = (int[]) ba1Var.l;
                float[] fArr = (float[]) ba1Var.m;
                if (i6 != 1) {
                    tileMode2 = i6 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f, f2, f5, f6, iArr3, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(f7, f8, (int[]) ba1Var.l, (float[]) ba1Var.m);
            }
            b2 = 1;
        } else {
            if (f10 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr4 = (int[]) ba1Var.l;
            float[] fArr2 = (float[]) ba1Var.m;
            b2 = 1;
            if (i6 != 1) {
                tileMode = i6 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f7, f8, f10, iArr4, fArr2, tileMode);
        }
        return new oa(radialGradient, 0, b2);
    }

    public void a() {
        int i = this.l;
        this.l = i + 1;
        if (i >= 10) {
            this.l = 0;
            Iterator it = ((LinkedHashMap) this.m).values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) it.next();
                if (arrayList.size() <= 1) {
                    l05 l05Var = (l05) is0.F0(arrayList);
                    if ((l05Var != null ? (ni2) l05Var.a.get() : null) == null) {
                        it.remove();
                    }
                } else {
                    int size = arrayList.size();
                    int i2 = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        int i4 = i3 - i2;
                        if (((l05) arrayList.get(i4)).a.get() == null) {
                            arrayList.remove(i4);
                            i2++;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        it.remove();
                    }
                }
            }
        }
    }

    public pa b() {
        ka kaVar = (ka) this.m;
        ContextThemeWrapper contextThemeWrapper = kaVar.a;
        pa paVar = new pa(contextThemeWrapper, this.l);
        View view = kaVar.e;
        na naVar = paVar.q;
        if (view != null) {
            naVar.r = view;
        } else {
            CharSequence charSequence = kaVar.d;
            if (charSequence != null) {
                naVar.d = charSequence;
                TextView textView = naVar.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
                naVar.c.setTitle(charSequence);
            }
            Drawable drawable = kaVar.c;
            if (drawable != null) {
                naVar.n = drawable;
                ImageView imageView = naVar.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    naVar.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = kaVar.f;
        if (charSequence2 != null) {
            p40 p40Var = kaVar.g;
            naVar.getClass();
            Message messageObtainMessage = p40Var != null ? naVar.z.obtainMessage(-2, p40Var) : null;
            naVar.j = charSequence2;
            naVar.k = messageObtainMessage;
        }
        if (kaVar.i != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) kaVar.b.inflate(naVar.v, (ViewGroup) null);
            int i = kaVar.l ? naVar.w : naVar.x;
            ListAdapter maVar = kaVar.i;
            if (maVar == null) {
                maVar = new ma(contextThemeWrapper, i, R.id.text1, null);
            }
            naVar.s = maVar;
            naVar.t = kaVar.m;
            if (kaVar.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new ja(kaVar, naVar));
            }
            if (kaVar.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            naVar.e = alertController$RecycleListView;
        }
        View view2 = kaVar.k;
        if (view2 != null) {
            naVar.f = view2;
            naVar.g = false;
        }
        paVar.setCancelable(true);
        paVar.setCanceledOnTouchOutside(true);
        paVar.setOnCancelListener(null);
        paVar.setOnDismissListener(null);
        in3 in3Var = kaVar.h;
        if (in3Var != null) {
            paVar.setOnKeyListener(in3Var);
        }
        return paVar;
    }

    public void d(int i, iy iyVar) {
        while (true) {
            int i2 = i >> 1;
            if (i2 == 0) {
                break;
            }
            iy iyVar2 = ((iy[]) this.m)[i2];
            iyVar2.getClass();
            if (qp2.B(0L, iyVar.g - iyVar2.g) <= 0) {
                break;
            }
            iyVar2.f = i;
            ((iy[]) this.m)[i] = iyVar2;
            i = i2;
        }
        ((iy[]) this.m)[i] = iyVar;
        iyVar.f = i;
    }

    public int f(int i) throws EOFException {
        int i2;
        try {
            i2 = ((byte[]) this.m)[this.l + i] & 255;
        } catch (RuntimeException unused) {
            i2 = -1;
        }
        if (i2 >= 0) {
            return i2;
        }
        bv1.b();
        return 0;
    }

    @Override // com.aibrowser.runtime.e12
    public Object f0(f12 f12Var, g11 g11Var) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        switch (b) {
            case 3:
                Object objF0 = ((e12) this.m).f0(new c22(new k15(), this.l, f12Var), g11Var);
                return objF0 == e31Var ? objF0 : nm6Var;
            default:
                Object objF1 = ((oa) this.m).f0(new rf4(f12Var, this.l), g11Var);
                return objF1 == e31Var ? objF1 : nm6Var;
        }
    }

    public int g() {
        try {
            byte[] bArr = (byte[]) this.m;
            int i = this.l;
            int i2 = bArr[i] & 255;
            this.l = i + 1;
            return i2;
        } catch (RuntimeException unused) {
            return -1;
        }
    }

    public eu2 h() {
        eu2 yu2Var;
        Object obj;
        t0 t0Var = (t0) this.m;
        byte bU = t0Var.u();
        if (bU == 1) {
            return p(true);
        }
        if (bU == 0) {
            return p(false);
        }
        if (bU != 6) {
            if (bU == 8) {
                return i();
            }
            t0.p(t0Var, "Cannot read Json element because of unexpected ".concat(t60.U(bU)), 0, null, 6);
            throw null;
        }
        int i = this.l + 1;
        this.l = i;
        if (i == 200) {
            mv2 mv2Var = new mv2(this, null);
            w91 w91Var = new w91();
            w91Var.k = mv2Var;
            w91Var.l = w91Var;
            e31 e31Var = dm7.a;
            w91Var.m = e31Var;
            while (true) {
                obj = w91Var.m;
                g11 g11Var = w91Var.l;
                if (g11Var == null) {
                    break;
                }
                if (qp2.o(e31Var, obj)) {
                    try {
                        mv2 mv2Var2 = w91Var.k;
                        pj6.S(3, mv2Var2);
                        mv2 mv2Var3 = new mv2(mv2Var2.n, g11Var);
                        mv2Var3.m = w91Var;
                        Object objInvokeSuspend = mv2Var3.invokeSuspend(nm6.a);
                        if (objInvokeSuspend != e31.k) {
                            g11Var.resumeWith(objInvokeSuspend);
                        }
                    } catch (Throwable th) {
                        g11Var.resumeWith(new a65(th));
                    }
                } else {
                    w91Var.m = e31Var;
                    g11Var.resumeWith(obj);
                }
            }
            et2.M(obj);
            yu2Var = (eu2) obj;
        } else {
            byte bG = t0Var.g((byte) 6);
            if (t0Var.u() == 4) {
                t0.p(t0Var, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (t0Var.c()) {
                String strJ = t0Var.j();
                t0Var.g((byte) 5);
                linkedHashMap.put(strJ, h());
                bG = t0Var.f();
                if (bG != 4) {
                    if (bG == 7) {
                        break;
                    }
                    t0.p(t0Var, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bG == 6) {
                t0Var.g((byte) 7);
            } else if (bG == 4) {
                qm8.g(t0Var, "object");
                throw null;
            }
            yu2Var = new yu2(linkedHashMap);
        }
        this.l--;
        return yu2Var;
    }

    public pt2 i() {
        t0 t0Var = (t0) this.m;
        byte bF = t0Var.f();
        if (t0Var.u() == 4) {
            t0.p(t0Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (t0Var.c()) {
            arrayList.add(h());
            bF = t0Var.f();
            if (bF != 4) {
                boolean z = bF == 9;
                int i = t0Var.b;
                if (!z) {
                    t0.p(t0Var, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (bF == 8) {
            t0Var.g((byte) 9);
        } else if (bF == 4) {
            qm8.g(t0Var, "array");
            throw null;
        }
        return new pt2(arrayList);
    }

    public void j() {
        try {
            byte[] bArr = (byte[]) this.m;
            int i = this.l;
            byte b = bArr[i];
            this.l = i + 1;
        } catch (RuntimeException unused) {
        }
    }

    public byte[] k(int i) throws IOException {
        if (i < 0) {
            lw.u("length is negative");
            return null;
        }
        byte[] bArr = (byte[]) this.m;
        int length = bArr.length;
        int i2 = this.l;
        if (length - i2 < i) {
            bv1.b();
            return null;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, i2, bArr2, 0, i);
        this.l += i;
        return bArr2;
    }

    public int l() throws EOFException {
        int iG = g();
        int iG2 = g();
        int iG3 = g();
        int iG4 = g();
        if ((iG | iG2 | iG3 | iG4) >= 0) {
            return iG4 | (iG << 24) | (iG2 << 16) | (iG3 << 8);
        }
        bv1.b();
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object m(w91 w91Var, s10 s10Var) {
        nv2 nv2Var;
        LinkedHashMap linkedHashMap;
        w91 w91Var2;
        byte bF;
        oa oaVar;
        t0 t0Var;
        t0 t0Var2 = (t0) this.m;
        if (s10Var instanceof nv2) {
            nv2Var = (nv2) s10Var;
            int i = nv2Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                nv2Var.r = i - Integer.MIN_VALUE;
            } else {
                nv2Var = new nv2(this, s10Var);
            }
        } else {
            nv2Var = new nv2(this, s10Var);
        }
        Object obj = nv2Var.p;
        int i2 = nv2Var.r;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = nv2Var.o;
            String str = nv2Var.n;
            linkedHashMap = nv2Var.m;
            oaVar = nv2Var.l;
            w91Var2 = nv2Var.k;
            et2.M(obj);
            linkedHashMap.put(str, (eu2) obj);
            bF = ((t0) oaVar.m).f();
            if (bF == 4) {
                i3 = i4;
                this = oaVar;
            } else if (bF != 7) {
                t0.p((t0) oaVar.m, "Expected end of the object or comma", 0, null, 6);
                throw null;
            }
            t0Var = (t0) oaVar.m;
            if (bF == 6) {
                t0Var.g((byte) 7);
            } else if (bF == 4) {
                qm8.g(t0Var, "object");
                throw null;
            }
            return new yu2(linkedHashMap);
        }
        et2.M(obj);
        byte bG = t0Var2.g((byte) 6);
        if (t0Var2.u() == 4) {
            t0.p(t0Var2, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        linkedHashMap = new LinkedHashMap();
        w91Var2 = w91Var;
        bF = bG;
        t0 t0Var3 = (t0) this.m;
        if (!t0Var3.c()) {
            oaVar = this;
            t0Var = (t0) oaVar.m;
            if (bF == 6) {
                t0Var.g((byte) 7);
            } else if (bF == 4) {
                qm8.g(t0Var, "object");
                throw null;
            }
            return new yu2(linkedHashMap);
        }
        String strJ = t0Var3.j();
        t0Var3.g((byte) 5);
        nv2Var.k = w91Var2;
        nv2Var.l = this;
        nv2Var.m = linkedHashMap;
        nv2Var.n = strJ;
        nv2Var.o = i3;
        nv2Var.r = 1;
        w91Var2.getClass();
        w91Var2.l = nv2Var;
        return e31.k;
    }

    public int n() {
        int iG = g();
        if (iG >= 0) {
            return iG;
        }
        bv1.b();
        return 0;
    }

    public int o() throws EOFException {
        int iG = g();
        int iG2 = g();
        if ((iG | iG2) >= 0) {
            return iG2 | (iG << 8);
        }
        bv1.b();
        return 0;
    }

    public ev2 p(boolean z) {
        t0 t0Var = (t0) this.m;
        String strL = !z ? t0Var.l() : t0Var.j();
        return (z || !qp2.o(strL, "null")) ? new ru2(strL, z) : uu2.INSTANCE;
    }

    public void q(iy iyVar) {
        iy iyVar2;
        int i = iyVar.f;
        if (i == -1) {
            lw.n("Failed requirement.");
            return;
        }
        int i2 = this.l;
        iy iyVar3 = ((iy[]) this.m)[i2];
        iyVar3.getClass();
        iyVar.f = -1;
        ((iy[]) this.m)[i2] = null;
        this.l = i2 - 1;
        if (iyVar == iyVar3) {
            return;
        }
        int iB = qp2.B(0L, iyVar3.g - iyVar.g);
        if (iB == 0) {
            ((iy[]) this.m)[i] = iyVar3;
            iyVar3.f = i;
            return;
        }
        if (iB >= 0) {
            d(i, iyVar3);
            return;
        }
        while (true) {
            int i3 = i << 1;
            int i4 = i3 + 1;
            int i5 = this.l;
            if (i4 > i5) {
                if (i3 > i5) {
                    break;
                }
                iyVar2 = ((iy[]) this.m)[i3];
                iyVar2.getClass();
            } else {
                iyVar2 = ((iy[]) this.m)[i3];
                iyVar2.getClass();
                iy iyVar4 = ((iy[]) this.m)[i4];
                iyVar4.getClass();
                if (qp2.B(0L, iyVar4.g - iyVar2.g) >= 0) {
                    iyVar2 = iyVar4;
                }
            }
            if (qp2.B(0L, iyVar2.g - iyVar3.g) <= 0) {
                break;
            }
            int i6 = iyVar2.f;
            iyVar2.f = i;
            ((iy[]) this.m)[i] = iyVar2;
            i = i6;
        }
        ((iy[]) this.m)[i] = iyVar3;
        iyVar3.f = i;
    }

    public void r(xm3 xm3Var, ni2 ni2Var, Map map, long j) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.m;
        Object arrayList = linkedHashMap.get(xm3Var);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(xm3Var, arrayList);
        }
        ArrayList arrayList2 = (ArrayList) arrayList;
        l05 l05Var = new l05(new WeakReference(ni2Var), map, j);
        if (arrayList2.isEmpty()) {
            arrayList2.add(l05Var);
        } else {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                l05 l05Var2 = (l05) arrayList2.get(i);
                if (j >= l05Var2.c) {
                    if (l05Var2.a.get() == ni2Var) {
                        arrayList2.set(i, l05Var);
                        break;
                    } else {
                        arrayList2.add(i, l05Var);
                        break;
                    }
                }
            }
        }
        a();
    }

    public /* synthetic */ oa(Object obj, int i, byte b) {
        this.k = b;
        this.m = obj;
        this.l = i;
    }

    public oa(int i) {
        this.k = (byte) 15;
        this.l = i;
        this.m = new HashMap();
    }

    public oa(uy0 uy0Var, int i) {
        this.k = (byte) 14;
        ip2.i(uy0Var);
        this.m = uy0Var;
        this.l = i;
    }

    public oa(vt2 vt2Var, t0 t0Var) {
        this.k = (byte) 7;
        this.m = t0Var;
    }

    public oa(int i, List list) {
        this.k = (byte) 8;
        this.l = i;
        this.m = list;
    }

    public oa(byte[] bArr) {
        this.k = (byte) 2;
        this.l = 0;
        this.m = bArr;
    }

    public oa() {
        this.k = (byte) 12;
        this.m = new LinkedHashMap();
    }

    public oa(ArrayList arrayList) {
        this.k = (byte) 13;
        this.m = arrayList;
    }

    public /* synthetic */ oa(byte b) {
        this.k = b;
    }
}
