package ua.syrup.calc;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/** Калькулятор сиропу: повноекранний WebView з локальною сторінкою assets/index.html. */
public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        requestWindowFeature(Window.FEATURE_NO_TITLE);

        web = new WebView(this);
        web.setBackgroundColor(Color.WHITE);
        web.setHorizontalScrollBarEnabled(false);   // без бічної прокрутки
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);      // збереження рецепта (localStorage)
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(true);
        s.setTextZoom(100);                // розмітка не «розлазиться» від великого системного шрифту
        // Для Android < 4.4 localStorage зберігається лише з указаним шляхом до бази.
        try {
            String path = getApplicationContext().getDir("webdb", MODE_PRIVATE).getPath();
            WebSettings.class.getMethod("setDatabasePath", String.class).invoke(s, path);
        } catch (Throwable ignored) { }

        web.setWebViewClient(new WebViewClient());
        web.loadUrl("file:///android_asset/index.html");
        setContentView(web);
    }

    /** «Назад»: з редактора — у бігунок; з бігунка — вихід. */
    @Override
    public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}
