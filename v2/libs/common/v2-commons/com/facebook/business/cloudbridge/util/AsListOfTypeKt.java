/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.facebook.business.cloudbridge.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0001H\u0086\b\u001a/\u0010\u0003\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0086\b\u00a8\u0006\u0007"}, d2={"asListOfType", "", "T", "getListOfType", "", "", "key", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
@SourceDebugExtension(value={"SMAP\nasListOfType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 asListOfType.kt\ncom/facebook/business/cloudbridge/util/AsListOfTypeKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,20:1\n11#1:25\n1734#2,3:21\n1734#2,3:26\n1#3:24\n*S KotlinDebug\n*F\n+ 1 asListOfType.kt\ncom/facebook/business/cloudbridge/util/AsListOfTypeKt\n*L\n19#1:25\n11#1:21,3\n19#1:26,3\n*E\n"})
public final class AsListOfTypeKt {
    public static final /* synthetic */ <T> List<T> asListOfType(List<?> $this$asListOfType) {
        boolean bl;
        block3: {
            Intrinsics.checkNotNullParameter($this$asListOfType, (String)"<this>");
            boolean $i$f$asListOfType = false;
            Iterable $this$all$iv = $this$asListOfType;
            boolean $i$f$all = false;
            if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                bl = true;
            } else {
                Iterator iterator = $this$all$iv.iterator();
                while (iterator.hasNext()) {
                    Object element$iv;
                    Object it = element$iv = iterator.next();
                    boolean bl2 = false;
                    Intrinsics.reifiedOperationMarker((int)3, (String)"T");
                    if (it instanceof Object) continue;
                    bl = false;
                    break block3;
                }
                bl = true;
            }
        }
        return bl ? $this$asListOfType : null;
    }

    public static final /* synthetic */ <T> List<T> getListOfType(Map<String, ?> $this$getListOfType, String key) {
        List list;
        Intrinsics.checkNotNullParameter($this$getListOfType, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        boolean $i$f$getListOfType = false;
        Object obj = $this$getListOfType.get(key);
        if (obj != null) {
            boolean bl;
            List $this$asListOfType$iv;
            block5: {
                Object it = obj;
                boolean bl2 = false;
                $this$asListOfType$iv = (List)it;
                boolean $i$f$asListOfType = false;
                Iterable $this$all$iv$iv = $this$asListOfType$iv;
                boolean $i$f$all = false;
                if ($this$all$iv$iv instanceof Collection && ((Collection)$this$all$iv$iv).isEmpty()) {
                    bl = true;
                } else {
                    Iterator iterator = $this$all$iv$iv.iterator();
                    while (iterator.hasNext()) {
                        Object element$iv$iv;
                        Object it$iv = element$iv$iv = iterator.next();
                        boolean bl3 = false;
                        Intrinsics.reifiedOperationMarker((int)3, (String)"T");
                        if (it$iv instanceof Object) continue;
                        bl = false;
                        break block5;
                    }
                    bl = true;
                }
            }
            list = bl ? $this$asListOfType$iv : null;
        } else {
            list = null;
        }
        return list;
    }
}

