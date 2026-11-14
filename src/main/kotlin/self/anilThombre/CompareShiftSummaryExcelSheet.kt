package self.anilThombre

import java.io.File
import java.util.Locale

data class CsvRow(
    val values: MutableMap<String, String>
)

class CompareShiftSummaryExcelSheet {

    /**
     * CSV parser that handles quoted values and commas inside quotes.
     */
    private fun parseCsvLine(line: String): List<String> {
        val result = mutableListOf<String>()
        val current = StringBuilder()
        var inQuotes = false
        var i = 0

        while (i < line.length) {
            val c = line[i]

            when {
                c == '"' -> {
                    if (inQuotes && i + 1 < line.length && line[i + 1] == '"') {
                        current.append('"')
                        i++
                    } else {
                        inQuotes = !inQuotes
                    }
                }

                c == ',' && !inQuotes -> {
                    result.add(current.toString())
                    current.clear()
                }

                else -> {
                    current.append(c)
                }
            }

            i++
        }

        result.add(current.toString())

        return result
    }

    /**
     * Escape value before writing to CSV.
     */
    private fun escapeCsv(value: String): String {
        return if (
            value.contains(",") ||
            value.contains("\"") ||
            value.contains("\n") ||
            value.contains("\r")
        ) {
            "\"${value.replace("\"", "\"\"")}\""
        } else {
            value
        }
    }

    /**
     * Normalize column names so that columns with different naming
     * conventions can be compared.
     *
     * Examples:
     *
     * sjt_amt_by_cash
     * sjt_amount_by_cash
     *
     * become the same normalized name.
     */
    private fun normalizeColumnName(column: String): String {

        var name = column
            .trim()
            .lowercase(Locale.ROOT)

        val replacements = linkedMapOf(
            "amount" to "amt",
            "top_up" to "topup",
            "top-up" to "topup",
            "top up" to "topup",

            "transactions" to "trn",
            "transaction" to "trn",

            "adjustment" to "adj",
            "replacement" to "replace",
            "cancellation" to "cancel",

            "remaining" to "rem",

            "no_of_" to "noof",
            "number_of_" to "noof"
        )

        for ((old, new) in replacements) {
            name = name.replace(old, new)
        }

        return name
            .replace("_", "")
            .replace("-", "")
            .replace(" ", "")
    }

    /**
     * Read CSV file.
     */
    private fun readCsv(file: File): Pair<List<String>, MutableList<CsvRow>> {

        require(file.exists()) {
            "File does not exist: ${file.absolutePath}"
        }

        val lines = file.readLines()

        if (lines.isEmpty()) {
            return emptyList<String>() to mutableListOf()
        }

        val headers = parseCsvLine(lines.first())
            .map { it.trim() }

        val rows = mutableListOf<CsvRow>()

        for (i in 1 until lines.size) {

            if (lines[i].isBlank()) {
                continue
            }

            val values = parseCsvLine(lines[i])

            val map = mutableMapOf<String, String>()

            headers.forEachIndexed { index, header ->
                map[header] = values.getOrNull(index)?.trim() ?: ""
            }

            rows.add(CsvRow(map))
        }

        return headers to rows
    }

    /**
     * Create the key used to match records between the two sheets.
     *
     * If shift_id is unique, you can simply return shiftId instead.
     */
    private fun buildKey(row: CsvRow): String {

        val shiftId = row.values["shift_id"]?.trim() ?: ""
        val deviceId = row.values["device_id"]?.trim() ?: ""
        val userId = row.values["user_id"]?.trim() ?: ""

        return "$shiftId|$deviceId|$userId"
    }

    private fun isEmpty(value: String?): Boolean {
        return value == null || value.trim().isEmpty()
    }

    fun generateCSV() {

        // =========================================================
        // INPUT / OUTPUT FILES
        // =========================================================

        val firstFile = File("firstsheet.csv")
        val secondFile = File("secondsheet.csv")
        val outputFile = File("final.csv")


        // =========================================================
        // READ FILES
        // =========================================================

        val (firstHeaders, firstRows) = readCsv(firstFile)
        val (_, secondRows) = readCsv(secondFile)

        println("First sheet rows  : ${firstRows.size}")
        println("Second sheet rows : ${secondRows.size}")


        // =========================================================
        // EXPLICIT COLUMN MAPPING
        //
        // LEFT  = firstsheet.csv column
        // RIGHT = secondsheet.csv column
        //
        // IMPORTANT:
        // Final CSV will ALWAYS use LEFT column names.
        // =========================================================

        val explicitMapping = mapOf(

            // CASH
            "sjt_amt_by_cash"
                    to "sjt_amount_by_cash",

            "rjt_amt_by_cash"
                    to "rjt_amount_by_cash",

            "group_amt_by_cash"
                    to "group_amount_by_cash",

            "csc_amt_by_cash"
                    to "csc_amount_by_cash",

            "total_sales_amt_by_cash"
                    to "total_sale_trn_amt_by_cash",

            "no_of_total_sales_by_cash"
                    to "total_sale_trn_count_by_cash",

            "card_sv_topup_amt_by_cash"
                    to "card_sv_top_up_amount_by_cash",

            "no_of_card_sv_topup_by_cash"
                    to "no_of_card_sv_top_up_sold_by_cash",

            "card_account_topup_amt_by_cash"
                    to "card_account_top_up_amount_by_cash",

            "no_of_card_account_topup_by_cash"
                    to "no_of_account_top_up_sold_by_cash",

            "adj_topup_amt_by_cash"
                    to "adjustment_acc_top_up_amount_by_cash",

            "no_of_adj_topup_by_cash"
                    to "no_of_adjustment_acc_top_up_sold_by_cash",

            "free_exit_amt_by_cash"
                    to "free_exit_amount_by_cash",

            "paid_exit_amt_by_cash"
                    to "paid_exit_amount_by_cash",

            "total_admin_handled_amt_by_cash"
                    to "total_admin_handling_amt_by_cash",

            "card_adj_amt_by_cash"
                    to "card_adjustment_amount_by_cash",

            "qr_adj_amt_by_cash"
                    to "qr_adjustment_amount_by_cash",

            "total_adj_amt_by_cash"
                    to "total_adj_amt_by_cash",

            "qr_replace_amt_by_cash"
                    to "qr_replacement_amount_by_cash",

            "card_replace_amt_by_cash"
                    to "card_replacement_amount_by_cash",

            "total_replace_amt_by_cash"
                    to "total_replace_amt_by_cash",

            "sjt_refund_amt_by_cash"
                    to "sjt_refund_amount_by_cash",

            "rjt_refund_amt_by_cash"
                    to "rjt_refund_amount_by_cash",

            "total_refund_amt_by_cash"
                    to "total_refund_amt_by_cash",

            "sjt_cancel_amt_by_cash"
                    to "sjt_cancellation_amount_by_cash",

            "rjt_cancel_amt_by_cash"
                    to "rjt_cancellation_amount_by_cash",

            "gt_cancel_amt_by_cash"
                    to "grp_cancellation_amount_by_cash",

            "total_cancel_amt_by_cash"
                    to "total_cancel_amt_by_cash",


            // -----------------------------------------------------
            // CARD
            // -----------------------------------------------------

            "sjt_amt_by_card"
                    to "sjt_amount_by_card",

            "rjt_amt_by_card"
                    to "rjt_amount_by_card",

            "group_amt_by_card"
                    to "group_amount_by_card",

            "csc_amt_by_card"
                    to "csc_amount_by_card",

            "total_sales_amt_by_card"
                    to "total_sale_transaction_cash_amount_by_card",

            "card_sv_topup_amt_by_card"
                    to "card_sv_top_up_amount_by_card",

            "card_account_topup_amt_by_card"
                    to "card_account_top_up_amount_by_card",

            "adj_topup_amt_by_card"
                    to "adjustment_acc_top_up_amount_by_card",

            "free_exit_amt_by_card"
                    to "free_exit_amount_by_card",

            "paid_exit_amt_by_card"
                    to "paid_exit_amount_by_card",

            "card_adj_amt_by_card"
                    to "card_adjustment_amount_by_card",

            "qr_adj_amt_by_card"
                    to "qr_adjustment_amount_by_card",

            "qr_replace_amt_by_card"
                    to "qr_replacement_amount_by_card",

            "card_replace_amt_by_card"
                    to "card_replacement_amount_by_card",

            "sjt_refund_amt_by_card"
                    to "sjt_refund_amount_by_card",

            "rjt_refund_amt_by_card"
                    to "rjt_refund_amount_by_card",

            "sjt_cancel_amt_by_card"
                    to "sjt_cancel_amt_by_card",

            "rjt_cancel_amt_by_card"
                    to "rjt_cancel_amt_by_card",

            "gt_cancel_amt_by_card"
                    to "gt_cancel_amt_by_card",


            // -----------------------------------------------------
            // UPI
            // -----------------------------------------------------

            "sjt_amt_by_upi"
                    to "sjt_amount_by_upi",

            "rjt_amt_by_upi"
                    to "rjt_amount_by_upi",

            "group_amt_by_upi"
                    to "group_amount_by_upi",

            "csc_amt_by_upi"
                    to "csc_amount_by_upi",

            "total_sales_amt_by_upi"
                    to "total_sales_amt_by_upi",

            "card_sv_topup_amt_by_upi"
                    to "card_sv_top_up_amount_by_upi",

            "card_account_topup_amt_by_upi"
                    to "card_account_top_up_amount_by_upi",

            "adj_topup_amt_by_upi"
                    to "adjustment_acc_top_up_amount_by_upi",

            "free_exit_amt_by_upi"
                    to "free_exit_amount_by_upi",

            "paid_exit_amt_by_upi"
                    to "paid_exit_amount_by_upi",

            "card_adj_amt_by_upi"
                    to "card_adjustment_amount_by_upi",

            "qr_adj_amt_by_upi"
                    to "qr_adjustment_amount_by_upi",

            "qr_replace_amt_by_upi"
                    to "qr_replacement_amount_by_upi",

            "card_replace_amt_by_upi"
                    to "card_replacement_amount_by_upi",

            "sjt_refund_amt_by_upi"
                    to "sjt_refund_amt_by_upi",

            "rjt_refund_amt_by_upi"
                    to "rjt_refund_amt_by_upi",

            "sjt_cancel_amt_by_upi"
                    to "sjt_cancel_amt_by_upi",

            "rjt_cancel_amt_by_upi"
                    to "rjt_cancel_amt_by_upi",


            // -----------------------------------------------------
            // ACCOUNT
            // -----------------------------------------------------

            "card_sv_topup_amt_by_account"
                    to "card_sv_top_up_amt_by_account",

            "adj_account_amt_by_account"
                    to "adjustment_account_by_account",

            "balance_sync_amt_by_account"
                    to "balance_sync_by_account",

            "total_account_amt_by_account"
                    to "total_account_amt_by_account",


            // -----------------------------------------------------
            // REFUND SURCHARGE
            // -----------------------------------------------------

            "qr_refund_surcharge_amt"
                    to "qr_refund_surcharge_amount",

            "card_refund_surcharge_amt"
                    to "card_refund_surcharge_amount",

            "total_refund_surcharge_amt"
                    to "total_refund_surcharge_amount",


            // -----------------------------------------------------
            // TOTALS
            // -----------------------------------------------------

            "total_cash_amt"
                    to "total_cash_amt",

            "total_credit_debit_amt"
                    to "total_credit_debit_amt",

            "total_upi_amt"
                    to "total_voucher_amt",

            "total_account_amt"
                    to "total_account_amt",

            "shift_total_amt"
                    to "shift_total_amt",

            "total_cash_count"
                    to "total_cash_count",

            "total_credit_debit_count"
                    to "total_credit_debit_count",

            "total_upi_count"
                    to "total_voucher_count",

            "total_account_count"
                    to "total_account_count",

            "shift_total_count"
                    to "shift_total_count",

            "qr_stock_entry"
                    to "qr_stock_entry",

            "qr_stock_rem"
                    to "qr_stock_remaining",

            "card_stock_entry"
                    to "card_stock_entry",

            "card_stock_rem"
                    to "card_stock_remaining",

            "total_roundoff_diff"
                    to "total_round_off_diff"
        )


        // =========================================================
        // CREATE SECOND SHEET ROW LOOKUP
        // =========================================================

        val secondLookup = mutableMapOf<String, CsvRow>()

        for (row in secondRows) {

            val key = buildKey(row)

            if (key != "||") {
                secondLookup[key] = row
            }
        }


        // =========================================================
        // CREATE NORMALIZED COLUMN LOOKUP
        //
        // This automatically handles simple differences such as:
        //
        // sjt_amt_by_cash
        // sjt_amount_by_cash
        //
        // =========================================================

        val normalizedSecondColumns = mutableMapOf<String, String>()

        secondRows
            .firstOrNull()
            ?.values
            ?.keys
            ?.forEach { column ->

                val normalized = normalizeColumnName(column)

                normalizedSecondColumns[normalized] = column
            }


        // =========================================================
        // UPDATE FIRST SHEET
        // =========================================================

        var matchedRows = 0
        var updatedCount = 0

        for (firstRow in firstRows) {

            val key = buildKey(firstRow)

            val secondRow = secondLookup[key]

            if (secondRow == null) {
                continue
            }

            matchedRows++

            /*
             * IMPORTANT:
             *
             * Loop ONLY through first sheet columns.
             *
             * Therefore second sheet can NEVER introduce
             * new columns into final.csv.
             */
            for (firstColumn in firstHeaders) {

                // Never modify ID/matching columns
                if (
                    firstColumn.equals("id", ignoreCase = true) ||
                    firstColumn.equals("shift_id", ignoreCase = true) ||
                    firstColumn.equals("device_id", ignoreCase = true) ||
                    firstColumn.equals("user_id", ignoreCase = true)
                ) {
                    continue
                }

                val firstValue = firstRow.values[firstColumn]

                /*
                 * Existing value in first sheet?
                 *
                 * KEEP IT.
                 */
                if (!isEmpty(firstValue)) {
                    continue
                }


                // -------------------------------------------------
                // Find corresponding second-sheet column
                // -------------------------------------------------

                val normalizedFirstColumn =
                    normalizeColumnName(firstColumn)

                val secondColumn =
                    explicitMapping[firstColumn]
                        ?: normalizedSecondColumns[normalizedFirstColumn]
                        ?: continue


                // -------------------------------------------------
                // Get value from second sheet
                // -------------------------------------------------

                val secondValue =
                    secondRow.values[secondColumn]

                /*
                 * Second sheet also empty?
                 *
                 * Don't update anything.
                 */
                if (isEmpty(secondValue)) {
                    continue
                }


                // -------------------------------------------------
                // UPDATE FIRST SHEET COLUMN
                //
                // This is important:
                //
                // firstColumn = FIRST SHEET NAME
                // secondColumn = SECOND SHEET NAME
                //
                // We store the value using firstColumn.
                // -------------------------------------------------

                firstRow.values[firstColumn] = secondValue!!

                updatedCount++
            }
        }


        // =========================================================
        // WRITE FINAL CSV
        //
        // IMPORTANT:
        //
        // Headers come ONLY from firstsheet.csv.
        // =========================================================

        outputFile.bufferedWriter().use { writer ->

            // First sheet headers only
            writer.write(
                firstHeaders.joinToString(",") {
                    escapeCsv(it)
                }
            )

            writer.newLine()


            // First sheet rows only
            for (row in firstRows) {

                val line = firstHeaders.joinToString(",") { column ->

                    escapeCsv(
                        row.values[column] ?: ""
                    )
                }

                writer.write(line)
                writer.newLine()
            }
        }


        // =========================================================
        // RESULT
        // =========================================================

        println()
        println("========================================")
        println("CSV processing completed")
        println("========================================")
        println("First sheet rows  : ${firstRows.size}")
        println("Second sheet rows : ${secondRows.size}")
        println("Matched rows      : $matchedRows")
        println("Values filled     : $updatedCount")
        println("Final file        : ${outputFile.absolutePath}")
        println("========================================")
    }
}