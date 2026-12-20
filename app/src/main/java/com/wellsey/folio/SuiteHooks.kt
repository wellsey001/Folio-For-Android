package com.wellsey.folio

import android.content.Context
import android.content.Intent
import android.net.Uri
import com.wellsey.folio.data.Recents

/** What this app adds to its link with Knock-Off. Suite.java checks who's asking. */
object SuiteHooks : SuiteBase() {
    override fun searches() = true

    override fun search(ctx: Context, text: String): List<Suite.Hit> =
        Recents(ctx).items.value.filter { it.name.contains(text, ignoreCase = true) }.map {
            Suite.Hit(it.name, if (it.pageCount > 0) "Page ${it.page + 1} of ${it.pageCount}" else "", it.openedAt,
                Intent(Intent.ACTION_VIEW).setClass(ctx, MainActivity::class.java).setDataAndType(Uri.parse(it.uri), "application/pdf"))
        }
}
