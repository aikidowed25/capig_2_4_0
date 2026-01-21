/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.googlecode.concurrenttrees.radix.ConcurrentRadixTree
 *  com.googlecode.concurrenttrees.radix.RadixTree
 *  com.googlecode.concurrenttrees.radix.node.NodeFactory
 *  com.googlecode.concurrenttrees.radix.node.concrete.DefaultCharArrayNodeFactory
 *  com.googlecode.concurrenttrees.radix.node.concrete.voidvalue.VoidValue
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.googlecode.concurrenttrees.radix.ConcurrentRadixTree;
import com.googlecode.concurrenttrees.radix.RadixTree;
import com.googlecode.concurrenttrees.radix.node.NodeFactory;
import com.googlecode.concurrenttrees.radix.node.concrete.DefaultCharArrayNodeFactory;
import com.googlecode.concurrenttrees.radix.node.concrete.voidvalue.VoidValue;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012BE\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/AllowDenyPrefixListChecker;", "", "allowed", "", "", "denied", "allowedPrefixes", "", "deniedPrefixes", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/List;Ljava/util/List;)V", "allowedTree", "Lcom/googlecode/concurrenttrees/radix/RadixTree;", "Lcom/googlecode/concurrenttrees/radix/node/concrete/voidvalue/VoidValue;", "deniedTree", "isAllowed", "", "value", "default", "Companion", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
public final class AllowDenyPrefixListChecker {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Set<String> allowed;
    @NotNull
    private final Set<String> denied;
    @NotNull
    private final RadixTree<VoidValue> allowedTree;
    @NotNull
    private final RadixTree<VoidValue> deniedTree;

    public AllowDenyPrefixListChecker(@NotNull Set<String> allowed, @NotNull Set<String> denied, @NotNull List<String> allowedPrefixes, @NotNull List<String> deniedPrefixes) {
        Intrinsics.checkNotNullParameter(allowed, (String)"allowed");
        Intrinsics.checkNotNullParameter(denied, (String)"denied");
        Intrinsics.checkNotNullParameter(allowedPrefixes, (String)"allowedPrefixes");
        Intrinsics.checkNotNullParameter(deniedPrefixes, (String)"deniedPrefixes");
        this.allowed = allowed;
        this.denied = denied;
        this.allowedTree = Companion.createTree$signals_cloudbridge_v2_libs_cb_metrics_jar_java17(allowedPrefixes);
        this.deniedTree = Companion.createTree$signals_cloudbridge_v2_libs_cb_metrics_jar_java17(deniedPrefixes);
    }

    public /* synthetic */ AllowDenyPrefixListChecker(Set set, Set set2, List list, List list2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            set = SetsKt.emptySet();
        }
        if ((n & 2) != 0) {
            set2 = SetsKt.emptySet();
        }
        if ((n & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 8) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        this(set, set2, list, list2);
    }

    public final boolean isAllowed(@NotNull String value, boolean bl) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        return this.denied.contains(value) || Companion.containsPrefixOf$signals_cloudbridge_v2_libs_cb_metrics_jar_java17(this.deniedTree, value) ? false : (this.allowed.contains(value) || Companion.containsPrefixOf$signals_cloudbridge_v2_libs_cb_metrics_jar_java17(this.allowedTree, value) ? true : bl);
    }

    public AllowDenyPrefixListChecker() {
        this(null, null, null, null, 15, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000\u00a2\u0006\u0002\b\tJ%\u0010\n\u001a\u00020\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00042\u0006\u0010\r\u001a\u00020\bH\u0000\u00a2\u0006\u0002\b\u000e\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/AllowDenyPrefixListChecker$Companion;", "", "()V", "createTree", "Lcom/googlecode/concurrenttrees/radix/RadixTree;", "Lcom/googlecode/concurrenttrees/radix/node/concrete/voidvalue/VoidValue;", "prefixes", "", "", "createTree$signals_cloudbridge_v2_libs_cb_metrics_jar_java17", "containsPrefixOf", "", "T", "value", "containsPrefixOf$signals_cloudbridge_v2_libs_cb_metrics_jar_java17", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nAllowDenyPrefixListChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllowDenyPrefixListChecker.kt\ncom/facebook/business/cloudbridge/metrics/impl/AllowDenyPrefixListChecker$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1863#2,2:39\n1755#2,3:41\n*S KotlinDebug\n*F\n+ 1 AllowDenyPrefixListChecker.kt\ncom/facebook/business/cloudbridge/metrics/impl/AllowDenyPrefixListChecker$Companion\n*L\n18#1:39,2\n22#1:41,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final RadixTree<VoidValue> createTree$signals_cloudbridge_v2_libs_cb_metrics_jar_java17(@NotNull List<String> prefixes) {
            ConcurrentRadixTree concurrentRadixTree;
            Intrinsics.checkNotNullParameter(prefixes, (String)"prefixes");
            ConcurrentRadixTree $this$createTree_u24lambda_u241 = concurrentRadixTree = new ConcurrentRadixTree((NodeFactory)new DefaultCharArrayNodeFactory());
            boolean bl = false;
            Iterable $this$forEach$iv = prefixes;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                String it = (String)element$iv;
                boolean bl2 = false;
                $this$createTree_u24lambda_u241.put((CharSequence)it, (Object)VoidValue.SINGLETON);
            }
            return (RadixTree)concurrentRadixTree;
        }

        public final <T> boolean containsPrefixOf$signals_cloudbridge_v2_libs_cb_metrics_jar_java17(@NotNull RadixTree<T> $this$containsPrefixOf, @NotNull String value) {
            boolean bl;
            block3: {
                Intrinsics.checkNotNullParameter($this$containsPrefixOf, (String)"<this>");
                Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                Iterable iterable = $this$containsPrefixOf.getClosestKeys((CharSequence)value);
                Intrinsics.checkNotNullExpressionValue((Object)iterable, (String)"getClosestKeys(...)");
                Iterable $this$any$iv = iterable;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        CharSequence it = (CharSequence)element$iv;
                        boolean bl2 = false;
                        CharSequence charSequence = value;
                        Intrinsics.checkNotNull((Object)it);
                        if (!StringsKt.startsWith$default((CharSequence)charSequence, (CharSequence)it, (boolean)false, (int)2, null)) continue;
                        bl = true;
                        break block3;
                    }
                    bl = false;
                }
            }
            return bl;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

