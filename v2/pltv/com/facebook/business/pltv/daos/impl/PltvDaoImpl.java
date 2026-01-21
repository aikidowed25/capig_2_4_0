/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceDatabase
 *  com.facebook.business.audience.infra.db.QueryResults
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.pltv.daos.impl;

import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.audience.infra.db.QueryResults;
import com.facebook.business.pltv.daos.interfaces.PltvDao;
import com.facebook.business.pltv.vos.PltvAmount;
import com.facebook.business.pltv.vos.PltvAppendValueEvent;
import com.facebook.business.pltv.vos.PltvEvent;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@\u00a2\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0096@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006H\u0096@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/pltv/daos/impl/PltvDaoImpl;", "Lcom/facebook/business/pltv/daos/interfaces/PltvDao;", "audienceDatabase", "Lcom/facebook/business/audience/infra/AudienceDatabase;", "(Lcom/facebook/business/audience/infra/AudienceDatabase;)V", "getMatchedEvents", "", "Lcom/facebook/business/pltv/vos/PltvAppendValueEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertPltvAmounts", "", "pltvAmount", "Lcom/facebook/business/pltv/vos/PltvAmount;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertPltvEvents", "pltvEvent", "Lcom/facebook/business/pltv/vos/PltvEvent;", "Companion", "signals.cloudbridge.v2.pltv.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPltvDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PltvDaoImpl.kt\ncom/facebook/business/pltv/daos/impl/PltvDaoImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1863#2,2:86\n1863#2,2:88\n*S KotlinDebug\n*F\n+ 1 PltvDaoImpl.kt\ncom/facebook/business/pltv/daos/impl/PltvDaoImpl\n*L\n49#1:86,2\n61#1:88,2\n*E\n"})
public final class PltvDaoImpl
implements PltvDao {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceDatabase audienceDatabase;

    @Inject
    public PltvDaoImpl(@NotNull AudienceDatabase audienceDatabase) {
        Intrinsics.checkNotNullParameter((Object)audienceDatabase, (String)"audienceDatabase");
        this.audienceDatabase = audienceDatabase;
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object insertPltvEvents(@NotNull List<PltvEvent> var1_1, @NotNull Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 10[WHILELOOP]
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

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object insertPltvAmounts(@NotNull List<PltvAmount> var1_1, @NotNull Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 10[WHILELOOP]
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

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object getMatchedEvents(@NotNull Continuation<? super List<PltvAppendValueEvent>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 12[UNCONDITIONALDOLOOP]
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

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/pltv/daos/impl/PltvDaoImpl$Companion;", "", "()V", "parseRow", "Lcom/facebook/business/pltv/vos/PltvAppendValueEvent;", "result", "Lcom/facebook/business/audience/infra/db/QueryResults;", "signals.cloudbridge.v2.pltv.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final PltvAppendValueEvent parseRow(@NotNull QueryResults result) {
            Intrinsics.checkNotNullParameter((Object)result, (String)"result");
            Long l = result.getByName("event_time").getLong();
            Intrinsics.checkNotNull((Object)l);
            long l2 = l;
            String string = result.getByName("event_id").getString();
            String string2 = result.getByName("event_order_id").getString();
            String string3 = result.getByName("event_name").getString();
            String string4 = result.getByName("event_external_id").getString();
            String string5 = result.getByName("event_json").getString();
            String string6 = result.getByName("event_source_id").getString();
            String string7 = result.getByName("event_data_source_type").getString();
            String string8 = result.getByName("event_tenant_id").getString();
            String string9 = result.getByName("event_request_id").getString();
            PltvEvent event = new PltvEvent(l2, string, string2, string3, string4, string6, string7, string8, string9, string5);
            Long l3 = result.getByName("pltv_time").getLong();
            Intrinsics.checkNotNull((Object)l3);
            long l4 = l3;
            String string10 = result.getByName("pltv_external_id").getString();
            String string11 = result.getByName("pltv_event_name").getString();
            String string12 = result.getByName("pltv_amount").getString();
            Float f = string12 != null ? Float.valueOf(Float.parseFloat(string12)) : null;
            Intrinsics.checkNotNull((Object)f);
            float f2 = f.floatValue();
            String string13 = result.getByName("pltv_currency").getString();
            if (string13 == null) {
                string13 = "USD";
            }
            PltvAmount pltv = new PltvAmount(l4, string10, string11, f2, string13);
            PltvAppendValueEvent resultRow = new PltvAppendValueEvent(event, pltv);
            return resultRow;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

