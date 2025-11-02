package lotto.view

import lotto.model.LottoResult
import lotto.model.Rank

class OutputView {

    fun printTicketCount(count: Int) {
        println("\n${count}개를 구매했습니다.")
    }

    fun printWinningStatistics(result: LottoResult, purchaseAmount: Int) {
        println("\n당첨 통계")
        println("---")
        printRankResult(Rank.FIFTH, result)
        printRankResult(Rank.FOURTH, result)
        printRankResult(Rank.THIRD, result)
        printRankResult(Rank.SECOND, result)
        printRankResult(Rank.FIRST, result)
    }

    private fun printRankResult(rank: Rank, result: LottoResult) {
        val count = result.getWinningCount(rank)
        val message = createRankMessage(rank)
        println("$message (${formatPrize(rank.prize)}원) - ${count}개")
    }

    private fun formatPrize(prize: Int): String {
        return "%,d".format(prize)
    }

    private fun createRankMessage(rank: Rank): String {
        return when (rank) {
            Rank.SECOND -> "${rank.matchCount}개 일치, 보너스 볼 일치"
            else -> "${rank.matchCount}개 일치"
        }
    }

    fun printError(message: String) {
        println(message)
    }
}