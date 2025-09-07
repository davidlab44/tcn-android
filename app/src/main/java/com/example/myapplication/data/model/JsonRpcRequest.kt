package com.example.myapplication.data.model

data class JsonRpcRequest(
    val jsonrpc: String = "2.0",
    val method: String = "call",
    val params: JsonRpcParams,
    val id: Int = 2
)

data class JsonRpcParams(
    val service: String = "common",
    val method: String = "authenticate",
    val args: List<Any>
)


data class JsonRpcResponse(
    val jsonrpc: String,
    val id: Int,
    val result: Int
)
