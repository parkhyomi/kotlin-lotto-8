package lotto

class Lotto(private val numbers: List<Int>) {

    init {
        validateNumbers()
    }

    private fun validateNumbers() {
        require(numbers.size == 6) { ERROR_NUMBER_COUNT }
        require(numbers.all { it in LOTTO_NUMBER_RANGE }) { ERROR_NUMBER_RANGE }
        require(numbers.distinct().size == 6) { ERROR_NUMBER_DUPLICATED }
    }

    companion object {
        private val LOTTO_NUMBER_RANGE = 1..45
        private const val ERROR_NUMBER_COUNT = "[ERROR] 로또 번호는 6개여야 합니다."
        private const val ERROR_NUMBER_RANGE = "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."
        private const val ERROR_NUMBER_DUPLICATED = "[ERROR] 로또 번호는 중복될 수 없습니다."
    }
}