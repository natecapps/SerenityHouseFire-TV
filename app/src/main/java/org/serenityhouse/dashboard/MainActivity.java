package org.serenityhouse.dashboard;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView dashboard;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN |
            View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        dashboard = new WebView(this);
        dashboard.setBackgroundColor(0xff071421);
        dashboard.setFocusable(true);
        dashboard.setFocusableInTouchMode(true);
        WebSettings settings = dashboard.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setDefaultTextEncodingName("UTF-8");
        dashboard.setWebViewClient(new WebViewClient());
        dashboard.setWebChromeClient(new WebChromeClient());
        setContentView(dashboard);
        dashboard.loadUrl("file:///android_asset/index.html?view=tv");
        dashboard.requestFocus();
    }

    @Override public void onBackPressed() {
        // Exit to normal Fire TV interface; Home remains managed by Fire OS.
        finish();
    }

    @Override protected void onDestroy() {
        if (dashboard != null) { dashboard.destroy(); dashboard = null; }
        super.onDestroy();
    }
}
