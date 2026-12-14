package com.aibrowser.runtime;

import android.os.Build;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ru6 {
    public static final ro a;
    public static final ro b;
    public static final ro c;
    public static final ro d;
    public static final qu6 e;
    public static final ro f;

    static {
        new ro("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK", (byte) 0);
        new ro("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER", (byte) 0);
        new ro("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE", (byte) 4);
        new ro("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS", (byte) 1);
        new ro("START_SAFE_BROWSING", "START_SAFE_BROWSING", (byte) 5);
        new ro("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST", (byte) 5);
        new ro("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST", (byte) 5);
        new ro("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST", (byte) 5);
        new ro("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST", (byte) 5);
        new ro("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL", (byte) 5);
        new ro("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE", (byte) 1);
        new ro("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE", (byte) 1);
        new ro("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS", (byte) 1);
        new ro("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS", (byte) 1);
        new ro("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS", (byte) 1);
        new ro("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", (byte) 1);
        new ro("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR", (byte) 0);
        new ro("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR", (byte) 0);
        new ro("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS", (byte) 1);
        new ro("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT", (byte) 5);
        new ro("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT", (byte) 1);
        new ro("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION", (byte) 0);
        new ro("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE", (byte) 0);
        a = new ro("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", (byte) 5);
        new ro("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED", (byte) 5);
        b = new ro("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", (byte) 5);
        new ro("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE", (byte) 0);
        new ro("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE", (byte) 0);
        new ro("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER", (byte) 2);
        new ro("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", (byte) 0);
        new ro("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL", (byte) 0);
        new ro("POST_WEB_MESSAGE", "POST_WEB_MESSAGE", (byte) 0);
        new ro("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE", (byte) 0);
        new ro("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT", (byte) 4);
        new ro("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT", (byte) 4);
        new ro("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER", (byte) 7);
        new ro("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE", (byte) 7);
        new ro("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE", (byte) 6);
        new ry5();
        new ry5();
        new ry5();
        new ro("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", (byte) 7);
        new ro("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING", (byte) 8);
        Pattern.compile("\\A\\d+");
        new ro("PROXY_OVERRIDE", "PROXY_OVERRIDE:3", (byte) 2);
        c = new ro("MULTI_PROCESS", "MULTI_PROCESS_QUERY", (byte) 2);
        new ro("FORCE_DARK", "FORCE_DARK", (byte) 7);
        new ro("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR", (byte) 2);
        new ro("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER", (byte) 2);
        d = new ro("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1", (byte) 2);
        new ro("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS", (byte) 2);
        new ro("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER", (byte) 2);
        new ro("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", (byte) 2);
        new ro("GET_COOKIE_INFO", "GET_COOKIE_INFO", (byte) 2);
        new ro("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST", (byte) 2);
        new ro("USER_AGENT_METADATA", "USER_AGENT_METADATA", (byte) 2);
        new qu6("USER_AGENT_METADATA_FORM_FACTORS", "USER_AGENT_METADATA", (byte) 0);
        e = new qu6("MULTI_PROFILE", "MULTI_PROFILE", (byte) 1);
        new ro("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR", (byte) 2);
        new ro("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS", (byte) 2);
        new ro("MUTE_AUDIO", "MUTE_AUDIO", (byte) 2);
        new ro("WEB_AUTHENTICATION", "WEB_AUTHENTICATION", (byte) 2);
        new ro("SPECULATIVE_LOADING_STATUS", "SPECULATIVE_LOADING", (byte) 2);
        new ro("BACK_FORWARD_CACHE", "BACK_FORWARD_CACHE", (byte) 2);
        new ro("BACK_FORWARD_CACHE_SETTINGS", "BACK_FORWARD_CACHE_SETTINGS", (byte) 2);
        new ro("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V3", "BACK_FORWARD_CACHE_SETTINGS_V3", (byte) 2);
        new ro("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V4", "BACK_FORWARD_CACHE_SETTINGS_V4", (byte) 2);
        new ro("DELETE_BROWSING_DATA", "WEB_STORAGE_DELETE_BROWSING_DATA", (byte) 2);
        new qu6("PREFETCH_URL_V5", "PREFETCH_URL_V5", (byte) 2);
        new ro("ASYNC_WEBVIEW_STARTUP_V2");
        new ro("ASYNC_WEBVIEW_STARTUP");
        new ro("ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS");
        new ro("DEFAULT_TRAFFICSTATS_TAGGING", "DEFAULT_TRAFFICSTATS_TAGGING", (byte) 2);
        new ro("PRERENDER_URL_V2", "PRERENDER_URL_V3", (byte) 2);
        new ro("SPECULATIVE_LOADING_CONFIG_V2", "SPECULATIVE_LOADING_CONFIG_V2", (byte) 2);
        new ro("PREFETCH_CACHE_V1", "PREFETCH_CACHE_V1", (byte) 2);
        new ro("PREFETCH_WITH_CALLBACK_RESULT_V1");
        new ro("SET_MAX_PRERENDERS_V1", "SET_MAX_PRERENDERS_V1", (byte) 2);
        new ro("SAVE_STATE", "SAVE_STATE", (byte) 2);
        new ro("NAVIGATION_GET_WEB_RESOURCE_ERROR", "NAVIGATION_GET_WEB_RESOURCE_ERROR", (byte) 2);
        new ro("NAVIGATION_LISTENER", "PAGE_GET_URL", (byte) 2);
        f = new ro("PROVIDER_WEAKLY_REF_WEBVIEW", "PROVIDER_WEAKLY_REF_WEBVIEW", (byte) 2);
        new ro("PAYMENT_REQUEST", "PAYMENT_REQUEST", (byte) 2);
        new ro("WEBVIEW_BUILDER_EXPERIMENTAL_V1", "WEBVIEW_BUILDER_V1", (byte) 2);
        new ro("WEBVIEW_BUILDER_EXPERIMENTAL_V2", "WEBVIEW_BUILDER_V2", (byte) 2);
        new ro("COOKIE_INTERCEPT", "COOKIE_INTERCEPT", (byte) 2);
        new ro("WARM_UP_RENDERER_PROCESS", "WARM_UP_RENDERER_PROCESS", (byte) 2);
        new ro("CUSTOM_REQUEST_HEADERS", "CUSTOM_REQUEST_HEADERS", (byte) 2);
        new ry5();
        new ry5();
        new ry5();
        new ro("PRECONNECT", "PRECONNECT", (byte) 2);
        new ro("ENQUEUE_PRECONNECT", "ENQUEUE_PRECONNECT", (byte) 2);
        new ro("ADD_QUIC_HINTS", "ADD_QUIC_HINTS_V1", (byte) 2);
        new ro("HYPERLINK_CONTEXT_MENU_ITEMS", "HYPERLINK_CONTEXT_MENU_ITEMS", (byte) 2);
        new ro("JS_INJECTION_IN_FRAME_AND_WORLD", "JS_INJECTION_IN_FRAME_AND_WORLD", (byte) 2);
        new ro("WEBVIEW_NAVIGATE_EXPERIMENTAL_V1", "WEBVIEW_NAVIGATE_V1", (byte) 2);
        new ro("DOWNLOAD_FAVICONS_ENABLED", "DOWNLOAD_FAVICONS_ENABLED", (byte) 2);
        new ro("HTTP_CACHE_MANAGER", "HTTP_CACHE_MANAGER", (byte) 2);
    }

    public static UnsupportedOperationException a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053 A[SYNTHETIC] */
    public static boolean b(String str) {
        ro roVar;
        Set<ro> setUnmodifiableSet = Collections.unmodifiableSet(ro.d);
        HashSet hashSet = new HashSet();
        for (ro roVar2 : setUnmodifiableSet) {
            if (roVar2.a.equals(str)) {
                hashSet.add(roVar2);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        do {
            boolean z = false;
            if (!it.hasNext()) {
                return false;
            }
            roVar = (ro) it.next();
            switch (roVar.c) {
                case 0:
                case 1:
                case 4:
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    break;
                case 2:
                case 3:
                    if (!z) {
                        break;
                    }
                    return true;
                default:
                    if (Build.VERSION.SDK_INT >= 33) {
                    }
                    if (!z) {
                        break;
                    }
                    return true;
            }
            z = true;
            if (!z) {
            }
            return true;
        } while (!roVar.a());
        return true;
    }
}
