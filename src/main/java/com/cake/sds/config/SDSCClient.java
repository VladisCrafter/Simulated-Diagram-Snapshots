package com.cake.sds.config;

import net.createmod.catnip.config.ConfigBase;

public class SDSCClient extends ConfigBase {

    public final ConfigBool showExportToast = b(true, "showExportToast",
            "Show a toast indicating success when a Diagram Snapshot is exported.");

    @Override
    public String getName() {
        return "client";
    }

}
