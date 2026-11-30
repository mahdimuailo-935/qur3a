package com.mahdi.qur3a;

import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.BridgeActivity;
import java.util.Arrays;

public class MainActivity extends BridgeActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WebView webView = getBridge().getWebView();

        // Ignore the phone's "font size" setting so a big system font doesn't break the layout.
        webView.getSettings().setTextZoom(100);

        // Stop the Android "back" edge-swipe from stealing touches in the middle of the
        // left/right edges, so a finger near the edge isn't cancelled mid-game.
        // (Android allows at most 200dp per edge; the top and bottom of each edge still do "back".)
        webView.addOnLayoutChangeListener((v, l, t, r, b, ol, ot, or, ob) -> updateGestureExclusion(v));

        hideSystemBars();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) hideSystemBars();
    }

    /** Immersive sticky: hide status + navigation bars; a swipe from the edge shows them briefly. */
    private void hideSystemBars() {
        Window window = getWindow();
        WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(window, window.getDecorView());
        controller.setSystemBarsBehavior(WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
        controller.hide(WindowInsetsCompat.Type.systemBars());
    }

    private void updateGestureExclusion(View v) {
        int w = v.getWidth(), h = v.getHeight();
        if (w == 0 || h == 0) return;
        int edge = dp(48), band = Math.min(h, dp(200)), top = (h - band) / 2;
        ViewCompat.setSystemGestureExclusionRects(
            v,
            Arrays.asList(new Rect(0, top, edge, top + band), new Rect(w - edge, top, w, top + band))
        );
    }

    private static int dp(int value) {
        return Math.round(value * Resources.getSystem().getDisplayMetrics().density);
    }
}
