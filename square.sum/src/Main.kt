//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    fun squareSum(n: Array<Int>): Int {
        var total = 0
        for (number in n) {
            total += number * number
        }
        return total
    }

    print(squareSum(arrayOf(0, 3, 4, 5)))
}