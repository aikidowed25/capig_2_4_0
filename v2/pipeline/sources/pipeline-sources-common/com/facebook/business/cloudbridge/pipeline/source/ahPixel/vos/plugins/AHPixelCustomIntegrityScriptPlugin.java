/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins;

import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginBase;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginName;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelCustomIntegrityScriptPlugin;", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelPluginBase;", "pixelID", "", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;", "customScript", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;Ljava/lang/String;)V", "getConfigCommands", "getPluginName", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelPluginName;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AHPixelCustomIntegrityScriptPlugin
implements AHPixelPluginBase {
    @NotNull
    private final String pixelID;
    @NotNull
    private final AHPixelStorageConfig config;
    @NotNull
    private final String customScript;

    public AHPixelCustomIntegrityScriptPlugin(@NotNull String pixelID, @NotNull AHPixelStorageConfig config, @NotNull String customScript) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
        Intrinsics.checkNotNullParameter((Object)customScript, (String)"customScript");
        this.pixelID = pixelID;
        this.config = config;
        this.customScript = customScript;
    }

    @Override
    @NotNull
    public AHPixelPluginName getPluginName() {
        return AHPixelPluginName.CUSTOM_INTEGRITY_SCRIPT;
    }

    @Override
    @NotNull
    public String getConfigCommands() {
        CharSequence charSequence = this.customScript;
        if (charSequence == null || charSequence.length() == 0) {
            return "";
        }
        return "cbq.loadPlugin('CustomIntegrityScript');cbq.optIn('" + this.pixelID + "', 'CustomIntegrityScript');cbq.config.set('" + this.pixelID + "', 'customIntegrityScript', {'script': '" + this.customScript + "'});";
    }
}

