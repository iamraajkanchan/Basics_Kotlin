package self.interfaceImpl

class PayCraftTOMEngineer(name: String, empCode: String) : PayCraftEmployee(name, empCode), TOMDev {

    override fun handleTOM() {
        println("$name is working on TOM")
    }

    override fun analyseTOMLog() {
        println("$name is analysing TOM log")
    }

}