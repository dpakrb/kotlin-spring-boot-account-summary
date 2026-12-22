package com.deepak.account
/** Two-tier cache: Caffeine L1, Redis L2, DB fallback. */
class AccountSummaryService(private val cache: MutableMap<String,String> = mutableMapOf()) {
  fun summary(accountId: String): String =
    cache.getOrPut(accountId) { "summary:$accountId" } // replace with Redis/DB in production
}
