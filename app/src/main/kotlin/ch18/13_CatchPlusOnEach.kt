package ch18

import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    exceptionalFlow
        .map {
            it + 1
        }
        .catch { cause ->
            println("\nHandled $cause")
        }
        .onEach {
            throw UnhappyFlowException()
        }
        .collect()
}
/*
Exception in thread "main" ch18.UnhappyFlowException
	at ch18._13_CatchPlusOnEachKt$main$1$3.invokeSuspend(13_CatchPlusOnEach.kt:18)
	at ch18._13_CatchPlusOnEachKt$main$1$3.invoke(13_CatchPlusOnEach.kt)
	at ch18._13_CatchPlusOnEachKt$main$1$3.invoke(13_CatchPlusOnEach.kt)
	at kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2.emit(Emitters.kt:219)
	at kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2.emit(Errors.kt:154)
	at ch18._13_CatchPlusOnEachKt$main$1$invokeSuspend$$inlined$map$1$2.emit(Emitters.kt:219)
	at kotlinx.coroutines.flow.internal.SafeCollectorKt$emitFun$1.invoke(SafeCollector.kt:11)
	at kotlinx.coroutines.flow.internal.SafeCollectorKt$emitFun$1.invoke(SafeCollector.kt:11)
	at kotlinx.coroutines.flow.internal.SafeCollector.emit(SafeCollector.kt:113)
	at kotlinx.coroutines.flow.internal.SafeCollector.emit(SafeCollector.kt:82)
	at ch18._11_CatchingFlowKt$exceptionalFlow$1.invokeSuspend(11_CatchingFlow.kt:11)
	at ch18._11_CatchingFlowKt$exceptionalFlow$1.invoke(11_CatchingFlow.kt)
	at ch18._11_CatchingFlowKt$exceptionalFlow$1.invoke(11_CatchingFlow.kt)
	at kotlinx.coroutines.flow.SafeFlow.collectSafely(Builders.kt:57)
	at kotlinx.coroutines.flow.AbstractFlow.collect(Flow.kt:226)
	at ch18._13_CatchPlusOnEachKt$main$1$invokeSuspend$$inlined$map$1.collect(SafeCollector.common.kt:112)
	at kotlinx.coroutines.flow.FlowKt__ErrorsKt.catchImpl(Errors.kt:152)
	at kotlinx.coroutines.flow.FlowKt.catchImpl(Unknown Source)
	at kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1.collect(SafeCollector.common.kt:112)
	at kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1.collect(SafeCollector.common.kt:112)
	at kotlinx.coroutines.flow.FlowKt__CollectKt.collect(Collect.kt:26)
	at kotlinx.coroutines.flow.FlowKt.collect(Unknown Source)
	at ch18._13_CatchPlusOnEachKt$main$1.invokeSuspend(13_CatchPlusOnEach.kt:20)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(ContinuationImpl.kt:33)
	at kotlinx.coroutines.DispatchedTask.run(DispatchedTask.kt:104)
	at kotlinx.coroutines.EventLoopImplBase.processNextEvent(EventLoop.common.kt:277)
	at kotlinx.coroutines.BlockingCoroutine.joinBlocking(Builders.kt:95)
	at kotlinx.coroutines.BuildersKt__BuildersKt.runBlocking(Builders.kt:69)
	at kotlinx.coroutines.BuildersKt.runBlocking(Unknown Source)
	at kotlinx.coroutines.BuildersKt__BuildersKt.runBlocking$default(Builders.kt:48)
	at kotlinx.coroutines.BuildersKt.runBlocking$default(Unknown Source)
	at ch18._13_CatchPlusOnEachKt.main(13_CatchPlusOnEach.kt:9)
	at ch18._13_CatchPlusOnEachKt.main(13_CatchPlusOnEach.kt)
 */