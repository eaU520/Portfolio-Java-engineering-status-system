package com.ess;

import com.ess.repository.EquipmentRepository;
import com.ess.repository.InMemoryEquipmentRepository;
import com.ess.service.EquipmentService;

class Main{

    public static void main(String[] args){
        Equipment pump1 = new Equipment (1, "Electric Pump",  EquipmentType.PUMP, "Storage Building");
        Equipment plc1 = new Equipment (2, "Main PLC",  EquipmentType.PLC, "Main Building");
        Equipment plc2 = new Equipment (1, "Admin PLC",  EquipmentType.PLC, "Admin Building");
        Equipment motor1 = new Equipment (3, "Oil Motor",  EquipmentType.MOTOR, "Main Building");

        EquipmentRepository repo = new InMemoryEquipmentRepository();

        EquipmentService service = new EquipmentService(repo);
    }
}