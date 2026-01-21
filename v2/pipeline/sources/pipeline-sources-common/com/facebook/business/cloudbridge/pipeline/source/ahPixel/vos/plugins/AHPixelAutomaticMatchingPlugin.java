/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins;

import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelAutomaticMatchingPlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginBase;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginName;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelAutomaticMatchingPlugin;", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelPluginBase;", "pixelID", "", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;)V", "getConfigCommands", "getPluginName", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelPluginName;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AHPixelAutomaticMatchingPlugin
implements AHPixelPluginBase {
    @NotNull
    private final String pixelID;
    @NotNull
    private final AHPixelStorageConfig config;

    public AHPixelAutomaticMatchingPlugin(@NotNull String pixelID, @NotNull AHPixelStorageConfig config) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
        this.pixelID = pixelID;
        this.config = config;
    }

    @Override
    @NotNull
    public AHPixelPluginName getPluginName() {
        return AHPixelPluginName.AUTOMATIC_ADVANCED_MATCHING;
    }

    @Override
    @NotNull
    public String getConfigCommands() {
        List aamFields = this.config.getAamFields();
        Collection collection = aamFields;
        if (collection == null || collection.isEmpty()) {
            return "";
        }
        String aamFieldsStr2 = CollectionsKt.joinToString$default((Iterable)aamFields, (CharSequence)",", null, null, (int)0, null, (Function1)getConfigCommands.aamFieldsStr.1.INSTANCE, (int)30, null);
        String matchKeys = "{selectedMatchKeys: [" + aamFieldsStr2 + "]});";
        return "cbq.loadPlugin('AutomaticMatching');cbq.optIn('" + this.pixelID + "', 'AutomaticMatching');cbq.config.set('" + this.pixelID + "', 'automaticMatching', " + matchKeys;
    }
}

