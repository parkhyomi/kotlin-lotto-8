package lotto

import lotto.view.InputView
import lotto.view.OutputView

fun main() {
    // TODO: 프로그램 구현
}

class Application {
    private val inputView = InputView()
    private val outputView = OutputView()

    /**
     * 예외 발생 시 재입력
     */
    private fun readPriceWithRetry(): Int {
        return executeWithRetry { inputView.readPrice() }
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
