package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import com.google.ai.edge.litertlm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qk7 {
    public static final void a(final o50 o50Var, final k82 k82Var, final k82 k82Var2, z92 z92Var, int i) {
        boolean z;
        z92Var.X(-1946041579);
        int i2 = i | (z92Var.h(o50Var) ? 4 : 2) | (z92Var.h(k82Var) ? 32 : 16) | (z92Var.h(k82Var2) ? 256 : 128);
        final byte b = 0;
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            lq3 lq3VarX = ds3.X(qt5.a, 16.0f, 10.0f);
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var, 48);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarX);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, la5VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            boolean zH = ((i2 & 112) == 32) | z92Var.h(o50Var);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                objK = new z72() { // from class: com.aibrowser.runtime.y50
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b2 = b;
                        nm6 nm6Var = nm6.a;
                        o50 o50Var2 = o50Var;
                        k82 k82Var3 = k82Var;
                        switch (b2) {
                            case 0:
                                k82Var3.A(o50Var2.b);
                                break;
                            default:
                                k82Var3.A(Long.valueOf(o50Var2.a));
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK);
            }
            y75.l((z72) objK, new y63(1.0f, true), false, null, null, null, ds3.e0(947614966, new z50(o50Var, (byte) 0), z92Var), z92Var, 805306368, 508);
            boolean zH2 = z92Var.h(o50Var) | ((i2 & 896) == 256);
            Object objK2 = z92Var.K();
            if (zH2 || objK2 == wz7Var) {
                z = true;
                final char c = 1 == true ? 1 : 0;
                objK2 = new z72() { // from class: com.aibrowser.runtime.y50
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b2 = c;
                        nm6 nm6Var = nm6.a;
                        o50 o50Var2 = o50Var;
                        k82 k82Var3 = k82Var2;
                        switch (b2) {
                            case 0:
                                k82Var3.A(o50Var2.b);
                                break;
                            default:
                                k82Var3.A(Long.valueOf(o50Var2.a));
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK2);
            } else {
                z = true;
            }
            y75.l((z72) objK2, null, false, null, null, null, el7.b, z92Var, 805306368, 510);
            z92Var.p(z);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 3, i, o50Var, k82Var, k82Var2);
        }
    }

    public static final void b(z72 z72Var, k82 k82Var, a60 a60Var, z92 z92Var, int i) {
        a60 a60Var2;
        int i2;
        a60 a60Var3;
        z72Var.getClass();
        k82Var.getClass();
        z92Var.X(2032375355);
        int i3 = i | (z92Var.h(z72Var) ? 4 : 2) | (z92Var.h(k82Var) ? 32 : 16) | 128;
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-897);
                    a60Var3 = (a60) vp2.B(f35.a.b(a60.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
                }
            } else {
                z92Var.Q();
                i2 = i3 & (-897);
                a60Var3 = a60Var;
            }
            z92Var.q();
            tb3 tb3VarA = vb3.a(a60Var3.c, z92Var);
            boolean zH = z92Var.h(a60Var3);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                m8 m8Var = new m8(1, a60Var3, a60.class, "delete", "delete$bookmarks(J)V", 0, (byte) 5);
                z92Var.g0(m8Var);
                objK = m8Var;
            }
            c(tb3VarA, z72Var, k82Var, (k82) ((zy2) objK), z92Var, (i2 << 3) & 1008);
            a60Var2 = a60Var3;
        } else {
            z92Var.Q();
            a60Var2 = a60Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 4, i, z72Var, k82Var, a60Var2);
        }
    }

    public static final void c(tb3 tb3Var, z72 z72Var, k82 k82Var, k82 k82Var2, z92 z92Var, int i) {
        int i2;
        k82 k82Var3;
        k82 k82Var4;
        z92 z92Var2;
        tb3 tb3Var2 = tb3Var;
        z92 z92Var3 = z92Var;
        v30 v30Var = lr0.y;
        z92Var3.X(-2119374082);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var3.f(tb3Var2) : z92Var3.h(tb3Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var3.h(z72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var3.h(k82Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var3.h(k82Var2) ? 2048 : 1024;
        }
        if (z92Var3.N(i2 & 1, (i2 & 1171) != 1170)) {
            zy1 zy1Var = qt5.c;
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var3, 0);
            int iHashCode = Long.hashCode(z92Var3.T);
            zl4 zl4VarL = z92Var3.l();
            lq3 lq3VarD0 = he.d0(z92Var3, zy1Var);
            xw0.c.getClass();
            z92Var3.Z();
            boolean z = z92Var3.S;
            xx0 xx0Var = i63.c0;
            if (z) {
                z92Var3.k(xx0Var);
            } else {
                z92Var3.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var3, gt0VarA);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var3, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var3, numValueOf);
            qu2.F(z92Var3);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var3, lq3VarD0);
            lq3 lq3VarX = ds3.X(qt5.a, 8.0f, 10.0f);
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var3, 48);
            int iHashCode2 = Long.hashCode(z92Var3.T);
            zl4 zl4VarL2 = z92Var3.l();
            lq3 lq3VarD1 = he.d0(z92Var3, lq3VarX);
            z92Var3.Z();
            if (z92Var3.S) {
                z92Var3.k(xx0Var);
            } else {
                z92Var3.j0();
            }
            qu2.M(tv0Var, z92Var3, la5VarA);
            qu2.M(tv0Var2, z92Var3, zl4VarL2);
            ps4.t(iHashCode2, z92Var3, tv0Var3, z92Var3);
            qu2.M(tv0Var4, z92Var3, lq3VarD1);
            y75.l(z72Var, null, false, null, null, null, el7.a, z92Var3, ((i2 >> 3) & 14) | 805306368, 510);
            String strB = ao2.B(R.string.bookmarks_title, z92Var3);
            y63 y63Var = new y63(1.0f, true);
            zn1 zn1Var = bl6.a;
            mb6.b(strB, y63Var, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var3.j(zn1Var)).g, z92Var3, 0, 0, 131068);
            z92Var3.p(true);
            if (tb3Var2.c().a instanceof kg3) {
                z92Var3.W(-1368534329);
                ou4.a(ds3.W(new dg2(v30Var), 32.0f), 0L, 0.0f, 0L, 0, 0.0f, z92Var3, 0, 62);
                z92Var2 = z92Var3;
                z92Var2.p(false);
            } else {
                z92Var2 = z92Var3;
                boolean z2 = tb3Var2.c().a instanceof jg3;
                wz7 wz7Var = dx0.a;
                if (z2) {
                    z92Var2.W(-1368528439);
                    boolean zH = z92Var2.h(tb3Var2);
                    Object objK = z92Var2.K();
                    if (zH || objK == wz7Var) {
                        n8 n8Var = new n8(0, tb3Var, tb3.class, "retry", "retry()V", 0, (byte) 9);
                        tb3Var2 = tb3Var;
                        z92Var2.g0(n8Var);
                        objK = n8Var;
                    }
                    d((z72) ((zy2) objK), z92Var2, 0);
                    z92Var2.p(false);
                } else if (tb3Var2.b() == 0) {
                    z92Var2.W(-1368525969);
                    mb6.b(ao2.B(R.string.bookmarks_empty, z92Var2), ds3.W(new dg2(v30Var), 32.0f), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).j, z92Var2, 0, 0, 131068);
                    z92Var3 = z92Var2;
                    z92Var3.p(false);
                    k82Var3 = k82Var;
                    k82Var4 = k82Var2;
                } else {
                    z92Var3 = z92Var2;
                    z92Var3.W(-1368517787);
                    boolean zH2 = z92Var3.h(tb3Var2) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
                    Object objK2 = z92Var3.K();
                    if (zH2 || objK2 == wz7Var) {
                        k82Var3 = k82Var;
                        k82Var4 = k82Var2;
                        objK2 = new u50(tb3Var2, k82Var3, k82Var4, (byte) 0);
                        z92Var3.g0(objK2);
                    } else {
                        k82Var3 = k82Var;
                        k82Var4 = k82Var2;
                    }
                    qu2.b(zy1Var, null, null, null, null, null, false, null, (k82) objK2, z92Var3, 6, 510);
                    z92Var3.p(false);
                }
                z92Var3.p(true);
            }
            k82Var3 = k82Var;
            k82Var4 = k82Var2;
            z92Var3 = z92Var2;
            z92Var3.p(true);
        } else {
            k82Var3 = k82Var;
            k82Var4 = k82Var2;
            z92Var3.Q();
        }
        s05 s05VarR = z92Var3.r();
        if (s05VarR != null) {
            s05VarR.d = new v50(tb3Var2, z72Var, k82Var3, k82Var4, i, (byte) 0);
        }
    }

    public static final void d(z72 z72Var, z92 z92Var, int i) {
        byte b;
        z92 z92Var2 = z92Var;
        z92Var2.X(-2002518989);
        int i2 = i | (z92Var2.h(z72Var) ? 4 : 2);
        if (z92Var2.N(i2 & 1, (i2 & 3) != 2)) {
            lq3 lq3VarW = ds3.W(qt5.a, 32.0f);
            gt0 gt0VarA = et0.a(ds3.c, lr0.y, z92Var2, 48);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarW);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, gt0VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            mb6.b(ao2.B(R.string.bookmarks_load_failed, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            z92Var2 = z92Var;
            y75.l(z72Var, null, false, null, null, null, el7.c, z92Var2, (i2 & 14) | 805306368, 510);
            b = 1;
            z92Var2.p(true);
        } else {
            b = 1;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new j8(z72Var, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:174:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:193:0x045f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0464  */
    /* JADX WARN: Code duplicated, block: B:199:0x0480 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x0482  */
    /* JADX WARN: Code duplicated, block: B:201:0x048b  */
    /* JADX WARN: Code duplicated, block: B:207:0x04a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:209:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:212:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:213:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:216:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x019d  */
    public static final dh4 e(int i, z92 z92Var) {
        TypedValue typedValue;
        int i2;
        long jC;
        int i3;
        XmlResourceParser xmlResourceParser;
        int i4;
        TypedArray typedArrayObtainStyledAttributes;
        int i5;
        int i6;
        TypedArray typedArrayObtainStyledAttributes2;
        int i7;
        int i8;
        int i9;
        Shader shader;
        int i10;
        ed0 lw5Var;
        Shader shader2;
        int i11;
        ed0 lw5Var2;
        int i12;
        int i13;
        ColorStateList colorStateListA;
        Context context = (Context) z92Var.j(ie.b);
        Resources resources = (Resources) z92Var.j(ie.c);
        k55 k55Var = (k55) z92Var.j(ie.e);
        synchronized (k55Var) {
            typedValue = (TypedValue) k55Var.a.b(i);
            i2 = 1;
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources.getValue(i, typedValue, true);
                et3 et3Var = k55Var.a;
                int iD = et3Var.d(i);
                Object[] objArr = et3Var.c;
                Object obj = objArr[iD];
                et3Var.b[iD] = i;
                objArr[iD] = typedValue;
            }
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence == null || !j06.i0(charSequence, ".xml")) {
            z92Var.W(-1771643000);
            boolean zF = z92Var.f(context.getTheme()) | z92Var.f(charSequence) | z92Var.d(i);
            Object objK = z92Var.K();
            if (zF || objK == dx0.a) {
                try {
                    Drawable drawable = resources.getDrawable(i, null);
                    drawable.getClass();
                    objK = new xf(((BitmapDrawable) drawable).getBitmap());
                    z92Var.g0(objK);
                } catch (Exception e) {
                    throw new lu0("Error attempting to load resource: " + ((Object) charSequence), e);
                }
            }
            xf xfVar = (xf) objK;
            a50 a50Var = new a50(xfVar, (((long) xfVar.a.getHeight()) & 4294967295L) | (((long) xfVar.a.getWidth()) << 32));
            z92Var.p(false);
            return a50Var;
        }
        z92Var.W(-1771798434);
        Resources.Theme theme = context.getTheme();
        int i14 = typedValue.changingConfigurations;
        kj2 kj2Var = (kj2) z92Var.j(ie.d);
        jj2 jj2Var = new jj2(theme, i);
        WeakReference weakReference = (WeakReference) kj2Var.a.get(jj2Var);
        ij2 ij2Var = weakReference != null ? (ij2) weakReference.get() : null;
        if (ij2Var == null) {
            XmlResourceParser xml = resources.getXml(i);
            int next = xml.next();
            while (next != 2 && next != 1) {
                next = xml.next();
            }
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (!qp2.o(xml.getName(), "vector")) {
                lw.n("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
                return null;
            }
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            vj vjVar = new vj(xml);
            int[] iArr = d74.a;
            TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
            vjVar.c(typedArrayObtainAttributes.getChangingConfigurations());
            boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null ? typedArrayObtainAttributes.getBoolean(5, false) : false;
            vjVar.c(typedArrayObtainAttributes.getChangingConfigurations());
            float fB = vjVar.b(typedArrayObtainAttributes, "viewportWidth", 7, 0.0f);
            float fB2 = vjVar.b(typedArrayObtainAttributes, "viewportHeight", 8, 0.0f);
            if (fB <= 0.0f) {
                throw new XmlPullParserException(typedArrayObtainAttributes.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
            }
            if (fB2 <= 0.0f) {
                throw new XmlPullParserException(typedArrayObtainAttributes.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
            }
            float dimension = typedArrayObtainAttributes.getDimension(3, 0.0f);
            vjVar.c(typedArrayObtainAttributes.getChangingConfigurations());
            float dimension2 = typedArrayObtainAttributes.getDimension(2, 0.0f);
            vjVar.c(typedArrayObtainAttributes.getChangingConfigurations());
            if (typedArrayObtainAttributes.hasValue(1)) {
                TypedValue typedValue2 = new TypedValue();
                typedArrayObtainAttributes.getValue(1, typedValue2);
                if (typedValue2.type == 2) {
                    jC = ps0.g;
                } else {
                    if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
                        TypedValue typedValue3 = new TypedValue();
                        typedArrayObtainAttributes.getValue(1, typedValue3);
                        int i15 = typedValue3.type;
                        if (i15 == 2) {
                            b35.g("Failed to resolve attribute at index 1: ", typedValue3);
                            return null;
                        }
                        if (i15 < 28 || i15 > 31) {
                            Resources resources2 = typedArrayObtainAttributes.getResources();
                            int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
                            ThreadLocal threadLocal = bt0.a;
                            try {
                                colorStateListA = bt0.a(resources2, resources2.getXml(resourceId), theme);
                            } catch (Exception e2) {
                                Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
                                colorStateListA = null;
                            }
                        } else {
                            colorStateListA = ColorStateList.valueOf(typedValue3.data);
                        }
                    } else {
                        colorStateListA = null;
                    }
                    vjVar.c(typedArrayObtainAttributes.getChangingConfigurations());
                    jC = colorStateListA != null ? rl3.c(colorStateListA.getDefaultColor()) : ps0.g;
                }
            } else {
                jC = ps0.g;
            }
            long j = jC;
            int i16 = typedArrayObtainAttributes.getInt(6, -1);
            vjVar.c(typedArrayObtainAttributes.getChangingConfigurations());
            if (i16 == -1) {
                i3 = 5;
            } else if (i16 == 3) {
                i3 = 3;
            } else if (i16 == 5) {
                i3 = 5;
            } else if (i16 != 9) {
                switch (i16) {
                    case 14:
                        i3 = 13;
                        break;
                    case xb8.e /* 15 */:
                        i3 = 14;
                        break;
                    case 16:
                        i3 = 12;
                        break;
                    default:
                        i3 = 5;
                        break;
                }
            } else {
                i3 = 9;
            }
            float f = dimension / resources.getDisplayMetrics().density;
            float f2 = dimension2 / resources.getDisplayMetrics().density;
            typedArrayObtainAttributes.recycle();
            gj2 gj2Var = new gj2(null, f, f2, fB, fB2, j, i3, z, 1);
            int i17 = 0;
            for (int i18 = 3; xml.getEventType() != i2 && (xml.getDepth() >= i2 || xml.getEventType() != i18); i18 = 3) {
                List listA = lq1.k;
                XmlPullParser xmlPullParser = vjVar.a;
                fr2 fr2Var = vjVar.e;
                int i19 = i2;
                int eventType = xmlPullParser.getEventType();
                int i20 = i14;
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (name != null) {
                        int iHashCode = name.hashCode();
                        if (iHashCode != -1649314686) {
                            xmlResourceParser = xml;
                            if (iHashCode != 3433509) {
                                if (iHashCode == 98629247 && name.equals("group")) {
                                    int[] iArr2 = d74.b;
                                    TypedArray typedArrayObtainAttributes2 = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr2) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                                    vjVar.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                    float fB3 = vjVar.b(typedArrayObtainAttributes2, "rotation", 5, 0.0f);
                                    float f3 = typedArrayObtainAttributes2.getFloat(1, 0.0f);
                                    vjVar.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                    float f4 = typedArrayObtainAttributes2.getFloat(2, 0.0f);
                                    vjVar.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                    float fB4 = vjVar.b(typedArrayObtainAttributes2, "scaleX", 3, 1.0f);
                                    float fB5 = vjVar.b(typedArrayObtainAttributes2, "scaleY", 4, 1.0f);
                                    float fB6 = vjVar.b(typedArrayObtainAttributes2, "translateX", 6, 0.0f);
                                    float fB7 = vjVar.b(typedArrayObtainAttributes2, "translateY", 7, 0.0f);
                                    String string = typedArrayObtainAttributes2.getString(0);
                                    vjVar.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                    String str = string == null ? "" : string;
                                    typedArrayObtainAttributes2.recycle();
                                    int i21 = dq6.a;
                                    if (gj2Var.k) {
                                        rl2.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                    }
                                    gj2Var.i.add(new fj2(str, fB3, f3, f4, fB4, fB5, fB6, fB7, listA, 512));
                                    int[] iArrCopyOf = vjVar.c;
                                    if (iArrCopyOf == null) {
                                        iArrCopyOf = new int[4];
                                        vjVar.c = iArrCopyOf;
                                    } else if (vjVar.d >= iArrCopyOf.length) {
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                                        vjVar.c = iArrCopyOf;
                                    }
                                    int i22 = vjVar.d;
                                    vjVar.d = i22 + 1;
                                    iArrCopyOf[i22] = i17;
                                    i5 = 1;
                                    i17 = 0;
                                }
                            } else if (name.equals("path")) {
                                int[] iArr3 = d74.c;
                                if (theme == null) {
                                    typedArrayObtainStyledAttributes2 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr3);
                                    i6 = 0;
                                } else {
                                    i6 = 0;
                                    typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr3, 0, 0);
                                }
                                vjVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                                    lw.n("No path data available");
                                    return null;
                                }
                                String string2 = typedArrayObtainStyledAttributes2.getString(i6);
                                vjVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                String str2 = string2 == null ? "" : string2;
                                String string3 = typedArrayObtainStyledAttributes2.getString(2);
                                vjVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                if (string3 == null) {
                                    int i23 = dq6.a;
                                } else {
                                    listA = fr2.A(fr2Var, string3);
                                }
                                List list = listA;
                                oa oaVarA = vjVar.a(typedArrayObtainStyledAttributes2, theme, "fillColor", 1);
                                float fB8 = vjVar.b(typedArrayObtainStyledAttributes2, "fillAlpha", 12, 1.0f);
                                int i24 = !x98.b(vjVar.a, "strokeLineCap") ? -1 : typedArrayObtainStyledAttributes2.getInt(8, -1);
                                vjVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                if (i24 == 0) {
                                    i7 = 0;
                                } else if (i24 == 1) {
                                    i7 = 1;
                                } else if (i24 != 2) {
                                    i7 = 0;
                                } else {
                                    i7 = 2;
                                }
                                int i25 = !x98.b(vjVar.a, "strokeLineJoin") ? -1 : typedArrayObtainStyledAttributes2.getInt(9, -1);
                                vjVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                if (i25 != 0) {
                                    if (i25 == 1) {
                                        i8 = 1;
                                    } else if (i25 == 2) {
                                        i8 = 2;
                                    }
                                    float fB9 = vjVar.b(typedArrayObtainStyledAttributes2, "strokeMiterLimit", 10, 4.0f);
                                    oa oaVarA2 = vjVar.a(typedArrayObtainStyledAttributes2, theme, "strokeColor", 3);
                                    float fB10 = vjVar.b(typedArrayObtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                                    float fB11 = vjVar.b(typedArrayObtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                                    float fB12 = vjVar.b(typedArrayObtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                                    float fB13 = vjVar.b(typedArrayObtainStyledAttributes2, "trimPathOffset", 7, 0.0f);
                                    float fB14 = vjVar.b(typedArrayObtainStyledAttributes2, "trimPathStart", 5, 0.0f);
                                    if (x98.b(vjVar.a, "fillType")) {
                                        i9 = typedArrayObtainStyledAttributes2.getInt(13, 0);
                                    } else {
                                        i9 = 0;
                                    }
                                    vjVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                    typedArrayObtainStyledAttributes2.recycle();
                                    shader = (Shader) oaVarA.m;
                                    i10 = oaVarA.l;
                                    if (shader == null && i10 == 0) {
                                        lw5Var = null;
                                    } else if (shader != null) {
                                        lw5Var = new fd0(shader);
                                    } else {
                                        lw5Var = new lw5(rl3.c(i10));
                                    }
                                    shader2 = (Shader) oaVarA2.m;
                                    i11 = oaVarA2.l;
                                    if (shader2 == null && i11 == 0) {
                                        lw5Var2 = null;
                                    } else if (shader2 != null) {
                                        lw5Var2 = new fd0(shader2);
                                    } else {
                                        lw5Var2 = new lw5(rl3.c(i11));
                                    }
                                    if (i9 == 0) {
                                        i12 = 0;
                                    } else {
                                        i12 = 1;
                                    }
                                    if (gj2Var.k) {
                                        rl2.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                    }
                                    ((fj2) ps4.e(1, gj2Var.i)).j.add(new gq6(str2, list, i12, lw5Var, fB8, lw5Var2, fB10, fB11, i7, i8, fB9, fB14, fB12, fB13));
                                    i5 = 1;
                                }
                                i8 = 0;
                                float fB15 = vjVar.b(typedArrayObtainStyledAttributes2, "strokeMiterLimit", 10, 4.0f);
                                oa oaVarA3 = vjVar.a(typedArrayObtainStyledAttributes2, theme, "strokeColor", 3);
                                float fB16 = vjVar.b(typedArrayObtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                                float fB17 = vjVar.b(typedArrayObtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                                float fB18 = vjVar.b(typedArrayObtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                                float fB19 = vjVar.b(typedArrayObtainStyledAttributes2, "trimPathOffset", 7, 0.0f);
                                float fB110 = vjVar.b(typedArrayObtainStyledAttributes2, "trimPathStart", 5, 0.0f);
                                if (x98.b(vjVar.a, "fillType")) {
                                    i9 = 0;
                                } else {
                                    i9 = typedArrayObtainStyledAttributes2.getInt(13, 0);
                                }
                                vjVar.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                typedArrayObtainStyledAttributes2.recycle();
                                shader = (Shader) oaVarA.m;
                                i10 = oaVarA.l;
                                if (shader == null) {
                                    lw5Var = null;
                                } else if (shader != null) {
                                    lw5Var = new fd0(shader);
                                } else {
                                    lw5Var = new lw5(rl3.c(i10));
                                }
                                shader2 = (Shader) oaVarA3.m;
                                i11 = oaVarA3.l;
                                if (shader2 == null) {
                                    lw5Var2 = null;
                                } else if (shader2 != null) {
                                    lw5Var2 = new fd0(shader2);
                                } else {
                                    lw5Var2 = new lw5(rl3.c(i11));
                                }
                                if (i9 == 0) {
                                    i12 = 0;
                                } else {
                                    i12 = 1;
                                }
                                if (gj2Var.k) {
                                    rl2.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                }
                                ((fj2) ps4.e(1, gj2Var.i)).j.add(new gq6(str2, list, i12, lw5Var, fB8, lw5Var2, fB16, fB17, i7, i8, fB15, fB110, fB18, fB19));
                                i5 = 1;
                            }
                        } else {
                            jj2Var = jj2Var;
                            xmlResourceParser = xml;
                            if (name.equals("clip-path")) {
                                int[] iArr4 = d74.d;
                                if (theme == null) {
                                    typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr4);
                                    i4 = 0;
                                } else {
                                    i4 = 0;
                                    typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr4, 0, 0);
                                }
                                vjVar.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                                String string4 = typedArrayObtainStyledAttributes.getString(i4);
                                vjVar.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                                String str3 = string4 == null ? "" : string4;
                                i5 = 1;
                                String string5 = typedArrayObtainStyledAttributes.getString(1);
                                vjVar.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                                if (string5 == null) {
                                    int i26 = dq6.a;
                                } else {
                                    listA = fr2.A(fr2Var, string5);
                                }
                                List list2 = listA;
                                typedArrayObtainStyledAttributes.recycle();
                                if (gj2Var.k) {
                                    rl2.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                }
                                gj2Var.i.add(new fj2(str3, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list2, 512));
                                i17++;
                            } else {
                                i5 = 1;
                            }
                        }
                    } else {
                        xmlResourceParser = xml;
                    }
                    i5 = 1;
                } else if (eventType != i18) {
                    jj2Var = jj2Var;
                    xmlResourceParser = xml;
                    i5 = i19;
                } else {
                    if ("group".equals(xmlPullParser.getName())) {
                        int i27 = i17 + 1;
                        int i28 = 0;
                        while (i28 < i27) {
                            ArrayList arrayList = gj2Var.i;
                            if (gj2Var.k) {
                                rl2.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            fj2 fj2Var = (fj2) arrayList.remove(arrayList.size() - 1);
                            ((fj2) ps4.e(i19, arrayList)).j.add(new cq6(fj2Var.a, fj2Var.b, fj2Var.c, fj2Var.d, fj2Var.e, fj2Var.f, fj2Var.g, fj2Var.h, fj2Var.i, fj2Var.j));
                            i28++;
                            i19 = 1;
                        }
                        int[] iArr5 = vjVar.c;
                        if (iArr5 == null || (i13 = vjVar.d) == 0) {
                            xmlResourceParser = xml;
                            i5 = 1;
                            i17 = 0;
                        } else {
                            int i29 = i13 - 1;
                            vjVar.d = i29;
                            i17 = iArr5[i29];
                        }
                    }
                    xmlResourceParser = xml;
                    i5 = 1;
                }
                xmlResourceParser.next();
                i2 = i5;
                jj2Var = jj2Var;
                i14 = i20;
                xml = xmlResourceParser;
            }
            jj2 jj2Var2 = jj2Var;
            ij2Var = new ij2(gj2Var.b(), i14 | vjVar.b);
            kj2Var.a.put(jj2Var2, new WeakReference(ij2Var));
        }
        fq6 fq6VarC = ya8.c(ij2Var.a, z92Var);
        z92Var.p(false);
        return fq6VarC;
    }
}
