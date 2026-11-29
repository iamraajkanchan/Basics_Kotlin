package self.interfaceImpl

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import java.util.UUID

class PayCraftOffice {
    fun simulatePayCraftOfficeWork() = runBlocking {
        val ankit = PayCraftTOMEngineer("Ankit", "${UUID.randomUUID()}")
        val anil = PayCraftEDCEngineer("Anil", "${UUID.randomUUID()}")
        val mahesh = PayCraftEDCEngineer("Mahesh", "${UUID.randomUUID()}")
        val rahul = PayCraftTechLead("Rahul", "${UUID.randomUUID()}")
        // val raj = PayCraftTOMEngineer("Raj", "${UUID.randomUUID()}")

        ankit.printEmployeeInfo()
        ankit.handleTOM()
        anil.printEmployeeInfo()
        anil.handleEDC()
        mahesh.printEmployeeInfo()
        mahesh.handleTVMReader()
        rahul.printEmployeeInfo()
        rahul.handleTOM()
        // raj.printEmployeeInfo()
    }
}