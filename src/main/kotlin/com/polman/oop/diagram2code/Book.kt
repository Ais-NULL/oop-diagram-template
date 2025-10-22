package com.polman.oop.diagram2code

import java.time.Year

class Book(
    val id: String,
    val title: String,
    val author: String,
    val year: Int,
    val totalCount: Int
) : Loanable {

    private var availableCount: Int = totalCount

    init {
        // id must be non-blank; message must contain "id" so test can find it
        require(id.isNotBlank()) { "invalid id" }

        // year must be in a reasonable range (test expects year 1200 invalid, 2000 valid)
        val currentYear = Year.now().value
        require(year in 1500..currentYear) { "invalid year" }

        require(totalCount >= 0) { "totalCount cannot be negative" }
    }

    fun inStock(): Boolean = availableCount > 0

    override fun loan(to: Member): Boolean {
        return if (availableCount > 0) {
            availableCount--
            true
        } else {
            false
        }
    }

    fun returnOne() {
        if (availableCount >= totalCount) {
            throw IllegalArgumentException("stok sudah penuh / over capacity")
        }
        availableCount++
    }

    fun available(): Int = availableCount

    /**
     * info MUST contain the word "Book(" and the substring "stock=<avail>/<total>"
     * to satisfy the unit test expectations.
     */
    fun info(): String {
        return "Book(id=$id, title=$title, author=$author, year=$year, stock=$availableCount/$totalCount)"
    }
}
