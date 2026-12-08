package app.leanfive.trainer;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(FastTimerPlugin.class);
        super.onCreate(savedInstanceState);
    }
}
