/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins;

import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginBase;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelTestEventSessionPlugin;", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelPluginBase;", "()V", "getConfigCommands", "", "getPluginName", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelPluginName;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AHPixelTestEventSessionPlugin
implements AHPixelPluginBase {
    @Override
    @NotNull
    public AHPixelPluginName getPluginName() {
        return AHPixelPluginName.TEST_EVENT_SESSION;
    }

    @Override
    @NotNull
    public String getConfigCommands() {
        return "cbq.loadPlugin('TestEventSession');";
    }
}

