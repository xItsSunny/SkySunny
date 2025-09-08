package com.xitssunny.errors

class CommandError(message: String, cause: Throwable) : Error(message, cause)