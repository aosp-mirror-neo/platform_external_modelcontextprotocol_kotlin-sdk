package io.modelcontextprotocol.kotlin.sdk.internal

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

public val IODispatcher: CoroutineDispatcher  // Android Studio: no KMP support
  get() = Dispatchers.IO
