package self.inline;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 6, 0},
   k = 1,
   xi = 48,
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00050\nH\u0086\bø\u0001\u0000Jb\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072<\u0010\u0010\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00050\u0011H\u0086\bø\u0001\u0000J\u009a\u0001\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072l\u0010\u0015\u001ah\u0012I\u0012G\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00050\u0011H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0016"},
   d2 = {"Lself/inline/BasicInlineFunctionExample;", "", "<init>", "()V", "simpleAddFunctionWithoutInline", "", "a", "", "b", "add", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "result", "doubleNestedAddMultiplyFunctionInline", "multiple", "multiply", "Lkotlin/Function2;", "Lkotlin/Function0;", "tripleNestedAddMultiplyDivideFunctionInline", "quotient", "divide", "Sources of KotlinTutorials.main"}
)
public final class BasicInlineFunctionWithInline {
   public final void simpleAddFunctionWithoutInline(int a, int b, @NotNull Function1 add) {
      Intrinsics.checkNotNullParameter(add, "add");
      int $i$f$simpleAddFunctionWithoutInline = 0;
      add.invoke(a + b);
   }

   public final void doubleNestedAddMultiplyFunctionInline(final int a, final int b, int multiple, @NotNull Function2 multiply) {
      Intrinsics.checkNotNullParameter(multiply, "multiply");
      int $i$f$doubleNestedAddMultiplyFunctionInline = 0;
      Function0 addOperation = (Function0)BuildersKt.runBlocking$default((CoroutineContext)null, new Function2((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  long var10000 = TimeUnit.SECONDS.toMillis(10L);
                  Continuation var10001 = (Continuation)this;
                  this.label = 1;
                  if (DelayKt.delay(var10000, var10001) == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return new Function0() {
               public final Integer invoke() {
                  return a + b;
               }

               // $FF: synthetic method
               // $FF: bridge method
               public Object invoke() {
                  return this.invoke();
               }
            };
         }

         public final Continuation create(Object value, Continuation $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }

         // $FF: synthetic method
         // $FF: bridge method
         public Object invoke(Object p1, Object p2) {
            return this.invoke((CoroutineScope)p1, (Continuation)p2);
         }
      }, 1, (Object)null);
      multiply.invoke(addOperation, multiple);
   }

   public final void tripleNestedAddMultiplyDivideFunctionInline(final int a, final int b, final int multiple, int quotient, @NotNull Function2 divide) {
      Intrinsics.checkNotNullParameter(divide, "divide");
      int $i$f$tripleNestedAddMultiplyDivideFunctionInline = 0;
      final Function0 addOperation = (Function0)BuildersKt.runBlocking$default((CoroutineContext)null, new Function2((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  long var10000 = TimeUnit.SECONDS.toMillis(10L);
                  Continuation var10001 = (Continuation)this;
                  this.label = 1;
                  if (DelayKt.delay(var10000, var10001) == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return new Function0() {
               public final Integer invoke() {
                  return a + b;
               }

               // $FF: synthetic method
               // $FF: bridge method
               public Object invoke() {
                  return this.invoke();
               }
            };
         }

         public final Continuation create(Object value, Continuation $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }

         // $FF: synthetic method
         // $FF: bridge method
         public Object invoke(Object p1, Object p2) {
            return this.invoke((CoroutineScope)p1, (Continuation)p2);
         }
      }, 1, (Object)null);
      Function2 multiplyOperation = (Function2)BuildersKt.runBlocking$default((CoroutineContext)null, new Function2((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  long var10000 = TimeUnit.SECONDS.toMillis(10L);
                  Continuation var10001 = (Continuation)this;
                  this.label = 1;
                  if (DelayKt.delay(var10000, var10001) == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return new Function2() {
               public final Integer invoke(Function0 var1, int var2) {
                  Intrinsics.checkNotNullParameter(var1, "<unused var>");
                  return ((Number)addOperation.invoke()).intValue() * multiple;
               }

               // $FF: synthetic method
               // $FF: bridge method
               public Object invoke(Object p1, Object p2) {
                  return this.invoke((Function0)p1, ((Number)p2).intValue());
               }
            };
         }

         public final Continuation create(Object value, Continuation $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }

         // $FF: synthetic method
         // $FF: bridge method
         public Object invoke(Object p1, Object p2) {
            return this.invoke((CoroutineScope)p1, (Continuation)p2);
         }
      }, 1, (Object)null);
      divide.invoke(multiplyOperation, quotient);
   }
}
