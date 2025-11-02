package lotto.view

class OutputView {

    fun printTicketCount(count: Int) {
        println("\n${count}개를 구매했습니다.")
    }
    fun printError(message: String) {
        println(message)
    }
}