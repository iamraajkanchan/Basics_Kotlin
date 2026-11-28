package self.interfaceImpl

class PayCraftTechLead(name: String, empCode: String) : PayCraftEmployee(name, empCode),EDCDev, TOMDev {
    override fun handleEDC() {
        println("${super.name} handleEDC")
    }

    override fun handleNCMCCard() {
        TODO("Not yet implemented")
    }

    override fun handleTVMReader() {
        TODO("Not yet implemented")
    }

    override fun analyseEDCLog() {
        TODO("Not yet implemented")
    }

    override fun analyseTVMWLog() {
        TODO("Not yet implemented")
    }

    override fun handleTOM() {
        TODO("Not yet implemented")
    }

    override fun analyseTOMLog() {
        TODO("Not yet implemented")
    }
}