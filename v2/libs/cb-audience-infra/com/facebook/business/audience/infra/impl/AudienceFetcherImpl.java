/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceDatabase
 *  com.facebook.business.audience.infra.AudienceFetcher
 *  com.facebook.business.audience.infra.AudienceFetcher$QueryType
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordData
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.audience.infra.AudienceFetcher;
import com.facebook.business.audience.infra.impl.AudienceFetcherImpl;
import com.facebook.business.cloudbridge.config.access.AudienceRecordData;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004JL\u0010\u0007\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0013JD\u0010\u0014\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u0015JD\u0010\u0016\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/audience/infra/impl/AudienceFetcherImpl;", "Lcom/facebook/business/audience/infra/AudienceFetcher;", "audienceDatabase", "Lcom/facebook/business/audience/infra/AudienceDatabase;", "(Lcom/facebook/business/audience/infra/AudienceDatabase;)V", "logger", "Lmu/KLogger;", "fetchAudienceRecords", "Lkotlin/Pair;", "", "Lcom/facebook/business/cloudbridge/config/access/AudienceRecordData;", "", "ruleId", "pageToken", "pageSize", "", "queryString", "queryType", "Lcom/facebook/business/audience/infra/AudienceFetcher$QueryType;", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/facebook/business/audience/infra/AudienceFetcher$QueryType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadAudienceChangesRecords", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadAudienceRecords", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceFetcherImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceFetcherImpl.kt\ncom/facebook/business/audience/infra/impl/AudienceFetcherImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
public final class AudienceFetcherImpl
implements AudienceFetcher {
    @NotNull
    private final AudienceDatabase audienceDatabase;
    @NotNull
    private final KLogger logger;

    @Inject
    public AudienceFetcherImpl(@NotNull AudienceDatabase audienceDatabase) {
        Intrinsics.checkNotNullParameter((Object)audienceDatabase, (String)"audienceDatabase");
        this.audienceDatabase = audienceDatabase;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    @Nullable
    public Object loadAudienceRecords(@NotNull String ruleId, @Nullable String pageToken, int pageSize, @NotNull String queryString, @NotNull Continuation<? super Pair<? extends Iterator<AudienceRecordData>, String>> $completion) {
        return this.fetchAudienceRecords(ruleId, pageToken, pageSize, queryString, AudienceFetcher.QueryType.ALL_AUDIENCE, $completion);
    }

    @Nullable
    public Object loadAudienceChangesRecords(@NotNull String ruleId, @Nullable String pageToken, int pageSize, @NotNull String queryString, @NotNull Continuation<? super Pair<? extends Iterator<AudienceRecordData>, String>> $completion) {
        return this.fetchAudienceRecords(ruleId, pageToken, pageSize, queryString, AudienceFetcher.QueryType.AUDIENCE_DELTA, $completion);
    }

    /*
     * Exception decompiling
     */
    private final Object fetchAudienceRecords(String var1_1, String var2_2, int var3_3, String var4_4, AudienceFetcher.QueryType var5_5, Continuation<? super Pair<? extends Iterator<AudienceRecordData>, String>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[SWITCH], 10[CASE]], but top level block is 3[TRYBLOCK]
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

    public static final /* synthetic */ Object access$fetchAudienceRecords(AudienceFetcherImpl $this, String ruleId, String pageToken, int pageSize, String queryString, AudienceFetcher.QueryType queryType, Continuation $completion) {
        return $this.fetchAudienceRecords(ruleId, pageToken, pageSize, queryString, queryType, (Continuation<? super Pair<? extends Iterator<AudienceRecordData>, String>>)$completion);
    }
}

