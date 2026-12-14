package com.aibrowser.runtime;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vj {
    public final XmlPullParser a;
    public int b = 0;
    public int[] c;
    public int d;
    public final fr2 e;

    public vj(XmlResourceParser xmlResourceParser) {
        this.a = xmlResourceParser;
        fr2 fr2Var = new fr2((byte) 13, false);
        fr2Var.l = new float[64];
        this.e = fr2Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    public final oa a(TypedArray typedArray, Resources.Theme theme, String str, int i) throws XmlPullParserException, IOException {
        oa oaVar;
        if (x98.b(this.a, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 < 28 || i2 > 31) {
                try {
                    oaVar = oa.c(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
                } catch (Exception e) {
                    Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                    oaVar = null;
                }
                if (oaVar == null) {
                    oaVar = new oa(null, 0, (byte) 1);
                }
            } else {
                oaVar = new oa(null, typedValue.data, (byte) 1);
            }
        } else {
            oaVar = new oa(null, 0, (byte) 1);
        }
        c(typedArray.getChangingConfigurations());
        return oaVar;
    }

    public final float b(TypedArray typedArray, String str, int i, float f) {
        if (x98.b(this.a, str)) {
            f = typedArray.getFloat(i, f);
        }
        c(typedArray.getChangingConfigurations());
        return f;
    }

    public final void c(int i) {
        this.b = i | this.b;
    }
}
