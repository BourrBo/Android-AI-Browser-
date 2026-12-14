package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.aibrowser.runtime.ip2;
import com.aibrowser.runtime.t1;
import com.aibrowser.runtime.w4;
import com.aibrowser.runtime.xr7;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class GoogleSignInAccount extends t1 implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new w4((byte) 14);
    public final int k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final Uri p;
    public String q;
    public final long r;
    public final String s;
    public final List t;
    public final String u;
    public final String v;
    public final HashSet w = new HashSet();

    public GoogleSignInAccount(int i, String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, ArrayList arrayList, String str7, String str8) {
        this.k = i;
        this.l = str;
        this.m = str2;
        this.n = str3;
        this.o = str4;
        this.p = uri;
        this.q = str5;
        this.r = j;
        this.s = str6;
        this.t = arrayList;
        this.u = str7;
        this.v = str8;
    }

    public static GoogleSignInAccount a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(1, jSONArray.getString(i)));
        }
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        ip2.g(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.q = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.s.equals(this.s)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.t);
        hashSet.addAll(googleSignInAccount.w);
        HashSet hashSet2 = new HashSet(this.t);
        hashSet2.addAll(this.w);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int iHashCode = this.s.hashCode() + 527;
        HashSet hashSet = new HashSet(this.t);
        hashSet.addAll(this.w);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.b(parcel, 2, this.l);
        xr7.b(parcel, 3, this.m);
        xr7.b(parcel, 4, this.n);
        xr7.b(parcel, 5, this.o);
        xr7.a(parcel, 6, this.p, i);
        xr7.b(parcel, 7, this.q);
        xr7.g(parcel, 8, 8);
        parcel.writeLong(this.r);
        xr7.b(parcel, 9, this.s);
        xr7.d(parcel, 10, this.t);
        xr7.b(parcel, 11, this.u);
        xr7.b(parcel, 12, this.v);
        xr7.f(parcel, iE);
    }
}
