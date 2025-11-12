package org.example.lesson5

import org.jsoup.Jsoup

fun main() {
    val url = "https://mybook.ru/author/duglas-adams/avtostopom-po-galaktike-restoran-u-konca-vselennoj/citations/"
    val document = Jsoup.connect(url).get()
    val quotes = document.select("div.sc-14uz67c-3.cOOA-do")

    for (quote in quotes) {
        quote.select("a,p").remove()
        println("${quote.text().trim()}")
        println()
    }
}