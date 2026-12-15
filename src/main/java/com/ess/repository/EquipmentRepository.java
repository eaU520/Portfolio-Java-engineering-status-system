package com.ess.repository;
import java.util.List;
import java.util.Optional;
import com.ess.Equipment;

public interface EquipmentRepository {

    void saveEquipment(Equipment eq);
    Optional<Equipment> findEquipmentById(int id);
    List<Equipment> getAllEquipment();
    boolean deleteById(int id);

}
