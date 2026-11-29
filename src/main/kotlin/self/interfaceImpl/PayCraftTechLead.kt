package self.interfaceImpl

class PayCraftTechLead(name: String, empCode: String) : PayCraftEmployee(name, empCode),EDCDev, TOMDev {
    override fun handleEDC() {
        println("$name handle EDC")
    }

    override fun handleNCMCCard() {
        println("$name handle NCMC Card")
    }

    override fun handleTVMReader() {
        println("$name handle TVM Reader")
    }

    override fun analyseEDCLog() {
        println("$name handle EDC Log")
    }

    override fun analyseTVMWLog() {
        println("$name analyse TVM Log")
    }

    override fun handleTOM() {
        println("$name handle TOM")
    }

    override fun analyseTOMLog() {
        println("$name analyse TOM Log")
    }
}