package br.com.ensinoinclusivo.primeiroano;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.webkit.JavascriptInterface;
import com.getcapacitor.BridgeActivity;

/**
 * Fixar tela (Android "fixar app" / lock task).
 * - O app se fixa sozinho ao abrir e sempre que volta para a frente (onResume).
 * - O JavaScript chama AndroidScreenPinning.unpinScreen() depois que o adulto digita o PIN.
 */
public class MainActivity extends BridgeActivity {

    private static final String TAG = "FixarTela";

    public class ScreenPinningBridge {
        @JavascriptInterface
        public boolean isPinned() {
            ActivityManager am = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                return am.getLockTaskModeState() != ActivityManager.LOCK_TASK_MODE_NONE;
            }
            return am.isInLockTaskMode();
        }

        @JavascriptInterface
        public void pinScreen() {
            runOnUiThread(() -> {
                try { if (!isPinned()) startLockTask(); } catch (Exception e) { Log.e(TAG, "pin", e); }
            });
        }

        @JavascriptInterface
        public void unpinScreen() {
            runOnUiThread(() -> {
                try { stopLockTask(); } catch (Exception e) { Log.e(TAG, "unpin", e); }
            });
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.bridge != null && this.bridge.getWebView() != null) {
            this.bridge.getWebView().addJavascriptInterface(new ScreenPinningBridge(), "AndroidScreenPinning");
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        // Fixa automaticamente ao abrir o app e ao voltar depois de minimizar.
        try {
            if (!new ScreenPinningBridge().isPinned()) startLockTask();
        } catch (Exception e) {
            Log.e(TAG, "auto-pin", e);
        }
    }

    /** Botão "voltar" do Android: volta para o menu do app em vez de sair. */
    @Override
    public void onBackPressed() {
        if (this.bridge != null && this.bridge.getWebView() != null) {
            this.bridge.getWebView().evaluateJavascript("window.onAndroidBack && window.onAndroidBack()", null);
        }
    }
}
