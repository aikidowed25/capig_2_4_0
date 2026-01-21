/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLExtractorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameter
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterExtractor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterSelector
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins;

import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginBase;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginName;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLExtractorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameter;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterExtractor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterSelector;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u000e\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelIWLParametersPlugin;", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelPluginBase;", "pixelID", "", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;)V", "getConfigCommands", "getPluginName", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelPluginName;", "serilizeExtractorConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLExtractorConfig;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AHPixelIWLParametersPlugin
implements AHPixelPluginBase {
    @NotNull
    private final String pixelID;
    @NotNull
    private final AHPixelStorageConfig config;

    public AHPixelIWLParametersPlugin(@NotNull String pixelID, @NotNull AHPixelStorageConfig config) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
        this.pixelID = pixelID;
        this.config = config;
    }

    @Override
    @NotNull
    public AHPixelPluginName getPluginName() {
        return AHPixelPluginName.IWL_PARAMETERS;
    }

    @Override
    @NotNull
    public String getConfigCommands() {
        List iwlParameters = this.config.getIwlParameters();
        StringBuilder paramsCommand = new StringBuilder();
        paramsCommand.append("[");
        if (iwlParameters != null) {
            for (IWLParameter item : iwlParameters) {
                String domainUrl = item.getDomainURI();
                IWLRuleEventType eventType = item.getEventType();
                IWLParameterExtractor extractorType = item.getExtractorType();
                String id = item.getIwlParameterId();
                IWLExtractorConfig extractorConfig = item.getExtractorConfig();
                if (extractorConfig == null) continue;
                String extractorConfigSerilized = this.serilizeExtractorConfig(extractorConfig);
                paramsCommand.append("{\"domain_uri\":\"");
                paramsCommand.append(domainUrl);
                paramsCommand.append("\",\"event_type\": \"");
                paramsCommand.append(eventType);
                paramsCommand.append("\",\"extractor_config\": ");
                paramsCommand.append(extractorConfigSerilized);
                paramsCommand.append(",\"extractor_type\": \"");
                paramsCommand.append(extractorType);
                paramsCommand.append("\",\"id\": \"");
                paramsCommand.append(id);
                paramsCommand.append("\",},");
            }
        }
        paramsCommand.append("]");
        String extractorCommand = StringsKt.trimIndent((String)("\n        cbq.config.set(\"" + this.pixelID + "\",\"IWLParameters\",{params: " + paramsCommand + "});\n        "));
        return extractorCommand;
    }

    @NotNull
    public final String serilizeExtractorConfig(@NotNull IWLExtractorConfig config) {
        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
        String context = config.getContext();
        List parameterSelectors = config.getParameterSelectors();
        IWLParameterType parameterType = config.getParameterType();
        String value = config.getValue();
        StringBuilder parameterSelectorStringBuilder = new StringBuilder();
        if (parameterSelectors != null) {
            for (IWLParameterSelector s : parameterSelectors) {
                String selector = s.getSelector();
                IWLParameterType parameterTypeInSelector = s.getParameterType();
                String c = StringsKt.trimIndent((String)("\n            {\n                \"parameter_type\": \"" + selector + "\",\n                \"selector\": \"" + parameterTypeInSelector + "\",\n            },\n            "));
                parameterSelectorStringBuilder.append(c);
            }
        }
        String string = parameterSelectorStringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        String parameterSelectoStr = string;
        return StringsKt.trimIndent((String)("\n               {\n                   \"context\": \"" + context + "\",\n                   \"parameter_selectors\": [" + parameterSelectoStr + "],\n                   \"parameter_type\": \"" + parameterType + "\",\n                   \"value\": \"" + value + "\",\n               }\n           "));
    }
}

