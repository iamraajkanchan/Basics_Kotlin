package self.interfaceImpl

import java.math.BigDecimal
import java.math.RoundingMode
import java.util.concurrent.TimeUnit

abstract class PayCraftEmployee(val name: String, private val empCode: String) {

    private val employeeJoinDateMap: HashMap<String, Long> = HashMap()

    init {
        employeeJoinDateMap[empCode] = System.currentTimeMillis()
    }

    private fun getEmployeeSalary(): Double {
        return when {
            this is EDCDev && this is TOMDev -> 2000000.0
            this is EDCDev -> 80000.0
            this is TOMDev -> 50000.0
            else -> 0.0
        }
    }

    private fun calculateCurrentSalary(): Double {
        val joinTime = employeeJoinDateMap[empCode] ?: return 0.0
        val elapsedMillis = System.currentTimeMillis() - joinTime
        val perMillisecondSalary = getEmployeeSalary() / TimeUnit.DAYS.toMillis(30)
        return elapsedMillis * perMillisecondSalary
    }

    fun printEmployeeInfo() {
        val salary = getEmployeeSalary()
        println("Employee code of ${this.name} is ${this.empCode} holds $salary and has now earns monthly: ${calculateMonthlySalary()}")
    }

    private fun calculateMonthlySalary(): Double {
        return BigDecimal(getEmployeeSalary() / 12.0).setScale(2, RoundingMode.HALF_UP).toDouble()
    }

    fun calculateMonthlySalary(daysWorked: Int, totalDaysInMonth: Int = 30): Double {
        val validDays = daysWorked.coerceIn(0, totalDaysInMonth)
        val perDaySalary = getEmployeeSalary() / totalDaysInMonth
        return BigDecimal(validDays * perDaySalary).setScale(2, RoundingMode.HALF_UP).toDouble()
    }
}