/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleGroups
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleStatusType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleTransformType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins;

import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginBase;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginName;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleGroups;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleStatusType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleTransformType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelESTRuleEnginePlugin;", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelPluginBase;", "pixelID", "", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;)V", "getConfigCommands", "getPluginName", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelPluginName;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAHPixelESTRuleEnginePlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHPixelESTRuleEnginePlugin.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelESTRuleEnginePlugin\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n774#2:68\n865#2,2:69\n*S KotlinDebug\n*F\n+ 1 AHPixelESTRuleEnginePlugin.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelESTRuleEnginePlugin\n*L\n44#1:68\n44#1:69,2\n*E\n"})
public final class AHPixelESTRuleEnginePlugin
implements AHPixelPluginBase {
    @NotNull
    private final String pixelID;
    @NotNull
    private final AHPixelStorageConfig config;

    public AHPixelESTRuleEnginePlugin(@NotNull String pixelID, @NotNull AHPixelStorageConfig config) {
        Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
        this.pixelID = pixelID;
        this.config = config;
    }

    @Override
    @NotNull
    public AHPixelPluginName getPluginName() {
        return AHPixelPluginName.EST_RULE_ENGINE;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public String getConfigCommands() {
        StringBuilder command = new StringBuilder();
        command.append(StringsKt.trimIndent((String)("\n            cbq.loadPlugin(\"ESTRuleEvaluator\");cbq.optIn(\"" + this.pixelID + "\", \"ESTRuleEvaluator\");\n            ")));
        List estRuleGroups = this.config.getEstRuleGroups();
        if (estRuleGroups != null) {
            command.append(StringsKt.trimIndent((String)("cbq.config.set(\"" + this.pixelID + "\",\"ESTRuleEvaluator\",{rules:[")));
            for (EventRuleGroups rule : estRuleGroups) {
                void $this$filterTo$iv$iv;
                String ruleGroupId = rule.getRuleGroupId();
                List transforms = rule.getTransforms();
                EventRuleStatusType ruleStatus = rule.getRuleStatusType();
                String condition = rule.getCondition();
                String creationSourceId = rule.getCreationSourceId();
                Object object = condition;
                if (object == null || object.length() == 0 || ruleStatus != EventRuleStatusType.ACTIVE || (object = (Collection)transforms) == null || object.isEmpty()) continue;
                Iterable $this$filter$iv = transforms;
                boolean $i$f$filter = false;
                Iterable iterable = $this$filter$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$filterTo = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    int it = ((Number)element$iv$iv).intValue();
                    boolean bl = false;
                    if (!(it == EventRuleTransformType.DERIVE_EVENT.getValue())) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                List filteredTransforms = (List)destination$iv$iv;
                if (((Collection)filteredTransforms).isEmpty()) continue;
                IWLRuleEventType iWLRuleEventType = rule.getDerivedEventName();
                Intrinsics.checkNotNull((Object)iWLRuleEventType);
                String eventName = iWLRuleEventType.getType();
                String c = StringsKt.trimIndent((String)("\n              {\n                  \"condition\" : " + condition + ",\n                  \"derived_event_name\": \"" + eventName + "\",\n                  \"transformations\": " + filteredTransforms + ",\n                  \"rule_status\": \"" + ruleStatus + "\",\n                  \"rule_id\": \"" + ruleGroupId + "\",\n                  \"creation_source_id\": \"" + creationSourceId + "\",\n                  },\n              "));
                command.append(c);
            }
            command.append("]});");
        }
        String string = command.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        return string;
    }
}

