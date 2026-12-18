package com.ess;
import com.ess.exception.DuplicateEquipmentException;
import com.ess.repository.EquipmentRepository;
import com.ess.repository.InMemoryEquipmentRepository;
import com.ess.service.EquipmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationTargetException;

import static org.junit.jupiter.api.Assertions.*;
class EquipmentServiceTest {
    private EquipmentService eService;
    private EquipmentRepository eRepo;
    @BeforeEach
    void reset() {
        eRepo = new InMemoryEquipmentRepository();
        eService = new EquipmentService(eRepo);
    }

    @Test
    void addEquipmentSuccess() throws InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchMethodException {
        Equipment pump = new Equipment(1, "Electric Pump", EquipmentType.PUMP, "Main Building");
        //TODO: Make locations a class or enum 

        assertEquals(0, eService.getAllEquipment().size());

        eService.addEquipment(pump);

        assertEquals(1, eService.getAllEquipment().size());
        assertEquals("Electric Pump", eService.findEquipment(1).get().getName());
    }
    @Test
    void addNullEquipment() throws InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchMethodException {

        assertThrows(IllegalArgumentException.class,() -> eService.addEquipment(null));
    }

    @Test
    void duplicateReject() throws InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchMethodException {
        Equipment pump = new Equipment(1, "Electric Pump", EquipmentType.PUMP, "Main Building");
        //TODO: Make locations a class or enum 

        assertEquals(0, eService.getAllEquipment().size());

        eService.addEquipment(pump);

        assertEquals(1, eService.getAllEquipment().size());
        assertEquals("Electric Pump", eService.findEquipment(1).get().getName());

        assertEquals(1, eService.getAllEquipment().size());

        Equipment plc = new Equipment(1, "Main PLC", EquipmentType.PLC, "Main Building");

        assertThrows(DuplicateEquipmentException.class, () -> eService.addEquipment(plc));
        assertEquals(1, eService.getAllEquipment().size());
    }

    @Test
    void invalidID() throws InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchMethodException {
        Equipment pump = new Equipment(1, "Electric Pump", EquipmentType.PUMP, "Main Building");
        //TODO: Make locations a class or enum

        assertEquals(0, eService.getAllEquipment().size());

        eService.addEquipment(pump);
        assertFalse(() -> eService.deleteEquipment(2));
        assertTrue(() -> eService.deleteEquipment(1));
    }
    @Test
    void updateInvalidID() throws InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchMethodException {
        Equipment pump = new Equipment(1, "Electric Pump", EquipmentType.PUMP, "Main Building");
        //TODO: Make locations a class or enum

        assertEquals(0, eService.getAllEquipment().size());

        eService.addEquipment(pump);
        assertFalse(() -> eService.updateStatus(2,EquipmentStatus.BROKEN));
    }
    @Test
    void updateNullStatus() throws  InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchMethodException {
        Equipment pump = new Equipment(1, "Electric Pump", EquipmentType.PUMP, "Main Building");
        //TODO: Make locations a class or enum

        assertEquals(0, eService.getAllEquipment().size());

        eService.addEquipment(pump);
        assertThrows(IllegalArgumentException.class,() -> eService.updateStatus(2,null));
    }
}
