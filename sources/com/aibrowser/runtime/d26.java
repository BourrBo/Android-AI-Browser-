package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d26 extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public d26(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        ColorStateList colorStateList;
        int resourceId;
        c26 c26Var = new c26(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            Menu menu2 = c26Var.a;
            if (eventType == i) {
                if (!z2) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jy4.p);
                        c26Var.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        c26Var.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        c26Var.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        c26Var.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        c26Var.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        c26Var.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, jy4.q);
                        c26Var.i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                        c26Var.j = (typedArrayObtainStyledAttributes2.getInt(5, c26Var.c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, c26Var.d) & 65535);
                        c26Var.k = typedArrayObtainStyledAttributes2.getText(7);
                        c26Var.l = typedArrayObtainStyledAttributes2.getText(8);
                        c26Var.m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        c26Var.n = string == null ? (char) 0 : string.charAt(0);
                        c26Var.o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        c26Var.p = string2 == null ? (char) 0 : string2.charAt(0);
                        c26Var.q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            c26Var.r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            c26Var.r = c26Var.e;
                        }
                        c26Var.s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        c26Var.t = typedArrayObtainStyledAttributes2.getBoolean(4, c26Var.f);
                        c26Var.u = typedArrayObtainStyledAttributes2.getBoolean(1, c26Var.g);
                        c26Var.v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                        c26Var.y = typedArrayObtainStyledAttributes2.getString(12);
                        c26Var.w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        c26Var.x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        boolean z3 = string3 != null;
                        if (z3 && c26Var.w == 0 && c26Var.x == null) {
                            c26Var.z = (nn3) c26Var.a(string3, f, this.b);
                        } else {
                            if (z3) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            c26Var.z = null;
                        }
                        c26Var.A = typedArrayObtainStyledAttributes2.getText(17);
                        c26Var.B = typedArrayObtainStyledAttributes2.getText(22);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            c26Var.D = jn1.b(typedArrayObtainStyledAttributes2.getInt(19, -1), c26Var.D);
                        } else {
                            c26Var.D = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = g58.d(context, resourceId)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            }
                            c26Var.C = colorStateList;
                        } else {
                            c26Var.C = null;
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                        c26Var.h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        c26Var.h = true;
                        SubMenu subMenuAddSubMenu = menu2.addSubMenu(c26Var.b, c26Var.i, c26Var.j, c26Var.k);
                        c26Var.b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z2 = true;
                    }
                }
                z = z;
            } else if (eventType != 3) {
                z = z;
            } else {
                String name3 = xmlPullParser.getName();
                if (z2 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z2 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        c26Var.b = 0;
                        c26Var.c = 0;
                        c26Var.d = 0;
                        c26Var.e = 0;
                        c26Var.f = true;
                        c26Var.g = true;
                    } else if (name3.equals("item")) {
                        if (!c26Var.h) {
                            nn3 nn3Var = c26Var.z;
                            if (nn3Var == null || !nn3Var.b.hasSubMenu()) {
                                c26Var.h = true;
                                c26Var.b(menu2.add(c26Var.b, c26Var.i, c26Var.j, c26Var.k));
                            } else {
                                c26Var.h = true;
                                c26Var.b(menu2.addSubMenu(c26Var.b, c26Var.i, c26Var.j, c26Var.k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z = true;
                    }
                    z = z;
                }
            }
            eventType = xmlPullParser.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof gn3)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof gn3) {
                    gn3 gn3Var = (gn3) menu;
                    if (!gn3Var.p) {
                        gn3Var.w();
                        z = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((gn3) menu).v();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z) {
                ((gn3) menu).v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
