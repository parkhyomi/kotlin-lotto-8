package lotto

import lotto.view.InputView
import lotto.view.OutputView
import lotto.viewmodel.LottoViewModel

fun main() {
    Application().run()
}

class Application {
    private val inputView = InputView()
    private val outputView = OutputView()
    private val viewModel = LottoViewModel()

    fun run() {
        val price = readPriceWithRetry()
        purchaseAndPrintLottos(price)

        readWinningNumbersWithRetry()
        readBonusNumberWithRetry()
    }

    private fun purchaseAndPrintLottos(price: Int) {
        val count = viewModel.purchaseLottos(price)
        outputView.printTicketCount(count)
    }
    /**
     * 예외 발생 시 재입력
     */
    private fun readPriceWithRetry(): Int {
        return executeWithRetry { inputView.readPrice() }
    }
    private fun readWinningNumbersWithRetry(): List<Int> {
        return executeWithRetry { inputView.readWinningNumbers() }
    }
    private fun readBonusNumberWithRetry(): Int {
        return executeWithRetry { inputView.readBonusNumber() }
    }
    /**
     * 예외 발생 시 에러 메시지를 출력하고 재시도
     */
    private fun <T> executeWithRetry(block: () -> T): T {
        while (true) {
            try {
                return block()
            } catch (e: IllegalArgumentException) {
                outputView.printError(e.message ?: ERROR_DEFAULT_MESSAGE)
            }
        }
    }

    companion object {
        private const val ERROR_DEFAULT_MESSAGE = "[ERROR] 잘못된 입력입니다."
    }
}
