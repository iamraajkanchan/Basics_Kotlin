package self.interfaceImpl

class PayCraftEDCEngineer(name: String, empCode: String) : PayCraftEmployee(name, empCode), EDCDev {

    override fun handleEDC() {
        println("$name is working on EDC")
    }

    override fun handleNCMCCard() {
        println("$name is working on NCMC Card")
    }

    override fun handleTVMReader() {
        println("$name is working on TVM Reader")
    }

    override fun analyseEDCLog() {
        println("$name is working on EDC log")
    }

    override fun analyseTVMWLog() {
        println("$name is working on TVM log")
    }
}