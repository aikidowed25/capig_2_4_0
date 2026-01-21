/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  graphql.execution.DataFetcherResult
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.cloudbridge.plugin;

import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.cloudbridge.plugin.PluginMutation;
import com.facebook.cloudbridge.plugin.dataobjects.UpdatePluginResultDTO;
import graphql.execution.DataFetcherResult;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ,\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0094@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/cloudbridge/plugin/GoogleBigQueryPluginMutation;", "Lcom/facebook/cloudbridge/plugin/PluginMutation;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;)V", "updateImpl", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/cloudbridge/plugin/dataobjects/UpdatePluginResultDTO;", "pluginInstalled", "", "isDryRun", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(ZZLio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.plugin-manager.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGoogleBigQueryPluginMutation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GoogleBigQueryPluginMutation.kt\ncom/facebook/cloudbridge/plugin/GoogleBigQueryPluginMutation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,105:1\n1863#2:106\n1863#2:107\n1755#2,3:108\n1864#2:111\n1864#2:112\n*S KotlinDebug\n*F\n+ 1 GoogleBigQueryPluginMutation.kt\ncom/facebook/cloudbridge/plugin/GoogleBigQueryPluginMutation\n*L\n38#1:106\n39#1:107\n41#1:108,3\n39#1:111\n38#1:112\n*E\n"})
public final class GoogleBigQueryPluginMutation
extends PluginMutation {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final PipelineDbDao pipelineDbDao;

    @Inject
    public GoogleBigQueryPluginMutation(@NotNull ConfigDao configDao, @NotNull TenantDbDao tenantDbDao, @NotNull PipelineDbDao pipelineDbDao, @NotNull AuthzEngine authzEngine) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        super(authzEngine);
        this.configDao = configDao;
        this.tenantDbDao = tenantDbDao;
        this.pipelineDbDao = pipelineDbDao;
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    protected Object updateImpl(boolean var1_1, boolean var2_2, @NotNull RoutingContext var3_3, @NotNull Continuation<? super DataFetcherResult<UpdatePluginResultDTO>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 13[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}

