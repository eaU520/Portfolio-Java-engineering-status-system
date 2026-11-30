package com.ess.repository;
import java.util.List;
imort Java.util.Optional;

public interface EquipmentRepository {

    void saveEquipment(Equipment eq);
    Optional<Equipment> findEquipmentById(int id);
    List<Equipment> getAllEquipment();
    boolean deleteById(int id);

}
