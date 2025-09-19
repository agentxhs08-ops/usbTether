package com.hshrivas.usbtether;

import android.content.Intent;
import android.service.quicksettings.TileService;

public class UsbTetherTileService extends TileService {
    @Override
    public void onClick() {
        // Jump straight to USB tethering settings
        Intent intent = new Intent();
        intent.setClassName("com.android.settings",
                "com.android.settings.TetherSettings");
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivityAndCollapse(intent);
    }
}
